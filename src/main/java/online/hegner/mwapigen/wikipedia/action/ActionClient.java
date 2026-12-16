package online.hegner.mwapigen.wikipedia.action;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;

import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.ActionExecutor.RequestResult;
import online.hegner.mwapigen.wikipedia.action.modules.Edit;
import online.hegner.mwapigen.wikipedia.action.modules.Parse;
import online.hegner.mwapigen.wikipedia.action.modules.Query;
import online.hegner.mwapigen.wikipedia.action.parameters.EditContentmodel;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.responses.EditResponse;
import online.hegner.mwapigen.wikipedia.action.responses.Page;
import online.hegner.mwapigen.wikipedia.action.responses.ParseResponse;
import online.hegner.mwapigen.wikipedia.action.responses.QueryResponse;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.common.Exceptions.MissingPageException;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.PageCache;
import online.hegner.mwapigen.wikipedia.common.PageRef;
import online.hegner.mwapigen.wikipedia.common.PageRefCreator;
import online.hegner.mwapigen.wikipedia.common.PageTitle;
import online.hegner.mwapigen.wikipedia.common.RetryStrategy;
import lombok.Getter;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JavaType;

@Slf4j
public class ActionClient implements PageRefCreator {

	@Getter
	private final String botname;
	private final ActionExecutor executor;

	/** Creates an Action client with its own default HTTP connection pool. */
	public ActionClient(Site site, String botname, String oauthToken) {
		this(botname, new ActionExecutor(site, oauthToken));
	}

	public ActionClient(Site site, String botname, String oauthToken,
			RetryStrategy retryStrategy) {
		this(botname, new ActionExecutor(site, oauthToken, retryStrategy));
	}

	public ActionClient(Site site, String botname, String oauthToken,
			PageCache pageCache) {
		this(botname, new ActionExecutor(site, oauthToken, pageCache));
	}

	public ActionClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client) {
		this(site, botname, oauthToken, client, false);
	}

	public ActionClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client, boolean closeClient) {
		this(botname, new ActionExecutor(site, oauthToken, client, closeClient));
	}

	public ActionClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client, boolean closeClient,
			RetryStrategy retryStrategy, PageCache pageCache) {
		this(botname, new ActionExecutor(site, oauthToken, client, closeClient,
			retryStrategy, pageCache));
	}

	/** Wraps an already configured Action executor. */
	public ActionClient(String botname, ActionExecutor executor) {
		this.botname = botname;
		this.executor = executor;
	}

	/** a title-only page reference bound to this client's site and executor */
	public @Nullable PageRef page(String title) {
		return executor.page(title);
	}

	public @Nullable PageRef page(int id) {
		return executor.page(id);
	}

	public @Nullable PageRef page(@Nullable Integer id, @Nullable String title) {
		return executor.page(id, title);
	}

	public @Nullable PageRef page(@Nullable PageTitle title) {
		return executor.page(title);
	}

	@Override
	public PageRef createPageRef(int pageid, @NonNull String title) {
		return PageRef.of(executor, pageid, title);
	}

	@Override
	public PageRef createPageRef(int pageid, @NonNull PageTitle title) {
		return PageRef.of(executor, pageid, title);
	}

	@Override
	public PageRef createPageRef(@NonNull String title) {
		return PageRef.of(executor, title);
	}

	@Override
	public PageRef createPageRef(int pageid) {
		return PageRef.of(executor, pageid);
	}

	@Override
	public PageRef createPageRef(@NonNull PageTitle title) {
		return PageRef.of(executor, title);
	}

	@Override
	public PageRef createPageRef(@NonNull NS ns, @NonNull String name) {
		return PageRef.of(executor, ns, name);
	}

	public @Nullable String getWikitext(ContainsPageRef page) throws MissingPageException {
		var q = Parse.create()
				.prop(ParseProp.WIKITEXT)
				.page(page);

		var response = executor.run(q, ParseResponse.class);
		return response == null ? null : response.getWikitext();
	}

	public boolean exists(ContainsPageRef page) {
		var ref = page.toPageRef();
		if(ref == null) return false;
		if(ref.hasId()) return true;

		var q = Query.create()
			.titles(page);

		var resp = executor.run(q, QueryResponse.class);
		if(resp == null) return false;
		var pages = resp.getPages();
		if(pages == null || pages.isEmpty())
			return false;
		return !Boolean.TRUE.equals(pages.getFirst().getMissing());
	}

	public Page getPageProperties(ContainsPageRef page, QueryPropModule... props) {
		var q = Query.create()
				.prop(props)
				.titles(page);

		var resp = executor.run(q, QueryResponse.class);
		if(resp == null)
			throw new IllegalStateException("Query returned no pages");
		var pages = resp.getPages();
		if(pages == null || pages.isEmpty())
			throw new IllegalStateException("Query returned no pages");
		return pages.getFirst();
	}

	public @Nullable EditResponse edit(ContainsPageRef page, String content, String reason) {
		return edit(page, content, reason, null);
	}

	public @Nullable EditResponse edit(ContainsPageRef page, String content, String reason, @Nullable EditContentmodel contentModel) {
		log.info("Editing {}", page);
		var q = Edit.create(page)
				.text(content)
				.bot(true)
				.summary(botname+": "+reason);
		if(contentModel != null)
			q.contentmodel(contentModel);
		var response = executor.run(q, EditResponse.class);
		if(response == null)
			throw new IllegalStateException("Edit returned no response");
		return response;
	}

	public <T extends ApiResponse> @Nullable T run(MainActionModule action, Class<T> type) {
		return executor.run(action, type);
	}

	public <T extends ApiResponse> @Nullable T run(MainActionModule action) {
		return executor.run(action);
	}

	public <T extends ApiResponse> @Nullable T run(ResponseAction<T> action) {
		return executor.run(action);
	}

	public <T> RequestResult<T> complexRun(MainActionModule action, String mappedField, JavaType type) {
		return executor.complexRun(action, mappedField, type);
	}
}

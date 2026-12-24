package online.hegner.mwapigen.wikipedia.action;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;

import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.ActionExecutor.RequestResult;
import online.hegner.mwapigen.wikipedia.action.modules.Edit;
import online.hegner.mwapigen.wikipedia.action.modules.Parse;
import online.hegner.mwapigen.wikipedia.action.modules.Query;
import online.hegner.mwapigen.wikipedia.action.parameters.EditContentmodel;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.responses.EditResponse;
import online.hegner.mwapigen.wikipedia.action.responses.Page;
import online.hegner.mwapigen.wikipedia.action.responses.ParseResponse;
import online.hegner.mwapigen.wikipedia.action.responses.QueryResponse;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import online.hegner.mwapigen.wikipedia.common.Exceptions.MissingPageException;
import online.hegner.mwapigen.wikipedia.common.RetryStrategy;
import online.hegner.mwapigen.wikipedia.common.pageref.MWTitle;
import online.hegner.mwapigen.wikipedia.common.pageref.PageCache;
import online.hegner.mwapigen.wikipedia.common.pageref.PageId;
import online.hegner.mwapigen.wikipedia.common.pageref.PageRef;
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.common.pageref.PageTitle;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JavaType;

/**
 * High-level facade for the Action API using a shared executor.
 */
@Slf4j
public class ActionClient {

	@Getter
	private final @Nullable String botname;
	private final ActionExecutor executor;

	/** Creates an Action client with its own default HTTP connection pool. */
	public ActionClient(Site site, String botname, String oauthToken) {
		this(botname, new ActionExecutor(site, oauthToken));
	}

	/**
	 * Creates an Action client.
	 */
	public ActionClient(Site site, String botname, String oauthToken,
			RetryStrategy retryStrategy) {
		this(botname, new ActionExecutor(site, oauthToken, retryStrategy));
	}

	/**
	 * Creates an Action client.
	 */
	public ActionClient(Site site, String botname, String oauthToken,
			PageCache pageCache) {
		this(botname, new ActionExecutor(site, oauthToken, pageCache));
	}

	/**
	 * Creates an Action client.
	 */
	public ActionClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client) {
		this(site, botname, oauthToken, client, false);
	}

	/**
	 * Creates an Action client.
	 */
	public ActionClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client, boolean closeClient) {
		this(botname, new ActionExecutor(site, oauthToken, client, closeClient));
	}

	/**
	 * Creates an Action client.
	 */
	public ActionClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client, boolean closeClient,
			RetryStrategy retryStrategy, PageCache pageCache) {
		this(botname, new ActionExecutor(site, oauthToken, client, closeClient,
			retryStrategy, pageCache));
	}

	/** Wraps an already configured Action executor without a bot-name prefix. */
	public ActionClient(ActionExecutor executor) {
		this.botname = null;
		this.executor = executor;
	}

	/** Wraps an already configured Action executor with a bot-name summary prefix. */
	public ActionClient(String botname, ActionExecutor executor) {
		this.botname = botname;
		this.executor = executor;
	}

	/** a title-only page reference */
	public @Nullable PageTitle page(String title) {
		return executor.page(title);
	}

	/** an id-only page reference bound to this client's site */
	public @Nullable PageId page(int id) {
		return executor.page(id);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageRef page(@Nullable Integer id, @Nullable String title) {
		return executor.page(id, title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageTitle page(@Nullable PageTitle title) {
		return executor.page(title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageTitle page(@Nullable MWTitle title) {
		return executor.page(title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageId page(@Nullable PageId id) {
		return executor.page(id);
	}

	/**
	 * Fetches the raw wikitext of a page.
	 */
	public @Nullable String getWikitext(MWRef page) throws MissingPageException {
		var q = Parse.create()
				.prop(ParseProp.WIKITEXT)
				.page(page);

		var response = executor.run(q);
		return response == null ? null : response.getWikitext();
	}

	/**
	 * Checks whether a page exists.
	 */
	public boolean exists(MWRef page) {
		if(page instanceof PageId) return true;

		var q = Query.create()
			.titles(page);

		var resp = executor.run(q);
		if(resp == null) return false;
		var pages = resp.getPages();
		if(pages == null || pages.isEmpty())
			return false;
		return !Boolean.TRUE.equals(pages.getFirst().getMissing());
	}

	/**
	 * Queries page properties for a page.
	 */
	public Page getPageProperties(MWRef page, QueryPropModule... props) {
		var q = Query.create()
				.prop(props)
				.titles(page);

		var resp = executor.run(q);
		if(resp == null)
			throw new IllegalStateException("Query returned no pages");
		var pages = resp.getPages();
		if(pages == null || pages.isEmpty())
			throw new IllegalStateException("Query returned no pages");
		return pages.getFirst();
	}

	/**
	 * Edits a page and returns the edit response.
	 */
	public @Nullable EditResponse edit(MWRef page, String content, String reason) {
		return edit(page, content, reason, null);
	}

	/**
	 * Edits a page and returns the edit response.
	 */
	public @Nullable EditResponse edit(MWRef page, String content, String reason, @Nullable EditContentmodel contentModel) {
		log.info("Editing {}", page);
		var summary = botname == null || botname.isBlank() ? reason : botname+": "+reason;
		var q = Edit.create(page)
				.text(content)
				.bot(true)
				.summary(summary);
		if(contentModel != null)
			q.contentmodel(contentModel);
		var response = executor.run(q);
		if(response == null)
			throw new IllegalStateException("Edit returned no response");
		return response;
	}

	/**
	 * Runs an Action API module and returns its typed response.
	 */
	public <T extends ApiResponse> @Nullable T run(Module<?> action, Class<T> type) {
		return executor.run(action, type);
	}

	/**
	 * Runs an Action API module and returns its typed response.
	 */
	public <RESPONSE extends ApiResponse> @Nullable RESPONSE run(Module<RESPONSE> action) {
		return executor.run(action);
	}

	/**
	 * Runs a module and returns both the response envelope and a mapped result.
	 */
	public <T> RequestResult<T> complexRun(Module<?> action, String mappedField, JavaType type) {
		return executor.complexRun(action, mappedField, type);
	}
}

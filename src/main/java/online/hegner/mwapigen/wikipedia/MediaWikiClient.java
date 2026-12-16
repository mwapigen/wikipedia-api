package online.hegner.mwapigen.wikipedia;

import java.io.Closeable;
import java.io.IOException;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;

import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.ActionClient;
import online.hegner.mwapigen.wikipedia.action.ActionExecutor;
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
import online.hegner.mwapigen.wikipedia.common.HttpTransport;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.PageCache;
import online.hegner.mwapigen.wikipedia.common.PageRef;
import online.hegner.mwapigen.wikipedia.common.PageRefCreator;
import online.hegner.mwapigen.wikipedia.common.PageTitle;
import online.hegner.mwapigen.wikipedia.common.Retry;
import online.hegner.mwapigen.wikipedia.common.RetryStrategy;
import online.hegner.mwapigen.wikipedia.rest.RestClient;
import online.hegner.mwapigen.wikipedia.rest.RestExecutor;
import lombok.Getter;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JavaType;

@Slf4j
public class MediaWikiClient implements Closeable, PageRefCreator {

	@Getter
	private final String botname;
	@Getter
	private final Site site;
	private final HttpTransport transport;
	private final ActionExecutor actionExecutor;
	private final ActionClient action;
	private final RestClient rest;

	/** Creates a client with its own default HTTP connection pool. */
	public MediaWikiClient(Site site, String botname, String oauthToken) {
		this(botname, site, new HttpTransport(site, oauthToken,
			HttpTransport.defaultClient(), true, Retry.DEFAULT), new PageCache());
	}

	/** Creates a client with a custom retry strategy. */
	public MediaWikiClient(Site site, String botname, String oauthToken,
			RetryStrategy retryStrategy) {
		this(botname, site, new HttpTransport(site, oauthToken,
			HttpTransport.defaultClient(), true, retryStrategy), new PageCache());
	}

	/** Creates a client with a custom page cache. */
	public MediaWikiClient(Site site, String botname, String oauthToken,
			PageCache pageCache) {
		this(botname, site, new HttpTransport(site, oauthToken,
			HttpTransport.defaultClient(), true, Retry.DEFAULT), pageCache);
	}

	/**
	 * Uses a caller-supplied HTTP client, e.g. one configured with custom
	 * timeouts, proxy or pool settings. The supplied client is not closed by
	 * {@link #close()}.
	 */
	public MediaWikiClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client) {
		this(site, botname, oauthToken, client, false);
	}

	/**
	 * @param closeClient whether {@link #close()} should close the supplied
	 *     client (use this when the client is owned by this object)
	 */
	public MediaWikiClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client, boolean closeClient) {
		this(botname, site, new HttpTransport(site, oauthToken,
			client, closeClient, Retry.DEFAULT), new PageCache());
	}

	/**
	 * @param closeClient whether {@link #close()} should close the supplied
	 *     client
	 * @param retryStrategy retry policy used for API requests
	 * @param pageCache cache for page id/title resolution
	 */
	public MediaWikiClient(Site site, String botname, String oauthToken,
			CloseableHttpClient client, boolean closeClient,
			RetryStrategy retryStrategy, PageCache pageCache) {
		this(botname, site, new HttpTransport(site, oauthToken,
			client, closeClient, retryStrategy), pageCache);
	}

	private MediaWikiClient(String botname, Site site,
			HttpTransport transport, PageCache pageCache) {
		this.botname = botname;
		this.site = site;
		this.transport = transport;
		this.actionExecutor = new ActionExecutor(transport, pageCache);
		this.action = new ActionClient(botname, actionExecutor);
		this.rest = new RestClient(new RestExecutor(transport));
	}

	/** Wraps an already configured Action executor; {@link #close()} closes it too. */
	public MediaWikiClient(String botname, ActionExecutor executor) {
		this.botname = botname;
		this.site = executor.transport().site();
		this.transport = executor.transport();
		this.actionExecutor = executor;
		this.action = new ActionClient(botname, executor);
		this.rest = new RestClient(new RestExecutor(transport));
	}

	@Override
	public void close() throws IOException {
		actionExecutor.close();
	}

	public HttpTransport transport() {
		return transport;
	}

	/** Action API facade. */
	public ActionClient action() {
		return action;
	}

	/** REST API facade. */
	public RestClient rest() {
		return rest;
	}

	// Convenience delegates retained on the shared facade.
	public @Nullable PageRef page(String title) {
		return action.page(title);
	}

	public @Nullable PageRef page(int id) {
		return action.page(id);
	}

	public @Nullable PageRef page(@Nullable Integer id, @Nullable String title) {
		return action.page(id, title);
	}

	public @Nullable PageRef page(@Nullable PageTitle title) {
		return action.page(title);
	}

	@Override
	public PageRef createPageRef(int pageid, @NonNull String title) {
		return action.createPageRef(pageid, title);
	}

	@Override
	public PageRef createPageRef(int pageid, @NonNull PageTitle title) {
		return action.createPageRef(pageid, title);
	}

	@Override
	public PageRef createPageRef(@NonNull String title) {
		return action.createPageRef(title);
	}

	@Override
	public PageRef createPageRef(int pageid) {
		return action.createPageRef(pageid);
	}

	@Override
	public PageRef createPageRef(@NonNull PageTitle title) {
		return action.createPageRef(title);
	}

	@Override
	public PageRef createPageRef(@NonNull NS ns, @NonNull String name) {
		return action.createPageRef(ns, name);
	}

	public @Nullable String getWikitext(ContainsPageRef page) throws MissingPageException {
		return action.getWikitext(page);
	}

	public boolean exists(ContainsPageRef page) {
		return action.exists(page);
	}

	public Page getPageProperties(ContainsPageRef page, QueryPropModule... props) {
		return action.getPageProperties(page, props);
	}

	public @Nullable EditResponse edit(ContainsPageRef page, String content, String reason) {
		return action.edit(page, content, reason);
	}

	public @Nullable EditResponse edit(ContainsPageRef page, String content, String reason,
			@Nullable EditContentmodel contentModel) {
		return action.edit(page, content, reason, contentModel);
	}

	public <T extends ApiResponse> @Nullable T run(MainActionModule action, Class<T> type) {
		return this.action.run(action, type);
	}

	public <T extends ApiResponse> @Nullable T run(MainActionModule action) {
		return this.action.run(action);
	}

	public <T extends ApiResponse> @Nullable T run(ResponseAction<T> action) {
		return this.action.run(action);
	}

	public <T> RequestResult<T> complexRun(MainActionModule action, String mappedField, JavaType type) {
		return this.action.complexRun(action, mappedField, type);
	}
}

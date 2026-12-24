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
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.responses.EditResponse;
import online.hegner.mwapigen.wikipedia.action.responses.Page;
import online.hegner.mwapigen.wikipedia.action.responses.ParseResponse;
import online.hegner.mwapigen.wikipedia.action.responses.QueryResponse;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import online.hegner.mwapigen.wikipedia.common.Exceptions.MissingPageException;
import online.hegner.mwapigen.wikipedia.common.HttpTransport;
import online.hegner.mwapigen.wikipedia.common.Retry;
import online.hegner.mwapigen.wikipedia.common.RetryStrategy;
import online.hegner.mwapigen.wikipedia.common.pageref.MWTitle;
import online.hegner.mwapigen.wikipedia.common.pageref.PageCache;
import online.hegner.mwapigen.wikipedia.common.pageref.PageId;
import online.hegner.mwapigen.wikipedia.common.pageref.PageIdResolver;
import online.hegner.mwapigen.wikipedia.common.pageref.PageRef;
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.common.pageref.PageTitle;
import online.hegner.mwapigen.wikipedia.rest.RestClient;
import online.hegner.mwapigen.wikipedia.rest.RestExecutor;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JavaType;

/**
 * Shared high-level MediaWiki client facade combining the Action and REST APIs.
 */
@Slf4j
public class MediaWikiClient implements Closeable, PageIdResolver {

	@Getter
	private final Site site;
	private final HttpTransport transport;
	private final ActionExecutor actionExecutor;
	private final ActionClient action;
	private final RestClient rest;

	/** Creates a client with its own default HTTP connection pool. */
	public MediaWikiClient(Site site, String oauthToken) {
		this(site, new HttpTransport(site, oauthToken,
			HttpTransport.defaultClient(), true, Retry.DEFAULT), new PageCache());
	}

	/** Creates a client with a custom retry strategy. */
	public MediaWikiClient(Site site, String oauthToken,
			RetryStrategy retryStrategy) {
		this(site, new HttpTransport(site, oauthToken,
			HttpTransport.defaultClient(), true, retryStrategy), new PageCache());
	}

	/** Creates a client with a custom page cache. */
	public MediaWikiClient(Site site, String oauthToken,
			PageCache pageCache) {
		this(site, new HttpTransport(site, oauthToken,
			HttpTransport.defaultClient(), true, Retry.DEFAULT), pageCache);
	}

	/**
	 * Uses a caller-supplied HTTP client, e.g. one configured with custom
	 * timeouts, proxy or pool settings. The supplied client is not closed by
	 * {@link #close()}.
	 */
	public MediaWikiClient(Site site, String oauthToken,
			CloseableHttpClient client) {
		this(site, oauthToken, client, false);
	}

	/**
	 * @param closeClient whether {@link #close()} should close the supplied
	 *     client (use this when the client is owned by this object)
	 */
	public MediaWikiClient(Site site, String oauthToken,
			CloseableHttpClient client, boolean closeClient) {
		this(site, new HttpTransport(site, oauthToken,
			client, closeClient, Retry.DEFAULT), new PageCache());
	}

	/**
	 * @param closeClient whether {@link #close()} should close the supplied
	 *     client
	 * @param retryStrategy retry policy used for API requests
	 * @param pageCache cache for page id/title resolution
	 */
	public MediaWikiClient(Site site, String oauthToken,
			CloseableHttpClient client, boolean closeClient,
			RetryStrategy retryStrategy, PageCache pageCache) {
		this(site, new HttpTransport(site, oauthToken,
			client, closeClient, retryStrategy), pageCache);
	}

	private MediaWikiClient(Site site,
			HttpTransport transport, PageCache pageCache) {
		this.site = site;
		this.transport = transport;
		this.actionExecutor = new ActionExecutor(transport, pageCache);
		this.action = new ActionClient(actionExecutor);
		this.rest = new RestClient(new RestExecutor(transport));
	}

	/** Wraps an already configured Action executor; {@link #close()} closes it too. */
	public MediaWikiClient(ActionExecutor executor) {
		this.site = executor.transport().site();
		this.transport = executor.transport();
		this.actionExecutor = executor;
		this.action = new ActionClient(executor);
		this.rest = new RestClient(new RestExecutor(transport));
	}

	/** {@inheritDoc} */
	@Override
	public void close() throws IOException {
		actionExecutor.close();
	}

	/**
	 * Returns the shared HTTP transport.
	 */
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

	/** {@inheritDoc} */
	@Override
	public @Nullable PageId resolvePageId(@Nullable PageTitle title) {
		return actionExecutor.resolvePageId(title);
	}

	/** {@inheritDoc} */
	@Override
	public @Nullable PageTitle resolveTitle(@Nullable PageId pageid) {
		return actionExecutor.resolveTitle(pageid);
	}

	/** {@inheritDoc} */
	@Override
	public void cache(PageTitle title, PageId id) {
		actionExecutor.cache(title, id);
	}

	// Convenience delegates retained on the shared facade.
	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageTitle page(String title) {
		return action.page(title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageId page(int id) {
		return action.page(id);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageRef page(@Nullable Integer id, @Nullable String title) {
		return action.page(id, title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageTitle page(@Nullable PageTitle title) {
		return action.page(title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageTitle page(@Nullable MWTitle title) {
		return action.page(title);
	}

	/**
	 * Creates or normalizes a page reference for this site.
	 */
	public @Nullable PageId page(@Nullable PageId id) {
		return action.page(id);
	}

	/**
	 * Fetches the raw wikitext of a page.
	 */
	public @Nullable String getWikitext(MWRef page) throws MissingPageException {
		return action.getWikitext(page);
	}

	/**
	 * Checks whether a page exists.
	 */
	public boolean exists(MWRef page) {
		return action.exists(page);
	}

	/**
	 * Queries page properties for a page.
	 */
	public Page getPageProperties(MWRef page, QueryPropModule... props) {
		return action.getPageProperties(page, props);
	}

	/**
	 * Edits a page and returns the edit response.
	 */
	public @Nullable EditResponse edit(MWRef page, String content, String reason) {
		return action.edit(page, content, reason);
	}

	/**
	 * Edits a page and returns the edit response.
	 */
	public @Nullable EditResponse edit(MWRef page, String content, String reason,
			@Nullable EditContentmodel contentModel) {
		return action.edit(page, content, reason, contentModel);
	}

	/**
	 * Runs an Action API module and returns its typed response.
	 */
	public <T extends ApiResponse> @Nullable T run(Module<?> action, Class<T> type) {
		return this.action.run(action, type);
	}

	/**
	 * Runs an Action API module and returns its typed response.
	 */
	public <RESPONSE extends ApiResponse> @Nullable RESPONSE run(Module<RESPONSE> action) {
		return this.action.run(action);
	}

	/**
	 * Runs a module and returns both the response envelope and a mapped result.
	 */
	public <T> RequestResult<T> complexRun(Module<?> action, String mappedField, JavaType type) {
		return this.action.complexRun(action, mappedField, type);
	}
}

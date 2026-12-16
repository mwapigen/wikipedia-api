package online.hegner.mwapigen.wikipedia.rest.endpoints.core;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.EnumSet;
import org.apache.hc.core5.http.Method;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.common.PageTitle;
import online.hegner.mwapigen.wikipedia.rest.RestAction;
import online.hegner.mwapigen.wikipedia.rest.RestRequestContext;
import online.hegner.mwapigen.wikipedia.rest.RestResponseContext;

/**
 * Convert HTML to Wikitext Converts the HTML of a given revision to wikitext. The html request body
 * parameter must be provided, but can be left empty to receive the full revision. The response body
 * contains the Wikitext of the revision.
 */
public class PostTransformHtmlToWikitextByTitleByRevision implements RestAction<String> {
	private final String title;
	private final String revision;
	private @Nullable String acceptLanguage;
	private @Nullable String ifMatch;
	private @Nullable JsonNode requestBody;

	public static PostTransformHtmlToWikitextByTitleByRevision create(
			String title, String revision) {
		return new PostTransformHtmlToWikitextByTitleByRevision(title, revision);
	}

	public static PostTransformHtmlToWikitextByTitleByRevision create(
			PageTitle title, String revision) {
		return new PostTransformHtmlToWikitextByTitleByRevision(title.toFullTitle(), revision);
	}

	private PostTransformHtmlToWikitextByTitleByRevision(String title, String revision) {
		this.title = title;
		this.revision = revision;
	}

	public PostTransformHtmlToWikitextByTitleByRevision acceptLanguage(@Nullable String value) {
		this.acceptLanguage = value;
		return this;
	}

	public PostTransformHtmlToWikitextByTitleByRevision ifMatch(@Nullable String value) {
		this.ifMatch = value;
		return this;
	}

	public PostTransformHtmlToWikitextByTitleByRevision body(@Nullable JsonNode value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postV1TransformHtmlToWikitextByTitleByRevision";
	}

	@Override
	public Method method() {
		return Method.POST;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/v1/transform/html/to/wikitext/{title}/{revision}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.path("revision", revision);
		ctx.header("Accept-Language", acceptLanguage);
		ctx.header("If-Match", ifMatch);
		ctx.header("Accept", "text/plain");
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable String decode(RestResponseContext response) {
		return response.text();
	}
}

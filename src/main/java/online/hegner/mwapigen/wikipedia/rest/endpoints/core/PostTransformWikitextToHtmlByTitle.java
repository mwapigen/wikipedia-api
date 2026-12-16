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
 * Convert Wikitext to HTML Converts wikitext into HTML. The wikitext request body parameter must be
 * provided, but can be left empty to receive the full page. The response body contains the rendered
 * HTML of the page.
 */
public class PostTransformWikitextToHtmlByTitle implements RestAction<String> {
	private final String title;
	private @Nullable String acceptLanguage;
	private @Nullable String ifMatch;
	private @Nullable JsonNode requestBody;

	public static PostTransformWikitextToHtmlByTitle create(String title) {
		return new PostTransformWikitextToHtmlByTitle(title);
	}

	public static PostTransformWikitextToHtmlByTitle create(PageTitle title) {
		return new PostTransformWikitextToHtmlByTitle(title.toFullTitle());
	}

	private PostTransformWikitextToHtmlByTitle(String title) {
		this.title = title;
	}

	public PostTransformWikitextToHtmlByTitle acceptLanguage(@Nullable String value) {
		this.acceptLanguage = value;
		return this;
	}

	public PostTransformWikitextToHtmlByTitle ifMatch(@Nullable String value) {
		this.ifMatch = value;
		return this;
	}

	public PostTransformWikitextToHtmlByTitle body(@Nullable JsonNode value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postV1TransformWikitextToHtmlByTitle";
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
		return "/v1/transform/wikitext/to/html/{title}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.header("Accept-Language", acceptLanguage);
		ctx.header("If-Match", ifMatch);
		ctx.header("Accept", "text/html");
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable String decode(RestResponseContext response) {
		return response.text();
	}
}

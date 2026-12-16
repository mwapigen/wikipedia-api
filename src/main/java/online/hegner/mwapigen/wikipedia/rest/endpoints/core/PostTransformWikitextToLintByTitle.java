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
import online.hegner.mwapigen.wikipedia.rest.models.common.*;

/** Return lint errors for wikitext Returns lint errors for wikitext */
public class PostTransformWikitextToLintByTitle implements RestAction<List<Item>> {
	private final String title;
	private @Nullable String acceptLanguage;
	private @Nullable String ifMatch;
	private @Nullable JsonNode requestBody;

	public static PostTransformWikitextToLintByTitle create(String title) {
		return new PostTransformWikitextToLintByTitle(title);
	}

	public static PostTransformWikitextToLintByTitle create(PageTitle title) {
		return new PostTransformWikitextToLintByTitle(title.toFullTitle());
	}

	private PostTransformWikitextToLintByTitle(String title) {
		this.title = title;
	}

	public PostTransformWikitextToLintByTitle acceptLanguage(@Nullable String value) {
		this.acceptLanguage = value;
		return this;
	}

	public PostTransformWikitextToLintByTitle ifMatch(@Nullable String value) {
		this.ifMatch = value;
		return this;
	}

	public PostTransformWikitextToLintByTitle body(@Nullable JsonNode value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postV1TransformWikitextToLintByTitle";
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
		return "/v1/transform/wikitext/to/lint/{title}";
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
		ctx.header("Accept", "application/json");
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable List<Item> decode(RestResponseContext response) {
		return response.readJson(new TypeReference<List<Item>>() {});
	}
}

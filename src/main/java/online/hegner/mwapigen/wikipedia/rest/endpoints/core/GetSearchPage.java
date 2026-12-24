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
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.rest.RestAction;
import online.hegner.mwapigen.wikipedia.rest.RestRequestContext;
import online.hegner.mwapigen.wikipedia.rest.RestResponseContext;
import online.hegner.mwapigen.wikipedia.rest.models.common.*;

/** List pages by search query Lists pages matching the given search terms. */
public class GetSearchPage implements RestAction<SearchResponse> {
	private @Nullable Long limit;
	private final String q;

	public static GetSearchPage create(String q) {
		return new GetSearchPage(q);
	}

	private GetSearchPage(String q) {
		this.q = q;
	}

	public GetSearchPage limit(@Nullable Long value) {
		this.limit = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1SearchPage";
	}

	@Override
	public Method method() {
		return Method.GET;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/v1/search/page";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("limit", limit);
		ctx.query("q", q);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable SearchResponse decode(RestResponseContext response) {
		return response.readJson(SearchResponse.class);
	}
}

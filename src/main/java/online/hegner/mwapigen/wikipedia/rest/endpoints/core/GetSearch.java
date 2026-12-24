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

/**
 * Get OpenSearch description document Returns an [OpenSearch description
 * document](https://developer.mozilla.org/en-US/docs/Web/XML/Guides/OpenSearch).
 */
public class GetSearch implements RestAction<String> {
	private @Nullable String ctype;

	public static GetSearch create() {
		return new GetSearch();
	}

	private GetSearch() {}

	public GetSearch ctype(@Nullable String value) {
		this.ctype = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1Search";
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
		return "/v1/search";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("ctype", ctype);
		ctx.header("Accept", "application/opensearchdescription+xml");
	}

	@Override
	public @Nullable String decode(RestResponseContext response) {
		return response.text();
	}
}

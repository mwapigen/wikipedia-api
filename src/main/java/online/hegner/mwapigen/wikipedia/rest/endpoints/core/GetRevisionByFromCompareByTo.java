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
import online.hegner.mwapigen.wikipedia.rest.models.core.*;

/**
 * Compare revisions Returns information that lets you display a line-by-line comparison of two
 * revisions. Only text-based wiki pages can be compared.
 */
public class GetRevisionByFromCompareByTo
		implements RestAction<GetRevisionByFromCompareByToResponse> {
	private final Long from;
	private final Long to;

	public static GetRevisionByFromCompareByTo create(Long from, Long to) {
		return new GetRevisionByFromCompareByTo(from, to);
	}

	private GetRevisionByFromCompareByTo(Long from, Long to) {
		this.from = from;
		this.to = to;
	}

	@Override
	public String operation() {
		return "getV1RevisionByFromCompareByTo";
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
		return "/v1/revision/{from}/compare/{to}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("from", from);
		ctx.path("to", to);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetRevisionByFromCompareByToResponse decode(RestResponseContext response) {
		return response.readJson(GetRevisionByFromCompareByToResponse.class);
	}
}

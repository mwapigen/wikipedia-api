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

public class GetArticleguidanceV0SourceValidate implements RestAction<Void> {
	private @Nullable String outlineQId;
	private final String url;

	public static GetArticleguidanceV0SourceValidate create(String url) {
		return new GetArticleguidanceV0SourceValidate(url);
	}

	private GetArticleguidanceV0SourceValidate(String url) {
		this.url = url;
	}

	public GetArticleguidanceV0SourceValidate outlineQId(@Nullable String value) {
		this.outlineQId = value;
		return this;
	}

	@Override
	public String operation() {
		return "getArticleguidanceV0SourceValidate";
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
		return "/articleguidance/v0/source/validate";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("outlineQId", outlineQId);
		ctx.query("url", url);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

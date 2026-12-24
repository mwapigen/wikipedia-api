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

public class GetArticleguidanceV1Outlines implements RestAction<Void> {
	public static GetArticleguidanceV1Outlines create() {
		return new GetArticleguidanceV1Outlines();
	}

	private GetArticleguidanceV1Outlines() {}

	@Override
	public String operation() {
		return "getArticleguidanceV1Outlines";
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
		return "/articleguidance/v1/outlines";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public void configure(RestRequestContext ctx) {}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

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

public class PostArticleguidanceV1OutlineDraftByTypes implements RestAction<Void> {
	private final String types;
	private @Nullable PostArticleguidanceV1OutlineDraftByTypesRequest requestBody;

	public static PostArticleguidanceV1OutlineDraftByTypes create(String types) {
		return new PostArticleguidanceV1OutlineDraftByTypes(types);
	}

	private PostArticleguidanceV1OutlineDraftByTypes(String types) {
		this.types = types;
	}

	public PostArticleguidanceV1OutlineDraftByTypes body(
			@Nullable PostArticleguidanceV1OutlineDraftByTypesRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postArticleguidanceV1OutlineDraftByTypes";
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
		return "/articleguidance/v1/outline-draft/{types}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("types", types);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

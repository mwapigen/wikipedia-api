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

public class PutWikimediacampaigneventsV0EventRegistrationByIdGrantId implements RestAction<Void> {
	private final Long id;
	private @Nullable PutWikimediacampaigneventsV0EventRegistrationByIdGrantIdRequest requestBody;

	public static PutWikimediacampaigneventsV0EventRegistrationByIdGrantId create(Long id) {
		return new PutWikimediacampaigneventsV0EventRegistrationByIdGrantId(id);
	}

	private PutWikimediacampaigneventsV0EventRegistrationByIdGrantId(Long id) {
		this.id = id;
	}

	public PutWikimediacampaigneventsV0EventRegistrationByIdGrantId body(
			@Nullable PutWikimediacampaigneventsV0EventRegistrationByIdGrantIdRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "putWikimediacampaigneventsV0EventRegistrationByIdGrantId";
	}

	@Override
	public Method method() {
		return Method.PUT;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/wikimediacampaignevents/v0/event_registration/{id}/grant_id";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("id", id);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

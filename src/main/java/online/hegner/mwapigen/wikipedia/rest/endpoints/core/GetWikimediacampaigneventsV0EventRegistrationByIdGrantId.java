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

public class GetWikimediacampaigneventsV0EventRegistrationByIdGrantId implements RestAction<Void> {
	private final Long id;

	public static GetWikimediacampaigneventsV0EventRegistrationByIdGrantId create(Long id) {
		return new GetWikimediacampaigneventsV0EventRegistrationByIdGrantId(id);
	}

	private GetWikimediacampaigneventsV0EventRegistrationByIdGrantId(Long id) {
		this.id = id;
	}

	@Override
	public String operation() {
		return "getWikimediacampaigneventsV0EventRegistrationByIdGrantId";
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
		return "/wikimediacampaignevents/v0/event_registration/{id}/grant_id";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("id", id);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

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

public class DeleteWikimediacampaigneventsV0EventRegistrationByIdGrantId
		implements RestAction<Void> {
	private final Long id;
	private @Nullable Request requestBody;

	public static DeleteWikimediacampaigneventsV0EventRegistrationByIdGrantId create(Long id) {
		return new DeleteWikimediacampaigneventsV0EventRegistrationByIdGrantId(id);
	}

	private DeleteWikimediacampaigneventsV0EventRegistrationByIdGrantId(Long id) {
		this.id = id;
	}

	public DeleteWikimediacampaigneventsV0EventRegistrationByIdGrantId body(
			@Nullable Request value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "deleteWikimediacampaigneventsV0EventRegistrationByIdGrantId";
	}

	@Override
	public Method method() {
		return Method.DELETE;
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
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

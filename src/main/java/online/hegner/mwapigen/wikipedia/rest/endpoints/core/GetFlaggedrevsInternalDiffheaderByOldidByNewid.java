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

public class GetFlaggedrevsInternalDiffheaderByOldidByNewid implements RestAction<Void> {
	private final Long oldId;
	private final Long newId;

	public static GetFlaggedrevsInternalDiffheaderByOldidByNewid create(Long oldId, Long newId) {
		return new GetFlaggedrevsInternalDiffheaderByOldidByNewid(oldId, newId);
	}

	private GetFlaggedrevsInternalDiffheaderByOldidByNewid(Long oldId, Long newId) {
		this.oldId = oldId;
		this.newId = newId;
	}

	@Override
	public String operation() {
		return "getFlaggedrevsInternalDiffheaderByOldidByNewid";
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
		return "/flaggedrevs/internal/diffheader/{oldId}/{newId}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.EN, Site.DE);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("oldId", oldId);
		ctx.path("newId", newId);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

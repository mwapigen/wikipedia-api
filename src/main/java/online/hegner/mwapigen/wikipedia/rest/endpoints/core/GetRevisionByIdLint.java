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

/** Get revision lint errors Returns the lint errors for a revision. */
public class GetRevisionByIdLint implements RestAction<List<Item>> {
	private final Long id;

	public static GetRevisionByIdLint create(Long id) {
		return new GetRevisionByIdLint(id);
	}

	private GetRevisionByIdLint(Long id) {
		this.id = id;
	}

	@Override
	public String operation() {
		return "getV1RevisionByIdLint";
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
		return "/v1/revision/{id}/lint";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("id", id);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable List<Item> decode(RestResponseContext response) {
		return response.readJson(new TypeReference<List<Item>>() {});
	}
}

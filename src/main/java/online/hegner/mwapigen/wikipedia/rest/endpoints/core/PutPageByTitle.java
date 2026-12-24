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
 * Update page Edits a page based on the page's latest revision identifier, or creates a page if no
 * revision identifier is given. If there is a merge conflict, the API attempts to resolve the
 * conflict automatically. If the edit conflict cannot be resolved, the API returns a 409 error.
 */
public class PutPageByTitle implements RestAction<PutPageByTitleResponse> {
	private final String title;
	private @Nullable PutPageByTitleRequest requestBody;

	public static PutPageByTitle create(String title) {
		return new PutPageByTitle(title);
	}

	public static PutPageByTitle create(MWRef title) {
		return new PutPageByTitle(title.toFullTitle());
	}

	private PutPageByTitle(String title) {
		this.title = title;
	}

	public PutPageByTitle body(@Nullable PutPageByTitleRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "putV1PageByTitle";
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
		return "/v1/page/{title}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.header("Accept", "application/json");
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable PutPageByTitleResponse decode(RestResponseContext response) {
		return response.readJson(PutPageByTitleResponse.class);
	}
}

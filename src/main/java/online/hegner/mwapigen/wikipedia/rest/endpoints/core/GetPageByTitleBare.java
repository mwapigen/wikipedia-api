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
import online.hegner.mwapigen.wikipedia.common.PageTitle;
import online.hegner.mwapigen.wikipedia.rest.RestAction;
import online.hegner.mwapigen.wikipedia.rest.RestRequestContext;
import online.hegner.mwapigen.wikipedia.rest.RestResponseContext;
import online.hegner.mwapigen.wikipedia.rest.models.common.*;

/** Get page Returns information about a page. */
public class GetPageByTitleBare implements RestAction<PageByTitleResponse> {
	private final String title;
	private @Nullable Boolean redirect;

	public static GetPageByTitleBare create(String title) {
		return new GetPageByTitleBare(title);
	}

	public static GetPageByTitleBare create(PageTitle title) {
		return new GetPageByTitleBare(title.toFullTitle());
	}

	private GetPageByTitleBare(String title) {
		this.title = title;
	}

	public GetPageByTitleBare redirect(@Nullable Boolean value) {
		this.redirect = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1PageByTitleBare";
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
		return "/v1/page/{title}/bare";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.query("redirect", redirect);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable PageByTitleResponse decode(RestResponseContext response) {
		return response.readJson(PageByTitleResponse.class);
	}
}

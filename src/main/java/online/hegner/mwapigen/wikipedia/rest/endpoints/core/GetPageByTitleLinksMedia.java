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

/** Get files on page Lists media files used on a page, up to 100 files. */
public class GetPageByTitleLinksMedia implements RestAction<GetPageByTitleLinksMediaResponse> {
	private final String title;

	public static GetPageByTitleLinksMedia create(String title) {
		return new GetPageByTitleLinksMedia(title);
	}

	public static GetPageByTitleLinksMedia create(MWRef title) {
		return new GetPageByTitleLinksMedia(title.toFullTitle());
	}

	private GetPageByTitleLinksMedia(String title) {
		this.title = title;
	}

	@Override
	public String operation() {
		return "getV1PageByTitleLinksMedia";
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
		return "/v1/page/{title}/links/media";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetPageByTitleLinksMediaResponse decode(RestResponseContext response) {
		return response.readJson(GetPageByTitleLinksMediaResponse.class);
	}
}

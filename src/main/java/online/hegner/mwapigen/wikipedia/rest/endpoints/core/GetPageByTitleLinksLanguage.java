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

/** Get languages Lists pages with the same topic in different languages. */
public class GetPageByTitleLinksLanguage
		implements RestAction<List<GetPageByTitleLinksLanguageResponseItem>> {
	private final String title;

	public static GetPageByTitleLinksLanguage create(String title) {
		return new GetPageByTitleLinksLanguage(title);
	}

	public static GetPageByTitleLinksLanguage create(MWRef title) {
		return new GetPageByTitleLinksLanguage(title.toFullTitle());
	}

	private GetPageByTitleLinksLanguage(String title) {
		this.title = title;
	}

	@Override
	public String operation() {
		return "getV1PageByTitleLinksLanguage";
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
		return "/v1/page/{title}/links/language";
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
	public @Nullable List<GetPageByTitleLinksLanguageResponseItem> decode(
			RestResponseContext response) {
		return response.readJson(
				new TypeReference<List<GetPageByTitleLinksLanguageResponseItem>>() {});
	}
}

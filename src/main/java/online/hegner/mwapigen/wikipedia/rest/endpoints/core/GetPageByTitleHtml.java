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

/** Get HTML Returns the content of a page in HTML. */
public class GetPageByTitleHtml implements RestAction<String> {
	private final String title;
	private @Nullable String flavor;
	private @Nullable Boolean redirect;
	private @Nullable Boolean stash;
	private @Nullable String acceptLanguage;

	public static GetPageByTitleHtml create(String title) {
		return new GetPageByTitleHtml(title);
	}

	public static GetPageByTitleHtml create(MWRef title) {
		return new GetPageByTitleHtml(title.toFullTitle());
	}

	private GetPageByTitleHtml(String title) {
		this.title = title;
	}

	public GetPageByTitleHtml flavor(@Nullable String value) {
		this.flavor = value;
		return this;
	}

	public GetPageByTitleHtml redirect(@Nullable Boolean value) {
		this.redirect = value;
		return this;
	}

	public GetPageByTitleHtml stash(@Nullable Boolean value) {
		this.stash = value;
		return this;
	}

	public GetPageByTitleHtml acceptLanguage(@Nullable String value) {
		this.acceptLanguage = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1PageByTitleHtml";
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
		return "/v1/page/{title}/html";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.query("flavor", flavor);
		ctx.query("redirect", redirect);
		ctx.query("stash", stash);
		ctx.header("Accept-Language", acceptLanguage);
		ctx.header("Accept", "text/html");
	}

	@Override
	public @Nullable String decode(RestResponseContext response) {
		return response.text();
	}
}

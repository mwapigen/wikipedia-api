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

/** Get revision HTML Returns the content of a revision in HTML. */
public class GetRevisionByIdHtml implements RestAction<String> {
	private final Long id;
	private @Nullable String flavor;
	private @Nullable Boolean stash;
	private @Nullable String acceptLanguage;

	public static GetRevisionByIdHtml create(Long id) {
		return new GetRevisionByIdHtml(id);
	}

	private GetRevisionByIdHtml(Long id) {
		this.id = id;
	}

	public GetRevisionByIdHtml flavor(@Nullable String value) {
		this.flavor = value;
		return this;
	}

	public GetRevisionByIdHtml stash(@Nullable Boolean value) {
		this.stash = value;
		return this;
	}

	public GetRevisionByIdHtml acceptLanguage(@Nullable String value) {
		this.acceptLanguage = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1RevisionByIdHtml";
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
		return "/v1/revision/{id}/html";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("id", id);
		ctx.query("flavor", flavor);
		ctx.query("stash", stash);
		ctx.header("Accept-Language", acceptLanguage);
		ctx.header("Accept", "text/html");
	}

	@Override
	public @Nullable String decode(RestResponseContext response) {
		return response.text();
	}
}

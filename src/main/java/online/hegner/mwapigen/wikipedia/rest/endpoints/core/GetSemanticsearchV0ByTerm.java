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

public class GetSemanticsearchV0ByTerm implements RestAction<Void> {
	private final String term;
	private @Nullable Long _continue;
	private @Nullable JsonNode data;
	private @Nullable Long limit;
	private @Nullable JsonNode namespace;
	private @Nullable String sort;
	private @Nullable String type;
	private @Nullable String uselang;

	public static GetSemanticsearchV0ByTerm create(String term) {
		return new GetSemanticsearchV0ByTerm(term);
	}

	private GetSemanticsearchV0ByTerm(String term) {
		this.term = term;
	}

	public GetSemanticsearchV0ByTerm _continue(@Nullable Long value) {
		this._continue = value;
		return this;
	}

	public GetSemanticsearchV0ByTerm data(@Nullable JsonNode value) {
		this.data = value;
		return this;
	}

	public GetSemanticsearchV0ByTerm limit(@Nullable Long value) {
		this.limit = value;
		return this;
	}

	public GetSemanticsearchV0ByTerm namespace(@Nullable JsonNode value) {
		this.namespace = value;
		return this;
	}

	public GetSemanticsearchV0ByTerm sort(@Nullable String value) {
		this.sort = value;
		return this;
	}

	public GetSemanticsearchV0ByTerm type(@Nullable String value) {
		this.type = value;
		return this;
	}

	public GetSemanticsearchV0ByTerm uselang(@Nullable String value) {
		this.uselang = value;
		return this;
	}

	@Override
	public String operation() {
		return "getSemanticsearchV0ByTerm";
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
		return "/semanticsearch/v0/{term}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("term", term);
		ctx.query("continue", _continue);
		ctx.query("data", data);
		ctx.query("limit", limit);
		ctx.query("namespace", namespace);
		ctx.query("sort", sort);
		ctx.query("type", type);
		ctx.query("uselang", uselang);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

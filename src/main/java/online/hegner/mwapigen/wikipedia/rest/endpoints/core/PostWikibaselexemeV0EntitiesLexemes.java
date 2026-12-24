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

public class PostWikibaselexemeV0EntitiesLexemes implements RestAction<Void> {
	private @Nullable PostWikibaselexemeV0EntitiesLexemesRequest requestBody;

	public static PostWikibaselexemeV0EntitiesLexemes create() {
		return new PostWikibaselexemeV0EntitiesLexemes();
	}

	private PostWikibaselexemeV0EntitiesLexemes() {}

	public PostWikibaselexemeV0EntitiesLexemes body(
			@Nullable PostWikibaselexemeV0EntitiesLexemesRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postWikibaselexemeV0EntitiesLexemes";
	}

	@Override
	public Method method() {
		return Method.POST;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/wikibaselexeme/v0/entities/lexemes";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.WIKIDATA);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

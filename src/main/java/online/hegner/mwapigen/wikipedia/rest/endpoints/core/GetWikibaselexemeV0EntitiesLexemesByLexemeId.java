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

public class GetWikibaselexemeV0EntitiesLexemesByLexemeId implements RestAction<Void> {
	private final String lexemeId;

	public static GetWikibaselexemeV0EntitiesLexemesByLexemeId create(String lexemeId) {
		return new GetWikibaselexemeV0EntitiesLexemesByLexemeId(lexemeId);
	}

	private GetWikibaselexemeV0EntitiesLexemesByLexemeId(String lexemeId) {
		this.lexemeId = lexemeId;
	}

	@Override
	public String operation() {
		return "getWikibaselexemeV0EntitiesLexemesByLexeme_id";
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
		return "/wikibaselexeme/v0/entities/lexemes/{lexeme_id}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.WIKIDATA);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("lexeme_id", lexemeId);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

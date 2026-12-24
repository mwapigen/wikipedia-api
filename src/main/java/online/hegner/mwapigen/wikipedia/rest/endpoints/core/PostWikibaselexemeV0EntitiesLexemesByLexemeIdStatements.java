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

public class PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatements implements RestAction<Void> {
	private final String lexemeId;
	private @Nullable PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatementsRequest requestBody;

	public static PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatements create(String lexemeId) {
		return new PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatements(lexemeId);
	}

	private PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatements(String lexemeId) {
		this.lexemeId = lexemeId;
	}

	public PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatements body(
			@Nullable PostWikibaselexemeV0EntitiesLexemesByLexemeIdStatementsRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postWikibaselexemeV0EntitiesLexemesByLexeme_idStatements";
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
		return "/wikibaselexeme/v0/entities/lexemes/{lexeme_id}/statements";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.WIKIDATA);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("lexeme_id", lexemeId);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

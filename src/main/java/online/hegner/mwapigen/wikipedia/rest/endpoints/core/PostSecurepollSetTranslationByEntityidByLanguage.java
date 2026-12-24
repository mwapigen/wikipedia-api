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

public class PostSecurepollSetTranslationByEntityidByLanguage implements RestAction<Void> {
	private final String entityid;
	private final String language;
	private @Nullable PostSecurepollSetTranslationByEntityidByLanguageRequest requestBody;

	public static PostSecurepollSetTranslationByEntityidByLanguage create(
			String entityid, String language) {
		return new PostSecurepollSetTranslationByEntityidByLanguage(entityid, language);
	}

	private PostSecurepollSetTranslationByEntityidByLanguage(String entityid, String language) {
		this.entityid = entityid;
		this.language = language;
	}

	public PostSecurepollSetTranslationByEntityidByLanguage body(
			@Nullable PostSecurepollSetTranslationByEntityidByLanguageRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postSecurepollSetTranslationByEntityidByLanguage";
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
		return "/securepoll/set_translation/{entityid}/{language}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("entityid", entityid);
		ctx.path("language", language);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

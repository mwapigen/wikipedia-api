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

/** Reset an OAuth 2.0 client secret Resets the client secret for an OAuth 2.0 application. */
public class PostOauth2ClientByClientKeyResetSecret implements RestAction<Void> {
	private final String clientKey;
	private @Nullable PostOauth2ClientByClientKeyResetSecretRequest requestBody;

	public static PostOauth2ClientByClientKeyResetSecret create(String clientKey) {
		return new PostOauth2ClientByClientKeyResetSecret(clientKey);
	}

	private PostOauth2ClientByClientKeyResetSecret(String clientKey) {
		this.clientKey = clientKey;
	}

	public PostOauth2ClientByClientKeyResetSecret body(
			@Nullable PostOauth2ClientByClientKeyResetSecretRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postOauth2ClientByClient_keyResetSecret";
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
		return "/oauth2/client/{client_key}/reset_secret";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("client_key", clientKey);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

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

/**
 * Get an OAuth 2.0 access token The OAuth 2.0 [token
 * endpoint](https://datatracker.ietf.org/doc/html/rfc6749#section-3.2). Exchanges an authorization
 * code, refresh token or client credentials for an access token.
 */
public class PostOauth2AccessToken implements RestAction<Void> {
	private @Nullable String clientId;
	private @Nullable String clientSecret;
	private @Nullable String code;
	private @Nullable String codeVerifier;
	private @Nullable String grantType;
	private @Nullable String redirectUri;
	private @Nullable String refreshToken;
	private @Nullable String scope;

	public static PostOauth2AccessToken create() {
		return new PostOauth2AccessToken();
	}

	private PostOauth2AccessToken() {}

	public PostOauth2AccessToken clientId(@Nullable String value) {
		this.clientId = value;
		return this;
	}

	public PostOauth2AccessToken clientSecret(@Nullable String value) {
		this.clientSecret = value;
		return this;
	}

	public PostOauth2AccessToken code(@Nullable String value) {
		this.code = value;
		return this;
	}

	public PostOauth2AccessToken codeVerifier(@Nullable String value) {
		this.codeVerifier = value;
		return this;
	}

	public PostOauth2AccessToken grantType(@Nullable String value) {
		this.grantType = value;
		return this;
	}

	public PostOauth2AccessToken redirectUri(@Nullable String value) {
		this.redirectUri = value;
		return this;
	}

	public PostOauth2AccessToken refreshToken(@Nullable String value) {
		this.refreshToken = value;
		return this;
	}

	public PostOauth2AccessToken scope(@Nullable String value) {
		this.scope = value;
		return this;
	}

	@Override
	public String operation() {
		return "postOauth2AccessToken";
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
		return "/oauth2/access_token";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.form("client_id", clientId);
		ctx.form("client_secret", clientSecret);
		ctx.form("code", code);
		ctx.form("code_verifier", codeVerifier);
		ctx.form("grant_type", grantType);
		ctx.form("redirect_uri", redirectUri);
		ctx.form("refresh_token", refreshToken);
		ctx.form("scope", scope);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

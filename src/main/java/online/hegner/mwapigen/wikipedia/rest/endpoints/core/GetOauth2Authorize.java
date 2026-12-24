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
 * Authorize an OAuth 2.0 client The OAuth 2.0 [authorization
 * endpoint](https://datatracker.ietf.org/doc/html/rfc6749#section-3.1). Displays the OAuth 2.0
 * authorization page, where users can grant or deny access to a client. Also processes the
 * authorization decision when the form is submitted.
 */
public class GetOauth2Authorize implements RestAction<Void> {
	private @Nullable String approvalCancel;
	private @Nullable String approvalPass;
	private final String clientId;
	private @Nullable String codeChallenge;
	private @Nullable String codeChallengeMethod;
	private @Nullable String display;
	private @Nullable String redirectUri;
	private final String responseType;
	private @Nullable String scope;
	private @Nullable String state;
	private @Nullable String uiLocales;

	public static GetOauth2Authorize create(String clientId, String responseType) {
		return new GetOauth2Authorize(clientId, responseType);
	}

	private GetOauth2Authorize(String clientId, String responseType) {
		this.clientId = clientId;
		this.responseType = responseType;
	}

	public GetOauth2Authorize approvalCancel(@Nullable String value) {
		this.approvalCancel = value;
		return this;
	}

	public GetOauth2Authorize approvalPass(@Nullable String value) {
		this.approvalPass = value;
		return this;
	}

	public GetOauth2Authorize codeChallenge(@Nullable String value) {
		this.codeChallenge = value;
		return this;
	}

	public GetOauth2Authorize codeChallengeMethod(@Nullable String value) {
		this.codeChallengeMethod = value;
		return this;
	}

	public GetOauth2Authorize display(@Nullable String value) {
		this.display = value;
		return this;
	}

	public GetOauth2Authorize redirectUri(@Nullable String value) {
		this.redirectUri = value;
		return this;
	}

	public GetOauth2Authorize scope(@Nullable String value) {
		this.scope = value;
		return this;
	}

	public GetOauth2Authorize state(@Nullable String value) {
		this.state = value;
		return this;
	}

	public GetOauth2Authorize uiLocales(@Nullable String value) {
		this.uiLocales = value;
		return this;
	}

	@Override
	public String operation() {
		return "getOauth2Authorize";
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
		return "/oauth2/authorize";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("approval_cancel", approvalCancel);
		ctx.query("approval_pass", approvalPass);
		ctx.query("client_id", clientId);
		ctx.query("code_challenge", codeChallenge);
		ctx.query("code_challenge_method", codeChallengeMethod);
		ctx.query("display", display);
		ctx.query("redirect_uri", redirectUri);
		ctx.query("response_type", responseType);
		ctx.query("scope", scope);
		ctx.query("state", state);
		ctx.query("ui_locales", uiLocales);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

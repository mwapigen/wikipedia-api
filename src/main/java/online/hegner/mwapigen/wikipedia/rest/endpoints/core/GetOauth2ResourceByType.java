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
 * Get OAuth 2.0 resource information With <code>type=profile</code>, acts as the OIDC [userinfo
 * endpoint](https://openid.net/specs/openid-connect-core-1_0.html#UserInfo). With <code>type=scopes
 * </code>, enumerates the scopes the client has.
 */
public class GetOauth2ResourceByType implements RestAction<Void> {
	private final String type;

	public static GetOauth2ResourceByType create(String type) {
		return new GetOauth2ResourceByType(type);
	}

	private GetOauth2ResourceByType(String type) {
		this.type = type;
	}

	@Override
	public String operation() {
		return "getOauth2ResourceByType";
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
		return "/oauth2/resource/{type}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("type", type);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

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
import online.hegner.mwapigen.wikipedia.rest.models.common.*;

public class PostIpinfoV0NorevisionByUsername implements RestAction<Void> {
	private final String username;
	private final String dataContext;
	private final String language;
	private @Nullable Request requestBody;

	public static PostIpinfoV0NorevisionByUsername create(
			String username, String dataContext, String language) {
		return new PostIpinfoV0NorevisionByUsername(username, dataContext, language);
	}

	private PostIpinfoV0NorevisionByUsername(String username, String dataContext, String language) {
		this.username = username;
		this.dataContext = dataContext;
		this.language = language;
	}

	public PostIpinfoV0NorevisionByUsername body(@Nullable Request value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postIpinfoV0NorevisionByUsername";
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
		return "/ipinfo/v0/norevision/{username}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("username", username);
		ctx.query("dataContext", dataContext);
		ctx.query("language", language);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

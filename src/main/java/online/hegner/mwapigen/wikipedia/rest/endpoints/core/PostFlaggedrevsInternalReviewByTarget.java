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

public class PostFlaggedrevsInternalReviewByTarget implements RestAction<Void> {
	private final String target;
	private @Nullable PostFlaggedrevsInternalReviewByTargetRequest requestBody;

	public static PostFlaggedrevsInternalReviewByTarget create(String target) {
		return new PostFlaggedrevsInternalReviewByTarget(target);
	}

	private PostFlaggedrevsInternalReviewByTarget(String target) {
		this.target = target;
	}

	public PostFlaggedrevsInternalReviewByTarget body(
			@Nullable PostFlaggedrevsInternalReviewByTargetRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postFlaggedrevsInternalReviewByTarget";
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
		return "/flaggedrevs/internal/review/{target}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return EnumSet.of(Site.EN, Site.DE);
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("target", target);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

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

/**
 * **NOTE: This API is internal and unstable, do not call this from API unless in code inside the
 * WikimediaAntiAbuse extension.** Records a review verdict on an open case in the Flagged accounts
 * queue, which takes the case off the queue. The only verdict is `no-further-action`. Send the
 * `updated` time of the case that the page showed. If any reviewer already marked the case, the
 * request succeeds with `changed` set to false and keeps the first reviewer. Otherwise, the request
 * fails if the case changed since the page showed it. The response gives the new `updated` time.
 * Requires the ability to see the case in the Flagged accounts queue.
 */
public class PostWikimediaantiabuseV0MarkCaseByCaseByVerdict implements RestAction<Void> {
	private final Long _case;
	private final String verdict;
	private @Nullable PostWikimediaantiabuseV0MarkCaseByCaseByVerdictRequest requestBody;

	public static PostWikimediaantiabuseV0MarkCaseByCaseByVerdict create(
			Long _case, String verdict) {
		return new PostWikimediaantiabuseV0MarkCaseByCaseByVerdict(_case, verdict);
	}

	private PostWikimediaantiabuseV0MarkCaseByCaseByVerdict(Long _case, String verdict) {
		this._case = _case;
		this.verdict = verdict;
	}

	public PostWikimediaantiabuseV0MarkCaseByCaseByVerdict body(
			@Nullable PostWikimediaantiabuseV0MarkCaseByCaseByVerdictRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postWikimediaantiabuseV0MarkCaseByCaseByVerdict";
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
		return "/wikimediaantiabuse/v0/mark/case/{case}/{verdict}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("case", _case);
		ctx.path("verdict", verdict);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

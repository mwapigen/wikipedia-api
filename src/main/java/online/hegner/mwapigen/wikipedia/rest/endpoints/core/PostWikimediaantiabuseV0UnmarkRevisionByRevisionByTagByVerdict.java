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

/**
 * **NOTE: This API is internal and unstable, do not call this from API unless in code inside the
 * WikimediaAntiAbuse extension.** Removes a review verdict from a revision. Removing the
 * `false-positive` verdict restores the reviewable tag in place of its false positive version.
 * Removing the `no-further-action` verdict removes the no further action version of the tag, which
 * puts the revision back in the review queue. Requires the ability to see the tag you are changing.
 */
public class PostWikimediaantiabuseV0UnmarkRevisionByRevisionByTagByVerdict
		implements RestAction<Void> {
	private final Long revision;
	private final String tag;
	private final String verdict;
	private @Nullable RevisionByRevisionByTagByVerdictRequest requestBody;

	public static PostWikimediaantiabuseV0UnmarkRevisionByRevisionByTagByVerdict create(
			Long revision, String tag, String verdict) {
		return new PostWikimediaantiabuseV0UnmarkRevisionByRevisionByTagByVerdict(
				revision, tag, verdict);
	}

	private PostWikimediaantiabuseV0UnmarkRevisionByRevisionByTagByVerdict(
			Long revision, String tag, String verdict) {
		this.revision = revision;
		this.tag = tag;
		this.verdict = verdict;
	}

	public PostWikimediaantiabuseV0UnmarkRevisionByRevisionByTagByVerdict body(
			@Nullable RevisionByRevisionByTagByVerdictRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "postWikimediaantiabuseV0UnmarkRevisionByRevisionByTagByVerdict";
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
		return "/wikimediaantiabuse/v0/unmark/revision/{revision}/{tag}/{verdict}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("revision", revision);
		ctx.path("tag", tag);
		ctx.path("verdict", verdict);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

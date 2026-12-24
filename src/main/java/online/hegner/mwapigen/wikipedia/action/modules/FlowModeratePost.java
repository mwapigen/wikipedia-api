package online.hegner.mwapigen.wikipedia.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Module.RequestContext;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.action.common.TokenModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.common.pageref.PageId;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowModeratePostModerationState;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Moderates a Structured Discussions post.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#moderate-post">https://www.mediawiki.org/wiki/Extension:Flow/API#moderate-post</a>
 */
public class FlowModeratePost
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param moderationState What level to moderate at.
	 * @param postId ID of the post to moderate.
	 * @param reason Reason for moderation.
	 */
	public static FlowModeratePost create(
			@NonNull FlowModeratePostModerationState moderationState,
			@NonNull String postId,
			@NonNull String reason) {
		return new FlowModeratePost(moderationState, postId, reason);
	}

	private FlowModeratePost(
			@NonNull FlowModeratePostModerationState moderationState,
			@NonNull String postId,
			@NonNull String reason) {
		this.moderationState = moderationState;
		this.postId = postId;
		this.reason = reason;
	}

	private FlowModeratePostModerationState moderationState;
	private String postId;
	private String reason;
	private @Nullable String token;

	/** What level to moderate at. */
	public FlowModeratePostModerationState getModerationState() {
		return this.moderationState;
	}

	/** ID of the post to moderate. */
	public String getPostId() {
		return this.postId;
	}

	/** Reason for moderation. */
	public String getReason() {
		return this.reason;
	}

	public FlowModeratePost token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowModeratePost(");
		{
			var __value_moderationState = moderationState;
			if (__value_moderationState != null) {
				sb.append("mpmoderationState")
						.append("=")
						.append(__value_moderationState.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_postId = postId;
			if (__value_postId != null) {
				sb.append("mppostId").append("=").append(__value_postId);
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("mpreason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("mptoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_moderationState = moderationState;
			if (__value_moderationState != null) {
				ctx.addParameter("mpmoderationState", __value_moderationState.getJsonValue());
			}
		}
		{
			var __value_postId = postId;
			if (__value_postId != null) {
				ctx.addParameter("mppostId", __value_postId);
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("mpreason", __value_reason);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("mptoken", __value_token);
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(FlowModeratePost.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowModeratePost.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

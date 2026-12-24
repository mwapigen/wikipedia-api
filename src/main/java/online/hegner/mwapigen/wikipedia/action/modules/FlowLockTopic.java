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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowLockTopicModerationState;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Lock or unlock a Structured Discussions topic.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#lock-topic">https://www.mediawiki.org/wiki/Extension:Flow/API#lock-topic</a>
 */
public class FlowLockTopic
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param moderationState State to put topic in, either <kbd>lock</kbd> or <kbd>unlock</kbd>.
	 * @param reason Reason for locking or unlocking the topic. Note, the on-wiki Structured
	 *	 Discussions client uses "Marked as resolved" here, and puts optional additional
	 *	 information in the summary.
	 */
	public static FlowLockTopic create(
			@NonNull FlowLockTopicModerationState moderationState, @NonNull String reason) {
		return new FlowLockTopic(moderationState, reason);
	}

	private FlowLockTopic(
			@NonNull FlowLockTopicModerationState moderationState, @NonNull String reason) {
		this.moderationState = moderationState;
		this.reason = reason;
	}

	private FlowLockTopicModerationState moderationState;
	private String reason;
	private @Nullable String token;

	/** State to put topic in, either <kbd>lock</kbd> or <kbd>unlock</kbd>. */
	public FlowLockTopicModerationState getModerationState() {
		return this.moderationState;
	}

	/**
	 * Reason for locking or unlocking the topic. Note, the on-wiki Structured Discussions client
	 * uses "Marked as resolved" here, and puts optional additional information in the summary.
	 */
	public String getReason() {
		return this.reason;
	}

	public FlowLockTopic token(String token) {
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
		var sb = new StringBuilder().append("FlowLockTopic(");
		{
			var __value_moderationState = moderationState;
			if (__value_moderationState != null) {
				sb.append("cotmoderationState")
						.append("=")
						.append(__value_moderationState.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("cotreason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("cottoken").append("=").append(__value_token);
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
				ctx.addParameter("cotmoderationState", __value_moderationState.getJsonValue());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("cotreason", __value_reason);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("cottoken", __value_token);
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
			c.accept(FlowLockTopic.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowLockTopic.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

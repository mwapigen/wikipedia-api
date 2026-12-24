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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowEditTopicSummaryFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Edits a topic summary's content.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#edit-topic-summary">https://www.mediawiki.org/wiki/Extension:Flow/API#edit-topic-summary</a>
 */
public class FlowEditTopicSummary
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param summary Content for the summary.
	 */
	public static FlowEditTopicSummary create(@NonNull String summary) {
		return new FlowEditTopicSummary(summary);
	}

	private FlowEditTopicSummary(@NonNull String summary) {
		this.summary = summary;
	}

	private @Nullable FlowEditTopicSummaryFormat format;
	private @Nullable String prev_revision;
	private String summary;
	private @Nullable String token;

	/** Format of the summary (wikitext|html) */
	public FlowEditTopicSummary format(FlowEditTopicSummaryFormat format) {
		this.format = format;
		return this;
	}

	/** Format of the summary (wikitext|html) */
	public @Nullable FlowEditTopicSummaryFormat getFormat() {
		return this.format;
	}

	/** Revision ID of the current topic summary revision, if any, to check for edit conflicts. */
	public FlowEditTopicSummary prev_revision(String prev_revision) {
		this.prev_revision = prev_revision;
		return this;
	}

	/** Revision ID of the current topic summary revision, if any, to check for edit conflicts. */
	public @Nullable String getPrev_revision() {
		return this.prev_revision;
	}

	/** Content for the summary. */
	public String getSummary() {
		return this.summary;
	}

	public FlowEditTopicSummary token(String token) {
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
		var sb = new StringBuilder().append("FlowEditTopicSummary(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("etsformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				sb.append("etsprev_revision").append("=").append(__value_prev_revision);
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("etssummary").append("=").append(__value_summary);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("etstoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("etsformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				ctx.addParameter("etsprev_revision", __value_prev_revision);
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("etssummary", __value_summary);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("etstoken", __value_token);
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
			c.accept(FlowEditTopicSummary.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowEditTopicSummary.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

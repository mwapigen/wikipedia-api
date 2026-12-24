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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowViewTopicSummaryFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * View a topic summary.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#view-topic-summary">https://www.mediawiki.org/wiki/Extension:Flow/API#view-topic-summary</a>
 */
public class FlowViewTopicSummary implements Module<ApiResponse>, FlowSubmoduleModule<ApiResponse> {
	public static FlowViewTopicSummary create() {
		return new FlowViewTopicSummary();
	}

	private FlowViewTopicSummary() {}

	private @Nullable FlowViewTopicSummaryFormat format;
	private @Nullable String revId;

	/** Format to return the content in. */
	public FlowViewTopicSummary format(FlowViewTopicSummaryFormat format) {
		this.format = format;
		return this;
	}

	/** Format to return the content in. */
	public @Nullable FlowViewTopicSummaryFormat getFormat() {
		return this.format;
	}

	/** Load this revision, instead of the most recent. */
	public FlowViewTopicSummary revId(String revId) {
		this.revId = revId;
		return this;
	}

	/** Load this revision, instead of the most recent. */
	public @Nullable String getRevId() {
		return this.revId;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowViewTopicSummary(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("vtsformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_revId = revId;
			if (__value_revId != null) {
				sb.append("vtsrevId").append("=").append(__value_revId);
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
				ctx.addParameter("vtsformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_revId = revId;
			if (__value_revId != null) {
				ctx.addParameter("vtsrevId", __value_revId);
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
			c.accept(FlowViewTopicSummary.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowViewTopicSummary.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

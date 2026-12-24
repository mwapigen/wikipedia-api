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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowViewTopiclistFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowViewTopiclistOffsetDir;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowViewTopiclistSortby;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * View a list of topics.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#view-topiclist">https://www.mediawiki.org/wiki/Extension:Flow/API#view-topiclist</a>
 */
public class FlowViewTopiclist implements Module<ApiResponse>, FlowSubmoduleModule<ApiResponse> {
	public static FlowViewTopiclist create() {
		return new FlowViewTopiclist();
	}

	private FlowViewTopiclist() {}

	private @Nullable FlowViewTopiclistFormat format;
	private @Nullable Boolean includeOffset;
	private @Nullable Integer limit;
	private @Nullable FlowViewTopiclistOffsetDir offsetDir;
	private @Nullable String offsetId;
	private @Nullable Boolean savesortby;
	private @Nullable FlowViewTopiclistSortby sortby;
	private @Nullable Boolean toconly;
	private @Nullable Integer limitOverride;

	/** Format to return the content in. */
	public FlowViewTopiclist format(FlowViewTopiclistFormat format) {
		this.format = format;
		return this;
	}

	/** Format to return the content in. */
	public @Nullable FlowViewTopiclistFormat getFormat() {
		return this.format;
	}

	/** Includes the offset item in the results as well. */
	public FlowViewTopiclist includeOffset(Boolean includeOffset) {
		this.includeOffset = includeOffset;
		return this;
	}

	/** Includes the offset item in the results as well. */
	public @Nullable Boolean getIncludeOffset() {
		return this.includeOffset;
	}

	/** Number of topics to fetch. */
	public FlowViewTopiclist limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Number of topics to fetch. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Direction to order the topics. */
	public FlowViewTopiclist offsetDir(FlowViewTopiclistOffsetDir offsetDir) {
		this.offsetDir = offsetDir;
		return this;
	}

	/** Direction to order the topics. */
	public @Nullable FlowViewTopiclistOffsetDir getOffsetDir() {
		return this.offsetDir;
	}

	/**
	 * Offset value (in UUID format) to start fetching topics at; used only with <kbd>newest</kbd>
	 * ordering
	 */
	public FlowViewTopiclist offsetId(String offsetId) {
		this.offsetId = offsetId;
		return this;
	}

	/**
	 * Offset value (in UUID format) to start fetching topics at; used only with <kbd>newest</kbd>
	 * ordering
	 */
	public @Nullable String getOffsetId() {
		return this.offsetId;
	}

	/** Save sortby option to user preferences, if set. */
	public FlowViewTopiclist savesortby(Boolean savesortby) {
		this.savesortby = savesortby;
		return this;
	}

	/** Save sortby option to user preferences, if set. */
	public @Nullable Boolean getSavesortby() {
		return this.savesortby;
	}

	/**
	 * Sorting option of the topics, either <kbd>updated</kbd> (ordered by topic update time), or
	 * <kbd>newest</kbd> (ordered by topic creation time).
	 */
	public FlowViewTopiclist sortby(FlowViewTopiclistSortby sortby) {
		this.sortby = sortby;
		return this;
	}

	/**
	 * Sorting option of the topics, either <kbd>updated</kbd> (ordered by topic update time), or
	 * <kbd>newest</kbd> (ordered by topic creation time).
	 */
	public @Nullable FlowViewTopiclistSortby getSortby() {
		return this.sortby;
	}

	/** Whether to respond with only the information required for the TOC. */
	public FlowViewTopiclist toconly(Boolean toconly) {
		this.toconly = toconly;
		return this;
	}

	/** Whether to respond with only the information required for the TOC. */
	public @Nullable Boolean getToconly() {
		return this.toconly;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowViewTopiclist(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("vtlformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_includeOffset = includeOffset;
			if (__value_includeOffset != null) {
				sb.append("vtlinclude-offset").append("=").append(__value_includeOffset.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("vtllimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_offsetDir = offsetDir;
			if (__value_offsetDir != null) {
				sb.append("vtloffset-dir").append("=").append(__value_offsetDir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_offsetId = offsetId;
			if (__value_offsetId != null) {
				sb.append("vtloffset-id").append("=").append(__value_offsetId);
				sb.append(", ");
			}
		}
		{
			var __value_savesortby = savesortby;
			if (__value_savesortby != null) {
				sb.append("vtlsavesortby").append("=").append(__value_savesortby.toString());
				sb.append(", ");
			}
		}
		{
			var __value_sortby = sortby;
			if (__value_sortby != null) {
				sb.append("vtlsortby").append("=").append(__value_sortby.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_toconly = toconly;
			if (__value_toconly != null) {
				sb.append("vtltoconly").append("=").append(__value_toconly.toString());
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
				ctx.addParameter("vtlformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_includeOffset = includeOffset;
			if (__value_includeOffset != null) {
				ctx.addParameter("vtlinclude-offset", __value_includeOffset.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("vtllimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("vtllimit", "max");
		}
		{
			var __value_offsetDir = offsetDir;
			if (__value_offsetDir != null) {
				ctx.addParameter("vtloffset-dir", __value_offsetDir.getJsonValue());
			}
		}
		{
			var __value_offsetId = offsetId;
			if (__value_offsetId != null) {
				ctx.addParameter("vtloffset-id", __value_offsetId);
			}
		}
		{
			var __value_savesortby = savesortby;
			if (__value_savesortby != null) {
				ctx.addParameter("vtlsavesortby", __value_savesortby.toString());
			}
		}
		{
			var __value_sortby = sortby;
			if (__value_sortby != null) {
				ctx.addParameter("vtlsortby", __value_sortby.getJsonValue());
			}
		}
		{
			var __value_toconly = toconly;
			if (__value_toconly != null) {
				ctx.addParameter("vtltoconly", __value_toconly.toString());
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
			c.accept(FlowViewTopiclist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowViewTopiclist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

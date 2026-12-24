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
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMessagegroupsFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMessagegroupsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/** Return information about message groups. */
public class QueryMessagegroups implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryMessagegroups create() {
		return new QueryMessagegroups();
	}

	private QueryMessagegroups() {}

	private @Nullable Long depth;
	private @Nullable List<String> filter;
	private @Nullable QueryMessagegroupsFormat format;
	private @Nullable Long iconsize;
	private @Nullable String languageFilter;
	private @Nullable List<QueryMessagegroupsProp> prop;
	private @Nullable String root;

	/**
	 * When using the tree format, limit the depth to this many levels. Value 0 means that no
	 * subgroups are shown. If the limit is reached, the output includes a "groupcount" value, which
	 * states the number of direct children.
	 */
	public QueryMessagegroups depth(Long depth) {
		this.depth = depth;
		return this;
	}

	/**
	 * When using the tree format, limit the depth to this many levels. Value 0 means that no
	 * subgroups are shown. If the limit is reached, the output includes a "groupcount" value, which
	 * states the number of direct children.
	 */
	public @Nullable Long getDepth() {
		return this.depth;
	}

	/**
	 * Only return messages with IDs that match one or more of the inputs given (case-insensitive,
	 * separated by pipes, * wildcard).
	 */
	public QueryMessagegroups filter(String filter) {
		this.filter = List.of(filter);
		return this;
	}

	/**
	 * Only return messages with IDs that match one or more of the inputs given (case-insensitive,
	 * separated by pipes, * wildcard).
	 */
	public QueryMessagegroups filter(String... filter) {
		this.filter = List.of(filter);
		return this;
	}

	/**
	 * Only return messages with IDs that match one or more of the inputs given (case-insensitive,
	 * separated by pipes, * wildcard).
	 */
	public @Nullable List<String> getFilter() {
		return this.filter;
	}

	/** In the tree format message groups can exist in multiple places in the tree. */
	public QueryMessagegroups format(QueryMessagegroupsFormat format) {
		this.format = format;
		return this;
	}

	/** In the tree format message groups can exist in multiple places in the tree. */
	public @Nullable QueryMessagegroupsFormat getFormat() {
		return this.format;
	}

	/** Preferred size of rasterised group icon. */
	public QueryMessagegroups iconsize(Long iconsize) {
		this.iconsize = iconsize;
		return this;
	}

	/** Preferred size of rasterised group icon. */
	public @Nullable Long getIconsize() {
		return this.iconsize;
	}

	/** Only return message groups that can be translated to the given language. */
	public QueryMessagegroups languageFilter(String languageFilter) {
		this.languageFilter = languageFilter;
		return this;
	}

	/** Only return message groups that can be translated to the given language. */
	public @Nullable String getLanguageFilter() {
		return this.languageFilter;
	}

	/** What translation-related information to get: */
	public QueryMessagegroups prop(QueryMessagegroupsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** What translation-related information to get: */
	public QueryMessagegroups prop(QueryMessagegroupsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** What translation-related information to get: */
	public @Nullable List<QueryMessagegroupsProp> getProp() {
		return this.prop;
	}

	/**
	 * When using the tree format, instead of starting from top level start from the given message
	 * group, which must be an aggregate message group. When using flat format only the specified
	 * group is returned.
	 */
	public QueryMessagegroups root(String root) {
		this.root = root;
		return this;
	}

	/**
	 * When using the tree format, instead of starting from top level start from the given message
	 * group, which must be an aggregate message group. When using flat format only the specified
	 * group is returned.
	 */
	public @Nullable String getRoot() {
		return this.root;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("messagegroups");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryMessagegroups(");
		{
			var __value_depth = depth;
			if (__value_depth != null) {
				sb.append("mgdepth").append("=").append(__value_depth.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("mgfilter")
						.append("=")
						.append(
								__value_filter.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("mgformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_iconsize = iconsize;
			if (__value_iconsize != null) {
				sb.append("mgiconsize").append("=").append(__value_iconsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_languageFilter = languageFilter;
			if (__value_languageFilter != null) {
				sb.append("mglanguageFilter").append("=").append(__value_languageFilter);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("mgprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_root = root;
			if (__value_root != null) {
				sb.append("mgroot").append("=").append(__value_root);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_depth = depth;
			if (__value_depth != null) {
				ctx.addParameter("mgdepth", __value_depth.toString());
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter(
						"mgfilter",
						__value_filter.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("mgformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_iconsize = iconsize;
			if (__value_iconsize != null) {
				ctx.addParameter("mgiconsize", __value_iconsize.toString());
			}
		}
		{
			var __value_languageFilter = languageFilter;
			if (__value_languageFilter != null) {
				ctx.addParameter("mglanguageFilter", __value_languageFilter);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"mgprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_root = root;
			if (__value_root != null) {
				ctx.addParameter("mgroot", __value_root);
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
			c.accept(QueryMessagegroups.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryMessagegroups.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

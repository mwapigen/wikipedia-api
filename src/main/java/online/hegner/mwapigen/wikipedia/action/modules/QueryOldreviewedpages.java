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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryOldreviewedpagesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryOldreviewedpagesFilterredir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryOldreviewedpagesFilterwatched;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/** Enumerates pages that have changes pending review. */
public class QueryOldreviewedpages
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryOldreviewedpages create() {
		return new QueryOldreviewedpages();
	}

	private QueryOldreviewedpages() {}

	private @Nullable String category;
	private @Nullable QueryOldreviewedpagesDir dir;
	private @Nullable Instant end;
	private @Nullable QueryOldreviewedpagesFilterredir filterredir;
	private @Nullable QueryOldreviewedpagesFilterwatched filterwatched;
	private @Nullable Integer limit;
	private @Nullable Long maxsize;
	private @Nullable List<NS> namespace;
	private @Nullable Instant start;

	/** Show pages only in the given category. */
	public QueryOldreviewedpages category(String category) {
		this.category = category;
		return this;
	}

	/** Show pages only in the given category. */
	public @Nullable String getCategory() {
		return this.category;
	}

	public QueryOldreviewedpages dir(QueryOldreviewedpagesDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryOldreviewedpagesDir getDir() {
		return this.dir;
	}

	/** Stop listing at this timestamp. */
	public QueryOldreviewedpages end(Instant end) {
		this.end = end;
		return this;
	}

	/** Stop listing at this timestamp. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** How to filter for redirects. */
	public QueryOldreviewedpages filterredir(QueryOldreviewedpagesFilterredir filterredir) {
		this.filterredir = filterredir;
		return this;
	}

	/** How to filter for redirects. */
	public @Nullable QueryOldreviewedpagesFilterredir getFilterredir() {
		return this.filterredir;
	}

	/** How to filter for pages on your watchlist. */
	public QueryOldreviewedpages filterwatched(QueryOldreviewedpagesFilterwatched filterwatched) {
		this.filterwatched = filterwatched;
		return this;
	}

	/** How to filter for pages on your watchlist. */
	public @Nullable QueryOldreviewedpagesFilterwatched getFilterwatched() {
		return this.filterwatched;
	}

	/** How many total pages to return. */
	public QueryOldreviewedpages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Maximum character count change size. */
	public QueryOldreviewedpages maxsize(Long maxsize) {
		this.maxsize = maxsize;
		return this;
	}

	/** Maximum character count change size. */
	public @Nullable Long getMaxsize() {
		return this.maxsize;
	}

	/** The namespaces to enumerate. */
	public QueryOldreviewedpages namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The namespaces to enumerate. */
	public QueryOldreviewedpages namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The namespaces to enumerate. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Start listing at this timestamp. */
	public QueryOldreviewedpages start(Instant start) {
		this.start = start;
		return this;
	}

	/** Start listing at this timestamp. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("oldreviewedpages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryOldreviewedpages(");
		{
			var __value_category = category;
			if (__value_category != null) {
				sb.append("orcategory").append("=").append(__value_category);
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("ordir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("orend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				sb.append("orfilterredir").append("=").append(__value_filterredir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_filterwatched = filterwatched;
			if (__value_filterwatched != null) {
				sb.append("orfilterwatched")
						.append("=")
						.append(__value_filterwatched.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("orlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				sb.append("ormaxsize").append("=").append(__value_maxsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("ornamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("orstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_category = category;
			if (__value_category != null) {
				ctx.addParameter("orcategory", __value_category);
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("ordir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"orend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				ctx.addParameter("orfilterredir", __value_filterredir.getJsonValue());
			}
		}
		{
			var __value_filterwatched = filterwatched;
			if (__value_filterwatched != null) {
				ctx.addParameter("orfilterwatched", __value_filterwatched.getJsonValue());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("orlimit", __value_limit.toString());
			}
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				ctx.addParameter("ormaxsize", __value_maxsize.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"ornamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"orstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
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
			c.accept(QueryOldreviewedpages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryOldreviewedpages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

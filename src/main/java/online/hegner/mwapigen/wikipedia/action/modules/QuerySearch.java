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
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySearchInfo;
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySearchProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySearchQdprofile;
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySearchQiprofile;
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySearchSort;
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySearchWhat;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Perform a full text search.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Search">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Search</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQuerySearch.php">includes/Api/ApiQuerySearch.php</a>
 */
public class QuerySearch
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param search Search for page titles or content matching this value. You can use the search
	 *	 string to invoke special search features, depending on what the wiki's search backend
	 *	 implements.
	 */
	public static QuerySearch create(@NonNull String search) {
		return new QuerySearch(search);
	}

	private QuerySearch(@NonNull String search) {
		this.search = search;
	}

	private @Nullable Boolean enablerewrites;
	private @Nullable List<QuerySearchInfo> info;
	private @Nullable Boolean interwiki;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QuerySearchProp> prop;
	private @Nullable QuerySearchQdprofile qdprofile;
	private @Nullable QuerySearchQiprofile qiprofile;
	private String search;
	private @Nullable QuerySearchSort sort;
	private @Nullable QuerySearchWhat what;
	private @Nullable Integer limitOverride;

	/**
	 * Enable internal query rewriting. Some search backends can rewrite the query into another
	 * which is thought to provide better results, for instance by correcting spelling errors.
	 */
	public QuerySearch enablerewrites(Boolean enablerewrites) {
		this.enablerewrites = enablerewrites;
		return this;
	}

	/**
	 * Enable internal query rewriting. Some search backends can rewrite the query into another
	 * which is thought to provide better results, for instance by correcting spelling errors.
	 */
	public @Nullable Boolean getEnablerewrites() {
		return this.enablerewrites;
	}

	/** Which metadata to return. */
	public QuerySearch info(QuerySearchInfo info) {
		this.info = List.of(info);
		return this;
	}

	/** Which metadata to return. */
	public QuerySearch info(QuerySearchInfo... info) {
		this.info = List.of(info);
		return this;
	}

	/** Which metadata to return. */
	public @Nullable List<QuerySearchInfo> getInfo() {
		return this.info;
	}

	/** Include interwiki results in the search, if available. */
	public QuerySearch interwiki(Boolean interwiki) {
		this.interwiki = interwiki;
		return this;
	}

	/** Include interwiki results in the search, if available. */
	public @Nullable Boolean getInterwiki() {
		return this.interwiki;
	}

	/** How many total pages to return. */
	public QuerySearch limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Search only within these namespaces. */
	public QuerySearch namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Search only within these namespaces. */
	public QuerySearch namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Search only within these namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Which properties to return: */
	public QuerySearch prop(QuerySearchProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to return: */
	public QuerySearch prop(QuerySearchProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to return: */
	public @Nullable List<QuerySearchProp> getProp() {
		return this.prop;
	}

	/** Query dependent profile to use (affects ranking algorithm). */
	public QuerySearch qdprofile(QuerySearchQdprofile qdprofile) {
		this.qdprofile = qdprofile;
		return this;
	}

	/** Query dependent profile to use (affects ranking algorithm). */
	public @Nullable QuerySearchQdprofile getQdprofile() {
		return this.qdprofile;
	}

	/** Query independent profile to use (affects ranking algorithm). */
	public QuerySearch qiprofile(QuerySearchQiprofile qiprofile) {
		this.qiprofile = qiprofile;
		return this;
	}

	/** Query independent profile to use (affects ranking algorithm). */
	public @Nullable QuerySearchQiprofile getQiprofile() {
		return this.qiprofile;
	}

	/**
	 * Search for page titles or content matching this value. You can use the search string to
	 * invoke special search features, depending on what the wiki's search backend implements.
	 */
	public String getSearch() {
		return this.search;
	}

	/** Set the sort order of returned results. */
	public QuerySearch sort(QuerySearchSort sort) {
		this.sort = sort;
		return this;
	}

	/** Set the sort order of returned results. */
	public @Nullable QuerySearchSort getSort() {
		return this.sort;
	}

	/** Which type of search to perform. */
	public QuerySearch what(QuerySearchWhat what) {
		this.what = what;
		return this;
	}

	/** Which type of search to perform. */
	public @Nullable QuerySearchWhat getWhat() {
		return this.what;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "sroffset";
	}

	@Override
	public @Nullable Long requestedLimit() {
		return limit == null ? null : limit.longValue();
	}

	@Override
	public void applyLimitOverride(@Nullable Integer limit) {
		this.limitOverride = limit;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("search");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QuerySearch(");
		{
			var __value_enablerewrites = enablerewrites;
			if (__value_enablerewrites != null) {
				sb.append("srenablerewrites").append("=").append(__value_enablerewrites.toString());
				sb.append(", ");
			}
		}
		{
			var __value_info = info;
			if (__value_info != null) {
				sb.append("srinfo")
						.append("=")
						.append(
								__value_info.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_interwiki = interwiki;
			if (__value_interwiki != null) {
				sb.append("srinterwiki").append("=").append(__value_interwiki.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("srlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("srnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("srprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_qdprofile = qdprofile;
			if (__value_qdprofile != null) {
				sb.append("srqdprofile").append("=").append(__value_qdprofile.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_qiprofile = qiprofile;
			if (__value_qiprofile != null) {
				sb.append("srqiprofile").append("=").append(__value_qiprofile.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				sb.append("srsearch").append("=").append(__value_search);
				sb.append(", ");
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				sb.append("srsort").append("=").append(__value_sort.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_what = what;
			if (__value_what != null) {
				sb.append("srwhat").append("=").append(__value_what.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_enablerewrites = enablerewrites;
			if (__value_enablerewrites != null) {
				ctx.addParameter("srenablerewrites", __value_enablerewrites.toString());
			}
		}
		{
			var __value_info = info;
			if (__value_info != null) {
				ctx.addParameter(
						"srinfo",
						__value_info.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_interwiki = interwiki;
			if (__value_interwiki != null) {
				ctx.addParameter("srinterwiki", __value_interwiki.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("srlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("srlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"srnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"srprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_qdprofile = qdprofile;
			if (__value_qdprofile != null) {
				var __supported = __value_qdprofile.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("srqdprofile", __supported);
				ctx.addParameter("srqdprofile", __value_qdprofile.getJsonValue());
			}
		}
		{
			var __value_qiprofile = qiprofile;
			if (__value_qiprofile != null) {
				var __supported = __value_qiprofile.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("srqiprofile", __supported);
				ctx.addParameter("srqiprofile", __value_qiprofile.getJsonValue());
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("srsearch", __value_search);
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				ctx.addParameter("srsort", __value_sort.getJsonValue());
			}
		}
		{
			var __value_what = what;
			if (__value_what != null) {
				ctx.addParameter("srwhat", __value_what.getJsonValue());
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
			c.accept(QuerySearch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QuerySearch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

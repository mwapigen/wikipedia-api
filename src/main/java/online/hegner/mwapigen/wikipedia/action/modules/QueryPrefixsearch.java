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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPrefixsearchProfile;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Perform a prefix search for page titles.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Prefixsearch">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Prefixsearch</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryPrefixSearch.php">includes/Api/ApiQueryPrefixSearch.php</a>
 */
public class QueryPrefixsearch
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param search Search string.
	 */
	public static QueryPrefixsearch create(@NonNull String search) {
		return new QueryPrefixsearch(search);
	}

	private QueryPrefixsearch(@NonNull String search) {
		this.search = search;
	}

	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable QueryPrefixsearchProfile profile;
	private String search;
	private @Nullable Integer limitOverride;

	/** Maximum number of results to return. */
	public QueryPrefixsearch limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of results to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/**
	 * Namespaces to search. Ignored if <var>pssearch</var> begins with a valid namespace prefix.
	 */
	public QueryPrefixsearch namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/**
	 * Namespaces to search. Ignored if <var>pssearch</var> begins with a valid namespace prefix.
	 */
	public QueryPrefixsearch namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/**
	 * Namespaces to search. Ignored if <var>pssearch</var> begins with a valid namespace prefix.
	 */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Search profile to use. */
	public QueryPrefixsearch profile(QueryPrefixsearchProfile profile) {
		this.profile = profile;
		return this;
	}

	/** Search profile to use. */
	public @Nullable QueryPrefixsearchProfile getProfile() {
		return this.profile;
	}

	/** Search string. */
	public String getSearch() {
		return this.search;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "psoffset";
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
		var value = response.path("prefixsearch");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryPrefixsearch(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("pslimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("psnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_profile = profile;
			if (__value_profile != null) {
				sb.append("psprofile").append("=").append(__value_profile.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				sb.append("pssearch").append("=").append(__value_search);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("pslimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("pslimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"psnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_profile = profile;
			if (__value_profile != null) {
				var __supported = __value_profile.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("psprofile", __supported);
				ctx.addParameter("psprofile", __value_profile.getJsonValue());
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("pssearch", __value_search);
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
			c.accept(QueryPrefixsearch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryPrefixsearch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

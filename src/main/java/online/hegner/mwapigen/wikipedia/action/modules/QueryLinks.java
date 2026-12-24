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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLinksDir;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Returns all links from the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Links">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Links</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryLinks.php">includes/Api/ApiQueryLinks.php</a>
 */
public class QueryLinks
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryPropModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryLinks create() {
		return new QueryLinks();
	}

	private QueryLinks() {}

	private @Nullable QueryLinksDir dir;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<String> titles;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryLinks dir(QueryLinksDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryLinksDir getDir() {
		return this.dir;
	}

	/** How many links to return. */
	public QueryLinks limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many links to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Show links in these namespaces only. */
	public QueryLinks namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Show links in these namespaces only. */
	public QueryLinks namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Show links in these namespaces only. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/**
	 * Only list links to these titles. Useful for checking whether a certain page links to a
	 * certain title.
	 */
	public QueryLinks titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	/**
	 * Only list links to these titles. Useful for checking whether a certain page links to a
	 * certain title.
	 */
	public QueryLinks titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	/**
	 * Only list links to these titles. Useful for checking whether a certain page links to a
	 * certain title.
	 */
	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "plcontinue";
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
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("links");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryLinks(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("pldir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("pllimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("plnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				sb.append("pltitles")
						.append("=")
						.append(
								__value_titles.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("pldir", __value_dir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("pllimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("pllimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"plnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				ctx.addParameter(
						"pltitles",
						__value_titles.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryLinks.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryLinks.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

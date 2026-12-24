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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRandomContentmodel;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRandomFilterredir;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Get a set of random pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Random">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Random</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryRandom.php">includes/Api/ApiQueryRandom.php</a>
 */
public class QueryRandom
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryRandom create() {
		return new QueryRandom();
	}

	private QueryRandom() {}

	private @Nullable QueryRandomContentmodel contentmodel;
	private @Nullable QueryRandomFilterredir filterredir;
	private @Nullable Integer limit;
	private @Nullable Long maxsize;
	private @Nullable Long minsize;
	private @Nullable List<NS> namespace;
	private @Nullable Integer limitOverride;

	/** Filter pages that have the specified content model. */
	public QueryRandom contentmodel(QueryRandomContentmodel contentmodel) {
		this.contentmodel = contentmodel;
		return this;
	}

	/** Filter pages that have the specified content model. */
	public @Nullable QueryRandomContentmodel getContentmodel() {
		return this.contentmodel;
	}

	/** How to filter for redirects. */
	public QueryRandom filterredir(QueryRandomFilterredir filterredir) {
		this.filterredir = filterredir;
		return this;
	}

	/** How to filter for redirects. */
	public @Nullable QueryRandomFilterredir getFilterredir() {
		return this.filterredir;
	}

	/** Limit how many random pages will be returned. */
	public QueryRandom limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Limit how many random pages will be returned. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Limit to pages with at most this many bytes. */
	public QueryRandom maxsize(Long maxsize) {
		this.maxsize = maxsize;
		return this;
	}

	/** Limit to pages with at most this many bytes. */
	public @Nullable Long getMaxsize() {
		return this.maxsize;
	}

	/** Limit to pages with at least this many bytes. */
	public QueryRandom minsize(Long minsize) {
		this.minsize = minsize;
		return this;
	}

	/** Limit to pages with at least this many bytes. */
	public @Nullable Long getMinsize() {
		return this.minsize;
	}

	/** Return pages in these namespaces only. */
	public QueryRandom namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Return pages in these namespaces only. */
	public QueryRandom namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Return pages in these namespaces only. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "rncontinue";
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
		var value = response.path("random");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryRandom(");
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				sb.append("rncontentmodel").append("=").append(__value_contentmodel.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				sb.append("rnfilterredir").append("=").append(__value_filterredir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("rnlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				sb.append("rnmaxsize").append("=").append(__value_maxsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_minsize = minsize;
			if (__value_minsize != null) {
				sb.append("rnminsize").append("=").append(__value_minsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("rnnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				var __supported = __value_contentmodel.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("rncontentmodel", __supported);
				ctx.addParameter("rncontentmodel", __value_contentmodel.getJsonValue());
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				ctx.addParameter("rnfilterredir", __value_filterredir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("rnlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("rnlimit", "max");
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				ctx.addParameter("rnmaxsize", __value_maxsize.toString());
			}
		}
		{
			var __value_minsize = minsize;
			if (__value_minsize != null) {
				ctx.addParameter("rnminsize", __value_minsize.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"rnnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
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
			c.accept(QueryRandom.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryRandom.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryEmbeddedinDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryEmbeddedinFilterredir;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Find all pages that embed (transclude) the given title.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Embeddedin">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Embeddedin</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryBacklinks.php">includes/Api/ApiQueryBacklinks.php</a>
 */
public class QueryEmbeddedin
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryEmbeddedin create() {
		return new QueryEmbeddedin();
	}

	private QueryEmbeddedin() {}

	private @Nullable QueryEmbeddedinDir dir;
	private @Nullable QueryEmbeddedinFilterredir filterredir;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable Long pageid;
	private @Nullable String title;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryEmbeddedin dir(QueryEmbeddedinDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryEmbeddedinDir getDir() {
		return this.dir;
	}

	/** How to filter for redirects. */
	public QueryEmbeddedin filterredir(QueryEmbeddedinFilterredir filterredir) {
		this.filterredir = filterredir;
		return this;
	}

	/** How to filter for redirects. */
	public @Nullable QueryEmbeddedinFilterredir getFilterredir() {
		return this.filterredir;
	}

	/** How many total pages to return. */
	public QueryEmbeddedin limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** The namespace to enumerate. */
	public QueryEmbeddedin namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The namespace to enumerate. */
	public QueryEmbeddedin namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The namespace to enumerate. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Page ID to search. Cannot be used together with eititle. */
	public QueryEmbeddedin pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/** Page ID to search. Cannot be used together with eititle. */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/** Title to search. Cannot be used together with eipageid. */
	public QueryEmbeddedin title(String title) {
		this.title = title;
		return this;
	}

	/** Title to search. Cannot be used together with eipageid. */
	public @Nullable String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "eicontinue";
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
		var value = response.path("embeddedin");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryEmbeddedin(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("eidir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				sb.append("eifilterredir").append("=").append(__value_filterredir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("eilimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("einamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				sb.append("eipageid").append("=").append(__value_pageid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("eititle").append("=").append(__value_title);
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
				ctx.addParameter("eidir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				ctx.addParameter("eifilterredir", __value_filterredir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("eilimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("eilimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"einamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("eipageid", __value_pageid.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("eititle", __value_title);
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
			c.accept(QueryEmbeddedin.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryEmbeddedin.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

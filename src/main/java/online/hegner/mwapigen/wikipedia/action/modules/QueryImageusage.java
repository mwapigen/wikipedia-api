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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryImageusageDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryImageusageFilterredir;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Find all pages that use the given image title.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Imageusage">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Imageusage</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryBacklinks.php">includes/Api/ApiQueryBacklinks.php</a>
 */
public class QueryImageusage
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param title Title to search. Cannot be used together with iupageid.
	 */
	public static QueryImageusage create(@NonNull MWRef title) {
		return new QueryImageusage(title);
	}

	private QueryImageusage(@NonNull MWRef title) {
		this.title = title;
	}

	private @Nullable QueryImageusageDir dir;
	private @Nullable QueryImageusageFilterredir filterredir;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable Boolean redirect;
	private @Nullable Integer limitOverride;
	private MWRef title;

	/** The direction in which to list. */
	public QueryImageusage dir(QueryImageusageDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryImageusageDir getDir() {
		return this.dir;
	}

	/**
	 * How to filter for redirects. If set to nonredirects when iuredirect is enabled, this is only
	 * applied to the second level.
	 */
	public QueryImageusage filterredir(QueryImageusageFilterredir filterredir) {
		this.filterredir = filterredir;
		return this;
	}

	/**
	 * How to filter for redirects. If set to nonredirects when iuredirect is enabled, this is only
	 * applied to the second level.
	 */
	public @Nullable QueryImageusageFilterredir getFilterredir() {
		return this.filterredir;
	}

	/**
	 * How many total pages to return. If <var>iuredirect</var> is enabled, the limit applies to
	 * each level separately (which means up to 2 * <var>iulimit</var> results may be returned).
	 */
	public QueryImageusage limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/**
	 * How many total pages to return. If <var>iuredirect</var> is enabled, the limit applies to
	 * each level separately (which means up to 2 * <var>iulimit</var> results may be returned).
	 */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** The namespace to enumerate. */
	public QueryImageusage namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The namespace to enumerate. */
	public QueryImageusage namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The namespace to enumerate. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/**
	 * If linking page is a redirect, find all pages that link to that redirect as well. Maximum
	 * limit is halved.
	 */
	public QueryImageusage redirect(Boolean redirect) {
		this.redirect = redirect;
		return this;
	}

	/**
	 * If linking page is a redirect, find all pages that link to that redirect as well. Maximum
	 * limit is halved.
	 */
	public @Nullable Boolean getRedirect() {
		return this.redirect;
	}

	public MWRef getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "iucontinue";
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
		var value = response.path("imageusage");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryImageusage(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("iudir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				sb.append("iufilterredir").append("=").append(__value_filterredir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("iulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("iunamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_redirect = redirect;
			if (__value_redirect != null) {
				sb.append("iuredirect").append("=").append(__value_redirect.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __page_title = title;
			if (__page_title != null) {
				var ref = __page_title;
				if (ref instanceof PageId pageId) {
					ctx.addParameter("iupageid", pageId.getId());
				} else {
					ctx.addParameter("iutitle", ref.toMWTitle(ctx.api()).toFullTitle());
				}
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("iudir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				ctx.addParameter("iufilterredir", __value_filterredir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("iulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("iulimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"iunamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_redirect = redirect;
			if (__value_redirect != null) {
				ctx.addParameter("iuredirect", __value_redirect.toString());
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
			c.accept(QueryImageusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryImageusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

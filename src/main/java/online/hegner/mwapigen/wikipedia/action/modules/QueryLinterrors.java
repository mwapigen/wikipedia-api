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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLinterrorsCategories;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Get a list of lint errors */
public class QueryLinterrors implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryLinterrors create() {
		return new QueryLinterrors();
	}

	private QueryLinterrors() {}

	private @Nullable List<QueryLinterrorsCategories> categories;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<Long> pageid;
	private @Nullable String title;
	private @Nullable Integer limitOverride;

	/** Categories of lint errors */
	public QueryLinterrors categories(QueryLinterrorsCategories categories) {
		this.categories = List.of(categories);
		return this;
	}

	/** Categories of lint errors */
	public QueryLinterrors categories(QueryLinterrorsCategories... categories) {
		this.categories = List.of(categories);
		return this;
	}

	/** Categories of lint errors */
	public @Nullable List<QueryLinterrorsCategories> getCategories() {
		return this.categories;
	}

	/** Number of results to query */
	public QueryLinterrors limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Number of results to query */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only include lint errors from the specified namespaces */
	public QueryLinterrors namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only include lint errors from the specified namespaces */
	public QueryLinterrors namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only include lint errors from the specified namespaces */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Only include lint errors from the specified page IDs */
	public QueryLinterrors pageid(Long pageid) {
		this.pageid = List.of(pageid);
		return this;
	}

	/** Only include lint errors from the specified page IDs */
	public QueryLinterrors pageid(Long... pageid) {
		this.pageid = List.of(pageid);
		return this;
	}

	/** Only include lint errors from the specified page IDs */
	public @Nullable List<Long> getPageid() {
		return this.pageid;
	}

	/** Only include lint errors from the specified page title */
	public QueryLinterrors title(String title) {
		this.title = title;
		return this;
	}

	/** Only include lint errors from the specified page title */
	public @Nullable String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "lntfrom";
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
		var value = response.path("linterrors");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryLinterrors(");
		{
			var __value_categories = categories;
			if (__value_categories != null) {
				sb.append("lntcategories")
						.append("=")
						.append(
								__value_categories.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("lntlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("lntnamespace")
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
				sb.append("lntpageid")
						.append("=")
						.append(
								__value_pageid.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("lnttitle").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_categories = categories;
			if (__value_categories != null) {
				ctx.addParameter(
						"lntcategories",
						__value_categories.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("lntlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("lntlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"lntnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter(
						"lntpageid",
						__value_pageid.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("lnttitle", __value_title);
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
			c.accept(QueryLinterrors.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryLinterrors.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

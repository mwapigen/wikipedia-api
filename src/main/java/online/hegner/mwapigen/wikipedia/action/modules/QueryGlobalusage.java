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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalusageProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalusageSite;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/** Returns global image usage for a certain image. */
public class QueryGlobalusage implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryGlobalusage create() {
		return new QueryGlobalusage();
	}

	private QueryGlobalusage() {}

	private @Nullable Boolean filterlocal;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryGlobalusageProp> prop;
	private @Nullable List<QueryGlobalusageSite> site;
	private @Nullable Integer limitOverride;

	/** Filter local usage of the file. */
	public QueryGlobalusage filterlocal(Boolean filterlocal) {
		this.filterlocal = filterlocal;
		return this;
	}

	/** Filter local usage of the file. */
	public @Nullable Boolean getFilterlocal() {
		return this.filterlocal;
	}

	/** How many links to return. */
	public QueryGlobalusage limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many links to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Limit results to these namespaces. */
	public QueryGlobalusage namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Limit results to these namespaces. */
	public QueryGlobalusage namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Limit results to these namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Which properties to return: */
	public QueryGlobalusage prop(QueryGlobalusageProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to return: */
	public QueryGlobalusage prop(QueryGlobalusageProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to return: */
	public @Nullable List<QueryGlobalusageProp> getProp() {
		return this.prop;
	}

	/** Limit results to these sites. */
	public QueryGlobalusage site(QueryGlobalusageSite site) {
		this.site = List.of(site);
		return this;
	}

	/** Limit results to these sites. */
	public QueryGlobalusage site(QueryGlobalusageSite... site) {
		this.site = List.of(site);
		return this;
	}

	/** Limit results to these sites. */
	public @Nullable List<QueryGlobalusageSite> getSite() {
		return this.site;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "gucontinue";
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
			var value = page.path("globalusage");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobalusage(");
		{
			var __value_filterlocal = filterlocal;
			if (__value_filterlocal != null) {
				sb.append("gufilterlocal").append("=").append(__value_filterlocal.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("gulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("gunamespace")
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
				sb.append("guprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_site = site;
			if (__value_site != null) {
				sb.append("gusite")
						.append("=")
						.append(
								__value_site.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_filterlocal = filterlocal;
			if (__value_filterlocal != null) {
				ctx.addParameter("gufilterlocal", __value_filterlocal.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("gulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("gulimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"gunamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"guprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_site = site;
			if (__value_site != null) {
				ctx.addParameter(
						"gusite",
						__value_site.stream()
								.map(v -> v.getJsonValue())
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
			c.accept(QueryGlobalusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobalusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

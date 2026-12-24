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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWikisetsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Enumerate all wiki sets. */
public class QueryWikisets implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryWikisets create() {
		return new QueryWikisets();
	}

	private QueryWikisets() {}

	private @Nullable Integer limit;
	private @Nullable Boolean orderbyname;
	private @Nullable List<QueryWikisetsProp> prop;
	private @Nullable Integer limitOverride;

	/** How many wiki sets to return. */
	public QueryWikisets limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many wiki sets to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Order results by name. */
	public QueryWikisets orderbyname(Boolean orderbyname) {
		this.orderbyname = orderbyname;
		return this;
	}

	/** Order results by name. */
	public @Nullable Boolean getOrderbyname() {
		return this.orderbyname;
	}

	/** Which pieces of information to include: */
	public QueryWikisets prop(QueryWikisetsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryWikisets prop(QueryWikisetsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryWikisetsProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "wsfrom";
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
		var value = response.path("wikisets");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWikisets(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("wslimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_orderbyname = orderbyname;
			if (__value_orderbyname != null) {
				sb.append("wsorderbyname").append("=").append(__value_orderbyname.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wsprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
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
			ctx.addParameter("wslimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wslimit", "max");
		}
		{
			var __value_orderbyname = orderbyname;
			if (__value_orderbyname != null) {
				ctx.addParameter("wsorderbyname", __value_orderbyname.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"wsprop",
						__value_prop.stream()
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
			c.accept(QueryWikisets.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWikisets.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

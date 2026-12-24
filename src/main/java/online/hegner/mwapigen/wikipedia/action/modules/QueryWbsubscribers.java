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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWbsubscribersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Get subscriptions to given entities. */
public class QueryWbsubscribers implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	/**
	 * @param entities Entities to get subscribers
	 */
	public static QueryWbsubscribers create(@NonNull String entities) {
		return new QueryWbsubscribers(entities);
	}

	private QueryWbsubscribers(@NonNull String entities) {
		this.entities = List.of(entities);
	}

	private List<String> entities;
	private @Nullable Integer limit;
	private @Nullable List<QueryWbsubscribersProp> prop;
	private @Nullable Integer limitOverride;

	/** Entities to get subscribers */
	public List<String> getEntities() {
		return this.entities;
	}

	/** Maximal number of results */
	public QueryWbsubscribers limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximal number of results */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Properties to add to result */
	public QueryWbsubscribers prop(QueryWbsubscribersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Properties to add to result */
	public QueryWbsubscribers prop(QueryWbsubscribersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Properties to add to result */
	public @Nullable List<QueryWbsubscribersProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	@Override
	public String continuationKey() {
		return "wblscontinue";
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
		var value = response.path("wbsubscribers");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWbsubscribers(");
		{
			var __value_entities = entities;
			if (__value_entities != null) {
				sb.append("wblsentities")
						.append("=")
						.append(
								__value_entities.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("wblslimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wblsprop")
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
		{
			var __value_entities = entities;
			if (__value_entities != null) {
				ctx.addParameter(
						"wblsentities",
						__value_entities.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("wblslimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wblslimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"wblsprop",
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
			c.accept(QueryWbsubscribers.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWbsubscribers.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

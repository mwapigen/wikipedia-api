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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWbentityusageAspect;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWbentityusageProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns all entity IDs used in the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Wikibase/API#wbentityusage">https://www.mediawiki.org/wiki/Special:MyLanguage/Wikibase/API#wbentityusage</a>
 */
public class QueryWbentityusage implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryWbentityusage create() {
		return new QueryWbentityusage();
	}

	private QueryWbentityusage() {}

	private @Nullable List<QueryWbentityusageAspect> aspect;
	private @Nullable List<String> entities;
	private @Nullable Integer limit;
	private @Nullable List<QueryWbentityusageProp> prop;
	private @Nullable Integer limitOverride;

	/** Only return entity IDs that used this aspect. */
	public QueryWbentityusage aspect(QueryWbentityusageAspect aspect) {
		this.aspect = List.of(aspect);
		return this;
	}

	/** Only return entity IDs that used this aspect. */
	public QueryWbentityusage aspect(QueryWbentityusageAspect... aspect) {
		this.aspect = List.of(aspect);
		return this;
	}

	/** Only return entity IDs that used this aspect. */
	public @Nullable List<QueryWbentityusageAspect> getAspect() {
		return this.aspect;
	}

	/** Only return page that used these entities. */
	public QueryWbentityusage entities(String entities) {
		this.entities = List.of(entities);
		return this;
	}

	/** Only return page that used these entities. */
	public QueryWbentityusage entities(String... entities) {
		this.entities = List.of(entities);
		return this;
	}

	/** Only return page that used these entities. */
	public @Nullable List<String> getEntities() {
		return this.entities;
	}

	/** How many entity usages to return. */
	public QueryWbentityusage limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many entity usages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Properties to add to the result. */
	public QueryWbentityusage prop(QueryWbentityusageProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Properties to add to the result. */
	public QueryWbentityusage prop(QueryWbentityusageProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Properties to add to the result. */
	public @Nullable List<QueryWbentityusageProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "wbeucontinue";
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
			var value = page.path("wbentityusage");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWbentityusage(");
		{
			var __value_aspect = aspect;
			if (__value_aspect != null) {
				sb.append("wbeuaspect")
						.append("=")
						.append(
								__value_aspect.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_entities = entities;
			if (__value_entities != null) {
				sb.append("wbeuentities")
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
				sb.append("wbeulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wbeuprop")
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
			var __value_aspect = aspect;
			if (__value_aspect != null) {
				ctx.addParameter(
						"wbeuaspect",
						__value_aspect.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_entities = entities;
			if (__value_entities != null) {
				ctx.addParameter(
						"wbeuentities",
						__value_entities.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("wbeulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wbeulimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"wbeuprop",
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
			c.accept(QueryWbentityusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWbentityusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWblistentityusageAspect;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWblistentityusageProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Returns all pages that use the given entity IDs.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Wikibase/API">https://www.mediawiki.org/wiki/Special:MyLanguage/Wikibase/API</a>
 */
public class QueryWblistentityusage
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param entities Entities that have been used.
	 */
	public static QueryWblistentityusage create(@NonNull String entities) {
		return new QueryWblistentityusage(entities);
	}

	private QueryWblistentityusage(@NonNull String entities) {
		this.entities = List.of(entities);
	}

	private @Nullable List<QueryWblistentityusageAspect> aspect;
	private List<String> entities;
	private @Nullable Integer limit;
	private @Nullable List<QueryWblistentityusageProp> prop;
	private @Nullable Integer limitOverride;

	/** Only return entity IDs that used this aspect. */
	public QueryWblistentityusage aspect(QueryWblistentityusageAspect aspect) {
		this.aspect = List.of(aspect);
		return this;
	}

	/** Only return entity IDs that used this aspect. */
	public QueryWblistentityusage aspect(QueryWblistentityusageAspect... aspect) {
		this.aspect = List.of(aspect);
		return this;
	}

	/** Only return entity IDs that used this aspect. */
	public @Nullable List<QueryWblistentityusageAspect> getAspect() {
		return this.aspect;
	}

	/** Entities that have been used. */
	public List<String> getEntities() {
		return this.entities;
	}

	/** How many entity usages to return. */
	public QueryWblistentityusage limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many entity usages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Properties to add to the result. */
	public QueryWblistentityusage prop(QueryWblistentityusageProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Properties to add to the result. */
	public QueryWblistentityusage prop(QueryWblistentityusageProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Properties to add to the result. */
	public @Nullable List<QueryWblistentityusageProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "wbleucontinue";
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
		var value = response.path("wblistentityusage");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWblistentityusage(");
		{
			var __value_aspect = aspect;
			if (__value_aspect != null) {
				sb.append("wbleuaspect")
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
				sb.append("wbleuentities")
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
				sb.append("wbleulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wbleuprop")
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
						"wbleuaspect",
						__value_aspect.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_entities = entities;
			if (__value_entities != null) {
				ctx.addParameter(
						"wbleuentities",
						__value_entities.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("wbleulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wbleulimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"wbleuprop",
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
			c.accept(QueryWblistentityusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWblistentityusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

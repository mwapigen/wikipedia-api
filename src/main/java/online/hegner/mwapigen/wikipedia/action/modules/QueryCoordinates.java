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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCoordinatesPrimary;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCoordinatesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns coordinates of the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:GeoData#prop.3Dcoordinates">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:GeoData#prop.3Dcoordinates</a>
 */
public class QueryCoordinates implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryCoordinates create() {
		return new QueryCoordinates();
	}

	private QueryCoordinates() {}

	private @Nullable String distancefrompage;
	private @Nullable String distancefrompoint;
	private @Nullable Integer limit;
	private @Nullable QueryCoordinatesPrimary primary;
	private @Nullable List<QueryCoordinatesProp> prop;
	private @Nullable Integer limitOverride;

	/**
	 * Return distance in meters from the geographical coordinates of every valid result from the
	 * coordinates of this page.
	 */
	public QueryCoordinates distancefrompage(String distancefrompage) {
		this.distancefrompage = distancefrompage;
		return this;
	}

	/**
	 * Return distance in meters from the geographical coordinates of every valid result from the
	 * coordinates of this page.
	 */
	public @Nullable String getDistancefrompage() {
		return this.distancefrompage;
	}

	/**
	 * Return distance in meters from the geographical coordinates of every valid result from the
	 * given coordinates.
	 */
	public QueryCoordinates distancefrompoint(String distancefrompoint) {
		this.distancefrompoint = distancefrompoint;
		return this;
	}

	/**
	 * Return distance in meters from the geographical coordinates of every valid result from the
	 * given coordinates.
	 */
	public @Nullable String getDistancefrompoint() {
		return this.distancefrompoint;
	}

	/** How many coordinates to return. */
	public QueryCoordinates limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many coordinates to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which kind of coordinates to return. */
	public QueryCoordinates primary(QueryCoordinatesPrimary primary) {
		this.primary = primary;
		return this;
	}

	/** Which kind of coordinates to return. */
	public @Nullable QueryCoordinatesPrimary getPrimary() {
		return this.primary;
	}

	/**
	 * Which additional coordinate properties to return. (Properties that are always returned:
	 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
	 * boolean flag.)
	 */
	public QueryCoordinates prop(QueryCoordinatesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/**
	 * Which additional coordinate properties to return. (Properties that are always returned:
	 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
	 * boolean flag.)
	 */
	public QueryCoordinates prop(QueryCoordinatesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/**
	 * Which additional coordinate properties to return. (Properties that are always returned:
	 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
	 * boolean flag.)
	 */
	public @Nullable List<QueryCoordinatesProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA);
	}

	@Override
	public String continuationKey() {
		return "cocontinue";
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
			var value = page.path("coordinates");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCoordinates(");
		{
			var __value_distancefrompage = distancefrompage;
			if (__value_distancefrompage != null) {
				sb.append("codistancefrompage").append("=").append(__value_distancefrompage);
				sb.append(", ");
			}
		}
		{
			var __value_distancefrompoint = distancefrompoint;
			if (__value_distancefrompoint != null) {
				sb.append("codistancefrompoint").append("=").append(__value_distancefrompoint);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("colimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_primary = primary;
			if (__value_primary != null) {
				sb.append("coprimary").append("=").append(__value_primary.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("coprop")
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
			var __value_distancefrompage = distancefrompage;
			if (__value_distancefrompage != null) {
				ctx.addParameter("codistancefrompage", __value_distancefrompage);
			}
		}
		{
			var __value_distancefrompoint = distancefrompoint;
			if (__value_distancefrompoint != null) {
				ctx.addParameter("codistancefrompoint", __value_distancefrompoint);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("colimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("colimit", "max");
		}
		{
			var __value_primary = primary;
			if (__value_primary != null) {
				ctx.addParameter("coprimary", __value_primary.getJsonValue());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"coprop",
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
			c.accept(QueryCoordinates.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCoordinates.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

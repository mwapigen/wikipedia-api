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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGeosearchGlobe;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGeosearchPrimary;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGeosearchProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGeosearchSort;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Returns pages having coordinates that are located in a certain area.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:GeoData#list.3Dgeosearch">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:GeoData#list.3Dgeosearch</a>
 */
public class QueryGeosearch
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryGeosearch create() {
		return new QueryGeosearch();
	}

	private QueryGeosearch() {}

	private @Nullable String bbox;
	private @Nullable String coord;
	private @Nullable Boolean debug;
	private @Nullable QueryGeosearchGlobe globe;
	private @Nullable Integer limit;
	private @Nullable Long maxdim;
	private @Nullable List<NS> namespace;
	private @Nullable String page;
	private @Nullable QueryGeosearchPrimary primary;
	private @Nullable List<QueryGeosearchProp> prop;
	private @Nullable Long radius;
	private @Nullable QueryGeosearchSort sort;

	/**
	 * Bounding box to search in: pipe (<kbd>|</kbd>) separated coordinates of top left and bottom
	 * right corners.
	 */
	public QueryGeosearch bbox(String bbox) {
		this.bbox = bbox;
		return this;
	}

	/**
	 * Bounding box to search in: pipe (<kbd>|</kbd>) separated coordinates of top left and bottom
	 * right corners.
	 */
	public @Nullable String getBbox() {
		return this.bbox;
	}

	/** Coordinate around which to search. */
	public QueryGeosearch coord(String coord) {
		this.coord = coord;
		return this;
	}

	/** Coordinate around which to search. */
	public @Nullable String getCoord() {
		return this.coord;
	}

	/** Whether debug information should be returned. */
	public QueryGeosearch debug(Boolean debug) {
		this.debug = debug;
		return this;
	}

	/** Whether debug information should be returned. */
	public @Nullable Boolean getDebug() {
		return this.debug;
	}

	/** Globe to search on. See [[mw:Special:MyLanguage/Extension:GeoData#Glossary]] for details. */
	public QueryGeosearch globe(QueryGeosearchGlobe globe) {
		this.globe = globe;
		return this;
	}

	/** Globe to search on. See [[mw:Special:MyLanguage/Extension:GeoData#Glossary]] for details. */
	public @Nullable QueryGeosearchGlobe getGlobe() {
		return this.globe;
	}

	/** Maximum number of pages to return. */
	public QueryGeosearch limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Restrict search to objects no larger than this, in meters. */
	public QueryGeosearch maxdim(Long maxdim) {
		this.maxdim = maxdim;
		return this;
	}

	/** Restrict search to objects no larger than this, in meters. */
	public @Nullable Long getMaxdim() {
		return this.maxdim;
	}

	/** Namespaces to search. */
	public QueryGeosearch namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Namespaces to search. */
	public QueryGeosearch namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Namespaces to search. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Title of page around which to search. */
	public QueryGeosearch page(String page) {
		this.page = page;
		return this;
	}

	/** Title of page around which to search. */
	public @Nullable String getPage() {
		return this.page;
	}

	/** Which kind of coordinates to return. */
	public QueryGeosearch primary(QueryGeosearchPrimary primary) {
		this.primary = primary;
		return this;
	}

	/** Which kind of coordinates to return. */
	public @Nullable QueryGeosearchPrimary getPrimary() {
		return this.primary;
	}

	/**
	 * Which additional coordinate properties to return. (Properties that are always returned:
	 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
	 * boolean flag.)
	 */
	public QueryGeosearch prop(QueryGeosearchProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/**
	 * Which additional coordinate properties to return. (Properties that are always returned:
	 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
	 * boolean flag.)
	 */
	public QueryGeosearch prop(QueryGeosearchProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/**
	 * Which additional coordinate properties to return. (Properties that are always returned:
	 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
	 * boolean flag.)
	 */
	public @Nullable List<QueryGeosearchProp> getProp() {
		return this.prop;
	}

	/** Search radius in meters. */
	public QueryGeosearch radius(Long radius) {
		this.radius = radius;
		return this;
	}

	/** Search radius in meters. */
	public @Nullable Long getRadius() {
		return this.radius;
	}

	/** Set the sort order of returned results. */
	public QueryGeosearch sort(QueryGeosearchSort sort) {
		this.sort = sort;
		return this;
	}

	/** Set the sort order of returned results. */
	public @Nullable QueryGeosearchSort getSort() {
		return this.sort;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("geosearch");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGeosearch(");
		{
			var __value_bbox = bbox;
			if (__value_bbox != null) {
				sb.append("gsbbox").append("=").append(__value_bbox);
				sb.append(", ");
			}
		}
		{
			var __value_coord = coord;
			if (__value_coord != null) {
				sb.append("gscoord").append("=").append(__value_coord);
				sb.append(", ");
			}
		}
		{
			var __value_debug = debug;
			if (__value_debug != null) {
				sb.append("gsdebug").append("=").append(__value_debug.toString());
				sb.append(", ");
			}
		}
		{
			var __value_globe = globe;
			if (__value_globe != null) {
				sb.append("gsglobe").append("=").append(__value_globe.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("gslimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxdim = maxdim;
			if (__value_maxdim != null) {
				sb.append("gsmaxdim").append("=").append(__value_maxdim.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("gsnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("gspage").append("=").append(__value_page);
				sb.append(", ");
			}
		}
		{
			var __value_primary = primary;
			if (__value_primary != null) {
				sb.append("gsprimary").append("=").append(__value_primary.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("gsprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_radius = radius;
			if (__value_radius != null) {
				sb.append("gsradius").append("=").append(__value_radius.toString());
				sb.append(", ");
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				sb.append("gssort").append("=").append(__value_sort.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_bbox = bbox;
			if (__value_bbox != null) {
				ctx.addParameter("gsbbox", __value_bbox);
			}
		}
		{
			var __value_coord = coord;
			if (__value_coord != null) {
				ctx.addParameter("gscoord", __value_coord);
			}
		}
		{
			var __value_debug = debug;
			if (__value_debug != null) {
				ctx.addParameter("gsdebug", __value_debug.toString());
			}
		}
		{
			var __value_globe = globe;
			if (__value_globe != null) {
				ctx.addParameter("gsglobe", __value_globe.getJsonValue());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("gslimit", __value_limit.toString());
			}
		}
		{
			var __value_maxdim = maxdim;
			if (__value_maxdim != null) {
				ctx.addParameter("gsmaxdim", __value_maxdim.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"gsnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("gspage", __value_page);
			}
		}
		{
			var __value_primary = primary;
			if (__value_primary != null) {
				ctx.addParameter("gsprimary", __value_primary.getJsonValue());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"gsprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_radius = radius;
			if (__value_radius != null) {
				ctx.addParameter("gsradius", __value_radius.toString());
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				ctx.addParameter("gssort", __value_sort.getJsonValue());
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
			c.accept(QueryGeosearch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGeosearch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

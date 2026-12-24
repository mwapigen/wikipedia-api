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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTrackingcategoriesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Enumerate all existing tracking categories defined in [[Special:TrackingCategories]]. A tracking
 * category exists if it contains pages or if its category page exists.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Trackingcategories">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Trackingcategories</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryTrackingCategories.php">includes/Api/ApiQueryTrackingCategories.php</a>
 */
public class QueryTrackingcategories
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryTrackingcategories create() {
		return new QueryTrackingcategories();
	}

	private QueryTrackingcategories() {}

	private @Nullable Integer limit;
	private @Nullable Long max;
	private @Nullable Long min;
	private @Nullable List<QueryTrackingcategoriesProp> prop;
	private @Nullable List<String> trackingcatname;
	private @Nullable Integer limitOverride;

	/** How many tracking categories to return. */
	public QueryTrackingcategories limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many tracking categories to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only return existing tracking categories with at most this many members. */
	public QueryTrackingcategories max(Long max) {
		this.max = max;
		return this;
	}

	/** Only return existing tracking categories with at most this many members. */
	public @Nullable Long getMax() {
		return this.max;
	}

	/** Only return existing tracking categories with at least this many members. */
	public QueryTrackingcategories min(Long min) {
		this.min = min;
		return this;
	}

	/** Only return existing tracking categories with at least this many members. */
	public @Nullable Long getMin() {
		return this.min;
	}

	/** Which properties to get: */
	public QueryTrackingcategories prop(QueryTrackingcategoriesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryTrackingcategories prop(QueryTrackingcategoriesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryTrackingcategoriesProp> getProp() {
		return this.prop;
	}

	/**
	 * Search for all existing tracking category titles that match the provided tracking category
	 * name (as defined by "message name" on [[Special:TrackingCategories]].)
	 */
	public QueryTrackingcategories trackingcatname(String trackingcatname) {
		this.trackingcatname = List.of(trackingcatname);
		return this;
	}

	/**
	 * Search for all existing tracking category titles that match the provided tracking category
	 * name (as defined by "message name" on [[Special:TrackingCategories]].)
	 */
	public QueryTrackingcategories trackingcatname(String... trackingcatname) {
		this.trackingcatname = List.of(trackingcatname);
		return this;
	}

	/**
	 * Search for all existing tracking category titles that match the provided tracking category
	 * name (as defined by "message name" on [[Special:TrackingCategories]].)
	 */
	public @Nullable List<String> getTrackingcatname() {
		return this.trackingcatname;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "tccontinue";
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
		var value = response.path("trackingcategories");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryTrackingcategories(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("tclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_max = max;
			if (__value_max != null) {
				sb.append("tcmax").append("=").append(__value_max.toString());
				sb.append(", ");
			}
		}
		{
			var __value_min = min;
			if (__value_min != null) {
				sb.append("tcmin").append("=").append(__value_min.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("tcprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_trackingcatname = trackingcatname;
			if (__value_trackingcatname != null) {
				sb.append("tctrackingcatname")
						.append("=")
						.append(
								__value_trackingcatname.stream()
										.map(v -> v)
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
			ctx.addParameter("tclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("tclimit", "max");
		}
		{
			var __value_max = max;
			if (__value_max != null) {
				ctx.addParameter("tcmax", __value_max.toString());
			}
		}
		{
			var __value_min = min;
			if (__value_min != null) {
				ctx.addParameter("tcmin", __value_min.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"tcprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_trackingcatname = trackingcatname;
			if (__value_trackingcatname != null) {
				ctx.addParameter(
						"tctrackingcatname",
						__value_trackingcatname.stream()
								.map(v -> v)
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
			c.accept(QueryTrackingcategories.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryTrackingcategories.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

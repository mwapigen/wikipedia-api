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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllcategoriesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllcategoriesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Enumerate all categories.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allcategories">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allcategories</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllCategories.php">includes/Api/ApiQueryAllCategories.php</a>
 */
public class QueryAllcategories
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryAllcategories create() {
		return new QueryAllcategories();
	}

	private QueryAllcategories() {}

	private @Nullable QueryAllcategoriesDir dir;
	private @Nullable String from;
	private @Nullable Integer limit;
	private @Nullable Long max;
	private @Nullable Long min;
	private @Nullable String prefix;
	private @Nullable List<QueryAllcategoriesProp> prop;
	private @Nullable String to;
	private @Nullable Integer limitOverride;

	/** Direction to sort in. */
	public QueryAllcategories dir(QueryAllcategoriesDir dir) {
		this.dir = dir;
		return this;
	}

	/** Direction to sort in. */
	public @Nullable QueryAllcategoriesDir getDir() {
		return this.dir;
	}

	/** The category to start enumerating from. */
	public QueryAllcategories from(String from) {
		this.from = from;
		return this;
	}

	/** The category to start enumerating from. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/** How many categories to return. */
	public QueryAllcategories limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many categories to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only return categories with at most this many members. */
	public QueryAllcategories max(Long max) {
		this.max = max;
		return this;
	}

	/** Only return categories with at most this many members. */
	public @Nullable Long getMax() {
		return this.max;
	}

	/** Only return categories with at least this many members. */
	public QueryAllcategories min(Long min) {
		this.min = min;
		return this;
	}

	/** Only return categories with at least this many members. */
	public @Nullable Long getMin() {
		return this.min;
	}

	/** Search for all category titles that begin with this value. */
	public QueryAllcategories prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all category titles that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which properties to get: */
	public QueryAllcategories prop(QueryAllcategoriesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryAllcategories prop(QueryAllcategoriesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryAllcategoriesProp> getProp() {
		return this.prop;
	}

	/** The category to stop enumerating at. */
	public QueryAllcategories to(String to) {
		this.to = to;
		return this;
	}

	/** The category to stop enumerating at. */
	public @Nullable String getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "accontinue";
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
		var value = response.path("allcategories");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllcategories(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("acdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("acfrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("aclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_max = max;
			if (__value_max != null) {
				sb.append("acmax").append("=").append(__value_max.toString());
				sb.append(", ");
			}
		}
		{
			var __value_min = min;
			if (__value_min != null) {
				sb.append("acmin").append("=").append(__value_min.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("acprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("acprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("acto").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("acdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("acfrom", __value_from);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("aclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("aclimit", "max");
		}
		{
			var __value_max = max;
			if (__value_max != null) {
				ctx.addParameter("acmax", __value_max.toString());
			}
		}
		{
			var __value_min = min;
			if (__value_min != null) {
				ctx.addParameter("acmin", __value_min.toString());
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("acprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"acprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("acto", __value_to);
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
			c.accept(QueryAllcategories.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllcategories.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

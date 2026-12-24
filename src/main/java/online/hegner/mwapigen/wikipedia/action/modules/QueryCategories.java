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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategoriesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategoriesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategoriesShow;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all categories the pages belong to.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Categories">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Categories</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryCategories.php">includes/Api/ApiQueryCategories.php</a>
 */
public class QueryCategories
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryPropModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryCategories create() {
		return new QueryCategories();
	}

	private QueryCategories() {}

	private @Nullable List<String> categories;
	private @Nullable QueryCategoriesDir dir;
	private @Nullable Integer limit;
	private @Nullable List<QueryCategoriesProp> prop;
	private @Nullable List<QueryCategoriesShow> show;
	private @Nullable Integer limitOverride;

	/**
	 * Only list these categories. Useful for checking whether a certain page is in a certain
	 * category.
	 */
	public QueryCategories categories(String categories) {
		this.categories = List.of(categories);
		return this;
	}

	/**
	 * Only list these categories. Useful for checking whether a certain page is in a certain
	 * category.
	 */
	public QueryCategories categories(String... categories) {
		this.categories = List.of(categories);
		return this;
	}

	/**
	 * Only list these categories. Useful for checking whether a certain page is in a certain
	 * category.
	 */
	public @Nullable List<String> getCategories() {
		return this.categories;
	}

	/** The direction in which to list. */
	public QueryCategories dir(QueryCategoriesDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryCategoriesDir getDir() {
		return this.dir;
	}

	/** How many categories to return. */
	public QueryCategories limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many categories to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which additional properties to get for each category: */
	public QueryCategories prop(QueryCategoriesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get for each category: */
	public QueryCategories prop(QueryCategoriesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get for each category: */
	public @Nullable List<QueryCategoriesProp> getProp() {
		return this.prop;
	}

	/** Which kind of categories to show. */
	public QueryCategories show(QueryCategoriesShow show) {
		this.show = List.of(show);
		return this;
	}

	/** Which kind of categories to show. */
	public QueryCategories show(QueryCategoriesShow... show) {
		this.show = List.of(show);
		return this;
	}

	/** Which kind of categories to show. */
	public @Nullable List<QueryCategoriesShow> getShow() {
		return this.show;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "clcontinue";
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
			var value = page.path("categories");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCategories(");
		{
			var __value_categories = categories;
			if (__value_categories != null) {
				sb.append("clcategories")
						.append("=")
						.append(
								__value_categories.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("cldir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("cllimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("clprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				sb.append("clshow")
						.append("=")
						.append(
								__value_show.stream()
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
			var __value_categories = categories;
			if (__value_categories != null) {
				ctx.addParameter(
						"clcategories",
						__value_categories.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("cldir", __value_dir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("cllimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("cllimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"clprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				ctx.addParameter(
						"clshow",
						__value_show.stream()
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
			c.accept(QueryCategories.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCategories.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

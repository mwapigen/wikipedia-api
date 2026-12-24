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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCommunityrequestsWishesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCommunityrequestsWishesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCommunityrequestsWishesSort;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCommunityrequestsWishesStatuses;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCommunityrequestsWishesTags;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Get a list of wishes from the Community Wishlist. */
public class QueryCommunityrequestsWishes
		implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryCommunityrequestsWishes create() {
		return new QueryCommunityrequestsWishes();
	}

	private QueryCommunityrequestsWishes() {}

	private @Nullable Boolean count;
	private @Nullable QueryCommunityrequestsWishesDir dir;
	private @Nullable Instant end;
	private @Nullable List<String> focusareas;
	private @Nullable String lang;
	private @Nullable Integer limit;
	private @Nullable List<QueryCommunityrequestsWishesProp> prop;
	private @Nullable QueryCommunityrequestsWishesSort sort;
	private @Nullable Instant start;
	private @Nullable List<QueryCommunityrequestsWishesStatuses> statuses;
	private @Nullable List<QueryCommunityrequestsWishesTags> tags;
	private @Nullable Integer limitOverride;

	/** Include a count of the total number of wishes in the response. */
	public QueryCommunityrequestsWishes count(Boolean count) {
		this.count = count;
		return this;
	}

	/** Include a count of the total number of wishes in the response. */
	public @Nullable Boolean getCount() {
		return this.count;
	}

	/** The direction to sort by. */
	public QueryCommunityrequestsWishes dir(QueryCommunityrequestsWishesDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction to sort by. */
	public @Nullable QueryCommunityrequestsWishesDir getDir() {
		return this.dir;
	}

	/** Only return wishes created on or before this timestamp. */
	public QueryCommunityrequestsWishes end(Instant end) {
		this.end = end;
		return this;
	}

	/** Only return wishes created on or before this timestamp. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/**
	 * Limit results to only those wishes in one of these focus areas, identified by wikitext value
	 * (i.e. 'FAx' where x is an integer) or the special value 'unassigned' for wishes with no focus
	 * area set.
	 */
	public QueryCommunityrequestsWishes focusareas(String focusareas) {
		this.focusareas = List.of(focusareas);
		return this;
	}

	/**
	 * Limit results to only those wishes in one of these focus areas, identified by wikitext value
	 * (i.e. 'FAx' where x is an integer) or the special value 'unassigned' for wishes with no focus
	 * area set.
	 */
	public QueryCommunityrequestsWishes focusareas(String... focusareas) {
		this.focusareas = List.of(focusareas);
		return this;
	}

	/**
	 * Limit results to only those wishes in one of these focus areas, identified by wikitext value
	 * (i.e. 'FAx' where x is an integer) or the special value 'unassigned' for wishes with no focus
	 * area set.
	 */
	public @Nullable List<String> getFocusareas() {
		return this.focusareas;
	}

	/** The language code to filter wishes by. */
	public QueryCommunityrequestsWishes lang(String lang) {
		this.lang = lang;
		return this;
	}

	/** The language code to filter wishes by. */
	public @Nullable String getLang() {
		return this.lang;
	}

	/** The maximum number of wishes to return. */
	public QueryCommunityrequestsWishes limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of wishes to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** The wish properties to get. */
	public QueryCommunityrequestsWishes prop(QueryCommunityrequestsWishesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** The wish properties to get. */
	public QueryCommunityrequestsWishes prop(QueryCommunityrequestsWishesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** The wish properties to get. */
	public @Nullable List<QueryCommunityrequestsWishesProp> getProp() {
		return this.prop;
	}

	/** The wish property to sort by. */
	public QueryCommunityrequestsWishes sort(QueryCommunityrequestsWishesSort sort) {
		this.sort = sort;
		return this;
	}

	/** The wish property to sort by. */
	public @Nullable QueryCommunityrequestsWishesSort getSort() {
		return this.sort;
	}

	/** Only return wishes created on or after this timestamp. */
	public QueryCommunityrequestsWishes start(Instant start) {
		this.start = start;
		return this;
	}

	/** Only return wishes created on or after this timestamp. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Limit results to only those wishes with one of these statuses. */
	public QueryCommunityrequestsWishes statuses(QueryCommunityrequestsWishesStatuses statuses) {
		this.statuses = List.of(statuses);
		return this;
	}

	/** Limit results to only those wishes with one of these statuses. */
	public QueryCommunityrequestsWishes statuses(QueryCommunityrequestsWishesStatuses... statuses) {
		this.statuses = List.of(statuses);
		return this;
	}

	/** Limit results to only those wishes with one of these statuses. */
	public @Nullable List<QueryCommunityrequestsWishesStatuses> getStatuses() {
		return this.statuses;
	}

	/** Limit results to wishes with at least one of the specified tags. */
	public QueryCommunityrequestsWishes tags(QueryCommunityrequestsWishesTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Limit results to wishes with at least one of the specified tags. */
	public QueryCommunityrequestsWishes tags(QueryCommunityrequestsWishesTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Limit results to wishes with at least one of the specified tags. */
	public @Nullable List<QueryCommunityrequestsWishesTags> getTags() {
		return this.tags;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.META, Site.MWORG);
	}

	@Override
	public String continuationKey() {
		return "crwcontinue";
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
		var value = response.path("communityrequests-wishes");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCommunityrequestsWishes(");
		{
			var __value_count = count;
			if (__value_count != null) {
				sb.append("crwcount").append("=").append(__value_count.toString());
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("crwdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("crwend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_focusareas = focusareas;
			if (__value_focusareas != null) {
				sb.append("crwfocusareas")
						.append("=")
						.append(
								__value_focusareas.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				sb.append("crwlang").append("=").append(__value_lang);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("crwlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("crwprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				sb.append("crwsort").append("=").append(__value_sort.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("crwstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_statuses = statuses;
			if (__value_statuses != null) {
				sb.append("crwstatuses")
						.append("=")
						.append(
								__value_statuses.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("crwtags")
						.append("=")
						.append(
								__value_tags.stream()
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
			var __value_count = count;
			if (__value_count != null) {
				ctx.addParameter("crwcount", __value_count.toString());
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("crwdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"crwend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_focusareas = focusareas;
			if (__value_focusareas != null) {
				ctx.addParameter(
						"crwfocusareas",
						__value_focusareas.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				ctx.addParameter("crwlang", __value_lang);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("crwlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("crwlimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"crwprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				ctx.addParameter("crwsort", __value_sort.getJsonValue());
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"crwstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_statuses = statuses;
			if (__value_statuses != null) {
				ctx.addParameter(
						"crwstatuses",
						__value_statuses.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"crwtags",
						__value_tags.stream()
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
			c.accept(QueryCommunityrequestsWishes.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCommunityrequestsWishes.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

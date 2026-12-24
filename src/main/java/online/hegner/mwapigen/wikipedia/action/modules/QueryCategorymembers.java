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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategorymembersDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategorymembersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategorymembersSort;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCategorymembersType;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all pages in a given category.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Categorymembers">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Categorymembers</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryCategoryMembers.php">includes/Api/ApiQueryCategoryMembers.php</a>
 */
public class QueryCategorymembers
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param title Which category to enumerate (required). Must include the
	 *	 <kbd>{{ns:category}}:</kbd> prefix. Cannot be used together with <var>cmpageid</var>.
	 */
	public static QueryCategorymembers create(@NonNull MWRef title) {
		return new QueryCategorymembers(title);
	}

	private QueryCategorymembers(@NonNull MWRef title) {
		this.title = title;
	}

	private @Nullable QueryCategorymembersDir dir;
	private @Nullable Instant end;
	private @Nullable String endhexsortkey;
	private @Nullable String endsortkeyprefix;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryCategorymembersProp> prop;
	private @Nullable QueryCategorymembersSort sort;
	private @Nullable Instant start;
	private @Nullable String starthexsortkey;
	private @Nullable String startsortkeyprefix;
	private @Nullable List<QueryCategorymembersType> type;
	private @Nullable Integer limitOverride;
	private MWRef title;

	/** In which direction to sort. */
	public QueryCategorymembers dir(QueryCategorymembersDir dir) {
		this.dir = dir;
		return this;
	}

	/** In which direction to sort. */
	public @Nullable QueryCategorymembersDir getDir() {
		return this.dir;
	}

	/** Timestamp to end listing at. Can only be used with <kbd>cmsort=timestamp</kbd>. */
	public QueryCategorymembers end(Instant end) {
		this.end = end;
		return this;
	}

	/** Timestamp to end listing at. Can only be used with <kbd>cmsort=timestamp</kbd>. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/**
	 * Sortkey to end listing at, as returned by <kbd>cmprop=sortkey</kbd>. Can only be used with
	 * <kbd>cmsort=sortkey</kbd>.
	 */
	public QueryCategorymembers endhexsortkey(String endhexsortkey) {
		this.endhexsortkey = endhexsortkey;
		return this;
	}

	/**
	 * Sortkey to end listing at, as returned by <kbd>cmprop=sortkey</kbd>. Can only be used with
	 * <kbd>cmsort=sortkey</kbd>.
	 */
	public @Nullable String getEndhexsortkey() {
		return this.endhexsortkey;
	}

	/**
	 * Sortkey prefix to end listing <strong>before</strong> (not <strong>at</strong>; if this value
	 * occurs it will not be included!). Can only be used with cmsort=sortkey. Overrides
	 * cmendhexsortkey.
	 */
	public QueryCategorymembers endsortkeyprefix(String endsortkeyprefix) {
		this.endsortkeyprefix = endsortkeyprefix;
		return this;
	}

	/**
	 * Sortkey prefix to end listing <strong>before</strong> (not <strong>at</strong>; if this value
	 * occurs it will not be included!). Can only be used with cmsort=sortkey. Overrides
	 * cmendhexsortkey.
	 */
	public @Nullable String getEndsortkeyprefix() {
		return this.endsortkeyprefix;
	}

	/** The maximum number of pages to return. */
	public QueryCategorymembers limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/**
	 * Only include pages in these namespaces. Note that <kbd>cmtype=subcat</kbd> or
	 * <kbd>cmtype=file</kbd> may be used instead of <kbd>cmnamespace=14</kbd> or <kbd>6</kbd>.
	 */
	public QueryCategorymembers namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/**
	 * Only include pages in these namespaces. Note that <kbd>cmtype=subcat</kbd> or
	 * <kbd>cmtype=file</kbd> may be used instead of <kbd>cmnamespace=14</kbd> or <kbd>6</kbd>.
	 */
	public QueryCategorymembers namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/**
	 * Only include pages in these namespaces. Note that <kbd>cmtype=subcat</kbd> or
	 * <kbd>cmtype=file</kbd> may be used instead of <kbd>cmnamespace=14</kbd> or <kbd>6</kbd>.
	 */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Which pieces of information to include: */
	public QueryCategorymembers prop(QueryCategorymembersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryCategorymembers prop(QueryCategorymembersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryCategorymembersProp> getProp() {
		return this.prop;
	}

	/** Property to sort by. */
	public QueryCategorymembers sort(QueryCategorymembersSort sort) {
		this.sort = sort;
		return this;
	}

	/** Property to sort by. */
	public @Nullable QueryCategorymembersSort getSort() {
		return this.sort;
	}

	/** Timestamp to start listing from. Can only be used with <kbd>cmsort=timestamp</kbd>. */
	public QueryCategorymembers start(Instant start) {
		this.start = start;
		return this;
	}

	/** Timestamp to start listing from. Can only be used with <kbd>cmsort=timestamp</kbd>. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/**
	 * Sortkey to start listing from, as returned by <kbd>cmprop=sortkey</kbd>. Can only be used
	 * with <kbd>cmsort=sortkey</kbd>.
	 */
	public QueryCategorymembers starthexsortkey(String starthexsortkey) {
		this.starthexsortkey = starthexsortkey;
		return this;
	}

	/**
	 * Sortkey to start listing from, as returned by <kbd>cmprop=sortkey</kbd>. Can only be used
	 * with <kbd>cmsort=sortkey</kbd>.
	 */
	public @Nullable String getStarthexsortkey() {
		return this.starthexsortkey;
	}

	/**
	 * Sortkey prefix to start listing from. Can only be used with <kbd>cmsort=sortkey</kbd>.
	 * Overrides <var>cmstarthexsortkey</var>.
	 */
	public QueryCategorymembers startsortkeyprefix(String startsortkeyprefix) {
		this.startsortkeyprefix = startsortkeyprefix;
		return this;
	}

	/**
	 * Sortkey prefix to start listing from. Can only be used with <kbd>cmsort=sortkey</kbd>.
	 * Overrides <var>cmstarthexsortkey</var>.
	 */
	public @Nullable String getStartsortkeyprefix() {
		return this.startsortkeyprefix;
	}

	/**
	 * Which type of category members to include. Ignored when <kbd>cmsort=timestamp</kbd> is set.
	 */
	public QueryCategorymembers type(QueryCategorymembersType type) {
		this.type = List.of(type);
		return this;
	}

	/**
	 * Which type of category members to include. Ignored when <kbd>cmsort=timestamp</kbd> is set.
	 */
	public QueryCategorymembers type(QueryCategorymembersType... type) {
		this.type = List.of(type);
		return this;
	}

	/**
	 * Which type of category members to include. Ignored when <kbd>cmsort=timestamp</kbd> is set.
	 */
	public @Nullable List<QueryCategorymembersType> getType() {
		return this.type;
	}

	public MWRef getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "cmcontinue";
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
		var value = response.path("categorymembers");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCategorymembers(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("cmdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("cmend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_endhexsortkey = endhexsortkey;
			if (__value_endhexsortkey != null) {
				sb.append("cmendhexsortkey").append("=").append(__value_endhexsortkey);
				sb.append(", ");
			}
		}
		{
			var __value_endsortkeyprefix = endsortkeyprefix;
			if (__value_endsortkeyprefix != null) {
				sb.append("cmendsortkeyprefix").append("=").append(__value_endsortkeyprefix);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("cmlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("cmnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("cmprop")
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
				sb.append("cmsort").append("=").append(__value_sort.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("cmstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_starthexsortkey = starthexsortkey;
			if (__value_starthexsortkey != null) {
				sb.append("cmstarthexsortkey").append("=").append(__value_starthexsortkey);
				sb.append(", ");
			}
		}
		{
			var __value_startsortkeyprefix = startsortkeyprefix;
			if (__value_startsortkeyprefix != null) {
				sb.append("cmstartsortkeyprefix").append("=").append(__value_startsortkeyprefix);
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("cmtype")
						.append("=")
						.append(
								__value_type.stream()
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
			var __page_title = title;
			if (__page_title != null) {
				var ref = __page_title;
				if (ref instanceof PageId pageId) {
					ctx.addParameter("cmpageid", pageId.getId());
				} else {
					ctx.addParameter("cmtitle", ref.toMWTitle(ctx.api()).toFullTitle());
				}
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("cmdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"cmend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_endhexsortkey = endhexsortkey;
			if (__value_endhexsortkey != null) {
				ctx.addParameter("cmendhexsortkey", __value_endhexsortkey);
			}
		}
		{
			var __value_endsortkeyprefix = endsortkeyprefix;
			if (__value_endsortkeyprefix != null) {
				ctx.addParameter("cmendsortkeyprefix", __value_endsortkeyprefix);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("cmlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("cmlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"cmnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"cmprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				ctx.addParameter("cmsort", __value_sort.getJsonValue());
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"cmstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_starthexsortkey = starthexsortkey;
			if (__value_starthexsortkey != null) {
				ctx.addParameter("cmstarthexsortkey", __value_starthexsortkey);
			}
		}
		{
			var __value_startsortkeyprefix = startsortkeyprefix;
			if (__value_startsortkeyprefix != null) {
				ctx.addParameter("cmstartsortkeyprefix", __value_startsortkeyprefix);
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter(
						"cmtype",
						__value_type.stream()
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
			c.accept(QueryCategorymembers.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCategorymembers.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

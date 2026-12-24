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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRecentchangesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRecentchangesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRecentchangesShow;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRecentchangesSlot;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRecentchangesType;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Enumerate recent changes.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Recentchanges">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Recentchanges</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryRecentChanges.php">includes/Api/ApiQueryRecentChanges.php</a>
 */
public class QueryRecentchanges
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryRecentchanges create() {
		return new QueryRecentchanges();
	}

	private QueryRecentchanges() {}

	private @Nullable QueryRecentchangesDir dir;
	private @Nullable Instant end;
	private @Nullable String excludeuser;
	private @Nullable Boolean generaterevisions;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryRecentchangesProp> prop;
	private @Nullable List<QueryRecentchangesShow> show;
	private @Nullable QueryRecentchangesSlot slot;
	private @Nullable Instant start;
	private @Nullable String tag;
	private @Nullable String title;
	private @Nullable Boolean toponly;
	private @Nullable List<QueryRecentchangesType> type;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	public QueryRecentchanges dir(QueryRecentchangesDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryRecentchangesDir getDir() {
		return this.dir;
	}

	/** The timestamp to end enumerating. */
	public QueryRecentchanges end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to end enumerating. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Don't list changes by this user. */
	public QueryRecentchanges excludeuser(String excludeuser) {
		this.excludeuser = excludeuser;
		return this;
	}

	/** Don't list changes by this user. */
	public @Nullable String getExcludeuser() {
		return this.excludeuser;
	}

	/**
	 * When being used as a generator, generate revision IDs rather than titles. Recent change
	 * entries without associated revision IDs (e.g. most log entries) will generate nothing.
	 */
	public QueryRecentchanges generaterevisions(Boolean generaterevisions) {
		this.generaterevisions = generaterevisions;
		return this;
	}

	/**
	 * When being used as a generator, generate revision IDs rather than titles. Recent change
	 * entries without associated revision IDs (e.g. most log entries) will generate nothing.
	 */
	public @Nullable Boolean getGeneraterevisions() {
		return this.generaterevisions;
	}

	/** How many total changes to return. */
	public QueryRecentchanges limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total changes to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Filter changes to only these namespaces. */
	public QueryRecentchanges namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Filter changes to only these namespaces. */
	public QueryRecentchanges namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Filter changes to only these namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Include additional pieces of information: */
	public QueryRecentchanges prop(QueryRecentchangesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Include additional pieces of information: */
	public QueryRecentchanges prop(QueryRecentchangesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Include additional pieces of information: */
	public @Nullable List<QueryRecentchangesProp> getProp() {
		return this.prop;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only minor edits done by
	 * logged-in users, set rcshow=minor|!anon.
	 */
	public QueryRecentchanges show(QueryRecentchangesShow show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only minor edits done by
	 * logged-in users, set rcshow=minor|!anon.
	 */
	public QueryRecentchanges show(QueryRecentchangesShow... show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only minor edits done by
	 * logged-in users, set rcshow=minor|!anon.
	 */
	public @Nullable List<QueryRecentchangesShow> getShow() {
		return this.show;
	}

	/** Only list changes that touch the named slot. */
	public QueryRecentchanges slot(QueryRecentchangesSlot slot) {
		this.slot = slot;
		return this;
	}

	/** Only list changes that touch the named slot. */
	public @Nullable QueryRecentchangesSlot getSlot() {
		return this.slot;
	}

	/** The timestamp to start enumerating from. */
	public QueryRecentchanges start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list changes tagged with this tag. */
	public QueryRecentchanges tag(String tag) {
		this.tag = tag;
		return this;
	}

	/** Only list changes tagged with this tag. */
	public @Nullable String getTag() {
		return this.tag;
	}

	/** Filter entries to those related to a page. */
	public QueryRecentchanges title(String title) {
		this.title = title;
		return this;
	}

	/** Filter entries to those related to a page. */
	public @Nullable String getTitle() {
		return this.title;
	}

	/** Only list changes which are the latest revision. */
	public QueryRecentchanges toponly(Boolean toponly) {
		this.toponly = toponly;
		return this;
	}

	/** Only list changes which are the latest revision. */
	public @Nullable Boolean getToponly() {
		return this.toponly;
	}

	/** Which types of changes to show. */
	public QueryRecentchanges type(QueryRecentchangesType type) {
		this.type = List.of(type);
		return this;
	}

	/** Which types of changes to show. */
	public QueryRecentchanges type(QueryRecentchangesType... type) {
		this.type = List.of(type);
		return this;
	}

	/** Which types of changes to show. */
	public @Nullable List<QueryRecentchangesType> getType() {
		return this.type;
	}

	/** Only list changes by this user. */
	public QueryRecentchanges user(String user) {
		this.user = user;
		return this;
	}

	/** Only list changes by this user. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "rccontinue";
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
		var value = response.path("recentchanges");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryRecentchanges(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("rcdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("rcend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				sb.append("rcexcludeuser").append("=").append(__value_excludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_generaterevisions = generaterevisions;
			if (__value_generaterevisions != null) {
				sb.append("rcgeneraterevisions")
						.append("=")
						.append(__value_generaterevisions.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("rclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("rcnamespace")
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
				sb.append("rcprop")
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
				sb.append("rcshow")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_slot = slot;
			if (__value_slot != null) {
				sb.append("rcslot").append("=").append(__value_slot.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("rcstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				sb.append("rctag").append("=").append(__value_tag);
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("rctitle").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_toponly = toponly;
			if (__value_toponly != null) {
				sb.append("rctoponly").append("=").append(__value_toponly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("rctype")
						.append("=")
						.append(
								__value_type.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("rcuser").append("=").append(__value_user);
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
				ctx.addParameter("rcdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"rcend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				ctx.addParameter("rcexcludeuser", __value_excludeuser);
			}
		}
		{
			var __value_generaterevisions = generaterevisions;
			if (__value_generaterevisions != null) {
				ctx.addParameter("rcgeneraterevisions", __value_generaterevisions.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("rclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("rclimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"rcnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("rcprop", __supported);
				});
				ctx.addParameter(
						"rcprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				__value_show.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("rcshow", __supported);
				});
				ctx.addParameter(
						"rcshow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_slot = slot;
			if (__value_slot != null) {
				var __supported = __value_slot.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("rcslot", __supported);
				ctx.addParameter("rcslot", __value_slot.getJsonValue());
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"rcstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("rctag", __value_tag);
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("rctitle", __value_title);
			}
		}
		{
			var __value_toponly = toponly;
			if (__value_toponly != null) {
				ctx.addParameter("rctoponly", __value_toponly.toString());
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter(
						"rctype",
						__value_type.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("rcuser", __value_user);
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
			c.accept(QueryRecentchanges.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryRecentchanges.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

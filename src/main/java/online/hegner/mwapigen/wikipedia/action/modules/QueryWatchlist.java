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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistShow;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistType;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Get recent changes to pages in the current user's watchlist.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watchlist">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watchlist</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryWatchlist.php">includes/Api/ApiQueryWatchlist.php</a>
 */
public class QueryWatchlist
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryWatchlist create() {
		return new QueryWatchlist();
	}

	private QueryWatchlist() {}

	private @Nullable Boolean allrev;
	private @Nullable QueryWatchlistDir dir;
	private @Nullable Instant end;
	private @Nullable String excludeuser;
	private @Nullable List<Long> labels;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable String owner;
	private @Nullable List<QueryWatchlistProp> prop;
	private @Nullable List<QueryWatchlistShow> show;
	private @Nullable Instant start;
	private @Nullable String token;
	private @Nullable List<QueryWatchlistType> type;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	/** Include multiple revisions of the same page within given timeframe. */
	public QueryWatchlist allrev(Boolean allrev) {
		this.allrev = allrev;
		return this;
	}

	/** Include multiple revisions of the same page within given timeframe. */
	public @Nullable Boolean getAllrev() {
		return this.allrev;
	}

	public QueryWatchlist dir(QueryWatchlistDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryWatchlistDir getDir() {
		return this.dir;
	}

	/** The timestamp to end enumerating. */
	public QueryWatchlist end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to end enumerating. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Don't list changes by this user. */
	public QueryWatchlist excludeuser(String excludeuser) {
		this.excludeuser = excludeuser;
		return this;
	}

	/** Don't list changes by this user. */
	public @Nullable String getExcludeuser() {
		return this.excludeuser;
	}

	/** Only list changes with these watchlist label IDs. */
	public QueryWatchlist labels(Long labels) {
		this.labels = List.of(labels);
		return this;
	}

	/** Only list changes with these watchlist label IDs. */
	public QueryWatchlist labels(Long... labels) {
		this.labels = List.of(labels);
		return this;
	}

	/** Only list changes with these watchlist label IDs. */
	public @Nullable List<Long> getLabels() {
		return this.labels;
	}

	/** How many total results to return per request. */
	public QueryWatchlist limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total results to return per request. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Filter changes to only the given namespaces. */
	public QueryWatchlist namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Filter changes to only the given namespaces. */
	public QueryWatchlist namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Filter changes to only the given namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Used along with wltoken to access a different user's watchlist. */
	public QueryWatchlist owner(String owner) {
		this.owner = owner;
		return this;
	}

	/** Used along with wltoken to access a different user's watchlist. */
	public @Nullable String getOwner() {
		return this.owner;
	}

	/** Which additional properties to get: */
	public QueryWatchlist prop(QueryWatchlistProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get: */
	public QueryWatchlist prop(QueryWatchlistProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get: */
	public @Nullable List<QueryWatchlistProp> getProp() {
		return this.prop;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only minor edits done by
	 * logged-in users, set wlshow=minor|!anon.
	 */
	public QueryWatchlist show(QueryWatchlistShow show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only minor edits done by
	 * logged-in users, set wlshow=minor|!anon.
	 */
	public QueryWatchlist show(QueryWatchlistShow... show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only minor edits done by
	 * logged-in users, set wlshow=minor|!anon.
	 */
	public @Nullable List<QueryWatchlistShow> getShow() {
		return this.show;
	}

	/** The timestamp to start enumerating from. */
	public QueryWatchlist start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/**
	 * A security token (available in the user's
	 * [[Special:Preferences#mw-prefsection-watchlist|preferences]]) to allow access to another
	 * user's watchlist.
	 */
	public QueryWatchlist token(String token) {
		this.token = token;
		return this;
	}

	/**
	 * A security token (available in the user's
	 * [[Special:Preferences#mw-prefsection-watchlist|preferences]]) to allow access to another
	 * user's watchlist.
	 */
	public @Nullable String getToken() {
		return this.token;
	}

	/** Which types of changes to show: */
	public QueryWatchlist type(QueryWatchlistType type) {
		this.type = List.of(type);
		return this;
	}

	/** Which types of changes to show: */
	public QueryWatchlist type(QueryWatchlistType... type) {
		this.type = List.of(type);
		return this;
	}

	/** Which types of changes to show: */
	public @Nullable List<QueryWatchlistType> getType() {
		return this.type;
	}

	/** Only list changes by this user. */
	public QueryWatchlist user(String user) {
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
		return "wlcontinue";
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
		var value = response.path("watchlist");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWatchlist(");
		{
			var __value_allrev = allrev;
			if (__value_allrev != null) {
				sb.append("wlallrev").append("=").append(__value_allrev.toString());
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("wldir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("wlend")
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
				sb.append("wlexcludeuser").append("=").append(__value_excludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_labels = labels;
			if (__value_labels != null) {
				sb.append("wllabels")
						.append("=")
						.append(
								__value_labels.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("wllimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("wlnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_owner = owner;
			if (__value_owner != null) {
				sb.append("wlowner").append("=").append(__value_owner);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wlprop")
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
				sb.append("wlshow")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("wlstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("wltoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("wltype")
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
				sb.append("wluser").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_allrev = allrev;
			if (__value_allrev != null) {
				ctx.addParameter("wlallrev", __value_allrev.toString());
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("wldir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"wlend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				ctx.addParameter("wlexcludeuser", __value_excludeuser);
			}
		}
		{
			var __value_labels = labels;
			if (__value_labels != null) {
				ctx.addParameter(
						"wllabels",
						__value_labels.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("wllimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wllimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"wlnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_owner = owner;
			if (__value_owner != null) {
				ctx.addParameter("wlowner", __value_owner);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("wlprop", __supported);
				});
				ctx.addParameter(
						"wlprop",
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
					if (__supported != Site.SET_ALL) ctx.checkSupported("wlshow", __supported);
				});
				ctx.addParameter(
						"wlshow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"wlstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("wltoken", __value_token);
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter(
						"wltype",
						__value_type.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("wluser", __value_user);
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
			c.accept(QueryWatchlist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWatchlist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

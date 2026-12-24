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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistrawDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistrawProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWatchlistrawShow;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Get all pages on the current user's watchlist.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watchlistraw">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watchlistraw</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryWatchlistRaw.php">includes/Api/ApiQueryWatchlistRaw.php</a>
 */
public class QueryWatchlistraw
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryWatchlistraw create() {
		return new QueryWatchlistraw();
	}

	private QueryWatchlistraw() {}

	private @Nullable QueryWatchlistrawDir dir;
	private @Nullable String fromtitle;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable String owner;
	private @Nullable List<QueryWatchlistrawProp> prop;
	private @Nullable List<QueryWatchlistrawShow> show;
	private @Nullable String token;
	private @Nullable String totitle;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryWatchlistraw dir(QueryWatchlistrawDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryWatchlistrawDir getDir() {
		return this.dir;
	}

	/** Title (with namespace prefix) to begin enumerating from. */
	public QueryWatchlistraw fromtitle(String fromtitle) {
		this.fromtitle = fromtitle;
		return this;
	}

	/** Title (with namespace prefix) to begin enumerating from. */
	public @Nullable String getFromtitle() {
		return this.fromtitle;
	}

	/** How many total results to return per request. */
	public QueryWatchlistraw limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total results to return per request. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only list pages in the given namespaces. */
	public QueryWatchlistraw namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list pages in the given namespaces. */
	public QueryWatchlistraw namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list pages in the given namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Used along with wrtoken to access a different user's watchlist. */
	public QueryWatchlistraw owner(String owner) {
		this.owner = owner;
		return this;
	}

	/** Used along with wrtoken to access a different user's watchlist. */
	public @Nullable String getOwner() {
		return this.owner;
	}

	/** Which additional properties to get: */
	public QueryWatchlistraw prop(QueryWatchlistrawProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get: */
	public QueryWatchlistraw prop(QueryWatchlistrawProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get: */
	public @Nullable List<QueryWatchlistrawProp> getProp() {
		return this.prop;
	}

	/** Only list items that meet these criteria. */
	public QueryWatchlistraw show(QueryWatchlistrawShow show) {
		this.show = List.of(show);
		return this;
	}

	/** Only list items that meet these criteria. */
	public QueryWatchlistraw show(QueryWatchlistrawShow... show) {
		this.show = List.of(show);
		return this;
	}

	/** Only list items that meet these criteria. */
	public @Nullable List<QueryWatchlistrawShow> getShow() {
		return this.show;
	}

	/**
	 * A security token (available in the user's
	 * [[Special:Preferences#mw-prefsection-watchlist|preferences]]) to allow access to another
	 * user's watchlist.
	 */
	public QueryWatchlistraw token(String token) {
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

	/** Title (with namespace prefix) to stop enumerating at. */
	public QueryWatchlistraw totitle(String totitle) {
		this.totitle = totitle;
		return this;
	}

	/** Title (with namespace prefix) to stop enumerating at. */
	public @Nullable String getTotitle() {
		return this.totitle;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "wrcontinue";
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
		var value = response.path("watchlistraw");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWatchlistraw(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("wrdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_fromtitle = fromtitle;
			if (__value_fromtitle != null) {
				sb.append("wrfromtitle").append("=").append(__value_fromtitle);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("wrlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("wrnamespace")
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
				sb.append("wrowner").append("=").append(__value_owner);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wrprop")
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
				sb.append("wrshow")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("wrtoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_totitle = totitle;
			if (__value_totitle != null) {
				sb.append("wrtotitle").append("=").append(__value_totitle);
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
				ctx.addParameter("wrdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_fromtitle = fromtitle;
			if (__value_fromtitle != null) {
				ctx.addParameter("wrfromtitle", __value_fromtitle);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("wrlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wrlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"wrnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_owner = owner;
			if (__value_owner != null) {
				ctx.addParameter("wrowner", __value_owner);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"wrprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				ctx.addParameter(
						"wrshow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("wrtoken", __value_token);
			}
		}
		{
			var __value_totitle = totitle;
			if (__value_totitle != null) {
				ctx.addParameter("wrtotitle", __value_totitle);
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
			c.accept(QueryWatchlistraw.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWatchlistraw.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

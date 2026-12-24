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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUsercontribsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUsercontribsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUsercontribsShow;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Get all edits by a user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Usercontribs">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Usercontribs</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryUserContribs.php">includes/Api/ApiQueryUserContribs.php</a>
 */
public class QueryUsercontribs implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryUsercontribs create() {
		return new QueryUsercontribs();
	}

	private QueryUsercontribs() {}

	private @Nullable QueryUsercontribsDir dir;
	private @Nullable Instant end;
	private @Nullable String iprange;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryUsercontribsProp> prop;
	private @Nullable List<QueryUsercontribsShow> show;
	private @Nullable Instant start;
	private @Nullable String tag;
	private @Nullable List<String> user;
	private @Nullable List<Long> userids;
	private @Nullable String userprefix;
	private @Nullable Integer limitOverride;

	public QueryUsercontribs dir(QueryUsercontribsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryUsercontribsDir getDir() {
		return this.dir;
	}

	/** The end timestamp to return to, i.e. revisions after this timestamp. */
	public QueryUsercontribs end(Instant end) {
		this.end = end;
		return this;
	}

	/** The end timestamp to return to, i.e. revisions after this timestamp. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/**
	 * The CIDR range to retrieve contributions for. Cannot be used with <var>ucuser</var>,
	 * <var>ucuserprefix</var>, or <var>ucuserids</var>.
	 */
	public QueryUsercontribs iprange(String iprange) {
		this.iprange = iprange;
		return this;
	}

	/**
	 * The CIDR range to retrieve contributions for. Cannot be used with <var>ucuser</var>,
	 * <var>ucuserprefix</var>, or <var>ucuserids</var>.
	 */
	public @Nullable String getIprange() {
		return this.iprange;
	}

	/** The maximum number of contributions to return. */
	public QueryUsercontribs limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of contributions to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only list contributions in these namespaces. */
	public QueryUsercontribs namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list contributions in these namespaces. */
	public QueryUsercontribs namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list contributions in these namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Include additional pieces of information: */
	public QueryUsercontribs prop(QueryUsercontribsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Include additional pieces of information: */
	public QueryUsercontribs prop(QueryUsercontribsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Include additional pieces of information: */
	public @Nullable List<QueryUsercontribsProp> getProp() {
		return this.prop;
	}

	/**
	 * Show only items that meet these criteria, e.g. non minor edits only:
	 * <kbd>$2show=!minor</kbd>. If <kbd>$2show=patrolled</kbd> or <kbd>$2show=!patrolled</kbd> is
	 * set, revisions older than <var>[[mw:Special:MyLanguage/Manual:$wgRCMaxAge|$wgRCMaxAge]]</var>
	 * (uc {{PLURAL:uc|second|seconds}}) won't be shown.
	 */
	public QueryUsercontribs show(QueryUsercontribsShow show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria, e.g. non minor edits only:
	 * <kbd>$2show=!minor</kbd>. If <kbd>$2show=patrolled</kbd> or <kbd>$2show=!patrolled</kbd> is
	 * set, revisions older than <var>[[mw:Special:MyLanguage/Manual:$wgRCMaxAge|$wgRCMaxAge]]</var>
	 * (uc {{PLURAL:uc|second|seconds}}) won't be shown.
	 */
	public QueryUsercontribs show(QueryUsercontribsShow... show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria, e.g. non minor edits only:
	 * <kbd>$2show=!minor</kbd>. If <kbd>$2show=patrolled</kbd> or <kbd>$2show=!patrolled</kbd> is
	 * set, revisions older than <var>[[mw:Special:MyLanguage/Manual:$wgRCMaxAge|$wgRCMaxAge]]</var>
	 * (uc {{PLURAL:uc|second|seconds}}) won't be shown.
	 */
	public @Nullable List<QueryUsercontribsShow> getShow() {
		return this.show;
	}

	/** The start timestamp to return from, i.e. revisions before this timestamp. */
	public QueryUsercontribs start(Instant start) {
		this.start = start;
		return this;
	}

	/** The start timestamp to return from, i.e. revisions before this timestamp. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list revisions tagged with this tag. */
	public QueryUsercontribs tag(String tag) {
		this.tag = tag;
		return this;
	}

	/** Only list revisions tagged with this tag. */
	public @Nullable String getTag() {
		return this.tag;
	}

	/**
	 * The users to retrieve contributions for. Cannot be used with <var>ucuserids</var>,
	 * <var>ucuserprefix</var>, or <var>uciprange</var>.
	 */
	public QueryUsercontribs user(String user) {
		this.user = List.of(user);
		return this;
	}

	/**
	 * The users to retrieve contributions for. Cannot be used with <var>ucuserids</var>,
	 * <var>ucuserprefix</var>, or <var>uciprange</var>.
	 */
	public QueryUsercontribs user(String... user) {
		this.user = List.of(user);
		return this;
	}

	/**
	 * The users to retrieve contributions for. Cannot be used with <var>ucuserids</var>,
	 * <var>ucuserprefix</var>, or <var>uciprange</var>.
	 */
	public @Nullable List<String> getUser() {
		return this.user;
	}

	/**
	 * The user IDs to retrieve contributions for. Cannot be used with <var>ucuser</var>,
	 * <var>ucuserprefix</var>, or <var>uciprange</var>.
	 */
	public QueryUsercontribs userids(Long userids) {
		this.userids = List.of(userids);
		return this;
	}

	/**
	 * The user IDs to retrieve contributions for. Cannot be used with <var>ucuser</var>,
	 * <var>ucuserprefix</var>, or <var>uciprange</var>.
	 */
	public QueryUsercontribs userids(Long... userids) {
		this.userids = List.of(userids);
		return this;
	}

	/**
	 * The user IDs to retrieve contributions for. Cannot be used with <var>ucuser</var>,
	 * <var>ucuserprefix</var>, or <var>uciprange</var>.
	 */
	public @Nullable List<Long> getUserids() {
		return this.userids;
	}

	/**
	 * Retrieve contributions for all users whose names begin with this value. Cannot be used with
	 * <var>ucuser</var>, <var>ucuserids</var>, or <var>uciprange</var>.
	 */
	public QueryUsercontribs userprefix(String userprefix) {
		this.userprefix = userprefix;
		return this;
	}

	/**
	 * Retrieve contributions for all users whose names begin with this value. Cannot be used with
	 * <var>ucuser</var>, <var>ucuserids</var>, or <var>uciprange</var>.
	 */
	public @Nullable String getUserprefix() {
		return this.userprefix;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "uccontinue";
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
		var value = response.path("usercontribs");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryUsercontribs(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("ucdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("ucend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_iprange = iprange;
			if (__value_iprange != null) {
				sb.append("uciprange").append("=").append(__value_iprange);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("uclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("ucnamespace")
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
				sb.append("ucprop")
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
				sb.append("ucshow")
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
				sb.append("ucstart")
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
				sb.append("uctag").append("=").append(__value_tag);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("ucuser")
						.append("=")
						.append(__value_user.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_userids = userids;
			if (__value_userids != null) {
				sb.append("ucuserids")
						.append("=")
						.append(
								__value_userids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_userprefix = userprefix;
			if (__value_userprefix != null) {
				sb.append("ucuserprefix").append("=").append(__value_userprefix);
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
				ctx.addParameter("ucdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"ucend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_iprange = iprange;
			if (__value_iprange != null) {
				ctx.addParameter("uciprange", __value_iprange);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("uclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("uclimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"ucnamespace",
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
					if (__supported != Site.SET_ALL) ctx.checkSupported("ucprop", __supported);
				});
				ctx.addParameter(
						"ucprop",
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
					if (__supported != Site.SET_ALL) ctx.checkSupported("ucshow", __supported);
				});
				ctx.addParameter(
						"ucshow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"ucstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("uctag", __value_tag);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter(
						"ucuser",
						__value_user.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_userids = userids;
			if (__value_userids != null) {
				ctx.addParameter(
						"ucuserids",
						__value_userids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_userprefix = userprefix;
			if (__value_userprefix != null) {
				ctx.addParameter("ucuserprefix", __value_userprefix);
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
			c.accept(QueryUsercontribs.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryUsercontribs.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

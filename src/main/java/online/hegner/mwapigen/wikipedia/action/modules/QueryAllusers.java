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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllusersDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllusersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllusersRights;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Enumerate all registered users.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allusers">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allusers</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllUsers.php">includes/Api/ApiQueryAllUsers.php</a>
 */
public class QueryAllusers implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryAllusers create() {
		return new QueryAllusers();
	}

	private QueryAllusers() {}

	private @Nullable Boolean activeusers;
	private @Nullable String attachedwiki;
	private @Nullable QueryAllusersDir dir;
	private @Nullable List<UserGroup> excludegroup;
	private @Nullable Boolean excludenamed;
	private @Nullable Boolean excludetemp;
	private @Nullable List<UserGroup> group;
	private @Nullable Integer limit;
	private @Nullable String prefix;
	private @Nullable List<QueryAllusersProp> prop;
	private @Nullable List<QueryAllusersRights> rights;
	private @Nullable String to;
	private @Nullable Boolean witheditsonly;
	private @Nullable Integer limitOverride;

	/** Only list users active in the last au {{PLURAL:au|day|days}}. */
	public QueryAllusers activeusers(Boolean activeusers) {
		this.activeusers = activeusers;
		return this;
	}

	/** Only list users active in the last au {{PLURAL:au|day|days}}. */
	public @Nullable Boolean getActiveusers() {
		return this.activeusers;
	}

	/**
	 * With <kbd>auprop=centralids</kbd>, also indicate whether the user is attached with the wiki
	 * identified by this ID.
	 */
	public QueryAllusers attachedwiki(String attachedwiki) {
		this.attachedwiki = attachedwiki;
		return this;
	}

	/**
	 * With <kbd>auprop=centralids</kbd>, also indicate whether the user is attached with the wiki
	 * identified by this ID.
	 */
	public @Nullable String getAttachedwiki() {
		return this.attachedwiki;
	}

	/** Direction to sort in. */
	public QueryAllusers dir(QueryAllusersDir dir) {
		this.dir = dir;
		return this;
	}

	/** Direction to sort in. */
	public @Nullable QueryAllusersDir getDir() {
		return this.dir;
	}

	/** Exclude users in the given groups. */
	public QueryAllusers excludegroup(UserGroup excludegroup) {
		this.excludegroup = List.of(excludegroup);
		return this;
	}

	/** Exclude users in the given groups. */
	public QueryAllusers excludegroup(UserGroup... excludegroup) {
		this.excludegroup = List.of(excludegroup);
		return this;
	}

	/** Exclude users in the given groups. */
	public @Nullable List<UserGroup> getExcludegroup() {
		return this.excludegroup;
	}

	/** Exclude users of named accounts. */
	public QueryAllusers excludenamed(Boolean excludenamed) {
		this.excludenamed = excludenamed;
		return this;
	}

	/** Exclude users of named accounts. */
	public @Nullable Boolean getExcludenamed() {
		return this.excludenamed;
	}

	/** Exclude users of temporary accounts. */
	public QueryAllusers excludetemp(Boolean excludetemp) {
		this.excludetemp = excludetemp;
		return this;
	}

	/** Exclude users of temporary accounts. */
	public @Nullable Boolean getExcludetemp() {
		return this.excludetemp;
	}

	/**
	 * Only include users in the given groups. Does not include implicit or auto-promoted groups
	 * like *, user, or autoconfirmed.
	 */
	public QueryAllusers group(UserGroup group) {
		this.group = List.of(group);
		return this;
	}

	/**
	 * Only include users in the given groups. Does not include implicit or auto-promoted groups
	 * like *, user, or autoconfirmed.
	 */
	public QueryAllusers group(UserGroup... group) {
		this.group = List.of(group);
		return this;
	}

	/**
	 * Only include users in the given groups. Does not include implicit or auto-promoted groups
	 * like *, user, or autoconfirmed.
	 */
	public @Nullable List<UserGroup> getGroup() {
		return this.group;
	}

	/** How many total usernames to return. */
	public QueryAllusers limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total usernames to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Search for all users that begin with this value. */
	public QueryAllusers prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all users that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which pieces of information to include: */
	public QueryAllusers prop(QueryAllusersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryAllusers prop(QueryAllusersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryAllusersProp> getProp() {
		return this.prop;
	}

	/**
	 * Only include users with the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public QueryAllusers rights(QueryAllusersRights rights) {
		this.rights = List.of(rights);
		return this;
	}

	/**
	 * Only include users with the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public QueryAllusers rights(QueryAllusersRights... rights) {
		this.rights = List.of(rights);
		return this;
	}

	/**
	 * Only include users with the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public @Nullable List<QueryAllusersRights> getRights() {
		return this.rights;
	}

	/** The username to stop enumerating at. */
	public QueryAllusers to(String to) {
		this.to = to;
		return this;
	}

	/** The username to stop enumerating at. */
	public @Nullable String getTo() {
		return this.to;
	}

	/** Only list users who have made edits. */
	public QueryAllusers witheditsonly(Boolean witheditsonly) {
		this.witheditsonly = witheditsonly;
		return this;
	}

	/** Only list users who have made edits. */
	public @Nullable Boolean getWitheditsonly() {
		return this.witheditsonly;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "aufrom";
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
		var value = response.path("allusers");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllusers(");
		{
			var __value_activeusers = activeusers;
			if (__value_activeusers != null) {
				sb.append("auactiveusers").append("=").append(__value_activeusers.toString());
				sb.append(", ");
			}
		}
		{
			var __value_attachedwiki = attachedwiki;
			if (__value_attachedwiki != null) {
				sb.append("auattachedwiki").append("=").append(__value_attachedwiki);
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("audir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_excludegroup = excludegroup;
			if (__value_excludegroup != null) {
				sb.append("auexcludegroup")
						.append("=")
						.append(
								__value_excludegroup.stream()
										.map(v -> v.getName())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_excludenamed = excludenamed;
			if (__value_excludenamed != null) {
				sb.append("auexcludenamed").append("=").append(__value_excludenamed.toString());
				sb.append(", ");
			}
		}
		{
			var __value_excludetemp = excludetemp;
			if (__value_excludetemp != null) {
				sb.append("auexcludetemp").append("=").append(__value_excludetemp.toString());
				sb.append(", ");
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("augroup")
						.append("=")
						.append(
								__value_group.stream()
										.map(v -> v.getName())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("aulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("auprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("auprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_rights = rights;
			if (__value_rights != null) {
				sb.append("aurights")
						.append("=")
						.append(
								__value_rights.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("auto").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_witheditsonly = witheditsonly;
			if (__value_witheditsonly != null) {
				sb.append("auwitheditsonly").append("=").append(__value_witheditsonly.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_activeusers = activeusers;
			if (__value_activeusers != null) {
				ctx.addParameter("auactiveusers", __value_activeusers.toString());
			}
		}
		{
			var __value_attachedwiki = attachedwiki;
			if (__value_attachedwiki != null) {
				ctx.addParameter("auattachedwiki", __value_attachedwiki);
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("audir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_excludegroup = excludegroup;
			if (__value_excludegroup != null) {
				ctx.addParameter(
						"auexcludegroup",
						__value_excludegroup.stream()
								.map(v -> v.getName())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_excludenamed = excludenamed;
			if (__value_excludenamed != null) {
				ctx.addParameter("auexcludenamed", __value_excludenamed.toString());
			}
		}
		{
			var __value_excludetemp = excludetemp;
			if (__value_excludetemp != null) {
				ctx.addParameter("auexcludetemp", __value_excludetemp.toString());
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter(
						"augroup",
						__value_group.stream()
								.map(v -> v.getName())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("aulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("aulimit", "max");
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("auprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"auprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_rights = rights;
			if (__value_rights != null) {
				__value_rights.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("aurights", __supported);
				});
				ctx.addParameter(
						"aurights",
						__value_rights.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("auto", __value_to);
			}
		}
		{
			var __value_witheditsonly = witheditsonly;
			if (__value_witheditsonly != null) {
				ctx.addParameter("auwitheditsonly", __value_witheditsonly.toString());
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
			c.accept(QueryAllusers.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllusers.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

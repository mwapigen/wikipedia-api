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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalallusersDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalallusersExcludegroup;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalallusersGroup;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalallusersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Enumerate all global users. */
public class QueryGlobalallusers implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryGlobalallusers create() {
		return new QueryGlobalallusers();
	}

	private QueryGlobalallusers() {}

	private @Nullable QueryGlobalallusersDir dir;
	private @Nullable List<QueryGlobalallusersExcludegroup> excludegroup;
	private @Nullable Boolean excludenamed;
	private @Nullable Boolean excludetemp;
	private @Nullable List<QueryGlobalallusersGroup> group;
	private @Nullable Integer limit;
	private @Nullable String prefix;
	private @Nullable List<QueryGlobalallusersProp> prop;
	private @Nullable String to;
	private @Nullable Integer limitOverride;

	/** Direction to sort in. */
	public QueryGlobalallusers dir(QueryGlobalallusersDir dir) {
		this.dir = dir;
		return this;
	}

	/** Direction to sort in. */
	public @Nullable QueryGlobalallusersDir getDir() {
		return this.dir;
	}

	/** Exclude users in given global groups. */
	public QueryGlobalallusers excludegroup(QueryGlobalallusersExcludegroup excludegroup) {
		this.excludegroup = List.of(excludegroup);
		return this;
	}

	/** Exclude users in given global groups. */
	public QueryGlobalallusers excludegroup(QueryGlobalallusersExcludegroup... excludegroup) {
		this.excludegroup = List.of(excludegroup);
		return this;
	}

	/** Exclude users in given global groups. */
	public @Nullable List<QueryGlobalallusersExcludegroup> getExcludegroup() {
		return this.excludegroup;
	}

	/** Exclude users of named accounts. */
	public QueryGlobalallusers excludenamed(Boolean excludenamed) {
		this.excludenamed = excludenamed;
		return this;
	}

	/** Exclude users of named accounts. */
	public @Nullable Boolean getExcludenamed() {
		return this.excludenamed;
	}

	/** Exclude users of temporary accounts. */
	public QueryGlobalallusers excludetemp(Boolean excludetemp) {
		this.excludetemp = excludetemp;
		return this;
	}

	/** Exclude users of temporary accounts. */
	public @Nullable Boolean getExcludetemp() {
		return this.excludetemp;
	}

	/** Limit users to given global groups. */
	public QueryGlobalallusers group(QueryGlobalallusersGroup group) {
		this.group = List.of(group);
		return this;
	}

	/** Limit users to given global groups. */
	public QueryGlobalallusers group(QueryGlobalallusersGroup... group) {
		this.group = List.of(group);
		return this;
	}

	/** Limit users to given global groups. */
	public @Nullable List<QueryGlobalallusersGroup> getGroup() {
		return this.group;
	}

	/** How many total usernames to return. */
	public QueryGlobalallusers limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total usernames to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Search for all users that begin with this value. */
	public QueryGlobalallusers prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all users that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which pieces of information to include: */
	public QueryGlobalallusers prop(QueryGlobalallusersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryGlobalallusers prop(QueryGlobalallusersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryGlobalallusersProp> getProp() {
		return this.prop;
	}

	/** The username to stop enumerating at. */
	public QueryGlobalallusers to(String to) {
		this.to = to;
		return this;
	}

	/** The username to stop enumerating at. */
	public @Nullable String getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "agufrom";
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
		var value = response.path("globalallusers");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobalallusers(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("agudir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_excludegroup = excludegroup;
			if (__value_excludegroup != null) {
				sb.append("aguexcludegroup")
						.append("=")
						.append(
								__value_excludegroup.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_excludenamed = excludenamed;
			if (__value_excludenamed != null) {
				sb.append("aguexcludenamed").append("=").append(__value_excludenamed.toString());
				sb.append(", ");
			}
		}
		{
			var __value_excludetemp = excludetemp;
			if (__value_excludetemp != null) {
				sb.append("aguexcludetemp").append("=").append(__value_excludetemp.toString());
				sb.append(", ");
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("agugroup")
						.append("=")
						.append(
								__value_group.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("agulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("aguprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("aguprop")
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
				sb.append("aguto").append("=").append(__value_to);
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
				ctx.addParameter("agudir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_excludegroup = excludegroup;
			if (__value_excludegroup != null) {
				ctx.addParameter(
						"aguexcludegroup",
						__value_excludegroup.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_excludenamed = excludenamed;
			if (__value_excludenamed != null) {
				ctx.addParameter("aguexcludenamed", __value_excludenamed.toString());
			}
		}
		{
			var __value_excludetemp = excludetemp;
			if (__value_excludetemp != null) {
				ctx.addParameter("aguexcludetemp", __value_excludetemp.toString());
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter(
						"agugroup",
						__value_group.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("agulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("agulimit", "max");
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("aguprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"aguprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("aguto", __value_to);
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
			c.accept(QueryGlobalallusers.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobalallusers.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

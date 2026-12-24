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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryContributorsExcluderights;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryContributorsRights;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Get the list of registered contributors and the count of anonymous contributors to a page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Contributors">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Contributors</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryContributors.php">includes/Api/ApiQueryContributors.php</a>
 */
public class QueryContributors implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryContributors create() {
		return new QueryContributors();
	}

	private QueryContributors() {}

	private @Nullable List<UserGroup> excludegroup;
	private @Nullable List<QueryContributorsExcluderights> excluderights;
	private @Nullable List<UserGroup> group;
	private @Nullable Integer limit;
	private @Nullable List<QueryContributorsRights> rights;
	private @Nullable Integer limitOverride;

	/**
	 * Exclude users in the given groups. Does not include implicit or auto-promoted groups like *,
	 * user, or autoconfirmed.
	 */
	public QueryContributors excludegroup(UserGroup excludegroup) {
		this.excludegroup = List.of(excludegroup);
		return this;
	}

	/**
	 * Exclude users in the given groups. Does not include implicit or auto-promoted groups like *,
	 * user, or autoconfirmed.
	 */
	public QueryContributors excludegroup(UserGroup... excludegroup) {
		this.excludegroup = List.of(excludegroup);
		return this;
	}

	/**
	 * Exclude users in the given groups. Does not include implicit or auto-promoted groups like *,
	 * user, or autoconfirmed.
	 */
	public @Nullable List<UserGroup> getExcludegroup() {
		return this.excludegroup;
	}

	/**
	 * Exclude users having the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public QueryContributors excluderights(QueryContributorsExcluderights excluderights) {
		this.excluderights = List.of(excluderights);
		return this;
	}

	/**
	 * Exclude users having the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public QueryContributors excluderights(QueryContributorsExcluderights... excluderights) {
		this.excluderights = List.of(excluderights);
		return this;
	}

	/**
	 * Exclude users having the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public @Nullable List<QueryContributorsExcluderights> getExcluderights() {
		return this.excluderights;
	}

	/**
	 * Only include users in the given groups. Does not include implicit or auto-promoted groups
	 * like *, user, or autoconfirmed.
	 */
	public QueryContributors group(UserGroup group) {
		this.group = List.of(group);
		return this;
	}

	/**
	 * Only include users in the given groups. Does not include implicit or auto-promoted groups
	 * like *, user, or autoconfirmed.
	 */
	public QueryContributors group(UserGroup... group) {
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

	/** How many contributors to return. */
	public QueryContributors limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many contributors to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/**
	 * Only include users having the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public QueryContributors rights(QueryContributorsRights rights) {
		this.rights = List.of(rights);
		return this;
	}

	/**
	 * Only include users having the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public QueryContributors rights(QueryContributorsRights... rights) {
		this.rights = List.of(rights);
		return this;
	}

	/**
	 * Only include users having the given rights. Does not include rights granted by implicit or
	 * auto-promoted groups like *, user, or autoconfirmed.
	 */
	public @Nullable List<QueryContributorsRights> getRights() {
		return this.rights;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "pccontinue";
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
			var value = page.path("contributors");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryContributors(");
		{
			var __value_excludegroup = excludegroup;
			if (__value_excludegroup != null) {
				sb.append("pcexcludegroup")
						.append("=")
						.append(
								__value_excludegroup.stream()
										.map(v -> v.getName())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_excluderights = excluderights;
			if (__value_excluderights != null) {
				sb.append("pcexcluderights")
						.append("=")
						.append(
								__value_excluderights.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("pcgroup")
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
				sb.append("pclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_rights = rights;
			if (__value_rights != null) {
				sb.append("pcrights")
						.append("=")
						.append(
								__value_rights.stream()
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
			var __value_excludegroup = excludegroup;
			if (__value_excludegroup != null) {
				ctx.addParameter(
						"pcexcludegroup",
						__value_excludegroup.stream()
								.map(v -> v.getName())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_excluderights = excluderights;
			if (__value_excluderights != null) {
				__value_excluderights.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL)
						ctx.checkSupported("pcexcluderights", __supported);
				});
				ctx.addParameter(
						"pcexcluderights",
						__value_excluderights.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter(
						"pcgroup",
						__value_group.stream()
								.map(v -> v.getName())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("pclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("pclimit", "max");
		}
		{
			var __value_rights = rights;
			if (__value_rights != null) {
				__value_rights.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("pcrights", __supported);
				});
				ctx.addParameter(
						"pcrights",
						__value_rights.stream()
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
			c.accept(QueryContributors.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryContributors.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

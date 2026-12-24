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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCheckuserlogDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Get entries from the CheckUser log.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:CheckUser#API">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:CheckUser#API</a>
 */
public class QueryCheckuserlog implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryCheckuserlog create() {
		return new QueryCheckuserlog();
	}

	private QueryCheckuserlog() {}

	private @Nullable QueryCheckuserlogDir dir;
	private @Nullable Instant from;
	private @Nullable Integer limit;
	private @Nullable String reason;
	private @Nullable String target;
	private @Nullable Instant to;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	public QueryCheckuserlog dir(QueryCheckuserlogDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryCheckuserlogDir getDir() {
		return this.dir;
	}

	/** The timestamp to start enumerating from. */
	public QueryCheckuserlog from(Instant from) {
		this.from = from;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getFrom() {
		return this.from;
	}

	/** Limit of rows. */
	public QueryCheckuserlog limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Limit of rows. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Reason given for the check. */
	public QueryCheckuserlog reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason given for the check. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Checked user, IP address, or CIDR range. */
	public QueryCheckuserlog target(String target) {
		this.target = target;
		return this;
	}

	/** Checked user, IP address, or CIDR range. */
	public @Nullable String getTarget() {
		return this.target;
	}

	/** The timestamp to end enumerating. */
	public QueryCheckuserlog to(Instant to) {
		this.to = to;
		return this;
	}

	/** The timestamp to end enumerating. */
	public @Nullable Instant getTo() {
		return this.to;
	}

	/** Username of the CheckUser. */
	public QueryCheckuserlog user(String user) {
		this.user = user;
		return this;
	}

	/** Username of the CheckUser. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "culcontinue";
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
		var value = response.path("checkuserlog");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCheckuserlog(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("culdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("culfrom")
						.append("=")
						.append(
								__value_from
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("cullimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("culreason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				sb.append("cultarget").append("=").append(__value_target);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("culto")
						.append("=")
						.append(
								__value_to
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("culuser").append("=").append(__value_user);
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
				ctx.addParameter("culdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter(
						"culfrom",
						__value_from.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("cullimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("cullimit", "max");
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("culreason", __value_reason);
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("cultarget", __value_target);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter(
						"culto",
						__value_to.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("culuser", __value_user);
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
			c.accept(QueryCheckuserlog.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCheckuserlog.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

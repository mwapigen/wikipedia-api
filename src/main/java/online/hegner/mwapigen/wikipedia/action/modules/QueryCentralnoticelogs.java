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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Get a log of campaign configuration changes. */
public class QueryCentralnoticelogs implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryCentralnoticelogs create() {
		return new QueryCentralnoticelogs();
	}

	private QueryCentralnoticelogs() {}

	private @Nullable String campaign;
	private @Nullable Instant end;
	private @Nullable Integer limit;
	private @Nullable Instant start;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	/** Campaign name (optional). Separate multiple values with a "|" (vertical bar). */
	public QueryCentralnoticelogs campaign(String campaign) {
		this.campaign = campaign;
		return this;
	}

	/** Campaign name (optional). Separate multiple values with a "|" (vertical bar). */
	public @Nullable String getCampaign() {
		return this.campaign;
	}

	/** End time of range (optional). */
	public QueryCentralnoticelogs end(Instant end) {
		this.end = end;
		return this;
	}

	/** End time of range (optional). */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Maximum rows to return (optional). */
	public QueryCentralnoticelogs limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum rows to return (optional). */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Start time of range (optional). */
	public QueryCentralnoticelogs start(Instant start) {
		this.start = start;
		return this;
	}

	/** Start time of range (optional). */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Username (optional). */
	public QueryCentralnoticelogs user(String user) {
		this.user = user;
		return this;
	}

	/** Username (optional). */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "offset";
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
		var value = response.path("centralnoticelogs");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCentralnoticelogs(");
		{
			var __value_campaign = campaign;
			if (__value_campaign != null) {
				sb.append("campaign").append("=").append(__value_campaign);
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("end")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("start")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("user").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_campaign = campaign;
			if (__value_campaign != null) {
				ctx.addParameter("campaign", __value_campaign);
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"end",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("limit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("limit", "max");
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"start",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("user", __value_user);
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
			c.accept(QueryCentralnoticelogs.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCentralnoticelogs.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

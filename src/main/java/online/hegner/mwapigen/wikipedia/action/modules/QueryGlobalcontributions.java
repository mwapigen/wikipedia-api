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

/** Show most recent edits across all wikis for a given registered user. */
public class QueryGlobalcontributions implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	/**
	 * @param target Username to look up (must not be an IP).
	 */
	public static QueryGlobalcontributions create(@NonNull String target) {
		return new QueryGlobalcontributions(target);
	}

	private QueryGlobalcontributions(@NonNull String target) {
		this.target = target;
	}

	private @Nullable Integer limit;
	private String target;
	private @Nullable Integer limitOverride;

	/** Limit of rows. */
	public QueryGlobalcontributions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Limit of rows. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Username to look up (must not be an IP). */
	public String getTarget() {
		return this.target;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.META);
	}

	@Override
	public String continuationKey() {
		return "gucoffset";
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
		var value = response.path("globalcontributions");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobalcontributions(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("guclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				sb.append("guctarget").append("=").append(__value_target);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("guclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("guclimit", "max");
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("guctarget", __value_target);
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
			c.accept(QueryGlobalcontributions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobalcontributions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

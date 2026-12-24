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

/**
 * Enumerate all UploadWizard campaigns.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:UploadWizard">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:UploadWizard</a>
 */
public class QueryAllcampaigns implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryAllcampaigns create() {
		return new QueryAllcampaigns();
	}

	private QueryAllcampaigns() {}

	private @Nullable Boolean enabledonly;
	private @Nullable Integer limit;
	private @Nullable Integer limitOverride;

	/** Only list campaigns that are enabled. */
	public QueryAllcampaigns enabledonly(Boolean enabledonly) {
		this.enabledonly = enabledonly;
		return this;
	}

	/** Only list campaigns that are enabled. */
	public @Nullable Boolean getEnabledonly() {
		return this.enabledonly;
	}

	/** Number of campaigns to return. */
	public QueryAllcampaigns limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Number of campaigns to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS);
	}

	@Override
	public String continuationKey() {
		return "uwccontinue";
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
		var value = response.path("allcampaigns");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllcampaigns(");
		{
			var __value_enabledonly = enabledonly;
			if (__value_enabledonly != null) {
				sb.append("uwcenabledonly").append("=").append(__value_enabledonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("uwclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_enabledonly = enabledonly;
			if (__value_enabledonly != null) {
				ctx.addParameter("uwcenabledonly", __value_enabledonly.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("uwclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("uwclimit", "max");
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
			c.accept(QueryAllcampaigns.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllcampaigns.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

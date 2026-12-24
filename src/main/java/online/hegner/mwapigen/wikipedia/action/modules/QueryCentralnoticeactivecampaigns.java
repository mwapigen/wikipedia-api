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

/** Get a list of currently active campaigns with start and end dates and associated banners. */
public class QueryCentralnoticeactivecampaigns
		implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryCentralnoticeactivecampaigns create() {
		return new QueryCentralnoticeactivecampaigns();
	}

	private QueryCentralnoticeactivecampaigns() {}

	private @Nullable Boolean includefuture;

	/** Include enabled future campaigns (as well as currently active campaigns). */
	public QueryCentralnoticeactivecampaigns includefuture(Boolean includefuture) {
		this.includefuture = includefuture;
		return this;
	}

	/** Include enabled future campaigns (as well as currently active campaigns). */
	public @Nullable Boolean getIncludefuture() {
		return this.includefuture;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("centralnoticeactivecampaigns");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCentralnoticeactivecampaigns(");
		{
			var __value_includefuture = includefuture;
			if (__value_includefuture != null) {
				sb.append("cnacincludefuture").append("=").append(__value_includefuture.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_includefuture = includefuture;
			if (__value_includefuture != null) {
				ctx.addParameter("cnacincludefuture", __value_includefuture.toString());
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
			c.accept(QueryCentralnoticeactivecampaigns.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCentralnoticeactivecampaigns.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

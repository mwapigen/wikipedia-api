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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryCommunityconfigurationProvider;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/** Read the community configuration */
public class QueryCommunityconfiguration
		implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	/**
	 * @param provider Community configuration provider ID
	 */
	public static QueryCommunityconfiguration create(
			@NonNull QueryCommunityconfigurationProvider provider) {
		return new QueryCommunityconfiguration(provider);
	}

	private QueryCommunityconfiguration(@NonNull QueryCommunityconfigurationProvider provider) {
		this.provider = provider;
	}

	private @Nullable String assertversion;
	private QueryCommunityconfigurationProvider provider;

	/** Assert specific version */
	public QueryCommunityconfiguration assertversion(String assertversion) {
		this.assertversion = assertversion;
		return this;
	}

	/** Assert specific version */
	public @Nullable String getAssertversion() {
		return this.assertversion;
	}

	/** Community configuration provider ID */
	public QueryCommunityconfigurationProvider getProvider() {
		return this.provider;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("communityconfiguration");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCommunityconfiguration(");
		{
			var __value_assertversion = assertversion;
			if (__value_assertversion != null) {
				sb.append("ccrassertversion").append("=").append(__value_assertversion);
				sb.append(", ");
			}
		}
		{
			var __value_provider = provider;
			if (__value_provider != null) {
				sb.append("ccrprovider").append("=").append(__value_provider.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_assertversion = assertversion;
			if (__value_assertversion != null) {
				ctx.addParameter("ccrassertversion", __value_assertversion);
			}
		}
		{
			var __value_provider = provider;
			if (__value_provider != null) {
				var __supported = __value_provider.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("ccrprovider", __supported);
				ctx.addParameter("ccrprovider", __value_provider.getJsonValue());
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
			c.accept(QueryCommunityconfiguration.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCommunityconfiguration.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

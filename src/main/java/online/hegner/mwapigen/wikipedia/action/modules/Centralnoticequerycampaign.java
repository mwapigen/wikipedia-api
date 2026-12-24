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
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Get all configuration settings for a campaign. */
public class Centralnoticequerycampaign
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param campaign Campaign name. Separate multiple values with a "|" (vertical bar).
	 */
	public static Centralnoticequerycampaign create(@NonNull String campaign) {
		return new Centralnoticequerycampaign(campaign);
	}

	private Centralnoticequerycampaign(@NonNull String campaign) {
		this.campaign = List.of(campaign);
	}

	private List<String> campaign;

	/** Campaign name. Separate multiple values with a "|" (vertical bar). */
	public List<String> getCampaign() {
		return this.campaign;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Centralnoticequerycampaign(");
		{
			var __value_campaign = campaign;
			if (__value_campaign != null) {
				sb.append("campaign")
						.append("=")
						.append(
								__value_campaign.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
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
				ctx.addParameter(
						"campaign",
						__value_campaign.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Centralnoticequerycampaign.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Centralnoticequerycampaign.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

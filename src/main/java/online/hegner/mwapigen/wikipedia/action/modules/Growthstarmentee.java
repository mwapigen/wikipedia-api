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
import online.hegner.mwapigen.wikipedia.action.parameters.GrowthstarmenteeGesaction;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Mark or unmark a mentee as starred by current user (stored privately and not logged) */
public class Growthstarmentee
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param gesaction Action to take (<kbd>star</kbd> or <kbd>unstar</kbd>)
	 * @param gesmentee Mentee to (un)star
	 */
	public static Growthstarmentee create(
			@NonNull GrowthstarmenteeGesaction gesaction, @NonNull String gesmentee) {
		return new Growthstarmentee(gesaction, gesmentee);
	}

	private Growthstarmentee(
			@NonNull GrowthstarmenteeGesaction gesaction, @NonNull String gesmentee) {
		this.gesaction = gesaction;
		this.gesmentee = gesmentee;
	}

	private GrowthstarmenteeGesaction gesaction;
	private String gesmentee;
	private @Nullable String token;

	/** Action to take (<kbd>star</kbd> or <kbd>unstar</kbd>) */
	public GrowthstarmenteeGesaction getGesaction() {
		return this.gesaction;
	}

	/** Mentee to (un)star */
	public String getGesmentee() {
		return this.gesmentee;
	}

	public Growthstarmentee token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Growthstarmentee(");
		{
			var __value_gesaction = gesaction;
			if (__value_gesaction != null) {
				sb.append("gesaction").append("=").append(__value_gesaction.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_gesmentee = gesmentee;
			if (__value_gesmentee != null) {
				sb.append("gesmentee").append("=").append(__value_gesmentee);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_gesaction = gesaction;
			if (__value_gesaction != null) {
				ctx.addParameter("gesaction", __value_gesaction.getJsonValue());
			}
		}
		{
			var __value_gesmentee = gesmentee;
			if (__value_gesmentee != null) {
				ctx.addParameter("gesmentee", __value_gesmentee);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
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
			c.accept(Growthstarmentee.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Growthstarmentee.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

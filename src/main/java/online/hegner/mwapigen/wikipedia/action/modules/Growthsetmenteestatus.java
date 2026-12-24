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
import online.hegner.mwapigen.wikipedia.action.parameters.GrowthsetmenteestatusState;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Set mentee's status (allows mentees to enable/disable mentorship module, or to opt-out entirely,
 * which deletes the mentee/mentor relationship)
 */
public class Growthsetmenteestatus
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param state New status of the mentee (warning: setting this to optout will permanently
	 *	 deletes mentee/mentor relationship)
	 */
	public static Growthsetmenteestatus create(@NonNull GrowthsetmenteestatusState state) {
		return new Growthsetmenteestatus(state);
	}

	private Growthsetmenteestatus(@NonNull GrowthsetmenteestatusState state) {
		this.state = state;
	}

	private GrowthsetmenteestatusState state;
	private @Nullable String token;

	/**
	 * New status of the mentee (warning: setting this to optout will permanently deletes
	 * mentee/mentor relationship)
	 */
	public GrowthsetmenteestatusState getState() {
		return this.state;
	}

	public Growthsetmenteestatus token(String token) {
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
		var sb = new StringBuilder().append("Growthsetmenteestatus(");
		{
			var __value_state = state;
			if (__value_state != null) {
				sb.append("state").append("=").append(__value_state.getJsonValue());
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
			var __value_state = state;
			if (__value_state != null) {
				ctx.addParameter("state", __value_state.getJsonValue());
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
			c.accept(Growthsetmenteestatus.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Growthsetmenteestatus.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

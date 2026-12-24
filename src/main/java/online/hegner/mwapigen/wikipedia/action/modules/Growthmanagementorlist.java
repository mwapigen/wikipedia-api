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
import online.hegner.mwapigen.wikipedia.action.parameters.GrowthmanagementorlistGeaction;
import online.hegner.mwapigen.wikipedia.action.parameters.GrowthmanagementorlistWeight;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Manage information in the structured mentor list (usually stored in
 * [[MediaWiki:GrowthMentors.json]]). This module can be used by both current and future mentors (to
 * add themselves or change their details) and administrators (for all users).
 */
public class Growthmanagementorlist
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param geaction Action
	 */
	public static Growthmanagementorlist create(@NonNull GrowthmanagementorlistGeaction geaction) {
		return new Growthmanagementorlist(geaction);
	}

	private Growthmanagementorlist(@NonNull GrowthmanagementorlistGeaction geaction) {
		this.geaction = geaction;
	}

	private @Nullable Instant awaytimestamp;
	private GrowthmanagementorlistGeaction geaction;
	private @Nullable Boolean isaway;
	private @Nullable String message;
	private @Nullable String summary;
	private @Nullable String token;
	private @Nullable String username;
	private @Nullable GrowthmanagementorlistWeight weight;

	/**
	 * Until when is the mentor away? Maximum is 1 year from today. Ignored unless isaway is true.
	 */
	public Growthmanagementorlist awaytimestamp(Instant awaytimestamp) {
		this.awaytimestamp = awaytimestamp;
		return this;
	}

	/**
	 * Until when is the mentor away? Maximum is 1 year from today. Ignored unless isaway is true.
	 */
	public @Nullable Instant getAwaytimestamp() {
		return this.awaytimestamp;
	}

	/** Action */
	public GrowthmanagementorlistGeaction getGeaction() {
		return this.geaction;
	}

	/** Is the mentor currently away? Has to be set (defaults to false). */
	public Growthmanagementorlist isaway(Boolean isaway) {
		this.isaway = isaway;
		return this;
	}

	/** Is the mentor currently away? Has to be set (defaults to false). */
	public @Nullable Boolean getIsaway() {
		return this.isaway;
	}

	/** Introduction message (use an empty string for the default mentor message) */
	public Growthmanagementorlist message(String message) {
		this.message = message;
		return this;
	}

	/** Introduction message (use an empty string for the default mentor message) */
	public @Nullable String getMessage() {
		return this.message;
	}

	/** Reason for the change */
	public Growthmanagementorlist summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Reason for the change */
	public @Nullable String getSummary() {
		return this.summary;
	}

	public Growthmanagementorlist token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/**
	 * Username of the mentor affected by the change. If not provided, currently logged in user will
	 * be used. Can be only used by privileged users.
	 */
	public Growthmanagementorlist username(String username) {
		this.username = username;
		return this;
	}

	/**
	 * Username of the mentor affected by the change. If not provided, currently logged in user will
	 * be used. Can be only used by privileged users.
	 */
	public @Nullable String getUsername() {
		return this.username;
	}

	/** Weight */
	public Growthmanagementorlist weight(GrowthmanagementorlistWeight weight) {
		this.weight = weight;
		return this;
	}

	/** Weight */
	public @Nullable GrowthmanagementorlistWeight getWeight() {
		return this.weight;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Growthmanagementorlist(");
		{
			var __value_awaytimestamp = awaytimestamp;
			if (__value_awaytimestamp != null) {
				sb.append("awaytimestamp")
						.append("=")
						.append(
								__value_awaytimestamp
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_geaction = geaction;
			if (__value_geaction != null) {
				sb.append("geaction").append("=").append(__value_geaction.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_isaway = isaway;
			if (__value_isaway != null) {
				sb.append("isaway").append("=").append(__value_isaway.toString());
				sb.append(", ");
			}
		}
		{
			var __value_message = message;
			if (__value_message != null) {
				sb.append("message").append("=").append(__value_message);
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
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
		{
			var __value_username = username;
			if (__value_username != null) {
				sb.append("username").append("=").append(__value_username);
				sb.append(", ");
			}
		}
		{
			var __value_weight = weight;
			if (__value_weight != null) {
				sb.append("weight").append("=").append(__value_weight.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_awaytimestamp = awaytimestamp;
			if (__value_awaytimestamp != null) {
				ctx.addParameter(
						"awaytimestamp",
						__value_awaytimestamp
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_geaction = geaction;
			if (__value_geaction != null) {
				ctx.addParameter("geaction", __value_geaction.getJsonValue());
			}
		}
		{
			var __value_isaway = isaway;
			if (__value_isaway != null) {
				ctx.addParameter("isaway", __value_isaway.toString());
			}
		}
		{
			var __value_message = message;
			if (__value_message != null) {
				ctx.addParameter("message", __value_message);
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_username = username;
			if (__value_username != null) {
				ctx.addParameter("username", __value_username);
			}
		}
		{
			var __value_weight = weight;
			if (__value_weight != null) {
				ctx.addParameter("weight", __value_weight.getJsonValue());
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
			c.accept(Growthmanagementorlist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Growthmanagementorlist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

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

/** Set user's mentor. Change will be publicly logged. */
public class Growthsetmentor
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param mentee Mentee's username
	 * @param mentor Mentor's username
	 */
	public static Growthsetmentor create(@NonNull String mentee, @NonNull String mentor) {
		return new Growthsetmentor(mentee, mentor);
	}

	private Growthsetmentor(@NonNull String mentee, @NonNull String mentor) {
		this.mentee = mentee;
		this.mentor = mentor;
	}

	private String mentee;
	private String mentor;
	private @Nullable String reason;
	private @Nullable String token;

	/** Mentee's username */
	public String getMentee() {
		return this.mentee;
	}

	/** Mentor's username */
	public String getMentor() {
		return this.mentor;
	}

	/** Reason for the change */
	public Growthsetmentor reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the change */
	public @Nullable String getReason() {
		return this.reason;
	}

	public Growthsetmentor token(String token) {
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
		var sb = new StringBuilder().append("Growthsetmentor(");
		{
			var __value_mentee = mentee;
			if (__value_mentee != null) {
				sb.append("mentee").append("=").append(__value_mentee);
				sb.append(", ");
			}
		}
		{
			var __value_mentor = mentor;
			if (__value_mentor != null) {
				sb.append("mentor").append("=").append(__value_mentor);
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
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
			var __value_mentee = mentee;
			if (__value_mentee != null) {
				ctx.addParameter("mentee", __value_mentee);
			}
		}
		{
			var __value_mentor = mentor;
			if (__value_mentor != null) {
				ctx.addParameter("mentor", __value_mentor);
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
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
			c.accept(Growthsetmentor.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Growthsetmentor.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

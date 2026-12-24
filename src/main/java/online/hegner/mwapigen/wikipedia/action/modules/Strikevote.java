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
import online.hegner.mwapigen.wikipedia.action.parameters.StrikevoteOption;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Allows admins to strike or unstrike a vote. */
public class Strikevote implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param option Which action to take: strike or unstrike a vote.
	 * @param reason The reason for striking or unstriking the vote.
	 * @param voteid The ID of the vote to be struck or unstruck.
	 */
	public static Strikevote create(
			@NonNull StrikevoteOption option, @NonNull String reason, @NonNull Long voteid) {
		return new Strikevote(option, reason, voteid);
	}

	private Strikevote(
			@NonNull StrikevoteOption option, @NonNull String reason, @NonNull Long voteid) {
		this.option = option;
		this.reason = reason;
		this.voteid = voteid;
	}

	private StrikevoteOption option;
	private String reason;
	private @Nullable String token;
	private Long voteid;

	/** Which action to take: strike or unstrike a vote. */
	public StrikevoteOption getOption() {
		return this.option;
	}

	/** The reason for striking or unstriking the vote. */
	public String getReason() {
		return this.reason;
	}

	public Strikevote token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** The ID of the vote to be struck or unstruck. */
	public Long getVoteid() {
		return this.voteid;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Strikevote(");
		{
			var __value_option = option;
			if (__value_option != null) {
				sb.append("option").append("=").append(__value_option.getJsonValue());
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
		{
			var __value_voteid = voteid;
			if (__value_voteid != null) {
				sb.append("voteid").append("=").append(__value_voteid.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_option = option;
			if (__value_option != null) {
				ctx.addParameter("option", __value_option.getJsonValue());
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
		{
			var __value_voteid = voteid;
			if (__value_voteid != null) {
				ctx.addParameter("voteid", __value_voteid.toString());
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
			c.accept(Strikevote.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Strikevote.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

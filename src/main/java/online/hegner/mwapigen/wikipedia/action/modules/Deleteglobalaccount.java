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

/** Delete a global user. */
public class Deleteglobalaccount
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param user User to delete.
	 */
	public static Deleteglobalaccount create(@NonNull String user) {
		return new Deleteglobalaccount(user);
	}

	private Deleteglobalaccount(@NonNull String user) {
		this.user = user;
	}

	private @Nullable String reason;
	private @Nullable String token;
	private String user;

	/** Reason for deleting the user. */
	public Deleteglobalaccount reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for deleting the user. */
	public @Nullable String getReason() {
		return this.reason;
	}

	public Deleteglobalaccount token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** User to delete. */
	public String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Deleteglobalaccount(");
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
			var __value_user = user;
			if (__value_user != null) {
				sb.append("user").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		token = ctx.requestToken(QueryTokensType.DELETEGLOBALACCOUNT);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("user", __value_user);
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
			c.accept(Deleteglobalaccount.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Deleteglobalaccount.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

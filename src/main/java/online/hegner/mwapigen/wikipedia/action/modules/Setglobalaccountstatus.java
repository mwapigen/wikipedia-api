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
import online.hegner.mwapigen.wikipedia.action.parameters.SetglobalaccountstatusHidden;
import online.hegner.mwapigen.wikipedia.action.parameters.SetglobalaccountstatusLocked;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Hide or lock (or unhide or unlock) a global user account. */
public class Setglobalaccountstatus
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param user User to change the status of.
	 */
	public static Setglobalaccountstatus create(@NonNull String user) {
		return new Setglobalaccountstatus(user);
	}

	private Setglobalaccountstatus(@NonNull String user) {
		this.user = user;
	}

	private @Nullable SetglobalaccountstatusHidden hidden;
	private @Nullable SetglobalaccountstatusLocked locked;
	private @Nullable String reason;
	private @Nullable String statecheck;
	private @Nullable String token;
	private String user;

	/** Change whether this user is not hidden, hidden from the global users list, or suppressed. */
	public Setglobalaccountstatus hidden(SetglobalaccountstatusHidden hidden) {
		this.hidden = hidden;
		return this;
	}

	/** Change whether this user is not hidden, hidden from the global users list, or suppressed. */
	public @Nullable SetglobalaccountstatusHidden getHidden() {
		return this.hidden;
	}

	/** Change whether this user is locked or not. */
	public Setglobalaccountstatus locked(SetglobalaccountstatusLocked locked) {
		this.locked = locked;
		return this;
	}

	/** Change whether this user is locked or not. */
	public @Nullable SetglobalaccountstatusLocked getLocked() {
		return this.locked;
	}

	/** Reason for changing the user's status. */
	public Setglobalaccountstatus reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for changing the user's status. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * Optional MD5 of the expected current <samp>userid:username:hidden:locked</samp>. This is used
	 * to detect edit conflicts. The value of <samp>hidden</samp> must be an empty string if not
	 * hidden or the strings <code>lists</code> or <code>suppressed</code>. The value of
	 * <samp>locked</samp> must be 1 for locked, 0 for unlocked. Examples:
	 * <samp>2128506:LeeSmith::0</samp>; <samp>3839611:VandalGoblin:suppressed:1</samp>.
	 */
	public Setglobalaccountstatus statecheck(String statecheck) {
		this.statecheck = statecheck;
		return this;
	}

	/**
	 * Optional MD5 of the expected current <samp>userid:username:hidden:locked</samp>. This is used
	 * to detect edit conflicts. The value of <samp>hidden</samp> must be an empty string if not
	 * hidden or the strings <code>lists</code> or <code>suppressed</code>. The value of
	 * <samp>locked</samp> must be 1 for locked, 0 for unlocked. Examples:
	 * <samp>2128506:LeeSmith::0</samp>; <samp>3839611:VandalGoblin:suppressed:1</samp>.
	 */
	public @Nullable String getStatecheck() {
		return this.statecheck;
	}

	public Setglobalaccountstatus token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** User to change the status of. */
	public String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Setglobalaccountstatus(");
		{
			var __value_hidden = hidden;
			if (__value_hidden != null) {
				sb.append("hidden").append("=").append(__value_hidden.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_locked = locked;
			if (__value_locked != null) {
				sb.append("locked").append("=").append(__value_locked.getJsonValue());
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
			var __value_statecheck = statecheck;
			if (__value_statecheck != null) {
				sb.append("statecheck").append("=").append(__value_statecheck);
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
			var __value_hidden = hidden;
			if (__value_hidden != null) {
				ctx.addParameter("hidden", __value_hidden.getJsonValue());
			}
		}
		{
			var __value_locked = locked;
			if (__value_locked != null) {
				ctx.addParameter("locked", __value_locked.getJsonValue());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_statecheck = statecheck;
			if (__value_statecheck != null) {
				ctx.addParameter("statecheck", __value_statecheck);
			}
		}
		token = ctx.requestToken(QueryTokensType.SETGLOBALACCOUNTSTATUS);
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
			c.accept(Setglobalaccountstatus.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Setglobalaccountstatus.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

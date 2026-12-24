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

/** Globally block or unblock a user. */
public class Globalblock
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param reason The reason for blocking/unblocking.
	 */
	public static Globalblock create(@NonNull String reason) {
		return new Globalblock(reason);
	}

	private Globalblock(@NonNull String reason) {
		this.reason = reason;
	}

	private @Nullable Boolean allowAccountCreation;
	private @Nullable Boolean alsolocal;
	private @Nullable Boolean anononly;
	private @Nullable Boolean blockEmail;
	private @Nullable Boolean enableAutoblock;
	private @Nullable Instant expiry;
	private @Nullable Long id;
	private @Nullable Boolean localAllowAccountCreation;
	private @Nullable Boolean localanononly;
	private @Nullable Boolean localblocksemail;
	private @Nullable Boolean localblockstalk;
	private @Nullable Boolean modify;
	private String reason;
	private @Nullable String target;
	private @Nullable String token;
	private @Nullable Boolean unblock;

	/** Specify this if the global block should not prevent account creation. */
	public Globalblock allowAccountCreation(Boolean allowAccountCreation) {
		this.allowAccountCreation = allowAccountCreation;
		return this;
	}

	/** Specify this if the global block should not prevent account creation. */
	public @Nullable Boolean getAllowAccountCreation() {
		return this.allowAccountCreation;
	}

	/** Block the user locally as well. Cannot be used together with <var>id</var>. */
	public Globalblock alsolocal(Boolean alsolocal) {
		this.alsolocal = alsolocal;
		return this;
	}

	/** Block the user locally as well. Cannot be used together with <var>id</var>. */
	public @Nullable Boolean getAlsolocal() {
		return this.alsolocal;
	}

	/** Specify this if the block should only affect logged-out users globally. */
	public Globalblock anononly(Boolean anononly) {
		this.anononly = anononly;
		return this;
	}

	/** Specify this if the block should only affect logged-out users globally. */
	public @Nullable Boolean getAnononly() {
		return this.anononly;
	}

	/** Specify this if the global block should prevent the user from sending email. */
	public Globalblock blockEmail(Boolean blockEmail) {
		this.blockEmail = blockEmail;
		return this;
	}

	/** Specify this if the global block should prevent the user from sending email. */
	public @Nullable Boolean getBlockEmail() {
		return this.blockEmail;
	}

	/** Specify this if the global block should trigger global autoblocks. */
	public Globalblock enableAutoblock(Boolean enableAutoblock) {
		this.enableAutoblock = enableAutoblock;
		return this;
	}

	/** Specify this if the global block should trigger global autoblocks. */
	public @Nullable Boolean getEnableAutoblock() {
		return this.enableAutoblock;
	}

	/**
	 * If specified, will block or reblock the user. Determines how long the block will last for,
	 * e.g. "5 months" or "2 weeks". If set to "infinite" or "indefinite" the block will never
	 * expire.
	 */
	public Globalblock expiry(Instant expiry) {
		this.expiry = expiry;
		return this;
	}

	/**
	 * If specified, will block or reblock the user. Determines how long the block will last for,
	 * e.g. "5 months" or "2 weeks". If set to "infinite" or "indefinite" the block will never
	 * expire.
	 */
	public @Nullable Instant getExpiry() {
		return this.expiry;
	}

	/**
	 * ID of the global block to modify or unblock (obtained through <kbd>list=globalblocks</kbd>).
	 * Cannot be used together with <var>target</var>.
	 */
	public Globalblock id(Long id) {
		this.id = id;
		return this;
	}

	/**
	 * ID of the global block to modify or unblock (obtained through <kbd>list=globalblocks</kbd>).
	 * Cannot be used together with <var>target</var>.
	 */
	public @Nullable Long getId() {
		return this.id;
	}

	/**
	 * Specify this if the local block should not prevent account creation. Cannot be used together
	 * with <var>id</var>.
	 */
	public Globalblock localAllowAccountCreation(Boolean localAllowAccountCreation) {
		this.localAllowAccountCreation = localAllowAccountCreation;
		return this;
	}

	/**
	 * Specify this if the local block should not prevent account creation. Cannot be used together
	 * with <var>id</var>.
	 */
	public @Nullable Boolean getLocalAllowAccountCreation() {
		return this.localAllowAccountCreation;
	}

	/**
	 * Specify this if the block should only affect logged-out users locally. Cannot be used
	 * together with <var>id</var>.
	 */
	public Globalblock localanononly(Boolean localanononly) {
		this.localanononly = localanononly;
		return this;
	}

	/**
	 * Specify this if the block should only affect logged-out users locally. Cannot be used
	 * together with <var>id</var>.
	 */
	public @Nullable Boolean getLocalanononly() {
		return this.localanononly;
	}

	/** Revoke email access locally. Cannot be used together with <var>id</var>. */
	public Globalblock localblocksemail(Boolean localblocksemail) {
		this.localblocksemail = localblocksemail;
		return this;
	}

	/** Revoke email access locally. Cannot be used together with <var>id</var>. */
	public @Nullable Boolean getLocalblocksemail() {
		return this.localblocksemail;
	}

	/** Revoke talk page access locally. Cannot be used together with <var>id</var>. */
	public Globalblock localblockstalk(Boolean localblockstalk) {
		this.localblockstalk = localblockstalk;
		return this;
	}

	/** Revoke talk page access locally. Cannot be used together with <var>id</var>. */
	public @Nullable Boolean getLocalblockstalk() {
		return this.localblockstalk;
	}

	/** Specify this if the existing block on the target should be modified */
	public Globalblock modify(Boolean modify) {
		this.modify = modify;
		return this;
	}

	/** Specify this if the existing block on the target should be modified */
	public @Nullable Boolean getModify() {
		return this.modify;
	}

	/** The reason for blocking/unblocking. */
	public String getReason() {
		return this.reason;
	}

	/** The target IP address or username. Cannot be used together with <var>id</var>. */
	public Globalblock target(String target) {
		this.target = target;
		return this;
	}

	/** The target IP address or username. Cannot be used together with <var>id</var>. */
	public @Nullable String getTarget() {
		return this.target;
	}

	public Globalblock token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** If specified, will unblock the user. */
	public Globalblock unblock(Boolean unblock) {
		this.unblock = unblock;
		return this;
	}

	/** If specified, will unblock the user. */
	public @Nullable Boolean getUnblock() {
		return this.unblock;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Globalblock(");
		{
			var __value_allowAccountCreation = allowAccountCreation;
			if (__value_allowAccountCreation != null) {
				sb.append("allow-account-creation")
						.append("=")
						.append(__value_allowAccountCreation.toString());
				sb.append(", ");
			}
		}
		{
			var __value_alsolocal = alsolocal;
			if (__value_alsolocal != null) {
				sb.append("alsolocal").append("=").append(__value_alsolocal.toString());
				sb.append(", ");
			}
		}
		{
			var __value_anononly = anononly;
			if (__value_anononly != null) {
				sb.append("anononly").append("=").append(__value_anononly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_blockEmail = blockEmail;
			if (__value_blockEmail != null) {
				sb.append("block-email").append("=").append(__value_blockEmail.toString());
				sb.append(", ");
			}
		}
		{
			var __value_enableAutoblock = enableAutoblock;
			if (__value_enableAutoblock != null) {
				sb.append("enable-autoblock")
						.append("=")
						.append(__value_enableAutoblock.toString());
				sb.append(", ");
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				sb.append("expiry")
						.append("=")
						.append(
								__value_expiry
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("id").append("=").append(__value_id.toString());
				sb.append(", ");
			}
		}
		{
			var __value_localAllowAccountCreation = localAllowAccountCreation;
			if (__value_localAllowAccountCreation != null) {
				sb.append("local-allow-account-creation")
						.append("=")
						.append(__value_localAllowAccountCreation.toString());
				sb.append(", ");
			}
		}
		{
			var __value_localanononly = localanononly;
			if (__value_localanononly != null) {
				sb.append("localanononly").append("=").append(__value_localanononly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_localblocksemail = localblocksemail;
			if (__value_localblocksemail != null) {
				sb.append("localblocksemail")
						.append("=")
						.append(__value_localblocksemail.toString());
				sb.append(", ");
			}
		}
		{
			var __value_localblockstalk = localblockstalk;
			if (__value_localblockstalk != null) {
				sb.append("localblockstalk").append("=").append(__value_localblockstalk.toString());
				sb.append(", ");
			}
		}
		{
			var __value_modify = modify;
			if (__value_modify != null) {
				sb.append("modify").append("=").append(__value_modify.toString());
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
			var __value_target = target;
			if (__value_target != null) {
				sb.append("target").append("=").append(__value_target);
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
			var __value_unblock = unblock;
			if (__value_unblock != null) {
				sb.append("unblock").append("=").append(__value_unblock.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_allowAccountCreation = allowAccountCreation;
			if (__value_allowAccountCreation != null) {
				ctx.addParameter("allow-account-creation", __value_allowAccountCreation.toString());
			}
		}
		{
			var __value_alsolocal = alsolocal;
			if (__value_alsolocal != null) {
				ctx.addParameter("alsolocal", __value_alsolocal.toString());
			}
		}
		{
			var __value_anononly = anononly;
			if (__value_anononly != null) {
				ctx.addParameter("anononly", __value_anononly.toString());
			}
		}
		{
			var __value_blockEmail = blockEmail;
			if (__value_blockEmail != null) {
				ctx.addParameter("block-email", __value_blockEmail.toString());
			}
		}
		{
			var __value_enableAutoblock = enableAutoblock;
			if (__value_enableAutoblock != null) {
				ctx.addParameter("enable-autoblock", __value_enableAutoblock.toString());
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				ctx.addParameter(
						"expiry",
						__value_expiry
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id.toString());
			}
		}
		{
			var __value_localAllowAccountCreation = localAllowAccountCreation;
			if (__value_localAllowAccountCreation != null) {
				ctx.addParameter(
						"local-allow-account-creation",
						__value_localAllowAccountCreation.toString());
			}
		}
		{
			var __value_localanononly = localanononly;
			if (__value_localanononly != null) {
				ctx.addParameter("localanononly", __value_localanononly.toString());
			}
		}
		{
			var __value_localblocksemail = localblocksemail;
			if (__value_localblocksemail != null) {
				ctx.addParameter("localblocksemail", __value_localblocksemail.toString());
			}
		}
		{
			var __value_localblockstalk = localblockstalk;
			if (__value_localblockstalk != null) {
				ctx.addParameter("localblockstalk", __value_localblockstalk.toString());
			}
		}
		{
			var __value_modify = modify;
			if (__value_modify != null) {
				ctx.addParameter("modify", __value_modify.toString());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("target", __value_target);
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
			var __value_unblock = unblock;
			if (__value_unblock != null) {
				ctx.addParameter("unblock", __value_unblock.toString());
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
			c.accept(Globalblock.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Globalblock.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

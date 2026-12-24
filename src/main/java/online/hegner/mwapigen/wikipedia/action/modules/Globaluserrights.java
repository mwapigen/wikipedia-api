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
import online.hegner.mwapigen.wikipedia.action.parameters.GlobaluserrightsAdd;
import online.hegner.mwapigen.wikipedia.action.parameters.GlobaluserrightsRemove;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Add/remove a user to/from global groups.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:User_group_membership">https://www.mediawiki.org/wiki/Special:MyLanguage/API:User_group_membership</a>
 */
public class Globaluserrights
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Globaluserrights create() {
		return new Globaluserrights();
	}

	private Globaluserrights() {}

	private @Nullable List<GlobaluserrightsAdd> add;
	private @Nullable List<String> expiry;
	private @Nullable String reason;
	private @Nullable List<GlobaluserrightsRemove> remove;
	private @Nullable List<String> tags;
	private @Nullable String token;
	private @Nullable String user;

	/** Add the user to these global groups. */
	public Globaluserrights add(GlobaluserrightsAdd add) {
		this.add = List.of(add);
		return this;
	}

	/** Add the user to these global groups. */
	public Globaluserrights add(GlobaluserrightsAdd... add) {
		this.add = List.of(add);
		return this;
	}

	/** Add the user to these global groups. */
	public @Nullable List<GlobaluserrightsAdd> getAdd() {
		return this.add;
	}

	/**
	 * Expiry timestamps. May be relative (e.g. <kbd>5 months</kbd> or <kbd>2 weeks</kbd>) or
	 * absolute (e.g. <kbd>2014-09-18T12:34:56Z</kbd>). If only one timestamp is set, it will be
	 * used for all groups passed to the <var>add</var> parameter. Use <kbd>infinite</kbd>,
	 * <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd> for a never-expiring user
	 * group.
	 */
	public Globaluserrights expiry(String expiry) {
		this.expiry = List.of(expiry);
		return this;
	}

	/**
	 * Expiry timestamps. May be relative (e.g. <kbd>5 months</kbd> or <kbd>2 weeks</kbd>) or
	 * absolute (e.g. <kbd>2014-09-18T12:34:56Z</kbd>). If only one timestamp is set, it will be
	 * used for all groups passed to the <var>add</var> parameter. Use <kbd>infinite</kbd>,
	 * <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd> for a never-expiring user
	 * group.
	 */
	public Globaluserrights expiry(String... expiry) {
		this.expiry = List.of(expiry);
		return this;
	}

	/**
	 * Expiry timestamps. May be relative (e.g. <kbd>5 months</kbd> or <kbd>2 weeks</kbd>) or
	 * absolute (e.g. <kbd>2014-09-18T12:34:56Z</kbd>). If only one timestamp is set, it will be
	 * used for all groups passed to the <var>add</var> parameter. Use <kbd>infinite</kbd>,
	 * <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd> for a never-expiring user
	 * group.
	 */
	public @Nullable List<String> getExpiry() {
		return this.expiry;
	}

	/** Reason for the change. */
	public Globaluserrights reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the change. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Remove the user from these global groups. */
	public Globaluserrights remove(GlobaluserrightsRemove remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** Remove the user from these global groups. */
	public Globaluserrights remove(GlobaluserrightsRemove... remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** Remove the user from these global groups. */
	public @Nullable List<GlobaluserrightsRemove> getRemove() {
		return this.remove;
	}

	/** This parameter is currently unused. */
	public Globaluserrights tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** This parameter is currently unused. */
	public Globaluserrights tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** This parameter is currently unused. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Globaluserrights token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Global username. */
	public Globaluserrights user(String user) {
		this.user = user;
		return this;
	}

	/** Global username. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Globaluserrights(");
		{
			var __value_add = add;
			if (__value_add != null) {
				sb.append("add")
						.append("=")
						.append(
								__value_add.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				sb.append("expiry")
						.append("=")
						.append(
								__value_expiry.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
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
			var __value_remove = remove;
			if (__value_remove != null) {
				sb.append("remove")
						.append("=")
						.append(
								__value_remove.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_add = add;
			if (__value_add != null) {
				ctx.addParameter(
						"add",
						__value_add.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				ctx.addParameter(
						"expiry",
						__value_expiry.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_remove = remove;
			if (__value_remove != null) {
				ctx.addParameter(
						"remove",
						__value_remove.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.USERRIGHTS);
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
			c.accept(Globaluserrights.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Globaluserrights.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.action.responses.UserrightsResponse;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Change a user's group membership.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:User_group_membership">https://www.mediawiki.org/wiki/Special:MyLanguage/API:User_group_membership</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiUserrights.php">includes/Api/ApiUserrights.php</a>
 */
public class Userrights
		implements Module, TokenModule, MainActionModule, ResponseAction<UserrightsResponse> {
	public static Userrights create() {
		return new Userrights();
	}

	private Userrights() {}

	private @Nullable List<UserGroup> add;
	private @Nullable List<String> expiry;
	private @Nullable String reason;
	private @Nullable List<UserGroup> remove;
	private @Nullable List<String> tags;
	private @Nullable String token;
	private @Nullable String user;
	private @Nullable Instant watchlistexpiry;
	private @Nullable Boolean watchuser;

	/**
	 * Add the user to these groups, or if they are already a member, update the expiry of their
	 * membership in that group.
	 */
	public Userrights add(UserGroup add) {
		this.add = List.of(add);
		return this;
	}

	/**
	 * Add the user to these groups, or if they are already a member, update the expiry of their
	 * membership in that group.
	 */
	public Userrights add(UserGroup... add) {
		this.add = List.of(add);
		return this;
	}

	/**
	 * Add the user to these groups, or if they are already a member, update the expiry of their
	 * membership in that group.
	 */
	public @Nullable List<UserGroup> getAdd() {
		return this.add;
	}

	/**
	 * Expiry timestamps. May be relative (e.g. <kbd>5 months</kbd> or <kbd>2 weeks</kbd>) or
	 * absolute (e.g. <kbd>2014-09-18T12:34:56Z</kbd>). If only one timestamp is set, it will be
	 * used for all groups passed to the <var>add</var> parameter. Use <kbd>infinite</kbd>,
	 * <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd> for a never-expiring user
	 * group.
	 */
	public Userrights expiry(String expiry) {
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
	public Userrights expiry(String... expiry) {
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
	public Userrights reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the change. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Remove the user from these groups. */
	public Userrights remove(UserGroup remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** Remove the user from these groups. */
	public Userrights remove(UserGroup... remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** Remove the user from these groups. */
	public @Nullable List<UserGroup> getRemove() {
		return this.remove;
	}

	/** Change tags to apply to the entry in the user rights log. */
	public Userrights tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the user rights log. */
	public Userrights tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the user rights log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Userrights token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** User. */
	public Userrights user(String user) {
		this.user = user;
		return this;
	}

	/** User. */
	public @Nullable String getUser() {
		return this.user;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Userrights watchlistexpiry(Instant watchlistexpiry) {
		this.watchlistexpiry = watchlistexpiry;
		return this;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public @Nullable Instant getWatchlistexpiry() {
		return this.watchlistexpiry;
	}

	/** Watch the user's user and talk pages. */
	public Userrights watchuser(Boolean watchuser) {
		this.watchuser = watchuser;
		return this;
	}

	/** Watch the user's user and talk pages. */
	public @Nullable Boolean getWatchuser() {
		return this.watchuser;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<UserrightsResponse> responseType() {
		return UserrightsResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Userrights(");
		{
			var __value_add = add;
			if (__value_add != null) {
				sb.append("add")
						.append("=")
						.append(
								__value_add.stream()
										.map(v -> v.getName())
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
										.map(v -> v.getName())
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
		{
			var __value_watchlistexpiry = watchlistexpiry;
			if (__value_watchlistexpiry != null) {
				sb.append("watchlistexpiry")
						.append("=")
						.append(
								__value_watchlistexpiry
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_watchuser = watchuser;
			if (__value_watchuser != null) {
				sb.append("watchuser").append("=").append(__value_watchuser.toString());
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
								.map(v -> v.getName())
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
								.map(v -> v.getName())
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
		{
			var __value_watchlistexpiry = watchlistexpiry;
			if (__value_watchlistexpiry != null) {
				ctx.addParameter(
						"watchlistexpiry",
						__value_watchlistexpiry
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_watchuser = watchuser;
			if (__value_watchuser != null) {
				ctx.addParameter("watchuser", __value_watchuser.toString());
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
		public void forEachModule(Consumer<Module> c) {
			c.accept(Userrights.this);
		}

		@Override
		public <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Userrights.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

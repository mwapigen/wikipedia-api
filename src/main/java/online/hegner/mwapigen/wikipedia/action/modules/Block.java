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
import online.hegner.mwapigen.wikipedia.action.parameters.BlockActionrestrictions;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Block a user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Block">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Block</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiBlock.php">includes/Api/ApiBlock.php</a>
 */
public class Block implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Block create() {
		return new Block();
	}

	private Block() {}

	private @Nullable List<BlockActionrestrictions> actionrestrictions;
	private @Nullable Boolean allowusertalk;
	private @Nullable Boolean anononly;
	private @Nullable Boolean autoblock;
	private @Nullable List<NS> createpagenamespacerestrictions;
	private @Nullable Boolean deferred;
	private @Nullable String expiry;
	private @Nullable Boolean hidename;
	private @Nullable Long id;
	private @Nullable List<NS> namespacerestrictions;
	private @Nullable Boolean newblock;
	private @Nullable Boolean nocreate;
	private @Nullable Boolean noemail;
	private @Nullable List<String> pagerestrictions;
	private @Nullable Boolean partial;
	private @Nullable String reason;
	private @Nullable Boolean reblock;
	private @Nullable List<String> tags;
	private @Nullable String token;
	private @Nullable String user;
	private @Nullable Instant watchlistexpiry;
	private @Nullable Boolean watchuser;

	/**
	 * List of actions to block the user from performing. Only applies when <var>partial</var> is
	 * set to true.
	 */
	public Block actionrestrictions(BlockActionrestrictions actionrestrictions) {
		this.actionrestrictions = List.of(actionrestrictions);
		return this;
	}

	/**
	 * List of actions to block the user from performing. Only applies when <var>partial</var> is
	 * set to true.
	 */
	public Block actionrestrictions(BlockActionrestrictions... actionrestrictions) {
		this.actionrestrictions = List.of(actionrestrictions);
		return this;
	}

	/**
	 * List of actions to block the user from performing. Only applies when <var>partial</var> is
	 * set to true.
	 */
	public @Nullable List<BlockActionrestrictions> getActionrestrictions() {
		return this.actionrestrictions;
	}

	/**
	 * Allow the user to edit their own talk page (depends on
	 * <var>[[mw:Special:MyLanguage/Manual:$wgBlockAllowsUTEdit|$wgBlockAllowsUTEdit]]</var>).
	 */
	public Block allowusertalk(Boolean allowusertalk) {
		this.allowusertalk = allowusertalk;
		return this;
	}

	/**
	 * Allow the user to edit their own talk page (depends on
	 * <var>[[mw:Special:MyLanguage/Manual:$wgBlockAllowsUTEdit|$wgBlockAllowsUTEdit]]</var>).
	 */
	public @Nullable Boolean getAllowusertalk() {
		return this.allowusertalk;
	}

	/**
	 * Block anonymous users only (i.e. disable anonymous edits for this IP address, including
	 * temporary account edits).
	 */
	public Block anononly(Boolean anononly) {
		this.anononly = anononly;
		return this;
	}

	/**
	 * Block anonymous users only (i.e. disable anonymous edits for this IP address, including
	 * temporary account edits).
	 */
	public @Nullable Boolean getAnononly() {
		return this.anononly;
	}

	/**
	 * Automatically block the last used IP address, and any subsequent IP addresses they try to
	 * login from.
	 */
	public Block autoblock(Boolean autoblock) {
		this.autoblock = autoblock;
		return this;
	}

	/**
	 * Automatically block the last used IP address, and any subsequent IP addresses they try to
	 * login from.
	 */
	public @Nullable Boolean getAutoblock() {
		return this.autoblock;
	}

	/**
	 * List of namespace IDs to block the user from creating pages in. Only applies when
	 * <var>partial</var> is set to true.
	 */
	public Block createpagenamespacerestrictions(NS createpagenamespacerestrictions) {
		this.createpagenamespacerestrictions = List.of(createpagenamespacerestrictions);
		return this;
	}

	/**
	 * List of namespace IDs to block the user from creating pages in. Only applies when
	 * <var>partial</var> is set to true.
	 */
	public Block createpagenamespacerestrictions(NS... createpagenamespacerestrictions) {
		this.createpagenamespacerestrictions = List.of(createpagenamespacerestrictions);
		return this;
	}

	/**
	 * List of namespace IDs to block the user from creating pages in. Only applies when
	 * <var>partial</var> is set to true.
	 */
	public @Nullable List<NS> getCreatepagenamespacerestrictions() {
		return this.createpagenamespacerestrictions;
	}

	/**
	 * Defer the block until the user next attempts an action that the block prevents. Until then,
	 * the block is not enforced, and is only logged in the deferred block log (or in the
	 * suppression log, if the block is hidden). (Requires the <code>deferredblock</code> right, and
	 * <var>[[mw:Special:MyLanguage/Manual:$wgEnableMultiBlocks|$wgEnableMultiBlocks]]</var> must be
	 * enabled).
	 */
	public Block deferred(Boolean deferred) {
		this.deferred = deferred;
		return this;
	}

	/**
	 * Defer the block until the user next attempts an action that the block prevents. Until then,
	 * the block is not enforced, and is only logged in the deferred block log (or in the
	 * suppression log, if the block is hidden). (Requires the <code>deferredblock</code> right, and
	 * <var>[[mw:Special:MyLanguage/Manual:$wgEnableMultiBlocks|$wgEnableMultiBlocks]]</var> must be
	 * enabled).
	 */
	public @Nullable Boolean getDeferred() {
		return this.deferred;
	}

	/**
	 * Expiry time. May be relative (e.g. <kbd>5 months</kbd> or <kbd>2 weeks</kbd>) or absolute
	 * (e.g. <kbd>2014-09-18T12:34:56Z</kbd>). If set to <kbd>infinite</kbd>, <kbd>indefinite</kbd>,
	 * or <kbd>never</kbd>, the block will never expire.
	 */
	public Block expiry(String expiry) {
		this.expiry = expiry;
		return this;
	}

	/**
	 * Expiry time. May be relative (e.g. <kbd>5 months</kbd> or <kbd>2 weeks</kbd>) or absolute
	 * (e.g. <kbd>2014-09-18T12:34:56Z</kbd>). If set to <kbd>infinite</kbd>, <kbd>indefinite</kbd>,
	 * or <kbd>never</kbd>, the block will never expire.
	 */
	public @Nullable String getExpiry() {
		return this.expiry;
	}

	/** Hide the username from the block log. (Requires the <code>hideuser</code> right). */
	public Block hidename(Boolean hidename) {
		this.hidename = hidename;
		return this;
	}

	/** Hide the username from the block log. (Requires the <code>hideuser</code> right). */
	public @Nullable Boolean getHidename() {
		return this.hidename;
	}

	/**
	 * ID of the block to modify (obtained through <kbd>list=blocks</kbd>). Cannot be used together
	 * with <var>user</var>, <var>reblock</var>, or <var>newblock</var>.
	 */
	public Block id(Long id) {
		this.id = id;
		return this;
	}

	/**
	 * ID of the block to modify (obtained through <kbd>list=blocks</kbd>). Cannot be used together
	 * with <var>user</var>, <var>reblock</var>, or <var>newblock</var>.
	 */
	public @Nullable Long getId() {
		return this.id;
	}

	/**
	 * List of namespace IDs to block the user from editing. Only applies when <var>partial</var> is
	 * set to true.
	 */
	public Block namespacerestrictions(NS namespacerestrictions) {
		this.namespacerestrictions = List.of(namespacerestrictions);
		return this;
	}

	/**
	 * List of namespace IDs to block the user from editing. Only applies when <var>partial</var> is
	 * set to true.
	 */
	public Block namespacerestrictions(NS... namespacerestrictions) {
		this.namespacerestrictions = List.of(namespacerestrictions);
		return this;
	}

	/**
	 * List of namespace IDs to block the user from editing. Only applies when <var>partial</var> is
	 * set to true.
	 */
	public @Nullable List<NS> getNamespacerestrictions() {
		return this.namespacerestrictions;
	}

	/**
	 * Add another block even if the user is already blocked. Cannot be used together with
	 * <var>id</var> or <var>reblock</var>.
	 */
	public Block newblock(Boolean newblock) {
		this.newblock = newblock;
		return this;
	}

	/**
	 * Add another block even if the user is already blocked. Cannot be used together with
	 * <var>id</var> or <var>reblock</var>.
	 */
	public @Nullable Boolean getNewblock() {
		return this.newblock;
	}

	/** Prevent account creation. */
	public Block nocreate(Boolean nocreate) {
		this.nocreate = nocreate;
		return this;
	}

	/** Prevent account creation. */
	public @Nullable Boolean getNocreate() {
		return this.nocreate;
	}

	/**
	 * Prevent user from sending email through the wiki. (Requires the <code>blockemail</code>
	 * right).
	 */
	public Block noemail(Boolean noemail) {
		this.noemail = noemail;
		return this;
	}

	/**
	 * Prevent user from sending email through the wiki. (Requires the <code>blockemail</code>
	 * right).
	 */
	public @Nullable Boolean getNoemail() {
		return this.noemail;
	}

	/**
	 * List of titles to block the user from editing. Only applies when <var>partial</var> is set to
	 * true.
	 */
	public Block pagerestrictions(String pagerestrictions) {
		this.pagerestrictions = List.of(pagerestrictions);
		return this;
	}

	/**
	 * List of titles to block the user from editing. Only applies when <var>partial</var> is set to
	 * true.
	 */
	public Block pagerestrictions(String... pagerestrictions) {
		this.pagerestrictions = List.of(pagerestrictions);
		return this;
	}

	/**
	 * List of titles to block the user from editing. Only applies when <var>partial</var> is set to
	 * true.
	 */
	public @Nullable List<String> getPagerestrictions() {
		return this.pagerestrictions;
	}

	/** Block user from specific pages or namespaces rather than the entire site. */
	public Block partial(Boolean partial) {
		this.partial = partial;
		return this;
	}

	/** Block user from specific pages or namespaces rather than the entire site. */
	public @Nullable Boolean getPartial() {
		return this.partial;
	}

	/** Reason for block. */
	public Block reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for block. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * If the user is already blocked by a single block, overwrite the existing block. If the user
	 * is blocked more than once, this will fail—use the <var>id</var> parameter instead to specify
	 * which block to overwrite. Cannot be used together with <var>id</var> or <var>newblock</var>.
	 */
	public Block reblock(Boolean reblock) {
		this.reblock = reblock;
		return this;
	}

	/**
	 * If the user is already blocked by a single block, overwrite the existing block. If the user
	 * is blocked more than once, this will fail—use the <var>id</var> parameter instead to specify
	 * which block to overwrite. Cannot be used together with <var>id</var> or <var>newblock</var>.
	 */
	public @Nullable Boolean getReblock() {
		return this.reblock;
	}

	/** Change tags to apply to the entry in the block log. */
	public Block tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the block log. */
	public Block tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the block log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Block token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** User to block. Cannot be used together with <var>id</var>. */
	public Block user(String user) {
		this.user = user;
		return this;
	}

	/** User to block. Cannot be used together with <var>id</var>. */
	public @Nullable String getUser() {
		return this.user;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Block watchlistexpiry(Instant watchlistexpiry) {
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

	/** Watch the user's or IP address's user and talk pages. */
	public Block watchuser(Boolean watchuser) {
		this.watchuser = watchuser;
		return this;
	}

	/** Watch the user's or IP address's user and talk pages. */
	public @Nullable Boolean getWatchuser() {
		return this.watchuser;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Block(");
		{
			var __value_actionrestrictions = actionrestrictions;
			if (__value_actionrestrictions != null) {
				sb.append("actionrestrictions")
						.append("=")
						.append(
								__value_actionrestrictions.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_allowusertalk = allowusertalk;
			if (__value_allowusertalk != null) {
				sb.append("allowusertalk").append("=").append(__value_allowusertalk.toString());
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
			var __value_autoblock = autoblock;
			if (__value_autoblock != null) {
				sb.append("autoblock").append("=").append(__value_autoblock.toString());
				sb.append(", ");
			}
		}
		{
			var __value_createpagenamespacerestrictions = createpagenamespacerestrictions;
			if (__value_createpagenamespacerestrictions != null) {
				sb.append("createpagenamespacerestrictions")
						.append("=")
						.append(
								__value_createpagenamespacerestrictions.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_deferred = deferred;
			if (__value_deferred != null) {
				sb.append("deferred").append("=").append(__value_deferred.toString());
				sb.append(", ");
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				sb.append("expiry").append("=").append(__value_expiry);
				sb.append(", ");
			}
		}
		{
			var __value_hidename = hidename;
			if (__value_hidename != null) {
				sb.append("hidename").append("=").append(__value_hidename.toString());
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
			var __value_namespacerestrictions = namespacerestrictions;
			if (__value_namespacerestrictions != null) {
				sb.append("namespacerestrictions")
						.append("=")
						.append(
								__value_namespacerestrictions.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_newblock = newblock;
			if (__value_newblock != null) {
				sb.append("newblock").append("=").append(__value_newblock.toString());
				sb.append(", ");
			}
		}
		{
			var __value_nocreate = nocreate;
			if (__value_nocreate != null) {
				sb.append("nocreate").append("=").append(__value_nocreate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_noemail = noemail;
			if (__value_noemail != null) {
				sb.append("noemail").append("=").append(__value_noemail.toString());
				sb.append(", ");
			}
		}
		{
			var __value_pagerestrictions = pagerestrictions;
			if (__value_pagerestrictions != null) {
				sb.append("pagerestrictions")
						.append("=")
						.append(
								__value_pagerestrictions.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_partial = partial;
			if (__value_partial != null) {
				sb.append("partial").append("=").append(__value_partial.toString());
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
			var __value_reblock = reblock;
			if (__value_reblock != null) {
				sb.append("reblock").append("=").append(__value_reblock.toString());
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
			var __value_actionrestrictions = actionrestrictions;
			if (__value_actionrestrictions != null) {
				ctx.addParameter(
						"actionrestrictions",
						__value_actionrestrictions.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_allowusertalk = allowusertalk;
			if (__value_allowusertalk != null) {
				ctx.addParameter("allowusertalk", __value_allowusertalk.toString());
			}
		}
		{
			var __value_anononly = anononly;
			if (__value_anononly != null) {
				ctx.addParameter("anononly", __value_anononly.toString());
			}
		}
		{
			var __value_autoblock = autoblock;
			if (__value_autoblock != null) {
				ctx.addParameter("autoblock", __value_autoblock.toString());
			}
		}
		{
			var __value_createpagenamespacerestrictions = createpagenamespacerestrictions;
			if (__value_createpagenamespacerestrictions != null) {
				ctx.addParameter(
						"createpagenamespacerestrictions",
						__value_createpagenamespacerestrictions.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_deferred = deferred;
			if (__value_deferred != null) {
				ctx.addParameter("deferred", __value_deferred.toString());
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				ctx.addParameter("expiry", __value_expiry);
			}
		}
		{
			var __value_hidename = hidename;
			if (__value_hidename != null) {
				ctx.addParameter("hidename", __value_hidename.toString());
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id.toString());
			}
		}
		{
			var __value_namespacerestrictions = namespacerestrictions;
			if (__value_namespacerestrictions != null) {
				ctx.addParameter(
						"namespacerestrictions",
						__value_namespacerestrictions.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_newblock = newblock;
			if (__value_newblock != null) {
				ctx.addParameter("newblock", __value_newblock.toString());
			}
		}
		{
			var __value_nocreate = nocreate;
			if (__value_nocreate != null) {
				ctx.addParameter("nocreate", __value_nocreate.toString());
			}
		}
		{
			var __value_noemail = noemail;
			if (__value_noemail != null) {
				ctx.addParameter("noemail", __value_noemail.toString());
			}
		}
		{
			var __value_pagerestrictions = pagerestrictions;
			if (__value_pagerestrictions != null) {
				ctx.addParameter(
						"pagerestrictions",
						__value_pagerestrictions.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_partial = partial;
			if (__value_partial != null) {
				ctx.addParameter("partial", __value_partial.toString());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_reblock = reblock;
			if (__value_reblock != null) {
				ctx.addParameter("reblock", __value_reblock.toString());
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Block.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Block.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

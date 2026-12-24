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
import online.hegner.mwapigen.wikipedia.action.parameters.RollbackWatchlist;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Undo the last edit to the page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Rollback">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Rollback</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiRollback.php">includes/Api/ApiRollback.php</a>
 */
public class Rollback implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param user Name of the user whose edits are to be rolled back.
	 */
	public static Rollback create(@NonNull String user) {
		return new Rollback(user);
	}

	private Rollback(@NonNull String user) {
		this.user = user;
	}

	private @Nullable Boolean markbot;
	private @Nullable Long pageid;
	private @Nullable String summary;
	private @Nullable List<String> tags;
	private @Nullable String title;
	private @Nullable String token;
	private String user;
	private @Nullable RollbackWatchlist watchlist;
	private @Nullable Instant watchlistexpiry;

	/** Mark the reverted edits and the revert as bot edits. */
	public Rollback markbot(Boolean markbot) {
		this.markbot = markbot;
		return this;
	}

	/** Mark the reverted edits and the revert as bot edits. */
	public @Nullable Boolean getMarkbot() {
		return this.markbot;
	}

	/** Page ID of the page to roll back. Cannot be used together with <var>title</var>. */
	public Rollback pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/** Page ID of the page to roll back. Cannot be used together with <var>title</var>. */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/** Custom edit summary. If empty, default summary will be used. */
	public Rollback summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Custom edit summary. If empty, default summary will be used. */
	public @Nullable String getSummary() {
		return this.summary;
	}

	/** Tags to apply to the rollback. */
	public Rollback tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the rollback. */
	public Rollback tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the rollback. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/** Title of the page to roll back. Cannot be used together with <var>pageid</var>. */
	public Rollback title(String title) {
		this.title = title;
		return this;
	}

	/** Title of the page to roll back. Cannot be used together with <var>pageid</var>. */
	public @Nullable String getTitle() {
		return this.title;
	}

	public Rollback token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Name of the user whose edits are to be rolled back. */
	public String getUser() {
		return this.user;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Rollback watchlist(RollbackWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public @Nullable RollbackWatchlist getWatchlist() {
		return this.watchlist;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Rollback watchlistexpiry(Instant watchlistexpiry) {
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

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Rollback(");
		{
			var __value_markbot = markbot;
			if (__value_markbot != null) {
				sb.append("markbot").append("=").append(__value_markbot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				sb.append("pageid").append("=").append(__value_pageid.toString());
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
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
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
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				sb.append("watchlist").append("=").append(__value_watchlist.getJsonValue());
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_markbot = markbot;
			if (__value_markbot != null) {
				ctx.addParameter("markbot", __value_markbot.toString());
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
			}
		}
		token = ctx.requestToken(QueryTokensType.ROLLBACK);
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
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				ctx.addParameter("watchlist", __value_watchlist.getJsonValue());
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
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Rollback.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Rollback.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

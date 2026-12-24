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
import online.hegner.mwapigen.wikipedia.action.parameters.UndeleteWatchlist;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Undelete revisions of a deleted page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Undelete">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Undelete</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiUndelete.php">includes/Api/ApiUndelete.php</a>
 */
public class Undelete implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param title Title of the page to undelete.
	 */
	public static Undelete create(@NonNull String title) {
		return new Undelete(title);
	}

	private Undelete(@NonNull String title) {
		this.title = title;
	}

	private @Nullable List<Long> fileids;
	private @Nullable String reason;
	private @Nullable List<String> tags;
	private @Nullable List<Instant> timestamps;
	private String title;
	private @Nullable String token;
	private @Nullable Boolean undeletetalk;
	private @Nullable UndeleteWatchlist watchlist;
	private @Nullable Instant watchlistexpiry;

	/**
	 * IDs of the file revisions to restore. If both <var>timestamps</var> and <var>fileids</var>
	 * are empty, all will be restored.
	 */
	public Undelete fileids(Long fileids) {
		this.fileids = List.of(fileids);
		return this;
	}

	/**
	 * IDs of the file revisions to restore. If both <var>timestamps</var> and <var>fileids</var>
	 * are empty, all will be restored.
	 */
	public Undelete fileids(Long... fileids) {
		this.fileids = List.of(fileids);
		return this;
	}

	/**
	 * IDs of the file revisions to restore. If both <var>timestamps</var> and <var>fileids</var>
	 * are empty, all will be restored.
	 */
	public @Nullable List<Long> getFileids() {
		return this.fileids;
	}

	/** Reason for restoring. */
	public Undelete reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for restoring. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public Undelete tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public Undelete tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/**
	 * Timestamps of the revisions to undelete. If both <var>timestamps</var> and <var>fileids</var>
	 * are empty, all will be undeleted.
	 */
	public Undelete timestamps(Instant timestamps) {
		this.timestamps = List.of(timestamps);
		return this;
	}

	/**
	 * Timestamps of the revisions to undelete. If both <var>timestamps</var> and <var>fileids</var>
	 * are empty, all will be undeleted.
	 */
	public Undelete timestamps(Instant... timestamps) {
		this.timestamps = List.of(timestamps);
		return this;
	}

	/**
	 * Timestamps of the revisions to undelete. If both <var>timestamps</var> and <var>fileids</var>
	 * are empty, all will be undeleted.
	 */
	public @Nullable List<Instant> getTimestamps() {
		return this.timestamps;
	}

	/** Title of the page to undelete. */
	public String getTitle() {
		return this.title;
	}

	public Undelete token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Undelete all revisions of the associated talk page, if any. */
	public Undelete undeletetalk(Boolean undeletetalk) {
		this.undeletetalk = undeletetalk;
		return this;
	}

	/** Undelete all revisions of the associated talk page, if any. */
	public @Nullable Boolean getUndeletetalk() {
		return this.undeletetalk;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Undelete watchlist(UndeleteWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public @Nullable UndeleteWatchlist getWatchlist() {
		return this.watchlist;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Undelete watchlistexpiry(Instant watchlistexpiry) {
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
		var sb = new StringBuilder().append("Undelete(");
		{
			var __value_fileids = fileids;
			if (__value_fileids != null) {
				sb.append("fileids")
						.append("=")
						.append(
								__value_fileids.stream()
										.map(v -> v.toString())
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
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_timestamps = timestamps;
			if (__value_timestamps != null) {
				sb.append("timestamps")
						.append("=")
						.append(
								__value_timestamps.stream()
										.map(v ->
												v.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
														.toString())
										.collect(Collectors.joining("|")));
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
			var __value_undeletetalk = undeletetalk;
			if (__value_undeletetalk != null) {
				sb.append("undeletetalk").append("=").append(__value_undeletetalk.toString());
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
			var __value_fileids = fileids;
			if (__value_fileids != null) {
				ctx.addParameter(
						"fileids",
						__value_fileids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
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
			var __value_timestamps = timestamps;
			if (__value_timestamps != null) {
				ctx.addParameter(
						"timestamps",
						__value_timestamps.stream()
								.map(v ->
										v.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
												.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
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
			var __value_undeletetalk = undeletetalk;
			if (__value_undeletetalk != null) {
				ctx.addParameter("undeletetalk", __value_undeletetalk.toString());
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
			c.accept(Undelete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Undelete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

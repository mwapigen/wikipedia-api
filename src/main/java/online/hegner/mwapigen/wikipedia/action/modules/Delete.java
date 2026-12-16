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
import online.hegner.mwapigen.wikipedia.action.responses.DeleteResponse;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.DeleteWatchlist;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Delete a page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Delete">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Delete</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiDelete.php">includes/Api/ApiDelete.php</a>
 */
public class Delete
		implements Module, TokenModule, MainActionModule, ResponseAction<DeleteResponse> {
	/**
	 * @param title Title of the page to delete. Cannot be used together with <var>pageid</var>.
	 */
	public static Delete create(@NonNull ContainsPageRef title) {
		return new Delete(title);
	}

	private Delete(@NonNull ContainsPageRef title) {
		this.title = title;
	}

	private @Nullable Boolean deletetalk;
	private @Nullable String oldimage;
	private @Nullable String reason;
	private @Nullable List<String> tags;
	private @Nullable String token;
	private @Nullable DeleteWatchlist watchlist;
	private @Nullable Instant watchlistexpiry;
	private ContainsPageRef title;

	/** Delete the talk page, if it exists. */
	public Delete deletetalk(Boolean deletetalk) {
		this.deletetalk = deletetalk;
		return this;
	}

	/** Delete the talk page, if it exists. */
	public @Nullable Boolean getDeletetalk() {
		return this.deletetalk;
	}

	/**
	 * The name of the old image to delete as provided by
	 * [[Special:ApiHelp/query+imageinfo|action=query&prop=imageinfo&iiprop=archivename]].
	 */
	public Delete oldimage(String oldimage) {
		this.oldimage = oldimage;
		return this;
	}

	/**
	 * The name of the old image to delete as provided by
	 * [[Special:ApiHelp/query+imageinfo|action=query&prop=imageinfo&iiprop=archivename]].
	 */
	public @Nullable String getOldimage() {
		return this.oldimage;
	}

	/** Reason for the deletion. If not set, an automatically generated reason will be used. */
	public Delete reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the deletion. If not set, an automatically generated reason will be used. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public Delete tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public Delete tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Delete token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Delete watchlist(DeleteWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public @Nullable DeleteWatchlist getWatchlist() {
		return this.watchlist;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Delete watchlistexpiry(Instant watchlistexpiry) {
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

	public ContainsPageRef getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<DeleteResponse> responseType() {
		return DeleteResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Delete(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_deletetalk = deletetalk;
			if (__value_deletetalk != null) {
				sb.append("deletetalk").append("=").append(__value_deletetalk.toString());
				sb.append(", ");
			}
		}
		{
			var __value_oldimage = oldimage;
			if (__value_oldimage != null) {
				sb.append("oldimage").append("=").append(__value_oldimage);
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
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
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
			var __page_title = title;
			if (__page_title != null) {
				var ref = __page_title.requirePageRef();
				if (ref.hasId()) {
					ctx.addParameter("pageid", ref.getId());
				} else {
					ctx.addParameter("title", __page_title.requirePageTitle().toFullTitle());
				}
			}
		}
		{
			var __value_deletetalk = deletetalk;
			if (__value_deletetalk != null) {
				ctx.addParameter("deletetalk", __value_deletetalk.toString());
			}
		}
		{
			var __value_oldimage = oldimage;
			if (__value_oldimage != null) {
				ctx.addParameter("oldimage", __value_oldimage);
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
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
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
		public void forEachModule(Consumer<Module> c) {
			c.accept(Delete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Delete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

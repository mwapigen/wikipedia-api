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
import online.hegner.mwapigen.wikipedia.action.parameters.EditmassmessagelistWatchlist;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Edit a mass message delivery list.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:MassMessage/API">https://www.mediawiki.org/wiki/Extension:MassMessage/API</a>
 */
public class Editmassmessagelist
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param spamlist Title of the delivery list to update.
	 */
	public static Editmassmessagelist create(@NonNull String spamlist) {
		return new Editmassmessagelist(spamlist);
	}

	private Editmassmessagelist(@NonNull String spamlist) {
		this.spamlist = spamlist;
	}

	private @Nullable List<String> add;
	private @Nullable String description;
	private @Nullable Boolean minor;
	private @Nullable List<String> remove;
	private String spamlist;
	private @Nullable String token;
	private @Nullable EditmassmessagelistWatchlist watchlist;

	/** Titles to add to the list. */
	public Editmassmessagelist add(String add) {
		this.add = List.of(add);
		return this;
	}

	/** Titles to add to the list. */
	public Editmassmessagelist add(String... add) {
		this.add = List.of(add);
		return this;
	}

	/** Titles to add to the list. */
	public @Nullable List<String> getAdd() {
		return this.add;
	}

	/** New description for the delivery list. */
	public Editmassmessagelist description(String description) {
		this.description = description;
		return this;
	}

	/** New description for the delivery list. */
	public @Nullable String getDescription() {
		return this.description;
	}

	/** Whether the edit should be marked as minor in the history of the list. */
	public Editmassmessagelist minor(Boolean minor) {
		this.minor = minor;
		return this;
	}

	/** Whether the edit should be marked as minor in the history of the list. */
	public @Nullable Boolean getMinor() {
		return this.minor;
	}

	/** Titles to remove from the list. */
	public Editmassmessagelist remove(String remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** Titles to remove from the list. */
	public Editmassmessagelist remove(String... remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** Titles to remove from the list. */
	public @Nullable List<String> getRemove() {
		return this.remove;
	}

	/** Title of the delivery list to update. */
	public String getSpamlist() {
		return this.spamlist;
	}

	public Editmassmessagelist token(String token) {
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
	public Editmassmessagelist watchlist(EditmassmessagelistWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public @Nullable EditmassmessagelistWatchlist getWatchlist() {
		return this.watchlist;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Editmassmessagelist(");
		{
			var __value_add = add;
			if (__value_add != null) {
				sb.append("add")
						.append("=")
						.append(__value_add.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_description = description;
			if (__value_description != null) {
				sb.append("description").append("=").append(__value_description);
				sb.append(", ");
			}
		}
		{
			var __value_minor = minor;
			if (__value_minor != null) {
				sb.append("minor").append("=").append(__value_minor.toString());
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
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_spamlist = spamlist;
			if (__value_spamlist != null) {
				sb.append("spamlist").append("=").append(__value_spamlist);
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_add = add;
			if (__value_add != null) {
				ctx.addParameter(
						"add", __value_add.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_description = description;
			if (__value_description != null) {
				ctx.addParameter("description", __value_description);
			}
		}
		{
			var __value_minor = minor;
			if (__value_minor != null) {
				ctx.addParameter("minor", __value_minor.toString());
			}
		}
		{
			var __value_remove = remove;
			if (__value_remove != null) {
				ctx.addParameter(
						"remove",
						__value_remove.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_spamlist = spamlist;
			if (__value_spamlist != null) {
				ctx.addParameter("spamlist", __value_spamlist);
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
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Editmassmessagelist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Editmassmessagelist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

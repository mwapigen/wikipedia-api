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
import online.hegner.mwapigen.wikipedia.action.parameters.FeedwatchlistFeedformat;
import online.hegner.mwapigen.wikipedia.action.parameters.FeedwatchlistWlshow;
import online.hegner.mwapigen.wikipedia.action.parameters.FeedwatchlistWltype;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Returns a watchlist feed.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watchlist_feed">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watchlist_feed</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFeedWatchlist.php">includes/Api/ApiFeedWatchlist.php</a>
 */
public class Feedwatchlist implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Feedwatchlist create() {
		return new Feedwatchlist();
	}

	private Feedwatchlist() {}

	private @Nullable Boolean allrev;
	private @Nullable FeedwatchlistFeedformat feedformat;
	private @Nullable Long hours;
	private @Nullable Boolean linktosections;
	private @Nullable String wlexcludeuser;
	private @Nullable String wlowner;
	private @Nullable List<FeedwatchlistWlshow> wlshow;
	private @Nullable String wltoken;
	private @Nullable List<FeedwatchlistWltype> wltype;

	public Feedwatchlist allrev(Boolean allrev) {
		this.allrev = allrev;
		return this;
	}

	public @Nullable Boolean getAllrev() {
		return this.allrev;
	}

	/** The format of the feed. This parameter overrides the <code>format</code> parameter. */
	public Feedwatchlist feedformat(FeedwatchlistFeedformat feedformat) {
		this.feedformat = feedformat;
		return this;
	}

	/** The format of the feed. This parameter overrides the <code>format</code> parameter. */
	public @Nullable FeedwatchlistFeedformat getFeedformat() {
		return this.feedformat;
	}

	/** List pages modified within this many hours from now. */
	public Feedwatchlist hours(Long hours) {
		this.hours = hours;
		return this;
	}

	/** List pages modified within this many hours from now. */
	public @Nullable Long getHours() {
		return this.hours;
	}

	/** Link directly to changed sections if possible. */
	public Feedwatchlist linktosections(Boolean linktosections) {
		this.linktosections = linktosections;
		return this;
	}

	/** Link directly to changed sections if possible. */
	public @Nullable Boolean getLinktosections() {
		return this.linktosections;
	}

	public Feedwatchlist wlexcludeuser(String wlexcludeuser) {
		this.wlexcludeuser = wlexcludeuser;
		return this;
	}

	public @Nullable String getWlexcludeuser() {
		return this.wlexcludeuser;
	}

	public Feedwatchlist wlowner(String wlowner) {
		this.wlowner = wlowner;
		return this;
	}

	public @Nullable String getWlowner() {
		return this.wlowner;
	}

	public Feedwatchlist wlshow(FeedwatchlistWlshow wlshow) {
		this.wlshow = List.of(wlshow);
		return this;
	}

	public Feedwatchlist wlshow(FeedwatchlistWlshow... wlshow) {
		this.wlshow = List.of(wlshow);
		return this;
	}

	public @Nullable List<FeedwatchlistWlshow> getWlshow() {
		return this.wlshow;
	}

	public Feedwatchlist wltoken(String wltoken) {
		this.wltoken = wltoken;
		return this;
	}

	public @Nullable String getWltoken() {
		return this.wltoken;
	}

	public Feedwatchlist wltype(FeedwatchlistWltype wltype) {
		this.wltype = List.of(wltype);
		return this;
	}

	public Feedwatchlist wltype(FeedwatchlistWltype... wltype) {
		this.wltype = List.of(wltype);
		return this;
	}

	public @Nullable List<FeedwatchlistWltype> getWltype() {
		return this.wltype;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Feedwatchlist(");
		{
			var __value_allrev = allrev;
			if (__value_allrev != null) {
				sb.append("allrev").append("=").append(__value_allrev.toString());
				sb.append(", ");
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				sb.append("feedformat").append("=").append(__value_feedformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_hours = hours;
			if (__value_hours != null) {
				sb.append("hours").append("=").append(__value_hours.toString());
				sb.append(", ");
			}
		}
		{
			var __value_linktosections = linktosections;
			if (__value_linktosections != null) {
				sb.append("linktosections").append("=").append(__value_linktosections.toString());
				sb.append(", ");
			}
		}
		{
			var __value_wlexcludeuser = wlexcludeuser;
			if (__value_wlexcludeuser != null) {
				sb.append("wlexcludeuser").append("=").append(__value_wlexcludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_wlowner = wlowner;
			if (__value_wlowner != null) {
				sb.append("wlowner").append("=").append(__value_wlowner);
				sb.append(", ");
			}
		}
		{
			var __value_wlshow = wlshow;
			if (__value_wlshow != null) {
				sb.append("wlshow")
						.append("=")
						.append(
								__value_wlshow.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_wltoken = wltoken;
			if (__value_wltoken != null) {
				sb.append("wltoken").append("=").append(__value_wltoken);
				sb.append(", ");
			}
		}
		{
			var __value_wltype = wltype;
			if (__value_wltype != null) {
				sb.append("wltype")
						.append("=")
						.append(
								__value_wltype.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_allrev = allrev;
			if (__value_allrev != null) {
				ctx.addParameter("allrev", __value_allrev.toString());
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				ctx.addParameter("feedformat", __value_feedformat.getJsonValue());
			}
		}
		{
			var __value_hours = hours;
			if (__value_hours != null) {
				ctx.addParameter("hours", __value_hours.toString());
			}
		}
		{
			var __value_linktosections = linktosections;
			if (__value_linktosections != null) {
				ctx.addParameter("linktosections", __value_linktosections.toString());
			}
		}
		{
			var __value_wlexcludeuser = wlexcludeuser;
			if (__value_wlexcludeuser != null) {
				ctx.addParameter("wlexcludeuser", __value_wlexcludeuser);
			}
		}
		{
			var __value_wlowner = wlowner;
			if (__value_wlowner != null) {
				ctx.addParameter("wlowner", __value_wlowner);
			}
		}
		{
			var __value_wlshow = wlshow;
			if (__value_wlshow != null) {
				ctx.addParameter(
						"wlshow",
						__value_wlshow.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_wltoken = wltoken;
			if (__value_wltoken != null) {
				ctx.addParameter("wltoken", __value_wltoken);
			}
		}
		{
			var __value_wltype = wltype;
			if (__value_wltype != null) {
				ctx.addParameter(
						"wltype",
						__value_wltype.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(Feedwatchlist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Feedwatchlist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

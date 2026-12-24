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
import online.hegner.mwapigen.wikipedia.action.parameters.FeedcontributionsFeedformat;
import online.hegner.mwapigen.wikipedia.action.parameters.FeedcontributionsTagfilter;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Returns a user's contributions feed.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Feedcontributions">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Feedcontributions</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFeedContributions.php">includes/Api/ApiFeedContributions.php</a>
 */
public class Feedcontributions implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param user What users to get the contributions for.
	 */
	public static Feedcontributions create(@NonNull String user) {
		return new Feedcontributions(user);
	}

	private Feedcontributions(@NonNull String user) {
		this.user = user;
	}

	private @Nullable Boolean deletedonly;
	private @Nullable FeedcontributionsFeedformat feedformat;
	private @Nullable Boolean hideminor;
	private @Nullable Long month;
	private @Nullable NS namespace;
	private @Nullable Boolean newonly;
	private @Nullable Boolean showsizediff;
	private @Nullable List<FeedcontributionsTagfilter> tagfilter;
	private @Nullable Boolean toponly;
	private String user;
	private @Nullable Long year;

	/** Show only deleted contributions. */
	public Feedcontributions deletedonly(Boolean deletedonly) {
		this.deletedonly = deletedonly;
		return this;
	}

	/** Show only deleted contributions. */
	public @Nullable Boolean getDeletedonly() {
		return this.deletedonly;
	}

	/** The format of the feed. This parameter overrides the <code>format</code> parameter. */
	public Feedcontributions feedformat(FeedcontributionsFeedformat feedformat) {
		this.feedformat = feedformat;
		return this;
	}

	/** The format of the feed. This parameter overrides the <code>format</code> parameter. */
	public @Nullable FeedcontributionsFeedformat getFeedformat() {
		return this.feedformat;
	}

	/** Hide minor edits. */
	public Feedcontributions hideminor(Boolean hideminor) {
		this.hideminor = hideminor;
		return this;
	}

	/** Hide minor edits. */
	public @Nullable Boolean getHideminor() {
		return this.hideminor;
	}

	/** From month (and earlier). */
	public Feedcontributions month(Long month) {
		this.month = month;
		return this;
	}

	/** From month (and earlier). */
	public @Nullable Long getMonth() {
		return this.month;
	}

	/** Which namespace to filter the contributions by. */
	public Feedcontributions namespace(NS namespace) {
		this.namespace = namespace;
		return this;
	}

	/** Which namespace to filter the contributions by. */
	public @Nullable NS getNamespace() {
		return this.namespace;
	}

	/** Only show edits that are page creations. */
	public Feedcontributions newonly(Boolean newonly) {
		this.newonly = newonly;
		return this;
	}

	/** Only show edits that are page creations. */
	public @Nullable Boolean getNewonly() {
		return this.newonly;
	}

	/** Show the size difference between revisions. */
	public Feedcontributions showsizediff(Boolean showsizediff) {
		this.showsizediff = showsizediff;
		return this;
	}

	/** Show the size difference between revisions. */
	public @Nullable Boolean getShowsizediff() {
		return this.showsizediff;
	}

	/** Only show contributions that have these tags. */
	public Feedcontributions tagfilter(FeedcontributionsTagfilter tagfilter) {
		this.tagfilter = List.of(tagfilter);
		return this;
	}

	/** Only show contributions that have these tags. */
	public Feedcontributions tagfilter(FeedcontributionsTagfilter... tagfilter) {
		this.tagfilter = List.of(tagfilter);
		return this;
	}

	/** Only show contributions that have these tags. */
	public @Nullable List<FeedcontributionsTagfilter> getTagfilter() {
		return this.tagfilter;
	}

	/** Only show edits that are the latest revisions. */
	public Feedcontributions toponly(Boolean toponly) {
		this.toponly = toponly;
		return this;
	}

	/** Only show edits that are the latest revisions. */
	public @Nullable Boolean getToponly() {
		return this.toponly;
	}

	/** What users to get the contributions for. */
	public String getUser() {
		return this.user;
	}

	/** From year (and earlier). */
	public Feedcontributions year(Long year) {
		this.year = year;
		return this;
	}

	/** From year (and earlier). */
	public @Nullable Long getYear() {
		return this.year;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Feedcontributions(");
		{
			var __value_deletedonly = deletedonly;
			if (__value_deletedonly != null) {
				sb.append("deletedonly").append("=").append(__value_deletedonly.toString());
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
			var __value_hideminor = hideminor;
			if (__value_hideminor != null) {
				sb.append("hideminor").append("=").append(__value_hideminor.toString());
				sb.append(", ");
			}
		}
		{
			var __value_month = month;
			if (__value_month != null) {
				sb.append("month").append("=").append(__value_month.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("namespace")
						.append("=")
						.append(Integer.toString(__value_namespace.getId()));
				sb.append(", ");
			}
		}
		{
			var __value_newonly = newonly;
			if (__value_newonly != null) {
				sb.append("newonly").append("=").append(__value_newonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showsizediff = showsizediff;
			if (__value_showsizediff != null) {
				sb.append("showsizediff").append("=").append(__value_showsizediff.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tagfilter = tagfilter;
			if (__value_tagfilter != null) {
				sb.append("tagfilter")
						.append("=")
						.append(
								__value_tagfilter.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_toponly = toponly;
			if (__value_toponly != null) {
				sb.append("toponly").append("=").append(__value_toponly.toString());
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
			var __value_year = year;
			if (__value_year != null) {
				sb.append("year").append("=").append(__value_year.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_deletedonly = deletedonly;
			if (__value_deletedonly != null) {
				ctx.addParameter("deletedonly", __value_deletedonly.toString());
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				ctx.addParameter("feedformat", __value_feedformat.getJsonValue());
			}
		}
		{
			var __value_hideminor = hideminor;
			if (__value_hideminor != null) {
				ctx.addParameter("hideminor", __value_hideminor.toString());
			}
		}
		{
			var __value_month = month;
			if (__value_month != null) {
				ctx.addParameter("month", __value_month.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("namespace", Integer.toString(__value_namespace.getId()));
			}
		}
		{
			var __value_newonly = newonly;
			if (__value_newonly != null) {
				ctx.addParameter("newonly", __value_newonly.toString());
			}
		}
		{
			var __value_showsizediff = showsizediff;
			if (__value_showsizediff != null) {
				ctx.addParameter("showsizediff", __value_showsizediff.toString());
			}
		}
		{
			var __value_tagfilter = tagfilter;
			if (__value_tagfilter != null) {
				__value_tagfilter.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("tagfilter", __supported);
				});
				ctx.addParameter(
						"tagfilter",
						__value_tagfilter.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_toponly = toponly;
			if (__value_toponly != null) {
				ctx.addParameter("toponly", __value_toponly.toString());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("user", __value_user);
			}
		}
		{
			var __value_year = year;
			if (__value_year != null) {
				ctx.addParameter("year", __value_year.toString());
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
			c.accept(Feedcontributions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Feedcontributions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

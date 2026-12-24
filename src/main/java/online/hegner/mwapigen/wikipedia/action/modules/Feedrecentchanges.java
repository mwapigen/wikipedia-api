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
import online.hegner.mwapigen.wikipedia.action.parameters.FeedrecentchangesFeedformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Returns a recent changes feed.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Feedrecentchanges">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Feedrecentchanges</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFeedRecentChanges.php">includes/Api/ApiFeedRecentChanges.php</a>
 */
public class Feedrecentchanges implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Feedrecentchanges create() {
		return new Feedrecentchanges();
	}

	private Feedrecentchanges() {}

	private @Nullable Boolean associated;
	private @Nullable Long days;
	private @Nullable FeedrecentchangesFeedformat feedformat;
	private @Nullable Boolean hideanons;
	private @Nullable Boolean hidebots;
	private @Nullable Boolean hidecategorization;
	private @Nullable Boolean hideliu;
	private @Nullable Boolean hideminor;
	private @Nullable Boolean hidemyself;
	private @Nullable Boolean hidepatrolled;
	private @Nullable Boolean invert;
	private @Nullable Boolean inverttags;
	private @Nullable Long limit;
	private @Nullable NS namespace;
	private @Nullable Boolean showlinkedto;
	private @Nullable String tagfilter;
	private @Nullable String target;
	private @Nullable Integer limitOverride;

	/** Include associated (talk or main) namespace. */
	public Feedrecentchanges associated(Boolean associated) {
		this.associated = associated;
		return this;
	}

	/** Include associated (talk or main) namespace. */
	public @Nullable Boolean getAssociated() {
		return this.associated;
	}

	/** Days to limit the results to. */
	public Feedrecentchanges days(Long days) {
		this.days = days;
		return this;
	}

	/** Days to limit the results to. */
	public @Nullable Long getDays() {
		return this.days;
	}

	/** The format of the feed. This parameter overrides the <code>format</code> parameter. */
	public Feedrecentchanges feedformat(FeedrecentchangesFeedformat feedformat) {
		this.feedformat = feedformat;
		return this;
	}

	/** The format of the feed. This parameter overrides the <code>format</code> parameter. */
	public @Nullable FeedrecentchangesFeedformat getFeedformat() {
		return this.feedformat;
	}

	/** Hide changes made by anonymous users. */
	public Feedrecentchanges hideanons(Boolean hideanons) {
		this.hideanons = hideanons;
		return this;
	}

	/** Hide changes made by anonymous users. */
	public @Nullable Boolean getHideanons() {
		return this.hideanons;
	}

	/** Hide changes made by bots. */
	public Feedrecentchanges hidebots(Boolean hidebots) {
		this.hidebots = hidebots;
		return this;
	}

	/** Hide changes made by bots. */
	public @Nullable Boolean getHidebots() {
		return this.hidebots;
	}

	/** Hide category membership changes. */
	public Feedrecentchanges hidecategorization(Boolean hidecategorization) {
		this.hidecategorization = hidecategorization;
		return this;
	}

	/** Hide category membership changes. */
	public @Nullable Boolean getHidecategorization() {
		return this.hidecategorization;
	}

	/** Hide changes made by registered users. */
	public Feedrecentchanges hideliu(Boolean hideliu) {
		this.hideliu = hideliu;
		return this;
	}

	/** Hide changes made by registered users. */
	public @Nullable Boolean getHideliu() {
		return this.hideliu;
	}

	/** Hide minor changes. */
	public Feedrecentchanges hideminor(Boolean hideminor) {
		this.hideminor = hideminor;
		return this;
	}

	/** Hide minor changes. */
	public @Nullable Boolean getHideminor() {
		return this.hideminor;
	}

	/** Hide changes made by the current user. */
	public Feedrecentchanges hidemyself(Boolean hidemyself) {
		this.hidemyself = hidemyself;
		return this;
	}

	/** Hide changes made by the current user. */
	public @Nullable Boolean getHidemyself() {
		return this.hidemyself;
	}

	/** Hide patrolled changes. */
	public Feedrecentchanges hidepatrolled(Boolean hidepatrolled) {
		this.hidepatrolled = hidepatrolled;
		return this;
	}

	/** Hide patrolled changes. */
	public @Nullable Boolean getHidepatrolled() {
		return this.hidepatrolled;
	}

	/** All namespaces but the selected one. */
	public Feedrecentchanges invert(Boolean invert) {
		this.invert = invert;
		return this;
	}

	/** All namespaces but the selected one. */
	public @Nullable Boolean getInvert() {
		return this.invert;
	}

	/** All edits except ones tagged with the selected ones. */
	public Feedrecentchanges inverttags(Boolean inverttags) {
		this.inverttags = inverttags;
		return this;
	}

	/** All edits except ones tagged with the selected ones. */
	public @Nullable Boolean getInverttags() {
		return this.inverttags;
	}

	/** Maximum number of results to return. */
	public Feedrecentchanges limit(Long limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of results to return. */
	public @Nullable Long getLimit() {
		return this.limit;
	}

	/** Namespace to limit the results to. */
	public Feedrecentchanges namespace(NS namespace) {
		this.namespace = namespace;
		return this;
	}

	/** Namespace to limit the results to. */
	public @Nullable NS getNamespace() {
		return this.namespace;
	}

	/** Show changes on pages linked to the selected page instead. */
	public Feedrecentchanges showlinkedto(Boolean showlinkedto) {
		this.showlinkedto = showlinkedto;
		return this;
	}

	/** Show changes on pages linked to the selected page instead. */
	public @Nullable Boolean getShowlinkedto() {
		return this.showlinkedto;
	}

	/** Filter by tag. */
	public Feedrecentchanges tagfilter(String tagfilter) {
		this.tagfilter = tagfilter;
		return this;
	}

	/** Filter by tag. */
	public @Nullable String getTagfilter() {
		return this.tagfilter;
	}

	/** Show only changes on pages linked from this page. */
	public Feedrecentchanges target(String target) {
		this.target = target;
		return this;
	}

	/** Show only changes on pages linked from this page. */
	public @Nullable String getTarget() {
		return this.target;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Feedrecentchanges(");
		{
			var __value_associated = associated;
			if (__value_associated != null) {
				sb.append("associated").append("=").append(__value_associated.toString());
				sb.append(", ");
			}
		}
		{
			var __value_days = days;
			if (__value_days != null) {
				sb.append("days").append("=").append(__value_days.toString());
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
			var __value_hideanons = hideanons;
			if (__value_hideanons != null) {
				sb.append("hideanons").append("=").append(__value_hideanons.toString());
				sb.append(", ");
			}
		}
		{
			var __value_hidebots = hidebots;
			if (__value_hidebots != null) {
				sb.append("hidebots").append("=").append(__value_hidebots.toString());
				sb.append(", ");
			}
		}
		{
			var __value_hidecategorization = hidecategorization;
			if (__value_hidecategorization != null) {
				sb.append("hidecategorization")
						.append("=")
						.append(__value_hidecategorization.toString());
				sb.append(", ");
			}
		}
		{
			var __value_hideliu = hideliu;
			if (__value_hideliu != null) {
				sb.append("hideliu").append("=").append(__value_hideliu.toString());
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
			var __value_hidemyself = hidemyself;
			if (__value_hidemyself != null) {
				sb.append("hidemyself").append("=").append(__value_hidemyself.toString());
				sb.append(", ");
			}
		}
		{
			var __value_hidepatrolled = hidepatrolled;
			if (__value_hidepatrolled != null) {
				sb.append("hidepatrolled").append("=").append(__value_hidepatrolled.toString());
				sb.append(", ");
			}
		}
		{
			var __value_invert = invert;
			if (__value_invert != null) {
				sb.append("invert").append("=").append(__value_invert.toString());
				sb.append(", ");
			}
		}
		{
			var __value_inverttags = inverttags;
			if (__value_inverttags != null) {
				sb.append("inverttags").append("=").append(__value_inverttags.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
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
			var __value_showlinkedto = showlinkedto;
			if (__value_showlinkedto != null) {
				sb.append("showlinkedto").append("=").append(__value_showlinkedto.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tagfilter = tagfilter;
			if (__value_tagfilter != null) {
				sb.append("tagfilter").append("=").append(__value_tagfilter);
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_associated = associated;
			if (__value_associated != null) {
				ctx.addParameter("associated", __value_associated.toString());
			}
		}
		{
			var __value_days = days;
			if (__value_days != null) {
				ctx.addParameter("days", __value_days.toString());
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				ctx.addParameter("feedformat", __value_feedformat.getJsonValue());
			}
		}
		{
			var __value_hideanons = hideanons;
			if (__value_hideanons != null) {
				ctx.addParameter("hideanons", __value_hideanons.toString());
			}
		}
		{
			var __value_hidebots = hidebots;
			if (__value_hidebots != null) {
				ctx.addParameter("hidebots", __value_hidebots.toString());
			}
		}
		{
			var __value_hidecategorization = hidecategorization;
			if (__value_hidecategorization != null) {
				ctx.addParameter("hidecategorization", __value_hidecategorization.toString());
			}
		}
		{
			var __value_hideliu = hideliu;
			if (__value_hideliu != null) {
				ctx.addParameter("hideliu", __value_hideliu.toString());
			}
		}
		{
			var __value_hideminor = hideminor;
			if (__value_hideminor != null) {
				ctx.addParameter("hideminor", __value_hideminor.toString());
			}
		}
		{
			var __value_hidemyself = hidemyself;
			if (__value_hidemyself != null) {
				ctx.addParameter("hidemyself", __value_hidemyself.toString());
			}
		}
		{
			var __value_hidepatrolled = hidepatrolled;
			if (__value_hidepatrolled != null) {
				ctx.addParameter("hidepatrolled", __value_hidepatrolled.toString());
			}
		}
		{
			var __value_invert = invert;
			if (__value_invert != null) {
				ctx.addParameter("invert", __value_invert.toString());
			}
		}
		{
			var __value_inverttags = inverttags;
			if (__value_inverttags != null) {
				ctx.addParameter("inverttags", __value_inverttags.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("limit", effectiveLimit);
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("namespace", Integer.toString(__value_namespace.getId()));
			}
		}
		{
			var __value_showlinkedto = showlinkedto;
			if (__value_showlinkedto != null) {
				ctx.addParameter("showlinkedto", __value_showlinkedto.toString());
			}
		}
		{
			var __value_tagfilter = tagfilter;
			if (__value_tagfilter != null) {
				ctx.addParameter("tagfilter", __value_tagfilter);
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("target", __value_target);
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
			c.accept(Feedrecentchanges.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Feedrecentchanges.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.PagetriagelistDir;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Get a list of page IDs for building a PageTriage queue. */
public class Pagetriagelist implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Pagetriagelist create() {
		return new Pagetriagelist();
	}

	private Pagetriagelist() {}

	private @Nullable Long afc_state;
	private @Nullable Boolean blocked_users;
	private @Nullable Instant date_range_from;
	private @Nullable Instant date_range_to;
	private @Nullable PagetriagelistDir dir;
	private @Nullable Boolean hideownpages;
	private @Nullable String keyword;
	private @Nullable Boolean learners;
	private @Nullable Long limit;
	private @Nullable Long namespace;
	private @Nullable Boolean no_category;
	private @Nullable Boolean no_inbound_links;
	private @Nullable Boolean non_autoconfirmed_users;
	private @Nullable Long page_id;
	private @Nullable Long pageoffset;
	private @Nullable Boolean recreated;
	private @Nullable Boolean show_predicted_class_b;
	private @Nullable Boolean show_predicted_class_c;
	private @Nullable Boolean show_predicted_class_featured;
	private @Nullable Boolean show_predicted_class_good;
	private @Nullable Boolean show_predicted_class_start;
	private @Nullable Boolean show_predicted_class_stub;
	private @Nullable Boolean show_predicted_issues_attack;
	private @Nullable Boolean show_predicted_issues_copyvio;
	private @Nullable Boolean show_predicted_issues_none;
	private @Nullable Boolean show_predicted_issues_spam;
	private @Nullable Boolean show_predicted_issues_vandalism;
	private @Nullable Boolean showautopatrolled;
	private @Nullable Boolean showbots;
	private @Nullable Boolean showdeleted;
	private @Nullable Boolean showothers;
	private @Nullable Boolean showredirs;
	private @Nullable Boolean showreviewed;
	private @Nullable Boolean showunreviewed;
	private @Nullable Boolean unreferenced;
	private @Nullable List<String> username;
	private @Nullable Integer limitOverride;

	/** Which Articles-for-Creation state to show. */
	public Pagetriagelist afc_state(Long afc_state) {
		this.afc_state = afc_state;
		return this;
	}

	/** Which Articles-for-Creation state to show. */
	public @Nullable Long getAfc_state() {
		return this.afc_state;
	}

	/** Whether to show only pages created by blocked users. */
	public Pagetriagelist blocked_users(Boolean blocked_users) {
		this.blocked_users = blocked_users;
		return this;
	}

	/** Whether to show only pages created by blocked users. */
	public @Nullable Boolean getBlocked_users() {
		return this.blocked_users;
	}

	/** Show only pages created on this date and after. */
	public Pagetriagelist date_range_from(Instant date_range_from) {
		this.date_range_from = date_range_from;
		return this;
	}

	/** Show only pages created on this date and after. */
	public @Nullable Instant getDate_range_from() {
		return this.date_range_from;
	}

	/** Show only pages created on this date and before. */
	public Pagetriagelist date_range_to(Instant date_range_to) {
		this.date_range_to = date_range_to;
		return this;
	}

	/** Show only pages created on this date and before. */
	public @Nullable Instant getDate_range_to() {
		return this.date_range_to;
	}

	/**
	 * The direction the list should be sorted in - oldestfirst, newestfirst, oldestreview or
	 * newestreview.
	 */
	public Pagetriagelist dir(PagetriagelistDir dir) {
		this.dir = dir;
		return this;
	}

	/**
	 * The direction the list should be sorted in - oldestfirst, newestfirst, oldestreview or
	 * newestreview.
	 */
	public @Nullable PagetriagelistDir getDir() {
		return this.dir;
	}

	/** Whether to hide pages created by the current user. */
	public Pagetriagelist hideownpages(Boolean hideownpages) {
		this.hideownpages = hideownpages;
		return this;
	}

	/** Whether to hide pages created by the current user. */
	public @Nullable Boolean getHideownpages() {
		return this.hideownpages;
	}

	/** Show only pages with this keyword in the snippet. */
	public Pagetriagelist keyword(String keyword) {
		this.keyword = keyword;
		return this;
	}

	/** Show only pages with this keyword in the snippet. */
	public @Nullable String getKeyword() {
		return this.keyword;
	}

	/** Whether to show only pages created by newly autoconfirmed users. */
	public Pagetriagelist learners(Boolean learners) {
		this.learners = learners;
		return this;
	}

	/** Whether to show only pages created by newly autoconfirmed users. */
	public @Nullable Boolean getLearners() {
		return this.learners;
	}

	/** The maximum number of results to return. */
	public Pagetriagelist limit(Long limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of results to return. */
	public @Nullable Long getLimit() {
		return this.limit;
	}

	/** What namespace to pull pages from. */
	public Pagetriagelist namespace(Long namespace) {
		this.namespace = namespace;
		return this;
	}

	/** What namespace to pull pages from. */
	public @Nullable Long getNamespace() {
		return this.namespace;
	}

	/** Whether to show only pages with no category. */
	public Pagetriagelist no_category(Boolean no_category) {
		this.no_category = no_category;
		return this;
	}

	/** Whether to show only pages with no category. */
	public @Nullable Boolean getNo_category() {
		return this.no_category;
	}

	/** Whether to show only pages with no inbound links. */
	public Pagetriagelist no_inbound_links(Boolean no_inbound_links) {
		this.no_inbound_links = no_inbound_links;
		return this;
	}

	/** Whether to show only pages with no inbound links. */
	public @Nullable Boolean getNo_inbound_links() {
		return this.no_inbound_links;
	}

	/** Whether to show only pages created by non autoconfirmed users. */
	public Pagetriagelist non_autoconfirmed_users(Boolean non_autoconfirmed_users) {
		this.non_autoconfirmed_users = non_autoconfirmed_users;
		return this;
	}

	/** Whether to show only pages created by non autoconfirmed users. */
	public @Nullable Boolean getNon_autoconfirmed_users() {
		return this.non_autoconfirmed_users;
	}

	/** Return data for the specified page IDs, ignoring other parameters. */
	public Pagetriagelist page_id(Long page_id) {
		this.page_id = page_id;
		return this;
	}

	/** Return data for the specified page IDs, ignoring other parameters. */
	public @Nullable Long getPage_id() {
		return this.page_id;
	}

	/** Page ID to start from (requires offset param to be passed as well). */
	public Pagetriagelist pageoffset(Long pageoffset) {
		this.pageoffset = pageoffset;
		return this;
	}

	/** Page ID to start from (requires offset param to be passed as well). */
	public @Nullable Long getPageoffset() {
		return this.pageoffset;
	}

	/** Whether to show only pages that were previously deleted. */
	public Pagetriagelist recreated(Boolean recreated) {
		this.recreated = recreated;
		return this;
	}

	/** Whether to show only pages that were previously deleted. */
	public @Nullable Boolean getRecreated() {
		return this.recreated;
	}

	/** Whether to include predicted class B */
	public Pagetriagelist show_predicted_class_b(Boolean show_predicted_class_b) {
		this.show_predicted_class_b = show_predicted_class_b;
		return this;
	}

	/** Whether to include predicted class B */
	public @Nullable Boolean getShow_predicted_class_b() {
		return this.show_predicted_class_b;
	}

	/** Whether to include predicted class C */
	public Pagetriagelist show_predicted_class_c(Boolean show_predicted_class_c) {
		this.show_predicted_class_c = show_predicted_class_c;
		return this;
	}

	/** Whether to include predicted class C */
	public @Nullable Boolean getShow_predicted_class_c() {
		return this.show_predicted_class_c;
	}

	/** Whether to included predicted class featured */
	public Pagetriagelist show_predicted_class_featured(Boolean show_predicted_class_featured) {
		this.show_predicted_class_featured = show_predicted_class_featured;
		return this;
	}

	/** Whether to included predicted class featured */
	public @Nullable Boolean getShow_predicted_class_featured() {
		return this.show_predicted_class_featured;
	}

	/** Whether to include predicted class good */
	public Pagetriagelist show_predicted_class_good(Boolean show_predicted_class_good) {
		this.show_predicted_class_good = show_predicted_class_good;
		return this;
	}

	/** Whether to include predicted class good */
	public @Nullable Boolean getShow_predicted_class_good() {
		return this.show_predicted_class_good;
	}

	/** Whether to include predicted class start */
	public Pagetriagelist show_predicted_class_start(Boolean show_predicted_class_start) {
		this.show_predicted_class_start = show_predicted_class_start;
		return this;
	}

	/** Whether to include predicted class start */
	public @Nullable Boolean getShow_predicted_class_start() {
		return this.show_predicted_class_start;
	}

	/** Whether to include predicted class stub */
	public Pagetriagelist show_predicted_class_stub(Boolean show_predicted_class_stub) {
		this.show_predicted_class_stub = show_predicted_class_stub;
		return this;
	}

	/** Whether to include predicted class stub */
	public @Nullable Boolean getShow_predicted_class_stub() {
		return this.show_predicted_class_stub;
	}

	/** Whether to include potential issues of attack */
	public Pagetriagelist show_predicted_issues_attack(Boolean show_predicted_issues_attack) {
		this.show_predicted_issues_attack = show_predicted_issues_attack;
		return this;
	}

	/** Whether to include potential issues of attack */
	public @Nullable Boolean getShow_predicted_issues_attack() {
		return this.show_predicted_issues_attack;
	}

	/** Whether to include potential issues of copyvio */
	public Pagetriagelist show_predicted_issues_copyvio(Boolean show_predicted_issues_copyvio) {
		this.show_predicted_issues_copyvio = show_predicted_issues_copyvio;
		return this;
	}

	/** Whether to include potential issues of copyvio */
	public @Nullable Boolean getShow_predicted_issues_copyvio() {
		return this.show_predicted_issues_copyvio;
	}

	/** Whether to include no potential issues */
	public Pagetriagelist show_predicted_issues_none(Boolean show_predicted_issues_none) {
		this.show_predicted_issues_none = show_predicted_issues_none;
		return this;
	}

	/** Whether to include no potential issues */
	public @Nullable Boolean getShow_predicted_issues_none() {
		return this.show_predicted_issues_none;
	}

	/** Whether to include potential issues of spam */
	public Pagetriagelist show_predicted_issues_spam(Boolean show_predicted_issues_spam) {
		this.show_predicted_issues_spam = show_predicted_issues_spam;
		return this;
	}

	/** Whether to include potential issues of spam */
	public @Nullable Boolean getShow_predicted_issues_spam() {
		return this.show_predicted_issues_spam;
	}

	/** Whether to include potential issues of vandalism */
	public Pagetriagelist show_predicted_issues_vandalism(Boolean show_predicted_issues_vandalism) {
		this.show_predicted_issues_vandalism = show_predicted_issues_vandalism;
		return this;
	}

	/** Whether to include potential issues of vandalism */
	public @Nullable Boolean getShow_predicted_issues_vandalism() {
		return this.show_predicted_issues_vandalism;
	}

	/** Whether to show only edits by users with the autopatrol user right. */
	public Pagetriagelist showautopatrolled(Boolean showautopatrolled) {
		this.showautopatrolled = showautopatrolled;
		return this;
	}

	/** Whether to show only edits by users with the autopatrol user right. */
	public @Nullable Boolean getShowautopatrolled() {
		return this.showautopatrolled;
	}

	/** Whether to show only bot edits. */
	public Pagetriagelist showbots(Boolean showbots) {
		this.showbots = showbots;
		return this;
	}

	/** Whether to show only bot edits. */
	public @Nullable Boolean getShowbots() {
		return this.showbots;
	}

	/** Whether to include "proposed for deletion". */
	public Pagetriagelist showdeleted(Boolean showdeleted) {
		this.showdeleted = showdeleted;
		return this;
	}

	/** Whether to include "proposed for deletion". */
	public @Nullable Boolean getShowdeleted() {
		return this.showdeleted;
	}

	/** Whether to include pages that are not redirects nor nominated for deletion. */
	public Pagetriagelist showothers(Boolean showothers) {
		this.showothers = showothers;
		return this;
	}

	/** Whether to include pages that are not redirects nor nominated for deletion. */
	public @Nullable Boolean getShowothers() {
		return this.showothers;
	}

	/** Whether to include redirects. */
	public Pagetriagelist showredirs(Boolean showredirs) {
		this.showredirs = showredirs;
		return this;
	}

	/** Whether to include redirects. */
	public @Nullable Boolean getShowredirs() {
		return this.showredirs;
	}

	/** Whether to include reviewed. */
	public Pagetriagelist showreviewed(Boolean showreviewed) {
		this.showreviewed = showreviewed;
		return this;
	}

	/** Whether to include reviewed. */
	public @Nullable Boolean getShowreviewed() {
		return this.showreviewed;
	}

	/** Whether to include unreviewed. */
	public Pagetriagelist showunreviewed(Boolean showunreviewed) {
		this.showunreviewed = showunreviewed;
		return this;
	}

	/** Whether to include unreviewed. */
	public @Nullable Boolean getShowunreviewed() {
		return this.showunreviewed;
	}

	/** Whether to show only pages without any references. */
	public Pagetriagelist unreferenced(Boolean unreferenced) {
		this.unreferenced = unreferenced;
		return this;
	}

	/** Whether to show only pages without any references. */
	public @Nullable Boolean getUnreferenced() {
		return this.unreferenced;
	}

	/** Show only pages created by any of these usernames. */
	public Pagetriagelist username(String username) {
		this.username = List.of(username);
		return this;
	}

	/** Show only pages created by any of these usernames. */
	public Pagetriagelist username(String... username) {
		this.username = List.of(username);
		return this;
	}

	/** Show only pages created by any of these usernames. */
	public @Nullable List<String> getUsername() {
		return this.username;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN);
	}

	public String toString() {
		var sb = new StringBuilder().append("Pagetriagelist(");
		{
			var __value_afc_state = afc_state;
			if (__value_afc_state != null) {
				sb.append("afc_state").append("=").append(__value_afc_state.toString());
				sb.append(", ");
			}
		}
		{
			var __value_blocked_users = blocked_users;
			if (__value_blocked_users != null) {
				sb.append("blocked_users").append("=").append(__value_blocked_users.toString());
				sb.append(", ");
			}
		}
		{
			var __value_date_range_from = date_range_from;
			if (__value_date_range_from != null) {
				sb.append("date_range_from")
						.append("=")
						.append(
								__value_date_range_from
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_date_range_to = date_range_to;
			if (__value_date_range_to != null) {
				sb.append("date_range_to")
						.append("=")
						.append(
								__value_date_range_to
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("dir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_hideownpages = hideownpages;
			if (__value_hideownpages != null) {
				sb.append("hideownpages").append("=").append(__value_hideownpages.toString());
				sb.append(", ");
			}
		}
		{
			var __value_keyword = keyword;
			if (__value_keyword != null) {
				sb.append("keyword").append("=").append(__value_keyword);
				sb.append(", ");
			}
		}
		{
			var __value_learners = learners;
			if (__value_learners != null) {
				sb.append("learners").append("=").append(__value_learners.toString());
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
				sb.append("namespace").append("=").append(__value_namespace.toString());
				sb.append(", ");
			}
		}
		{
			var __value_no_category = no_category;
			if (__value_no_category != null) {
				sb.append("no_category").append("=").append(__value_no_category.toString());
				sb.append(", ");
			}
		}
		{
			var __value_no_inbound_links = no_inbound_links;
			if (__value_no_inbound_links != null) {
				sb.append("no_inbound_links")
						.append("=")
						.append(__value_no_inbound_links.toString());
				sb.append(", ");
			}
		}
		{
			var __value_non_autoconfirmed_users = non_autoconfirmed_users;
			if (__value_non_autoconfirmed_users != null) {
				sb.append("non_autoconfirmed_users")
						.append("=")
						.append(__value_non_autoconfirmed_users.toString());
				sb.append(", ");
			}
		}
		{
			var __value_page_id = page_id;
			if (__value_page_id != null) {
				sb.append("page_id").append("=").append(__value_page_id.toString());
				sb.append(", ");
			}
		}
		{
			var __value_pageoffset = pageoffset;
			if (__value_pageoffset != null) {
				sb.append("pageoffset").append("=").append(__value_pageoffset.toString());
				sb.append(", ");
			}
		}
		{
			var __value_recreated = recreated;
			if (__value_recreated != null) {
				sb.append("recreated").append("=").append(__value_recreated.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_class_b = show_predicted_class_b;
			if (__value_show_predicted_class_b != null) {
				sb.append("show_predicted_class_b")
						.append("=")
						.append(__value_show_predicted_class_b.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_class_c = show_predicted_class_c;
			if (__value_show_predicted_class_c != null) {
				sb.append("show_predicted_class_c")
						.append("=")
						.append(__value_show_predicted_class_c.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_class_featured = show_predicted_class_featured;
			if (__value_show_predicted_class_featured != null) {
				sb.append("show_predicted_class_featured")
						.append("=")
						.append(__value_show_predicted_class_featured.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_class_good = show_predicted_class_good;
			if (__value_show_predicted_class_good != null) {
				sb.append("show_predicted_class_good")
						.append("=")
						.append(__value_show_predicted_class_good.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_class_start = show_predicted_class_start;
			if (__value_show_predicted_class_start != null) {
				sb.append("show_predicted_class_start")
						.append("=")
						.append(__value_show_predicted_class_start.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_class_stub = show_predicted_class_stub;
			if (__value_show_predicted_class_stub != null) {
				sb.append("show_predicted_class_stub")
						.append("=")
						.append(__value_show_predicted_class_stub.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_issues_attack = show_predicted_issues_attack;
			if (__value_show_predicted_issues_attack != null) {
				sb.append("show_predicted_issues_attack")
						.append("=")
						.append(__value_show_predicted_issues_attack.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_issues_copyvio = show_predicted_issues_copyvio;
			if (__value_show_predicted_issues_copyvio != null) {
				sb.append("show_predicted_issues_copyvio")
						.append("=")
						.append(__value_show_predicted_issues_copyvio.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_issues_none = show_predicted_issues_none;
			if (__value_show_predicted_issues_none != null) {
				sb.append("show_predicted_issues_none")
						.append("=")
						.append(__value_show_predicted_issues_none.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_issues_spam = show_predicted_issues_spam;
			if (__value_show_predicted_issues_spam != null) {
				sb.append("show_predicted_issues_spam")
						.append("=")
						.append(__value_show_predicted_issues_spam.toString());
				sb.append(", ");
			}
		}
		{
			var __value_show_predicted_issues_vandalism = show_predicted_issues_vandalism;
			if (__value_show_predicted_issues_vandalism != null) {
				sb.append("show_predicted_issues_vandalism")
						.append("=")
						.append(__value_show_predicted_issues_vandalism.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showautopatrolled = showautopatrolled;
			if (__value_showautopatrolled != null) {
				sb.append("showautopatrolled")
						.append("=")
						.append(__value_showautopatrolled.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showbots = showbots;
			if (__value_showbots != null) {
				sb.append("showbots").append("=").append(__value_showbots.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showdeleted = showdeleted;
			if (__value_showdeleted != null) {
				sb.append("showdeleted").append("=").append(__value_showdeleted.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showothers = showothers;
			if (__value_showothers != null) {
				sb.append("showothers").append("=").append(__value_showothers.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showredirs = showredirs;
			if (__value_showredirs != null) {
				sb.append("showredirs").append("=").append(__value_showredirs.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showreviewed = showreviewed;
			if (__value_showreviewed != null) {
				sb.append("showreviewed").append("=").append(__value_showreviewed.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showunreviewed = showunreviewed;
			if (__value_showunreviewed != null) {
				sb.append("showunreviewed").append("=").append(__value_showunreviewed.toString());
				sb.append(", ");
			}
		}
		{
			var __value_unreferenced = unreferenced;
			if (__value_unreferenced != null) {
				sb.append("unreferenced").append("=").append(__value_unreferenced.toString());
				sb.append(", ");
			}
		}
		{
			var __value_username = username;
			if (__value_username != null) {
				sb.append("username")
						.append("=")
						.append(
								__value_username.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_afc_state = afc_state;
			if (__value_afc_state != null) {
				ctx.addParameter("afc_state", __value_afc_state.toString());
			}
		}
		{
			var __value_blocked_users = blocked_users;
			if (__value_blocked_users != null) {
				ctx.addParameter("blocked_users", __value_blocked_users.toString());
			}
		}
		{
			var __value_date_range_from = date_range_from;
			if (__value_date_range_from != null) {
				ctx.addParameter(
						"date_range_from",
						__value_date_range_from
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_date_range_to = date_range_to;
			if (__value_date_range_to != null) {
				ctx.addParameter(
						"date_range_to",
						__value_date_range_to
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("dir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_hideownpages = hideownpages;
			if (__value_hideownpages != null) {
				ctx.addParameter("hideownpages", __value_hideownpages.toString());
			}
		}
		{
			var __value_keyword = keyword;
			if (__value_keyword != null) {
				ctx.addParameter("keyword", __value_keyword);
			}
		}
		{
			var __value_learners = learners;
			if (__value_learners != null) {
				ctx.addParameter("learners", __value_learners.toString());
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
				ctx.addParameter("namespace", __value_namespace.toString());
			}
		}
		{
			var __value_no_category = no_category;
			if (__value_no_category != null) {
				ctx.addParameter("no_category", __value_no_category.toString());
			}
		}
		{
			var __value_no_inbound_links = no_inbound_links;
			if (__value_no_inbound_links != null) {
				ctx.addParameter("no_inbound_links", __value_no_inbound_links.toString());
			}
		}
		{
			var __value_non_autoconfirmed_users = non_autoconfirmed_users;
			if (__value_non_autoconfirmed_users != null) {
				ctx.addParameter(
						"non_autoconfirmed_users", __value_non_autoconfirmed_users.toString());
			}
		}
		{
			var __value_page_id = page_id;
			if (__value_page_id != null) {
				ctx.addParameter("page_id", __value_page_id.toString());
			}
		}
		{
			var __value_pageoffset = pageoffset;
			if (__value_pageoffset != null) {
				ctx.addParameter("pageoffset", __value_pageoffset.toString());
			}
		}
		{
			var __value_recreated = recreated;
			if (__value_recreated != null) {
				ctx.addParameter("recreated", __value_recreated.toString());
			}
		}
		{
			var __value_show_predicted_class_b = show_predicted_class_b;
			if (__value_show_predicted_class_b != null) {
				ctx.addParameter(
						"show_predicted_class_b", __value_show_predicted_class_b.toString());
			}
		}
		{
			var __value_show_predicted_class_c = show_predicted_class_c;
			if (__value_show_predicted_class_c != null) {
				ctx.addParameter(
						"show_predicted_class_c", __value_show_predicted_class_c.toString());
			}
		}
		{
			var __value_show_predicted_class_featured = show_predicted_class_featured;
			if (__value_show_predicted_class_featured != null) {
				ctx.addParameter(
						"show_predicted_class_featured",
						__value_show_predicted_class_featured.toString());
			}
		}
		{
			var __value_show_predicted_class_good = show_predicted_class_good;
			if (__value_show_predicted_class_good != null) {
				ctx.addParameter(
						"show_predicted_class_good", __value_show_predicted_class_good.toString());
			}
		}
		{
			var __value_show_predicted_class_start = show_predicted_class_start;
			if (__value_show_predicted_class_start != null) {
				ctx.addParameter(
						"show_predicted_class_start",
						__value_show_predicted_class_start.toString());
			}
		}
		{
			var __value_show_predicted_class_stub = show_predicted_class_stub;
			if (__value_show_predicted_class_stub != null) {
				ctx.addParameter(
						"show_predicted_class_stub", __value_show_predicted_class_stub.toString());
			}
		}
		{
			var __value_show_predicted_issues_attack = show_predicted_issues_attack;
			if (__value_show_predicted_issues_attack != null) {
				ctx.addParameter(
						"show_predicted_issues_attack",
						__value_show_predicted_issues_attack.toString());
			}
		}
		{
			var __value_show_predicted_issues_copyvio = show_predicted_issues_copyvio;
			if (__value_show_predicted_issues_copyvio != null) {
				ctx.addParameter(
						"show_predicted_issues_copyvio",
						__value_show_predicted_issues_copyvio.toString());
			}
		}
		{
			var __value_show_predicted_issues_none = show_predicted_issues_none;
			if (__value_show_predicted_issues_none != null) {
				ctx.addParameter(
						"show_predicted_issues_none",
						__value_show_predicted_issues_none.toString());
			}
		}
		{
			var __value_show_predicted_issues_spam = show_predicted_issues_spam;
			if (__value_show_predicted_issues_spam != null) {
				ctx.addParameter(
						"show_predicted_issues_spam",
						__value_show_predicted_issues_spam.toString());
			}
		}
		{
			var __value_show_predicted_issues_vandalism = show_predicted_issues_vandalism;
			if (__value_show_predicted_issues_vandalism != null) {
				ctx.addParameter(
						"show_predicted_issues_vandalism",
						__value_show_predicted_issues_vandalism.toString());
			}
		}
		{
			var __value_showautopatrolled = showautopatrolled;
			if (__value_showautopatrolled != null) {
				ctx.addParameter("showautopatrolled", __value_showautopatrolled.toString());
			}
		}
		{
			var __value_showbots = showbots;
			if (__value_showbots != null) {
				ctx.addParameter("showbots", __value_showbots.toString());
			}
		}
		{
			var __value_showdeleted = showdeleted;
			if (__value_showdeleted != null) {
				ctx.addParameter("showdeleted", __value_showdeleted.toString());
			}
		}
		{
			var __value_showothers = showothers;
			if (__value_showothers != null) {
				ctx.addParameter("showothers", __value_showothers.toString());
			}
		}
		{
			var __value_showredirs = showredirs;
			if (__value_showredirs != null) {
				ctx.addParameter("showredirs", __value_showredirs.toString());
			}
		}
		{
			var __value_showreviewed = showreviewed;
			if (__value_showreviewed != null) {
				ctx.addParameter("showreviewed", __value_showreviewed.toString());
			}
		}
		{
			var __value_showunreviewed = showunreviewed;
			if (__value_showunreviewed != null) {
				ctx.addParameter("showunreviewed", __value_showunreviewed.toString());
			}
		}
		{
			var __value_unreferenced = unreferenced;
			if (__value_unreferenced != null) {
				ctx.addParameter("unreferenced", __value_unreferenced.toString());
			}
		}
		{
			var __value_username = username;
			if (__value_username != null) {
				ctx.addParameter(
						"username",
						__value_username.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Pagetriagelist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Pagetriagelist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

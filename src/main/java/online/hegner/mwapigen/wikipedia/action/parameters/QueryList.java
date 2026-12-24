package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAbusefilters;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAbuselog;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAbusereview;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllcampaigns;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllcategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAlldeletedrevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllfileusages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllimages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAlllinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllredirects;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllrevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAlltransclusions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllusers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAutomatictranslationdenselanguages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryBacklinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryBetafeatures;
import online.hegner.mwapigen.wikipedia.action.modules.QueryBlocks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCategorymembers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCentralnoticeactivecampaigns;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCentralnoticelogs;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCheckuserlog;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCodexicons;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCommunityrequestsWishes;
import online.hegner.mwapigen.wikipedia.action.modules.QueryConfiguredpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryContenttranslation;
import online.hegner.mwapigen.wikipedia.action.modules.QueryContenttranslationcorpora;
import online.hegner.mwapigen.wikipedia.action.modules.QueryContenttranslationfavoritesuggestions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCxpublishedtranslations;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCxtranslatorstats;
import online.hegner.mwapigen.wikipedia.action.modules.QueryEmbeddedin;
import online.hegner.mwapigen.wikipedia.action.modules.QueryExtdistrepos;
import online.hegner.mwapigen.wikipedia.action.modules.QueryExturlusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryFilearchive;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGadgetcategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGadgets;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGeosearch;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalallusers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalblocks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalcontributions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalgroups;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalrenamequeue;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalusers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGrowthmentorlist;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGrowthmentormentee;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGrowthstarredmentees;
import online.hegner.mwapigen.wikipedia.action.modules.QueryImageusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryIwbacklinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLangbacklinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLinterrors;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLogevents;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMessagecollection;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMostviewed;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMystashedfiles;
import online.hegner.mwapigen.wikipedia.action.modules.QueryOldreviewedpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPagecollectionsmetadata;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPagepropnames;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageswithprop;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPrefixsearch;
import online.hegner.mwapigen.wikipedia.action.modules.QueryProjectpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryProjects;
import online.hegner.mwapigen.wikipedia.action.modules.QueryProtectedtitles;
import online.hegner.mwapigen.wikipedia.action.modules.QueryQuerypage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRandom;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRecentchanges;
import online.hegner.mwapigen.wikipedia.action.modules.QuerySearch;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTags;
import online.hegner.mwapigen.wikipedia.action.modules.QueryThreads;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTrackingcategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryUnreviewedpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryUsercontribs;
import online.hegner.mwapigen.wikipedia.action.modules.QueryUsers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWatchlist;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWatchlistraw;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWblistentityusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWbsubscribers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWikisets;

/** Which lists to get. */
@Getter
@RequiredArgsConstructor
public enum QueryList {
	ABUSEFILTERS("abusefilters", QueryAbusefilters.class, Site.SET_ALL),
	ABUSELOG("abuselog", QueryAbuselog.class, Site.SET_ALL),
	ABUSEREVIEW("abusereview", QueryAbusereview.class, Site.SET_ALL),
	/** supported by: COMMONS */
	ALLCAMPAIGNS("allcampaigns", QueryAllcampaigns.class, java.util.EnumSet.of(Site.COMMONS)),
	ALLCATEGORIES("allcategories", QueryAllcategories.class, Site.SET_ALL),
	ALLDELETEDREVISIONS("alldeletedrevisions", QueryAlldeletedrevisions.class, Site.SET_ALL),
	ALLFILEUSAGES("allfileusages", QueryAllfileusages.class, Site.SET_ALL),
	ALLIMAGES("allimages", QueryAllimages.class, Site.SET_ALL),
	ALLLINKS("alllinks", QueryAlllinks.class, Site.SET_ALL),
	ALLPAGES("allpages", QueryAllpages.class, Site.SET_ALL),
	ALLREDIRECTS("allredirects", QueryAllredirects.class, Site.SET_ALL),
	ALLREVISIONS("allrevisions", QueryAllrevisions.class, Site.SET_ALL),
	ALLTRANSCLUSIONS("alltransclusions", QueryAlltransclusions.class, Site.SET_ALL),
	ALLUSERS("allusers", QueryAllusers.class, Site.SET_ALL),
	/** supported by: EN, DE, FR */
	AUTOMATICTRANSLATIONDENSELANGUAGES(
			"automatictranslationdenselanguages",
			QueryAutomatictranslationdenselanguages.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	BACKLINKS("backlinks", QueryBacklinks.class, Site.SET_ALL),
	BETAFEATURES("betafeatures", QueryBetafeatures.class, Site.SET_ALL),
	BLOCKS("blocks", QueryBlocks.class, Site.SET_ALL),
	CATEGORYMEMBERS("categorymembers", QueryCategorymembers.class, Site.SET_ALL),
	CENTRALNOTICEACTIVECAMPAIGNS(
			"centralnoticeactivecampaigns", QueryCentralnoticeactivecampaigns.class, Site.SET_ALL),
	CENTRALNOTICELOGS("centralnoticelogs", QueryCentralnoticelogs.class, Site.SET_ALL),
	CHECKUSERLOG("checkuserlog", QueryCheckuserlog.class, Site.SET_ALL),
	CODEXICONS("codexicons", QueryCodexicons.class, Site.SET_ALL),
	/** supported by: META, MWORG */
	COMMUNITYREQUESTS_WISHES(
			"communityrequests-wishes",
			QueryCommunityrequestsWishes.class,
			java.util.EnumSet.of(Site.META, Site.MWORG)),
	/** supported by: DE */
	CONFIGUREDPAGES("configuredpages", QueryConfiguredpages.class, java.util.EnumSet.of(Site.DE)),
	/** supported by: EN, DE, FR */
	CONTENTTRANSLATION(
			"contenttranslation",
			QueryContenttranslation.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	CONTENTTRANSLATIONCORPORA(
			"contenttranslationcorpora",
			QueryContenttranslationcorpora.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	CONTENTTRANSLATIONFAVORITESUGGESTIONS(
			"contenttranslationfavoritesuggestions",
			QueryContenttranslationfavoritesuggestions.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	CXPUBLISHEDTRANSLATIONS(
			"cxpublishedtranslations",
			QueryCxpublishedtranslations.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	CXTRANSLATORSTATS(
			"cxtranslatorstats",
			QueryCxtranslatorstats.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	EMBEDDEDIN("embeddedin", QueryEmbeddedin.class, Site.SET_ALL),
	/** supported by: MWORG */
	EXTDISTREPOS("extdistrepos", QueryExtdistrepos.class, java.util.EnumSet.of(Site.MWORG)),
	EXTURLUSAGE("exturlusage", QueryExturlusage.class, Site.SET_ALL),
	FILEARCHIVE("filearchive", QueryFilearchive.class, Site.SET_ALL),
	GADGETCATEGORIES("gadgetcategories", QueryGadgetcategories.class, Site.SET_ALL),
	GADGETS("gadgets", QueryGadgets.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
	GEOSEARCH(
			"geosearch",
			QueryGeosearch.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	GLOBALALLUSERS("globalallusers", QueryGlobalallusers.class, Site.SET_ALL),
	GLOBALBLOCKS("globalblocks", QueryGlobalblocks.class, Site.SET_ALL),
	/** supported by: META */
	GLOBALCONTRIBUTIONS(
			"globalcontributions", QueryGlobalcontributions.class, java.util.EnumSet.of(Site.META)),
	GLOBALGROUPS("globalgroups", QueryGlobalgroups.class, Site.SET_ALL),
	GLOBALRENAMEQUEUE("globalrenamequeue", QueryGlobalrenamequeue.class, Site.SET_ALL),
	GLOBALUSERS("globalusers", QueryGlobalusers.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTORLIST(
			"growthmentorlist",
			QueryGrowthmentorlist.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTORMENTEE(
			"growthmentormentee",
			QueryGrowthmentormentee.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHSTARREDMENTEES(
			"growthstarredmentees",
			QueryGrowthstarredmentees.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	IMAGEUSAGE("imageusage", QueryImageusage.class, Site.SET_ALL),
	IWBACKLINKS("iwbacklinks", QueryIwbacklinks.class, Site.SET_ALL),
	LANGBACKLINKS("langbacklinks", QueryLangbacklinks.class, Site.SET_ALL),
	LINTERRORS("linterrors", QueryLinterrors.class, Site.SET_ALL),
	LOGEVENTS("logevents", QueryLogevents.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGECOLLECTION(
			"messagecollection",
			QueryMessagecollection.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	MOSTVIEWED("mostviewed", QueryMostviewed.class, Site.SET_ALL),
	MYSTASHEDFILES("mystashedfiles", QueryMystashedfiles.class, Site.SET_ALL),
	/** supported by: EN, DE */
	OLDREVIEWEDPAGES(
			"oldreviewedpages",
			QueryOldreviewedpages.class,
			java.util.EnumSet.of(Site.EN, Site.DE)),
	PAGECOLLECTIONSMETADATA(
			"pagecollectionsmetadata", QueryPagecollectionsmetadata.class, Site.SET_ALL),
	PAGEPROPNAMES("pagepropnames", QueryPagepropnames.class, Site.SET_ALL),
	PAGESWITHPROP("pageswithprop", QueryPageswithprop.class, Site.SET_ALL),
	PREFIXSEARCH("prefixsearch", QueryPrefixsearch.class, Site.SET_ALL),
	/** supported by: EN, FR */
	PROJECTPAGES("projectpages", QueryProjectpages.class, java.util.EnumSet.of(Site.EN, Site.FR)),
	/** supported by: EN, FR */
	PROJECTS("projects", QueryProjects.class, java.util.EnumSet.of(Site.EN, Site.FR)),
	PROTECTEDTITLES("protectedtitles", QueryProtectedtitles.class, Site.SET_ALL),
	QUERYPAGE("querypage", QueryQuerypage.class, Site.SET_ALL),
	RANDOM("random", QueryRandom.class, Site.SET_ALL),
	RECENTCHANGES("recentchanges", QueryRecentchanges.class, Site.SET_ALL),
	SEARCH("search", QuerySearch.class, Site.SET_ALL),
	TAGS("tags", QueryTags.class, Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	THREADS("threads", QueryThreads.class, java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	TRACKINGCATEGORIES("trackingcategories", QueryTrackingcategories.class, Site.SET_ALL),
	/** supported by: DE */
	UNREVIEWEDPAGES("unreviewedpages", QueryUnreviewedpages.class, java.util.EnumSet.of(Site.DE)),
	USERCONTRIBS("usercontribs", QueryUsercontribs.class, Site.SET_ALL),
	USERS("users", QueryUsers.class, Site.SET_ALL),
	WATCHLIST("watchlist", QueryWatchlist.class, Site.SET_ALL),
	WATCHLISTRAW("watchlistraw", QueryWatchlistraw.class, Site.SET_ALL),
	WBLISTENTITYUSAGE("wblistentityusage", QueryWblistentityusage.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	WBSUBSCRIBERS(
			"wbsubscribers",
			QueryWbsubscribers.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKISETS("wikisets", QueryWikisets.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends QueryListModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface QueryListModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE> {}

	public static class QueryListSubmodule extends Submodule<QueryList, QueryListModule<?>> {
		public QueryListSubmodule(QueryList k, QueryListModule<?> v) {
			super(k, v);
		}
	}

	public static QueryListSubmodule createSubmodule(QueryListModule<?> module) {
		return new QueryListSubmodule(
				switch (module) {
					case QueryAbusefilters g -> ABUSEFILTERS;
					case QueryAbuselog g -> ABUSELOG;
					case QueryAbusereview g -> ABUSEREVIEW;
					case QueryAllcampaigns g -> ALLCAMPAIGNS;
					case QueryAllcategories g -> ALLCATEGORIES;
					case QueryAlldeletedrevisions g -> ALLDELETEDREVISIONS;
					case QueryAllfileusages g -> ALLFILEUSAGES;
					case QueryAllimages g -> ALLIMAGES;
					case QueryAlllinks g -> ALLLINKS;
					case QueryAllpages g -> ALLPAGES;
					case QueryAllredirects g -> ALLREDIRECTS;
					case QueryAllrevisions g -> ALLREVISIONS;
					case QueryAlltransclusions g -> ALLTRANSCLUSIONS;
					case QueryAllusers g -> ALLUSERS;
					case QueryAutomatictranslationdenselanguages g ->
							AUTOMATICTRANSLATIONDENSELANGUAGES;
					case QueryBacklinks g -> BACKLINKS;
					case QueryBetafeatures g -> BETAFEATURES;
					case QueryBlocks g -> BLOCKS;
					case QueryCategorymembers g -> CATEGORYMEMBERS;
					case QueryCentralnoticeactivecampaigns g -> CENTRALNOTICEACTIVECAMPAIGNS;
					case QueryCentralnoticelogs g -> CENTRALNOTICELOGS;
					case QueryCheckuserlog g -> CHECKUSERLOG;
					case QueryCodexicons g -> CODEXICONS;
					case QueryCommunityrequestsWishes g -> COMMUNITYREQUESTS_WISHES;
					case QueryConfiguredpages g -> CONFIGUREDPAGES;
					case QueryContenttranslation g -> CONTENTTRANSLATION;
					case QueryContenttranslationcorpora g -> CONTENTTRANSLATIONCORPORA;
					case QueryContenttranslationfavoritesuggestions g ->
							CONTENTTRANSLATIONFAVORITESUGGESTIONS;
					case QueryCxpublishedtranslations g -> CXPUBLISHEDTRANSLATIONS;
					case QueryCxtranslatorstats g -> CXTRANSLATORSTATS;
					case QueryEmbeddedin g -> EMBEDDEDIN;
					case QueryExtdistrepos g -> EXTDISTREPOS;
					case QueryExturlusage g -> EXTURLUSAGE;
					case QueryFilearchive g -> FILEARCHIVE;
					case QueryGadgetcategories g -> GADGETCATEGORIES;
					case QueryGadgets g -> GADGETS;
					case QueryGeosearch g -> GEOSEARCH;
					case QueryGlobalallusers g -> GLOBALALLUSERS;
					case QueryGlobalblocks g -> GLOBALBLOCKS;
					case QueryGlobalcontributions g -> GLOBALCONTRIBUTIONS;
					case QueryGlobalgroups g -> GLOBALGROUPS;
					case QueryGlobalrenamequeue g -> GLOBALRENAMEQUEUE;
					case QueryGlobalusers g -> GLOBALUSERS;
					case QueryGrowthmentorlist g -> GROWTHMENTORLIST;
					case QueryGrowthmentormentee g -> GROWTHMENTORMENTEE;
					case QueryGrowthstarredmentees g -> GROWTHSTARREDMENTEES;
					case QueryImageusage g -> IMAGEUSAGE;
					case QueryIwbacklinks g -> IWBACKLINKS;
					case QueryLangbacklinks g -> LANGBACKLINKS;
					case QueryLinterrors g -> LINTERRORS;
					case QueryLogevents g -> LOGEVENTS;
					case QueryMessagecollection g -> MESSAGECOLLECTION;
					case QueryMostviewed g -> MOSTVIEWED;
					case QueryMystashedfiles g -> MYSTASHEDFILES;
					case QueryOldreviewedpages g -> OLDREVIEWEDPAGES;
					case QueryPagecollectionsmetadata g -> PAGECOLLECTIONSMETADATA;
					case QueryPagepropnames g -> PAGEPROPNAMES;
					case QueryPageswithprop g -> PAGESWITHPROP;
					case QueryPrefixsearch g -> PREFIXSEARCH;
					case QueryProjectpages g -> PROJECTPAGES;
					case QueryProjects g -> PROJECTS;
					case QueryProtectedtitles g -> PROTECTEDTITLES;
					case QueryQuerypage g -> QUERYPAGE;
					case QueryRandom g -> RANDOM;
					case QueryRecentchanges g -> RECENTCHANGES;
					case QuerySearch g -> SEARCH;
					case QueryTags g -> TAGS;
					case QueryThreads g -> THREADS;
					case QueryTrackingcategories g -> TRACKINGCATEGORIES;
					case QueryUnreviewedpages g -> UNREVIEWEDPAGES;
					case QueryUsercontribs g -> USERCONTRIBS;
					case QueryUsers g -> USERS;
					case QueryWatchlist g -> WATCHLIST;
					case QueryWatchlistraw g -> WATCHLISTRAW;
					case QueryWblistentityusage g -> WBLISTENTITYUSAGE;
					case QueryWbsubscribers g -> WBSUBSCRIBERS;
					case QueryWikisets g -> WIKISETS;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<QueryListSubmodule> createSubmodule(QueryListModule<?>... modules) {
		var result = new ArrayList<QueryListSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryList> set = EnumSet.noneOf(QueryList.class);

		public QueryList[] build() {
			return set.toArray(QueryList[]::new);
		}

		public Builder ABUSEFILTERS() {
			set.add(ABUSEFILTERS);
			return this;
		}

		public Builder ABUSELOG() {
			set.add(ABUSELOG);
			return this;
		}

		public Builder ABUSEREVIEW() {
			set.add(ABUSEREVIEW);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ALLCAMPAIGNS() {
			set.add(ALLCAMPAIGNS);
			return this;
		}

		public Builder ALLCATEGORIES() {
			set.add(ALLCATEGORIES);
			return this;
		}

		public Builder ALLDELETEDREVISIONS() {
			set.add(ALLDELETEDREVISIONS);
			return this;
		}

		public Builder ALLFILEUSAGES() {
			set.add(ALLFILEUSAGES);
			return this;
		}

		public Builder ALLIMAGES() {
			set.add(ALLIMAGES);
			return this;
		}

		public Builder ALLLINKS() {
			set.add(ALLLINKS);
			return this;
		}

		public Builder ALLPAGES() {
			set.add(ALLPAGES);
			return this;
		}

		public Builder ALLREDIRECTS() {
			set.add(ALLREDIRECTS);
			return this;
		}

		public Builder ALLREVISIONS() {
			set.add(ALLREVISIONS);
			return this;
		}

		public Builder ALLTRANSCLUSIONS() {
			set.add(ALLTRANSCLUSIONS);
			return this;
		}

		public Builder ALLUSERS() {
			set.add(ALLUSERS);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder AUTOMATICTRANSLATIONDENSELANGUAGES() {
			set.add(AUTOMATICTRANSLATIONDENSELANGUAGES);
			return this;
		}

		public Builder BACKLINKS() {
			set.add(BACKLINKS);
			return this;
		}

		public Builder BETAFEATURES() {
			set.add(BETAFEATURES);
			return this;
		}

		public Builder BLOCKS() {
			set.add(BLOCKS);
			return this;
		}

		public Builder CATEGORYMEMBERS() {
			set.add(CATEGORYMEMBERS);
			return this;
		}

		public Builder CENTRALNOTICEACTIVECAMPAIGNS() {
			set.add(CENTRALNOTICEACTIVECAMPAIGNS);
			return this;
		}

		public Builder CENTRALNOTICELOGS() {
			set.add(CENTRALNOTICELOGS);
			return this;
		}

		public Builder CHECKUSERLOG() {
			set.add(CHECKUSERLOG);
			return this;
		}

		public Builder CODEXICONS() {
			set.add(CODEXICONS);
			return this;
		}

		/** supported by: META, MWORG */
		public Builder COMMUNITYREQUESTS_WISHES() {
			set.add(COMMUNITYREQUESTS_WISHES);
			return this;
		}

		/** supported by: DE */
		public Builder CONFIGUREDPAGES() {
			set.add(CONFIGUREDPAGES);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CONTENTTRANSLATION() {
			set.add(CONTENTTRANSLATION);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CONTENTTRANSLATIONCORPORA() {
			set.add(CONTENTTRANSLATIONCORPORA);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CONTENTTRANSLATIONFAVORITESUGGESTIONS() {
			set.add(CONTENTTRANSLATIONFAVORITESUGGESTIONS);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CXPUBLISHEDTRANSLATIONS() {
			set.add(CXPUBLISHEDTRANSLATIONS);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CXTRANSLATORSTATS() {
			set.add(CXTRANSLATORSTATS);
			return this;
		}

		public Builder EMBEDDEDIN() {
			set.add(EMBEDDEDIN);
			return this;
		}

		/** supported by: MWORG */
		public Builder EXTDISTREPOS() {
			set.add(EXTDISTREPOS);
			return this;
		}

		public Builder EXTURLUSAGE() {
			set.add(EXTURLUSAGE);
			return this;
		}

		public Builder FILEARCHIVE() {
			set.add(FILEARCHIVE);
			return this;
		}

		public Builder GADGETCATEGORIES() {
			set.add(GADGETCATEGORIES);
			return this;
		}

		public Builder GADGETS() {
			set.add(GADGETS);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
		public Builder GEOSEARCH() {
			set.add(GEOSEARCH);
			return this;
		}

		public Builder GLOBALALLUSERS() {
			set.add(GLOBALALLUSERS);
			return this;
		}

		public Builder GLOBALBLOCKS() {
			set.add(GLOBALBLOCKS);
			return this;
		}

		/** supported by: META */
		public Builder GLOBALCONTRIBUTIONS() {
			set.add(GLOBALCONTRIBUTIONS);
			return this;
		}

		public Builder GLOBALGROUPS() {
			set.add(GLOBALGROUPS);
			return this;
		}

		public Builder GLOBALRENAMEQUEUE() {
			set.add(GLOBALRENAMEQUEUE);
			return this;
		}

		public Builder GLOBALUSERS() {
			set.add(GLOBALUSERS);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHMENTORLIST() {
			set.add(GROWTHMENTORLIST);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHMENTORMENTEE() {
			set.add(GROWTHMENTORMENTEE);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHSTARREDMENTEES() {
			set.add(GROWTHSTARREDMENTEES);
			return this;
		}

		public Builder IMAGEUSAGE() {
			set.add(IMAGEUSAGE);
			return this;
		}

		public Builder IWBACKLINKS() {
			set.add(IWBACKLINKS);
			return this;
		}

		public Builder LANGBACKLINKS() {
			set.add(LANGBACKLINKS);
			return this;
		}

		public Builder LINTERRORS() {
			set.add(LINTERRORS);
			return this;
		}

		public Builder LOGEVENTS() {
			set.add(LOGEVENTS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder MESSAGECOLLECTION() {
			set.add(MESSAGECOLLECTION);
			return this;
		}

		public Builder MOSTVIEWED() {
			set.add(MOSTVIEWED);
			return this;
		}

		public Builder MYSTASHEDFILES() {
			set.add(MYSTASHEDFILES);
			return this;
		}

		/** supported by: EN, DE */
		public Builder OLDREVIEWEDPAGES() {
			set.add(OLDREVIEWEDPAGES);
			return this;
		}

		public Builder PAGECOLLECTIONSMETADATA() {
			set.add(PAGECOLLECTIONSMETADATA);
			return this;
		}

		public Builder PAGEPROPNAMES() {
			set.add(PAGEPROPNAMES);
			return this;
		}

		public Builder PAGESWITHPROP() {
			set.add(PAGESWITHPROP);
			return this;
		}

		public Builder PREFIXSEARCH() {
			set.add(PREFIXSEARCH);
			return this;
		}

		/** supported by: EN, FR */
		public Builder PROJECTPAGES() {
			set.add(PROJECTPAGES);
			return this;
		}

		/** supported by: EN, FR */
		public Builder PROJECTS() {
			set.add(PROJECTS);
			return this;
		}

		public Builder PROTECTEDTITLES() {
			set.add(PROTECTEDTITLES);
			return this;
		}

		public Builder QUERYPAGE() {
			set.add(QUERYPAGE);
			return this;
		}

		public Builder RANDOM() {
			set.add(RANDOM);
			return this;
		}

		public Builder RECENTCHANGES() {
			set.add(RECENTCHANGES);
			return this;
		}

		public Builder SEARCH() {
			set.add(SEARCH);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
			return this;
		}

		/** supported by: EN_WIKTIONARY, MWORG */
		public Builder THREADS() {
			set.add(THREADS);
			return this;
		}

		public Builder TRACKINGCATEGORIES() {
			set.add(TRACKINGCATEGORIES);
			return this;
		}

		/** supported by: DE */
		public Builder UNREVIEWEDPAGES() {
			set.add(UNREVIEWEDPAGES);
			return this;
		}

		public Builder USERCONTRIBS() {
			set.add(USERCONTRIBS);
			return this;
		}

		public Builder USERS() {
			set.add(USERS);
			return this;
		}

		public Builder WATCHLIST() {
			set.add(WATCHLIST);
			return this;
		}

		public Builder WATCHLISTRAW() {
			set.add(WATCHLISTRAW);
			return this;
		}

		public Builder WBLISTENTITYUSAGE() {
			set.add(WBLISTENTITYUSAGE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WBSUBSCRIBERS() {
			set.add(WBSUBSCRIBERS);
			return this;
		}

		public Builder WIKISETS() {
			set.add(WIKISETS);
			return this;
		}
	}
}

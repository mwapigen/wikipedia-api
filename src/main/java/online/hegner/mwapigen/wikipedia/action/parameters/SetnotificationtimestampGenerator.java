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
import online.hegner.mwapigen.wikipedia.action.modules.QueryAbusereview;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllcategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAlldeletedrevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllfileusages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllimages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAlllinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllredirects;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllrevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAlltransclusions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryBacklinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCategorymembers;
import online.hegner.mwapigen.wikipedia.action.modules.QueryConfiguredpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryDeletedrevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryDuplicatefiles;
import online.hegner.mwapigen.wikipedia.action.modules.QueryEmbeddedin;
import online.hegner.mwapigen.wikipedia.action.modules.QueryExturlusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryFileusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGeosearch;
import online.hegner.mwapigen.wikipedia.action.modules.QueryImages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryImageusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryIwbacklinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLangbacklinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLinkshere;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMessagecollection;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMostviewed;
import online.hegner.mwapigen.wikipedia.action.modules.QueryOldreviewedpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageswithprop;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPrefixsearch;
import online.hegner.mwapigen.wikipedia.action.modules.QueryProjectpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryProtectedtitles;
import online.hegner.mwapigen.wikipedia.action.modules.QueryQuerypage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRandom;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRecentchanges;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRedirects;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QuerySearch;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTemplates;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTrackingcategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTranscludedin;
import online.hegner.mwapigen.wikipedia.action.modules.QueryUnreviewedpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWatchlist;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWatchlistraw;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWblistentityusage;

@Getter
@RequiredArgsConstructor
public enum SetnotificationtimestampGenerator {
	ABUSEREVIEW("abusereview", QueryAbusereview.class, Site.SET_ALL),
	ALLCATEGORIES("allcategories", QueryAllcategories.class, Site.SET_ALL),
	ALLDELETEDREVISIONS("alldeletedrevisions", QueryAlldeletedrevisions.class, Site.SET_ALL),
	ALLFILEUSAGES("allfileusages", QueryAllfileusages.class, Site.SET_ALL),
	ALLIMAGES("allimages", QueryAllimages.class, Site.SET_ALL),
	ALLLINKS("alllinks", QueryAlllinks.class, Site.SET_ALL),
	ALLPAGES("allpages", QueryAllpages.class, Site.SET_ALL),
	ALLREDIRECTS("allredirects", QueryAllredirects.class, Site.SET_ALL),
	ALLREVISIONS("allrevisions", QueryAllrevisions.class, Site.SET_ALL),
	ALLTRANSCLUSIONS("alltransclusions", QueryAlltransclusions.class, Site.SET_ALL),
	BACKLINKS("backlinks", QueryBacklinks.class, Site.SET_ALL),
	CATEGORIES("categories", QueryCategories.class, Site.SET_ALL),
	CATEGORYMEMBERS("categorymembers", QueryCategorymembers.class, Site.SET_ALL),
	/** supported by: DE */
	CONFIGUREDPAGES("configuredpages", QueryConfiguredpages.class, java.util.EnumSet.of(Site.DE)),
	DELETEDREVISIONS("deletedrevisions", QueryDeletedrevisions.class, Site.SET_ALL),
	DUPLICATEFILES("duplicatefiles", QueryDuplicatefiles.class, Site.SET_ALL),
	EMBEDDEDIN("embeddedin", QueryEmbeddedin.class, Site.SET_ALL),
	EXTURLUSAGE("exturlusage", QueryExturlusage.class, Site.SET_ALL),
	FILEUSAGE("fileusage", QueryFileusage.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
	GEOSEARCH(
			"geosearch",
			QueryGeosearch.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	IMAGES("images", QueryImages.class, Site.SET_ALL),
	IMAGEUSAGE("imageusage", QueryImageusage.class, Site.SET_ALL),
	IWBACKLINKS("iwbacklinks", QueryIwbacklinks.class, Site.SET_ALL),
	LANGBACKLINKS("langbacklinks", QueryLangbacklinks.class, Site.SET_ALL),
	LINKS("links", QueryLinks.class, Site.SET_ALL),
	LINKSHERE("linkshere", QueryLinkshere.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGECOLLECTION(
			"messagecollection",
			QueryMessagecollection.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	MOSTVIEWED("mostviewed", QueryMostviewed.class, Site.SET_ALL),
	/** supported by: EN, DE */
	OLDREVIEWEDPAGES(
			"oldreviewedpages",
			QueryOldreviewedpages.class,
			java.util.EnumSet.of(Site.EN, Site.DE)),
	PAGESWITHPROP("pageswithprop", QueryPageswithprop.class, Site.SET_ALL),
	PREFIXSEARCH("prefixsearch", QueryPrefixsearch.class, Site.SET_ALL),
	/** supported by: EN, FR */
	PROJECTPAGES("projectpages", QueryProjectpages.class, java.util.EnumSet.of(Site.EN, Site.FR)),
	PROTECTEDTITLES("protectedtitles", QueryProtectedtitles.class, Site.SET_ALL),
	QUERYPAGE("querypage", QueryQuerypage.class, Site.SET_ALL),
	RANDOM("random", QueryRandom.class, Site.SET_ALL),
	RECENTCHANGES("recentchanges", QueryRecentchanges.class, Site.SET_ALL),
	REDIRECTS("redirects", QueryRedirects.class, Site.SET_ALL),
	REVISIONS("revisions", QueryRevisions.class, Site.SET_ALL),
	SEARCH("search", QuerySearch.class, Site.SET_ALL),
	TEMPLATES("templates", QueryTemplates.class, Site.SET_ALL),
	TRACKINGCATEGORIES("trackingcategories", QueryTrackingcategories.class, Site.SET_ALL),
	TRANSCLUDEDIN("transcludedin", QueryTranscludedin.class, Site.SET_ALL),
	/** supported by: DE */
	UNREVIEWEDPAGES("unreviewedpages", QueryUnreviewedpages.class, java.util.EnumSet.of(Site.DE)),
	WATCHLIST("watchlist", QueryWatchlist.class, Site.SET_ALL),
	WATCHLISTRAW("watchlistraw", QueryWatchlistraw.class, Site.SET_ALL),
	WBLISTENTITYUSAGE("wblistentityusage", QueryWblistentityusage.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends SetnotificationtimestampGeneratorModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface SetnotificationtimestampGeneratorModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE> {}

	public static class SetnotificationtimestampGeneratorSubmodule
			extends Submodule<
					SetnotificationtimestampGenerator, SetnotificationtimestampGeneratorModule<?>> {
		public SetnotificationtimestampGeneratorSubmodule(
				SetnotificationtimestampGenerator k, SetnotificationtimestampGeneratorModule<?> v) {
			super(k, v);
		}
	}

	public static SetnotificationtimestampGeneratorSubmodule createSubmodule(
			SetnotificationtimestampGeneratorModule<?> module) {
		return new SetnotificationtimestampGeneratorSubmodule(
				switch (module) {
					case QueryAbusereview g -> ABUSEREVIEW;
					case QueryAllcategories g -> ALLCATEGORIES;
					case QueryAlldeletedrevisions g -> ALLDELETEDREVISIONS;
					case QueryAllfileusages g -> ALLFILEUSAGES;
					case QueryAllimages g -> ALLIMAGES;
					case QueryAlllinks g -> ALLLINKS;
					case QueryAllpages g -> ALLPAGES;
					case QueryAllredirects g -> ALLREDIRECTS;
					case QueryAllrevisions g -> ALLREVISIONS;
					case QueryAlltransclusions g -> ALLTRANSCLUSIONS;
					case QueryBacklinks g -> BACKLINKS;
					case QueryCategories g -> CATEGORIES;
					case QueryCategorymembers g -> CATEGORYMEMBERS;
					case QueryConfiguredpages g -> CONFIGUREDPAGES;
					case QueryDeletedrevisions g -> DELETEDREVISIONS;
					case QueryDuplicatefiles g -> DUPLICATEFILES;
					case QueryEmbeddedin g -> EMBEDDEDIN;
					case QueryExturlusage g -> EXTURLUSAGE;
					case QueryFileusage g -> FILEUSAGE;
					case QueryGeosearch g -> GEOSEARCH;
					case QueryImages g -> IMAGES;
					case QueryImageusage g -> IMAGEUSAGE;
					case QueryIwbacklinks g -> IWBACKLINKS;
					case QueryLangbacklinks g -> LANGBACKLINKS;
					case QueryLinks g -> LINKS;
					case QueryLinkshere g -> LINKSHERE;
					case QueryMessagecollection g -> MESSAGECOLLECTION;
					case QueryMostviewed g -> MOSTVIEWED;
					case QueryOldreviewedpages g -> OLDREVIEWEDPAGES;
					case QueryPageswithprop g -> PAGESWITHPROP;
					case QueryPrefixsearch g -> PREFIXSEARCH;
					case QueryProjectpages g -> PROJECTPAGES;
					case QueryProtectedtitles g -> PROTECTEDTITLES;
					case QueryQuerypage g -> QUERYPAGE;
					case QueryRandom g -> RANDOM;
					case QueryRecentchanges g -> RECENTCHANGES;
					case QueryRedirects g -> REDIRECTS;
					case QueryRevisions g -> REVISIONS;
					case QuerySearch g -> SEARCH;
					case QueryTemplates g -> TEMPLATES;
					case QueryTrackingcategories g -> TRACKINGCATEGORIES;
					case QueryTranscludedin g -> TRANSCLUDEDIN;
					case QueryUnreviewedpages g -> UNREVIEWEDPAGES;
					case QueryWatchlist g -> WATCHLIST;
					case QueryWatchlistraw g -> WATCHLISTRAW;
					case QueryWblistentityusage g -> WBLISTENTITYUSAGE;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<SetnotificationtimestampGeneratorSubmodule> createSubmodule(
			SetnotificationtimestampGeneratorModule<?>... modules) {
		var result = new ArrayList<SetnotificationtimestampGeneratorSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}
}

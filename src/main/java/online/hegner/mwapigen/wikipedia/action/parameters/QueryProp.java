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
import online.hegner.mwapigen.wikipedia.action.modules.QueryCategories;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCategoryinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryContributors;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCoordinates;
import online.hegner.mwapigen.wikipedia.action.modules.QueryDeletedrevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryDuplicatefiles;
import online.hegner.mwapigen.wikipedia.action.modules.QueryEntityterms;
import online.hegner.mwapigen.wikipedia.action.modules.QueryExtlinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryExtracts;
import online.hegner.mwapigen.wikipedia.action.modules.QueryFileusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryFlagged;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGrowthimagesuggestiondata;
import online.hegner.mwapigen.wikipedia.action.modules.QueryImageinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryImages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryInfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryIsreviewed;
import online.hegner.mwapigen.wikipedia.action.modules.QueryIwlinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLanglinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLanglinkscount;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLinks;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLinkshere;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMmcontent;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageassessments;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageimages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageprops;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageterms;
import online.hegner.mwapigen.wikipedia.action.modules.QueryPageviews;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRedirects;
import online.hegner.mwapigen.wikipedia.action.modules.QueryRevisions;
import online.hegner.mwapigen.wikipedia.action.modules.QueryStashimageinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTemplates;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTranscludedin;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTranscodestatus;
import online.hegner.mwapigen.wikipedia.action.modules.QueryVideoinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWbentityusage;

/** Which properties to get for the queried pages. */
@Getter
@RequiredArgsConstructor
public enum QueryProp {
	CATEGORIES("categories", QueryCategories.class, Site.SET_ALL),
	CATEGORYINFO("categoryinfo", QueryCategoryinfo.class, Site.SET_ALL),
	CONTRIBUTORS("contributors", QueryContributors.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
	COORDINATES(
			"coordinates",
			QueryCoordinates.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	DELETEDREVISIONS("deletedrevisions", QueryDeletedrevisions.class, Site.SET_ALL),
	DUPLICATEFILES("duplicatefiles", QueryDuplicatefiles.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	ENTITYTERMS(
			"entityterms",
			QueryEntityterms.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EXTLINKS("extlinks", QueryExtlinks.class, Site.SET_ALL),
	EXTRACTS("extracts", QueryExtracts.class, Site.SET_ALL),
	FILEUSAGE("fileusage", QueryFileusage.class, Site.SET_ALL),
	/** supported by: EN, DE */
	FLAGGED("flagged", QueryFlagged.class, java.util.EnumSet.of(Site.EN, Site.DE)),
	GLOBALUSAGE("globalusage", QueryGlobalusage.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHIMAGESUGGESTIONDATA(
			"growthimagesuggestiondata",
			QueryGrowthimagesuggestiondata.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	IMAGEINFO("imageinfo", QueryImageinfo.class, Site.SET_ALL),
	IMAGES("images", QueryImages.class, Site.SET_ALL),
	INFO("info", QueryInfo.class, Site.SET_ALL),
	/** supported by: EN */
	ISREVIEWED("isreviewed", QueryIsreviewed.class, java.util.EnumSet.of(Site.EN)),
	IWLINKS("iwlinks", QueryIwlinks.class, Site.SET_ALL),
	LANGLINKS("langlinks", QueryLanglinks.class, Site.SET_ALL),
	/** supported by: EN, DE, FR */
	LANGLINKSCOUNT(
			"langlinkscount",
			QueryLanglinkscount.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	LINKS("links", QueryLinks.class, Site.SET_ALL),
	LINKSHERE("linkshere", QueryLinkshere.class, Site.SET_ALL),
	MMCONTENT("mmcontent", QueryMmcontent.class, Site.SET_ALL),
	/** supported by: EN, FR */
	PAGEASSESSMENTS(
			"pageassessments", QueryPageassessments.class, java.util.EnumSet.of(Site.EN, Site.FR)),
	PAGEIMAGES("pageimages", QueryPageimages.class, Site.SET_ALL),
	PAGEPROPS("pageprops", QueryPageprops.class, Site.SET_ALL),
	PAGETERMS("pageterms", QueryPageterms.class, Site.SET_ALL),
	PAGEVIEWS("pageviews", QueryPageviews.class, Site.SET_ALL),
	REDIRECTS("redirects", QueryRedirects.class, Site.SET_ALL),
	REVISIONS("revisions", QueryRevisions.class, Site.SET_ALL),
	STASHIMAGEINFO("stashimageinfo", QueryStashimageinfo.class, Site.SET_ALL),
	TEMPLATES("templates", QueryTemplates.class, Site.SET_ALL),
	TRANSCLUDEDIN("transcludedin", QueryTranscludedin.class, Site.SET_ALL),
	TRANSCODESTATUS("transcodestatus", QueryTranscodestatus.class, Site.SET_ALL),
	VIDEOINFO("videoinfo", QueryVideoinfo.class, Site.SET_ALL),
	WBENTITYUSAGE("wbentityusage", QueryWbentityusage.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends QueryPropModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface QueryPropModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE> {}

	public static class QueryPropSubmodule extends Submodule<QueryProp, QueryPropModule<?>> {
		public QueryPropSubmodule(QueryProp k, QueryPropModule<?> v) {
			super(k, v);
		}
	}

	public static QueryPropSubmodule createSubmodule(QueryPropModule<?> module) {
		return new QueryPropSubmodule(
				switch (module) {
					case QueryCategories g -> CATEGORIES;
					case QueryCategoryinfo g -> CATEGORYINFO;
					case QueryContributors g -> CONTRIBUTORS;
					case QueryCoordinates g -> COORDINATES;
					case QueryDeletedrevisions g -> DELETEDREVISIONS;
					case QueryDuplicatefiles g -> DUPLICATEFILES;
					case QueryEntityterms g -> ENTITYTERMS;
					case QueryExtlinks g -> EXTLINKS;
					case QueryExtracts g -> EXTRACTS;
					case QueryFileusage g -> FILEUSAGE;
					case QueryFlagged g -> FLAGGED;
					case QueryGlobalusage g -> GLOBALUSAGE;
					case QueryGrowthimagesuggestiondata g -> GROWTHIMAGESUGGESTIONDATA;
					case QueryImageinfo g -> IMAGEINFO;
					case QueryImages g -> IMAGES;
					case QueryInfo g -> INFO;
					case QueryIsreviewed g -> ISREVIEWED;
					case QueryIwlinks g -> IWLINKS;
					case QueryLanglinks g -> LANGLINKS;
					case QueryLanglinkscount g -> LANGLINKSCOUNT;
					case QueryLinks g -> LINKS;
					case QueryLinkshere g -> LINKSHERE;
					case QueryMmcontent g -> MMCONTENT;
					case QueryPageassessments g -> PAGEASSESSMENTS;
					case QueryPageimages g -> PAGEIMAGES;
					case QueryPageprops g -> PAGEPROPS;
					case QueryPageterms g -> PAGETERMS;
					case QueryPageviews g -> PAGEVIEWS;
					case QueryRedirects g -> REDIRECTS;
					case QueryRevisions g -> REVISIONS;
					case QueryStashimageinfo g -> STASHIMAGEINFO;
					case QueryTemplates g -> TEMPLATES;
					case QueryTranscludedin g -> TRANSCLUDEDIN;
					case QueryTranscodestatus g -> TRANSCODESTATUS;
					case QueryVideoinfo g -> VIDEOINFO;
					case QueryWbentityusage g -> WBENTITYUSAGE;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<QueryPropSubmodule> createSubmodule(QueryPropModule<?>... modules) {
		var result = new ArrayList<QueryPropSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryProp> set = EnumSet.noneOf(QueryProp.class);

		public QueryProp[] build() {
			return set.toArray(QueryProp[]::new);
		}

		public Builder CATEGORIES() {
			set.add(CATEGORIES);
			return this;
		}

		public Builder CATEGORYINFO() {
			set.add(CATEGORYINFO);
			return this;
		}

		public Builder CONTRIBUTORS() {
			set.add(CONTRIBUTORS);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
		public Builder COORDINATES() {
			set.add(COORDINATES);
			return this;
		}

		public Builder DELETEDREVISIONS() {
			set.add(DELETEDREVISIONS);
			return this;
		}

		public Builder DUPLICATEFILES() {
			set.add(DUPLICATEFILES);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder ENTITYTERMS() {
			set.add(ENTITYTERMS);
			return this;
		}

		public Builder EXTLINKS() {
			set.add(EXTLINKS);
			return this;
		}

		public Builder EXTRACTS() {
			set.add(EXTRACTS);
			return this;
		}

		public Builder FILEUSAGE() {
			set.add(FILEUSAGE);
			return this;
		}

		/** supported by: EN, DE */
		public Builder FLAGGED() {
			set.add(FLAGGED);
			return this;
		}

		public Builder GLOBALUSAGE() {
			set.add(GLOBALUSAGE);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHIMAGESUGGESTIONDATA() {
			set.add(GROWTHIMAGESUGGESTIONDATA);
			return this;
		}

		public Builder IMAGEINFO() {
			set.add(IMAGEINFO);
			return this;
		}

		public Builder IMAGES() {
			set.add(IMAGES);
			return this;
		}

		public Builder INFO() {
			set.add(INFO);
			return this;
		}

		/** supported by: EN */
		public Builder ISREVIEWED() {
			set.add(ISREVIEWED);
			return this;
		}

		public Builder IWLINKS() {
			set.add(IWLINKS);
			return this;
		}

		public Builder LANGLINKS() {
			set.add(LANGLINKS);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder LANGLINKSCOUNT() {
			set.add(LANGLINKSCOUNT);
			return this;
		}

		public Builder LINKS() {
			set.add(LINKS);
			return this;
		}

		public Builder LINKSHERE() {
			set.add(LINKSHERE);
			return this;
		}

		public Builder MMCONTENT() {
			set.add(MMCONTENT);
			return this;
		}

		/** supported by: EN, FR */
		public Builder PAGEASSESSMENTS() {
			set.add(PAGEASSESSMENTS);
			return this;
		}

		public Builder PAGEIMAGES() {
			set.add(PAGEIMAGES);
			return this;
		}

		public Builder PAGEPROPS() {
			set.add(PAGEPROPS);
			return this;
		}

		public Builder PAGETERMS() {
			set.add(PAGETERMS);
			return this;
		}

		public Builder PAGEVIEWS() {
			set.add(PAGEVIEWS);
			return this;
		}

		public Builder REDIRECTS() {
			set.add(REDIRECTS);
			return this;
		}

		public Builder REVISIONS() {
			set.add(REVISIONS);
			return this;
		}

		public Builder STASHIMAGEINFO() {
			set.add(STASHIMAGEINFO);
			return this;
		}

		public Builder TEMPLATES() {
			set.add(TEMPLATES);
			return this;
		}

		public Builder TRANSCLUDEDIN() {
			set.add(TRANSCLUDEDIN);
			return this;
		}

		public Builder TRANSCODESTATUS() {
			set.add(TRANSCODESTATUS);
			return this;
		}

		public Builder VIDEOINFO() {
			set.add(VIDEOINFO);
			return this;
		}

		public Builder WBENTITYUSAGE() {
			set.add(WBENTITYUSAGE);
			return this;
		}
	}
}

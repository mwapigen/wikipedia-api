package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Only list these page properties
 * (<kbd>[[Special:ApiHelp/query+pagepropnames|action=query&list=pagepropnames]]</kbd> returns page
 * property names in use). Useful for checking whether pages use a certain page property.
 */
@Getter
@RequiredArgsConstructor
public enum QueryPagepropsProp {
	ARCHIVEDTALK("archivedtalk", Site.SET_ALL),
	/** supported by: EN, FR */
	ARTICLEGUIDANCE_DATA("articleguidance-data", java.util.EnumSet.of(Site.EN, Site.FR)),
	/** supported by: EN, DE, FR, COMMONS */
	CATEGORYSORT("categorysort", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS)),
	DEFAULTSORT("defaultsort", Site.SET_ALL),
	DISAMBIGUATION("disambiguation", Site.SET_ALL),
	DISPLAYTITLE("displaytitle", Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	EXPECTEDUNCONNECTEDPAGE(
			"expectedUnconnectedPage",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: EN, DE, FR */
	EXPECTSHORTPAGE("expectshortpage", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	EXPECTUNUSEDCATEGORY("expectunusedcategory", Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	EXPECTUNUSEDTEMPLATE(
			"expectunusedtemplate",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	FORCETOC("forcetoc", Site.SET_ALL),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META */
	GRAPH_DATA_SOURCES(
			"graph-data-sources",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META)),
	HIDDENCAT("hiddencat", Site.SET_ALL),
	INDEX("index", Site.SET_ALL),
	/** supported by: DE, COMMONS, WIKIDATA, META, MWORG */
	JSONCONFIG_GETDATA(
			"jsonconfig_getdata",
			java.util.EnumSet.of(Site.DE, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	KARTOGRAPHER_FRAMES("kartographer_frames", Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	KARTOGRAPHER_LINKS(
			"kartographer_links",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	NEWSECTIONLINK("newsectionlink", Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	NOCONTENTCONVERT(
			"nocontentconvert",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	NOEDITSECTION("noeditsection", Site.SET_ALL),
	NOGALLERY("nogallery", Site.SET_ALL),
	/** supported by: EN, FR, META, MWORG */
	NOGLOBAL("noglobal", java.util.EnumSet.of(Site.EN, Site.FR, Site.META, Site.MWORG)),
	NOINDEX("noindex", Site.SET_ALL),
	/** supported by: EN, DE */
	NOMEDIAVIEWERCAROUSEL("nomediaviewercarousel", java.util.EnumSet.of(Site.EN, Site.DE)),
	NONEWSECTIONLINK("nonewsectionlink", Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	NOTALK(
			"notalk",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: EN, DE, FR, COMMONS, META, MWORG */
	NOTITLECONVERT(
			"notitleconvert",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.META, Site.MWORG)),
	NOTOC("notoc", Site.SET_ALL),
	/** supported by: EN, DE, FR, COMMONS, META, MWORG */
	PAGE_IMAGE(
			"page_image",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.META, Site.MWORG)),
	PAGE_IMAGE_FREE("page_image_free", Site.SET_ALL),
	/** supported by: DE, FR, META */
	SCORE("score", java.util.EnumSet.of(Site.DE, Site.FR, Site.META)),
	STATICREDIRECT("staticredirect", Site.SET_ALL),
	TEMPLATEDATA("templatedata", Site.SET_ALL),
	TOC("toc", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_HAS_LANGUAGES_TAG(
			"translate-has-languages-tag",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_IS_TRANSLATION(
			"translate-is-translation",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UNEXPECTEDUNCONNECTEDPAGE("unexpectedUnconnectedPage", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	USE_LIQUID_THREADS("use-liquid-threads", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: WIKIDATA */
	WB_CLAIMS("wb-claims", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WB_IDENTIFIERS("wb-identifiers", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WB_SITELINKS("wb-sitelinks", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WBL_FORMS("wbl-forms", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WBL_SENSES("wbl-senses", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, FR, COMMONS, MWORG */
	WIKIBASE_BADGE_Q17437796(
			"wikibase-badge-Q17437796",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, MWORG */
	WIKIBASE_BADGE_Q17437798(
			"wikibase-badge-Q17437798",
			java.util.EnumSet.of(
					Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.COMMONS, Site.MWORG)),
	/** supported by: EN, DE, COMMONS */
	WIKIBASE_BADGE_Q17506997(
			"wikibase-badge-Q17506997", java.util.EnumSet.of(Site.EN, Site.DE, Site.COMMONS)),
	/** supported by: EN, DE, FR, COMMONS, META */
	WIKIBASE_BADGE_Q17559452(
			"wikibase-badge-Q17559452",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.META)),
	/** supported by: DE, FR, COMMONS */
	WIKIBASE_BADGE_Q17580674(
			"wikibase-badge-Q17580674", java.util.EnumSet.of(Site.DE, Site.FR, Site.COMMONS)),
	/** supported by: EN, DE, COMMONS */
	WIKIBASE_BADGE_Q20748091(
			"wikibase-badge-Q20748091", java.util.EnumSet.of(Site.EN, Site.DE, Site.COMMONS)),
	/** supported by: EN, COMMONS, META */
	WIKIBASE_BADGE_Q20748092(
			"wikibase-badge-Q20748092", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.META)),
	/** supported by: EN, DE, FR, COMMONS */
	WIKIBASE_BADGE_Q20748093(
			"wikibase-badge-Q20748093",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS)),
	/** supported by: EN, COMMONS */
	WIKIBASE_BADGE_Q20748094(
			"wikibase-badge-Q20748094", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: EN, COMMONS, META */
	WIKIBASE_BADGE_Q28064618(
			"wikibase-badge-Q28064618", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.META)),
	/** supported by: EN, FR, COMMONS, META */
	WIKIBASE_BADGE_Q51759403(
			"wikibase-badge-Q51759403",
			java.util.EnumSet.of(Site.EN, Site.FR, Site.COMMONS, Site.META)),
	WIKIBASE_BADGE_Q70893996("wikibase-badge-Q70893996", Site.SET_ALL),
	WIKIBASE_BADGE_Q70894304("wikibase-badge-Q70894304", Site.SET_ALL),
	/** supported by: EN */
	WIKIBASE_SHORTDESC("wikibase-shortdesc", java.util.EnumSet.of(Site.EN)),
	WIKIBASE_ITEM("wikibase_item", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryPagepropsProp> set = EnumSet.noneOf(QueryPagepropsProp.class);

		public QueryPagepropsProp[] build() {
			return set.toArray(QueryPagepropsProp[]::new);
		}

		public Builder ARCHIVEDTALK() {
			set.add(ARCHIVEDTALK);
			return this;
		}

		/** supported by: EN, FR */
		public Builder ARTICLEGUIDANCE_DATA() {
			set.add(ARTICLEGUIDANCE_DATA);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS */
		public Builder CATEGORYSORT() {
			set.add(CATEGORYSORT);
			return this;
		}

		public Builder DEFAULTSORT() {
			set.add(DEFAULTSORT);
			return this;
		}

		public Builder DISAMBIGUATION() {
			set.add(DISAMBIGUATION);
			return this;
		}

		public Builder DISPLAYTITLE() {
			set.add(DISPLAYTITLE);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder EXPECTEDUNCONNECTEDPAGE() {
			set.add(EXPECTEDUNCONNECTEDPAGE);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder EXPECTSHORTPAGE() {
			set.add(EXPECTSHORTPAGE);
			return this;
		}

		public Builder EXPECTUNUSEDCATEGORY() {
			set.add(EXPECTUNUSEDCATEGORY);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder EXPECTUNUSEDTEMPLATE() {
			set.add(EXPECTUNUSEDTEMPLATE);
			return this;
		}

		public Builder FORCETOC() {
			set.add(FORCETOC);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META */
		public Builder GRAPH_DATA_SOURCES() {
			set.add(GRAPH_DATA_SOURCES);
			return this;
		}

		public Builder HIDDENCAT() {
			set.add(HIDDENCAT);
			return this;
		}

		public Builder INDEX() {
			set.add(INDEX);
			return this;
		}

		/** supported by: DE, COMMONS, WIKIDATA, META, MWORG */
		public Builder JSONCONFIG_GETDATA() {
			set.add(JSONCONFIG_GETDATA);
			return this;
		}

		public Builder KARTOGRAPHER_FRAMES() {
			set.add(KARTOGRAPHER_FRAMES);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder KARTOGRAPHER_LINKS() {
			set.add(KARTOGRAPHER_LINKS);
			return this;
		}

		public Builder NEWSECTIONLINK() {
			set.add(NEWSECTIONLINK);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder NOCONTENTCONVERT() {
			set.add(NOCONTENTCONVERT);
			return this;
		}

		public Builder NOEDITSECTION() {
			set.add(NOEDITSECTION);
			return this;
		}

		public Builder NOGALLERY() {
			set.add(NOGALLERY);
			return this;
		}

		/** supported by: EN, FR, META, MWORG */
		public Builder NOGLOBAL() {
			set.add(NOGLOBAL);
			return this;
		}

		public Builder NOINDEX() {
			set.add(NOINDEX);
			return this;
		}

		/** supported by: EN, DE */
		public Builder NOMEDIAVIEWERCAROUSEL() {
			set.add(NOMEDIAVIEWERCAROUSEL);
			return this;
		}

		public Builder NONEWSECTIONLINK() {
			set.add(NONEWSECTIONLINK);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder NOTALK() {
			set.add(NOTALK);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, META, MWORG */
		public Builder NOTITLECONVERT() {
			set.add(NOTITLECONVERT);
			return this;
		}

		public Builder NOTOC() {
			set.add(NOTOC);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, META, MWORG */
		public Builder PAGE_IMAGE() {
			set.add(PAGE_IMAGE);
			return this;
		}

		public Builder PAGE_IMAGE_FREE() {
			set.add(PAGE_IMAGE_FREE);
			return this;
		}

		/** supported by: DE, FR, META */
		public Builder SCORE() {
			set.add(SCORE);
			return this;
		}

		public Builder STATICREDIRECT() {
			set.add(STATICREDIRECT);
			return this;
		}

		public Builder TEMPLATEDATA() {
			set.add(TEMPLATEDATA);
			return this;
		}

		public Builder TOC() {
			set.add(TOC);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_HAS_LANGUAGES_TAG() {
			set.add(TRANSLATE_HAS_LANGUAGES_TAG);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_IS_TRANSLATION() {
			set.add(TRANSLATE_IS_TRANSLATION);
			return this;
		}

		public Builder UNEXPECTEDUNCONNECTEDPAGE() {
			set.add(UNEXPECTEDUNCONNECTEDPAGE);
			return this;
		}

		/** supported by: EN_WIKTIONARY, MWORG */
		public Builder USE_LIQUID_THREADS() {
			set.add(USE_LIQUID_THREADS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WB_CLAIMS() {
			set.add(WB_CLAIMS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WB_IDENTIFIERS() {
			set.add(WB_IDENTIFIERS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WB_SITELINKS() {
			set.add(WB_SITELINKS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WBL_FORMS() {
			set.add(WBL_FORMS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WBL_SENSES() {
			set.add(WBL_SENSES);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, MWORG */
		public Builder WIKIBASE_BADGE_Q17437796() {
			set.add(WIKIBASE_BADGE_Q17437796);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, MWORG */
		public Builder WIKIBASE_BADGE_Q17437798() {
			set.add(WIKIBASE_BADGE_Q17437798);
			return this;
		}

		/** supported by: EN, DE, COMMONS */
		public Builder WIKIBASE_BADGE_Q17506997() {
			set.add(WIKIBASE_BADGE_Q17506997);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, META */
		public Builder WIKIBASE_BADGE_Q17559452() {
			set.add(WIKIBASE_BADGE_Q17559452);
			return this;
		}

		/** supported by: DE, FR, COMMONS */
		public Builder WIKIBASE_BADGE_Q17580674() {
			set.add(WIKIBASE_BADGE_Q17580674);
			return this;
		}

		/** supported by: EN, DE, COMMONS */
		public Builder WIKIBASE_BADGE_Q20748091() {
			set.add(WIKIBASE_BADGE_Q20748091);
			return this;
		}

		/** supported by: EN, COMMONS, META */
		public Builder WIKIBASE_BADGE_Q20748092() {
			set.add(WIKIBASE_BADGE_Q20748092);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS */
		public Builder WIKIBASE_BADGE_Q20748093() {
			set.add(WIKIBASE_BADGE_Q20748093);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder WIKIBASE_BADGE_Q20748094() {
			set.add(WIKIBASE_BADGE_Q20748094);
			return this;
		}

		/** supported by: EN, COMMONS, META */
		public Builder WIKIBASE_BADGE_Q28064618() {
			set.add(WIKIBASE_BADGE_Q28064618);
			return this;
		}

		/** supported by: EN, FR, COMMONS, META */
		public Builder WIKIBASE_BADGE_Q51759403() {
			set.add(WIKIBASE_BADGE_Q51759403);
			return this;
		}

		public Builder WIKIBASE_BADGE_Q70893996() {
			set.add(WIKIBASE_BADGE_Q70893996);
			return this;
		}

		public Builder WIKIBASE_BADGE_Q70894304() {
			set.add(WIKIBASE_BADGE_Q70894304);
			return this;
		}

		/** supported by: EN */
		public Builder WIKIBASE_SHORTDESC() {
			set.add(WIKIBASE_SHORTDESC);
			return this;
		}

		public Builder WIKIBASE_ITEM() {
			set.add(WIKIBASE_ITEM);
			return this;
		}
	}
}

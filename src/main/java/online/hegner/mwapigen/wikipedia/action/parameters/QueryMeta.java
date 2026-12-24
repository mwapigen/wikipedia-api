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
import online.hegner.mwapigen.wikipedia.action.modules.QueryAllmessages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryAuthmanagerinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryBabel;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCommunityconfiguration;
import online.hegner.mwapigen.wikipedia.action.modules.QueryCxconfig;
import online.hegner.mwapigen.wikipedia.action.modules.QueryFeatureusage;
import online.hegner.mwapigen.wikipedia.action.modules.QueryFilerepoinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalpreferences;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobalrenamestatus;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGlobaluserinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGrowthmenteestatus;
import online.hegner.mwapigen.wikipedia.action.modules.QueryGrowthmentorstatus;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLanguageinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLanguagestats;
import online.hegner.mwapigen.wikipedia.action.modules.QueryLinterstats;
import online.hegner.mwapigen.wikipedia.action.modules.QueryManagemessagegroups;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMessagegroups;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMessagegroupstats;
import online.hegner.mwapigen.wikipedia.action.modules.QueryMessagetranslations;
import online.hegner.mwapigen.wikipedia.action.modules.QueryNotifications;
import online.hegner.mwapigen.wikipedia.action.modules.QueryOres;
import online.hegner.mwapigen.wikipedia.action.modules.QuerySiteinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QuerySiteviews;
import online.hegner.mwapigen.wikipedia.action.modules.QueryTokens;
import online.hegner.mwapigen.wikipedia.action.modules.QueryUnreadnotificationpages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryUserinfo;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWbcontentlanguages;
import online.hegner.mwapigen.wikipedia.action.modules.QueryWikibase;

/** Which metadata to get. */
@Getter
@RequiredArgsConstructor
public enum QueryMeta {
	ALLMESSAGES("allmessages", QueryAllmessages.class, Site.SET_ALL),
	AUTHMANAGERINFO("authmanagerinfo", QueryAuthmanagerinfo.class, Site.SET_ALL),
	BABEL("babel", QueryBabel.class, Site.SET_ALL),
	COMMUNITYCONFIGURATION(
			"communityconfiguration", QueryCommunityconfiguration.class, Site.SET_ALL),
	/** supported by: EN, DE, FR */
	CXCONFIG("cxconfig", QueryCxconfig.class, java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	FEATUREUSAGE("featureusage", QueryFeatureusage.class, Site.SET_ALL),
	FILEREPOINFO("filerepoinfo", QueryFilerepoinfo.class, Site.SET_ALL),
	GLOBALPREFERENCES("globalpreferences", QueryGlobalpreferences.class, Site.SET_ALL),
	GLOBALRENAMESTATUS("globalrenamestatus", QueryGlobalrenamestatus.class, Site.SET_ALL),
	GLOBALUSERINFO("globaluserinfo", QueryGlobaluserinfo.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTEESTATUS(
			"growthmenteestatus",
			QueryGrowthmenteestatus.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTORSTATUS(
			"growthmentorstatus",
			QueryGrowthmentorstatus.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	LANGUAGEINFO("languageinfo", QueryLanguageinfo.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	LANGUAGESTATS(
			"languagestats",
			QueryLanguagestats.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	LINTERSTATS("linterstats", QueryLinterstats.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MANAGEMESSAGEGROUPS(
			"managemessagegroups",
			QueryManagemessagegroups.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEGROUPS(
			"messagegroups",
			QueryMessagegroups.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEGROUPSTATS(
			"messagegroupstats",
			QueryMessagegroupstats.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGETRANSLATIONS(
			"messagetranslations",
			QueryMessagetranslations.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	NOTIFICATIONS("notifications", QueryNotifications.class, Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	ORES("ores", QueryOres.class, java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	SITEINFO("siteinfo", QuerySiteinfo.class, Site.SET_ALL),
	SITEVIEWS("siteviews", QuerySiteviews.class, Site.SET_ALL),
	TOKENS("tokens", QueryTokens.class, Site.SET_ALL),
	UNREADNOTIFICATIONPAGES(
			"unreadnotificationpages", QueryUnreadnotificationpages.class, Site.SET_ALL),
	USERINFO("userinfo", QueryUserinfo.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	WBCONTENTLANGUAGES(
			"wbcontentlanguages",
			QueryWbcontentlanguages.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKIBASE("wikibase", QueryWikibase.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends QueryMetaModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface QueryMetaModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE> {}

	public static class QueryMetaSubmodule extends Submodule<QueryMeta, QueryMetaModule<?>> {
		public QueryMetaSubmodule(QueryMeta k, QueryMetaModule<?> v) {
			super(k, v);
		}
	}

	public static QueryMetaSubmodule createSubmodule(QueryMetaModule<?> module) {
		return new QueryMetaSubmodule(
				switch (module) {
					case QueryAllmessages g -> ALLMESSAGES;
					case QueryAuthmanagerinfo g -> AUTHMANAGERINFO;
					case QueryBabel g -> BABEL;
					case QueryCommunityconfiguration g -> COMMUNITYCONFIGURATION;
					case QueryCxconfig g -> CXCONFIG;
					case QueryFeatureusage g -> FEATUREUSAGE;
					case QueryFilerepoinfo g -> FILEREPOINFO;
					case QueryGlobalpreferences g -> GLOBALPREFERENCES;
					case QueryGlobalrenamestatus g -> GLOBALRENAMESTATUS;
					case QueryGlobaluserinfo g -> GLOBALUSERINFO;
					case QueryGrowthmenteestatus g -> GROWTHMENTEESTATUS;
					case QueryGrowthmentorstatus g -> GROWTHMENTORSTATUS;
					case QueryLanguageinfo g -> LANGUAGEINFO;
					case QueryLanguagestats g -> LANGUAGESTATS;
					case QueryLinterstats g -> LINTERSTATS;
					case QueryManagemessagegroups g -> MANAGEMESSAGEGROUPS;
					case QueryMessagegroups g -> MESSAGEGROUPS;
					case QueryMessagegroupstats g -> MESSAGEGROUPSTATS;
					case QueryMessagetranslations g -> MESSAGETRANSLATIONS;
					case QueryNotifications g -> NOTIFICATIONS;
					case QueryOres g -> ORES;
					case QuerySiteinfo g -> SITEINFO;
					case QuerySiteviews g -> SITEVIEWS;
					case QueryTokens g -> TOKENS;
					case QueryUnreadnotificationpages g -> UNREADNOTIFICATIONPAGES;
					case QueryUserinfo g -> USERINFO;
					case QueryWbcontentlanguages g -> WBCONTENTLANGUAGES;
					case QueryWikibase g -> WIKIBASE;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<QueryMetaSubmodule> createSubmodule(QueryMetaModule<?>... modules) {
		var result = new ArrayList<QueryMetaSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryMeta> set = EnumSet.noneOf(QueryMeta.class);

		public QueryMeta[] build() {
			return set.toArray(QueryMeta[]::new);
		}

		public Builder ALLMESSAGES() {
			set.add(ALLMESSAGES);
			return this;
		}

		public Builder AUTHMANAGERINFO() {
			set.add(AUTHMANAGERINFO);
			return this;
		}

		public Builder BABEL() {
			set.add(BABEL);
			return this;
		}

		public Builder COMMUNITYCONFIGURATION() {
			set.add(COMMUNITYCONFIGURATION);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CXCONFIG() {
			set.add(CXCONFIG);
			return this;
		}

		public Builder FEATUREUSAGE() {
			set.add(FEATUREUSAGE);
			return this;
		}

		public Builder FILEREPOINFO() {
			set.add(FILEREPOINFO);
			return this;
		}

		public Builder GLOBALPREFERENCES() {
			set.add(GLOBALPREFERENCES);
			return this;
		}

		public Builder GLOBALRENAMESTATUS() {
			set.add(GLOBALRENAMESTATUS);
			return this;
		}

		public Builder GLOBALUSERINFO() {
			set.add(GLOBALUSERINFO);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHMENTEESTATUS() {
			set.add(GROWTHMENTEESTATUS);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHMENTORSTATUS() {
			set.add(GROWTHMENTORSTATUS);
			return this;
		}

		public Builder LANGUAGEINFO() {
			set.add(LANGUAGEINFO);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder LANGUAGESTATS() {
			set.add(LANGUAGESTATS);
			return this;
		}

		public Builder LINTERSTATS() {
			set.add(LINTERSTATS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder MANAGEMESSAGEGROUPS() {
			set.add(MANAGEMESSAGEGROUPS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder MESSAGEGROUPS() {
			set.add(MESSAGEGROUPS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder MESSAGEGROUPSTATS() {
			set.add(MESSAGEGROUPSTATS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder MESSAGETRANSLATIONS() {
			set.add(MESSAGETRANSLATIONS);
			return this;
		}

		public Builder NOTIFICATIONS() {
			set.add(NOTIFICATIONS);
			return this;
		}

		/** supported by: EN, FR, WIKIDATA */
		public Builder ORES() {
			set.add(ORES);
			return this;
		}

		public Builder SITEINFO() {
			set.add(SITEINFO);
			return this;
		}

		public Builder SITEVIEWS() {
			set.add(SITEVIEWS);
			return this;
		}

		public Builder TOKENS() {
			set.add(TOKENS);
			return this;
		}

		public Builder UNREADNOTIFICATIONPAGES() {
			set.add(UNREADNOTIFICATIONPAGES);
			return this;
		}

		public Builder USERINFO() {
			set.add(USERINFO);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WBCONTENTLANGUAGES() {
			set.add(WBCONTENTLANGUAGES);
			return this;
		}

		public Builder WIKIBASE() {
			set.add(WIKIBASE);
			return this;
		}
	}
}

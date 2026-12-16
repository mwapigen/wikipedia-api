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

/** Community configuration provider ID */
@Getter
@RequiredArgsConstructor
public enum QueryCommunityconfigurationProvider {
	/** supported by: EN, DE, FR */
	ARTICLEGUIDANCE("ArticleGuidance", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	BABEL("Babel", Site.SET_ALL),
	BLOCKEDDOMAIN("BlockedDomain", Site.SET_ALL),
	BLOCKEDDOMAINALLOWLIST("BlockedDomainAllowList", Site.SET_ALL),
	CAMPAIGNEVENTS("CampaignEvents", Site.SET_ALL),
	CITE_VISUALEDITOR_AUTONAMES("Cite-VisualEditor-Autonames", Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	COMMUNITYUPDATES(
			"CommunityUpdates", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	CONTENTTRANSLATION("ContentTranslation", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	EDITCHECK("EditCheck", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHHOMEPAGE(
			"GrowthHomepage", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTORLIST(
			"GrowthMentorList", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	GROWTHSUGGESTEDEDITS("GrowthSuggestedEdits", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR, WIKIDATA */
	HELPPANEL("HelpPanel", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	MENTORSHIP("Mentorship", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN */
	REPORTINCIDENT("ReportIncident", java.util.EnumSet.of(Site.EN)),
	TEMPLATEDATA_FEATUREDTEMPLATES("TemplateData-FeaturedTemplates", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

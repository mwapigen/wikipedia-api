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

/** Content model of the new content. */
@Getter
@RequiredArgsConstructor
public enum ChangecontentmodelModel {
	/** supported by: COMMONS */
	CAMPAIGN("Campaign", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, META */
	CHART_JSONCONFIG("Chart.JsonConfig", java.util.EnumSet.of(Site.COMMONS, Site.META)),
	/** supported by: WIKIDATA */
	ENTITYSCHEMA("EntitySchema", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGETDEFINITION("GadgetDefinition", Site.SET_ALL),
	/** supported by: META */
	JSONCONFIG_DASHIKI("JsonConfig.Dashiki", java.util.EnumSet.of(Site.META)),
	JSONSCHEMA("JsonSchema", Site.SET_ALL),
	/** supported by: COMMONS, META */
	MAP_JSONCONFIG("Map.JsonConfig", java.util.EnumSet.of(Site.COMMONS, Site.META)),
	MASSMESSAGELISTCONTENT("MassMessageListContent", Site.SET_ALL),
	/** supported by: MWORG */
	NEWSLETTERCONTENT("NewsletterContent", java.util.EnumSet.of(Site.MWORG)),
	SCRIBUNTO("Scribunto", Site.SET_ALL),
	SECUREPOLL("SecurePoll", Site.SET_ALL),
	/** supported by: COMMONS, META */
	TABULAR_JSONCONFIG("Tabular.JsonConfig", java.util.EnumSet.of(Site.COMMONS, Site.META)),
	CSS("css", Site.SET_ALL),
	JAVASCRIPT("javascript", Site.SET_ALL),
	JSON("json", Site.SET_ALL),
	SANITIZED_CSS("sanitized-css", Site.SET_ALL),
	TEXT("text", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_MESSAGEBUNDLE(
			"translate-messagebundle",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	VUE("vue", Site.SET_ALL),
	WIKITEXT("wikitext", Site.SET_ALL),
	WORKLIST("worklist", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

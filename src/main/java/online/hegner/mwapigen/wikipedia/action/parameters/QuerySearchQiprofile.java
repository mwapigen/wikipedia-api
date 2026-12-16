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

/** Query independent profile to use (affects ranking algorithm). */
@Getter
@RequiredArgsConstructor
public enum QuerySearchQiprofile {
	CLASSIC("classic", Site.SET_ALL),
	CLASSIC_NOBOOSTLINKS("classic_noboostlinks", Site.SET_ALL),
	/** supported by: COMMONS */
	CLASSIC_NOBOOSTLINKS_MAX_BOOST_TEMPLATE(
			"classic_noboostlinks_max_boost_template", java.util.EnumSet.of(Site.COMMONS)),
	EMPTY("empty", Site.SET_ALL),
	ENGINE_AUTOSELECT("engine_autoselect", Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTH_UNDERLINKED(
			"growth_underlinked", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	LEXEME_FULLTEXT("lexeme_fulltext", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	LEXEME_PREFIX("lexeme_prefix", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	MLR_1024RS("mlr-1024rs", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	MLR_1024RS_NEXT("mlr-1024rs-next", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	POPULAR_INCLINKS("popular_inclinks", Site.SET_ALL),
	POPULAR_INCLINKS_PV("popular_inclinks_pv", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE("wikibase", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_ENTITY_WEIGHT(
			"wikibase_config_entity_weight", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_ENTITY_WEIGHT_DE(
			"wikibase_config_entity_weight-de", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_ENTITY_WEIGHT_EN(
			"wikibase_config_entity_weight-en", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_ENTITY_WEIGHT_ES(
			"wikibase_config_entity_weight-es", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_ENTITY_WEIGHT_FR(
			"wikibase_config_entity_weight-fr", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_LANGUAGE_SELECTOR(
			"wikibase_config_language_selector", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_PHRASE("wikibase_config_phrase", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE_IN_LABEL("wikibase_in_label", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE_PHRASE("wikibase_phrase", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE_PREFIX("wikibase_prefix", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE_PREFIX_BOOST(
			"wikibase_prefix_boost", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WSUM_INCLINKS("wsum_inclinks", Site.SET_ALL),
	WSUM_INCLINKS_PV("wsum_inclinks_pv", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** Query dependent profile to use (affects ranking algorithm). */
@Getter
@RequiredArgsConstructor
public enum QuerySearchQdprofile {
	/** supported by: COMMONS */
	T385286("T385286", java.util.EnumSet.of(Site.COMMONS)),
	DEFAULT("default", Site.SET_ALL),
	ENGINE_AUTOSELECT("engine_autoselect", Site.SET_ALL),
	/** supported by: WIKIDATA */
	LEXEME_FULLTEXT("lexeme_fulltext", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	MEDIASEARCH_WEIGHTED_TAGS("mediasearch_weighted_tags", java.util.EnumSet.of(Site.COMMONS)),
	PERFIELD_BUILDER("perfield_builder", Site.SET_ALL),
	PERFIELD_BUILDER_RELAXED("perfield_builder_relaxed", Site.SET_ALL),
	PERFIELD_BUILDER_TITLE_FILTER("perfield_builder_title_filter", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE("wikibase", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_CONFIG_FULLTEXT_QUERY(
			"wikibase_config_fulltext_query", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

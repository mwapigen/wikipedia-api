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

/** Search for this type of entity. */
@Getter
@RequiredArgsConstructor
public enum WbsearchentitiesType {
	/** supported by: WIKIDATA */
	ENTITY_SCHEMA("entity-schema", java.util.EnumSet.of(Site.WIKIDATA)),
	FORM("form", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITEM("item", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LEXEME("lexeme", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PROPERTY("property", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SENSE("sense", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

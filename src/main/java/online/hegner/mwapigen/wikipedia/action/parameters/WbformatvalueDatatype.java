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

/** The value's data type. This is distinct from the value's type */
@Getter
@RequiredArgsConstructor
public enum WbformatvalueDatatype {
	COMMONSMEDIA("commonsMedia", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	ENTITY_SCHEMA("entity-schema", java.util.EnumSet.of(Site.WIKIDATA)),
	EXTERNAL_ID("external-id", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GEO_SHAPE("geo-shape", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLOBE_COORDINATE("globe-coordinate", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MATH("math", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MONOLINGUALTEXT("monolingualtext", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MUSICAL_NOTATION("musical-notation", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUANTITY("quantity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STRING("string", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TABULAR_DATA("tabular-data", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TIME("time", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	URL("url", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_FORM("wikibase-form", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIBASE_ITEM("wikibase-item", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_LEXEME("wikibase-lexeme", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIBASE_PROPERTY("wikibase-property", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_SENSE("wikibase-sense", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

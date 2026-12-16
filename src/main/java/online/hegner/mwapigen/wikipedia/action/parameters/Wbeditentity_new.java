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
 * If set, a new entity will be created. Set this to the type of the entity to be created. It is not
 * allowed to have this set when <var>id</var> is also set.
 */
@Getter
@RequiredArgsConstructor
public enum Wbeditentity_new {
	/** supported by: WIKIDATA */
	FORM("form", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	ITEM("item", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	LEXEME("lexeme", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	MEDIAINFO("mediainfo", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	PROPERTY("property", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	SENSE("sense", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

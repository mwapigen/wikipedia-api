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

/** Either item, reference or qualifier. */
@Getter
@RequiredArgsConstructor
public enum WbsgetsuggestionsContext {
	ITEM("item", java.util.EnumSet.of(Site.WIKIDATA)),
	QUALIFIER("qualifier", java.util.EnumSet.of(Site.WIKIDATA)),
	REFERENCE("reference", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

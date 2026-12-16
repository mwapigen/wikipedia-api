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
 * Which suggestions to include: Per default only properties that might be added (non-deprecated,
 * not yet present) will be suggested.
 */
@Getter
@RequiredArgsConstructor
public enum WbsgetsuggestionsInclude {
	EMPTY("", java.util.EnumSet.of(Site.WIKIDATA)),
	ALL("all", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

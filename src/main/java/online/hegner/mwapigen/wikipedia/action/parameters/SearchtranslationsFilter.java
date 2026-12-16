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

/** Message translation status filter. */
@Getter
@RequiredArgsConstructor
public enum SearchtranslationsFilter {
	EMPTY("", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	FUZZY("fuzzy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	TRANSLATED(
			"translated", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UNTRANSLATED(
			"untranslated",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

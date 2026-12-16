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

/** The desired output format to generate. */
@Getter
@RequiredArgsConstructor
public enum WbformatvalueGenerate {
	TEXT_HTML("text/html", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEXT_HTML_DISPOSITION_VERBOSE(
			"text/html; disposition=verbose", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEXT_HTML_DISPOSITION_VERBOSE_PREVIEW(
			"text/html; disposition=verbose-preview",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEXT_PLAIN("text/plain", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEXT_X_WIKI("text/x-wiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** The context in which the content languages should be valid. */
@Getter
@RequiredArgsConstructor
public enum QueryWbcontentlanguagesContext {
	MONOLINGUALTEXT("monolingualtext", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TERM("term", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TERM_LEXICOGRAPHICAL("term-lexicographical", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

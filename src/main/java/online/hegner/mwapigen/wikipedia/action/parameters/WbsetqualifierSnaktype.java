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
 * The type of the snak. Should only be provided when creating a new qualifier or changing the type
 * of an existing one
 */
@Getter
@RequiredArgsConstructor
public enum WbsetqualifierSnaktype {
	NOVALUE("novalue", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SOMEVALUE("somevalue", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VALUE("value", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

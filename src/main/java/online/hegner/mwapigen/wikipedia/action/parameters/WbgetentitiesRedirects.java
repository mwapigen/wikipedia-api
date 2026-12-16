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
 * Whether redirects shall be resolved. If set to "no", redirects will be treated like deleted
 * entities.
 */
@Getter
@RequiredArgsConstructor
public enum WbgetentitiesRedirects {
	NO("no", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YES("yes", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

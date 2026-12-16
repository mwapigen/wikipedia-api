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

/** Optional filter to return only the claims that have the specified rank */
@Getter
@RequiredArgsConstructor
public enum WbgetclaimsRank {
	DEPRECATED("deprecated", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NORMAL("normal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PREFERRED("preferred", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** Weight */
@Getter
@RequiredArgsConstructor
public enum GrowthmanagementorlistWeight {
	V_0("0", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	V_1("1", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	V_2("2", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	V_4("4", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

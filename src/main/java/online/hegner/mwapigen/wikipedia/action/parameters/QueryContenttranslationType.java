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

/** State of the translation. */
@Getter
@RequiredArgsConstructor
public enum QueryContenttranslationType {
	DRAFT("draft", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	PUBLISHED("published", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

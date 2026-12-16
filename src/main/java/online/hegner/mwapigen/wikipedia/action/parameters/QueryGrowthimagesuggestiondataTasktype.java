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
 * Task type ID (to specify whether to fetch data for top-level or section-level image
 * recommendations)
 */
@Getter
@RequiredArgsConstructor
public enum QueryGrowthimagesuggestiondataTasktype {
	IMAGE_RECOMMENDATION(
			"image-recommendation", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	SECTION_IMAGE_RECOMMENDATION(
			"section-image-recommendation",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

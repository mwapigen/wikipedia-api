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

/** Type of statistics being requested */
@Getter
@RequiredArgsConstructor
public enum TranslationstatsCount {
	EDITS("edits", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	REVIEWERS(
			"reviewers", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	REVIEWS("reviews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	USERS("users", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

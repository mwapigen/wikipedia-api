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

/** The storage location of the questions. */
@Getter
@RequiredArgsConstructor
public enum HomepagequestionstoreStorage {
	GROWTHEXPERIMENTS_HELPPANEL_QUESTIONS(
			"growthexperiments-helppanel-questions",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	GROWTHEXPERIMENTS_MENTOR_QUESTIONS(
			"growthexperiments-mentor-questions",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** Direction to order the topics. */
@Getter
@RequiredArgsConstructor
public enum FlowViewTopiclistOffsetDir {
	FWD(
			"fwd",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	REV(
			"rev",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

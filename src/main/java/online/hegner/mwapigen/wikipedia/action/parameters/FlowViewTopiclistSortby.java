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
 * Sorting option of the topics, either <kbd>updated</kbd> (ordered by topic update time), or
 * <kbd>newest</kbd> (ordered by topic creation time).
 */
@Getter
@RequiredArgsConstructor
public enum FlowViewTopiclistSortby {
	NEWEST(
			"newest",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	UPDATED(
			"updated",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	USER(
			"user",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

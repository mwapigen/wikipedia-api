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

/** Format of the new topic's initial reply (wikitext|html) */
@Getter
@RequiredArgsConstructor
public enum FlowNewTopicFormat {
	HTML(
			"html",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	WIKITEXT(
			"wikitext",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

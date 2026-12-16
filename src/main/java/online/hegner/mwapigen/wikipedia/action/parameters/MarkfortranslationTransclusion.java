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
 * If <kbd>yes</kbd> or absent, enable translation aware transclusion for this page. If
 * <kbd>no</kbd>, disable transclusion.
 */
@Getter
@RequiredArgsConstructor
public enum MarkfortranslationTransclusion {
	NO("no", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	YES("yes", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

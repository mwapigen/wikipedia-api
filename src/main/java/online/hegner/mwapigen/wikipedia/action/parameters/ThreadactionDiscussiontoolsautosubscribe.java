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

@Getter
@RequiredArgsConstructor
public enum ThreadactionDiscussiontoolsautosubscribe {
	NO("no", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	PREFERENCES("preferences", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	YES("yes", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

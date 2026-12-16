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

/** The direction to sort by. */
@Getter
@RequiredArgsConstructor
public enum QueryCommunityrequestsWishesDir {
	ASCENDING("ascending", java.util.EnumSet.of(Site.META, Site.MWORG)),
	DESCENDING("descending", java.util.EnumSet.of(Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

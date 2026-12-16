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

/** The wish property to sort by. */
@Getter
@RequiredArgsConstructor
public enum QueryCommunityrequestsWishesSort {
	CREATED("created", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TITLE("title", java.util.EnumSet.of(Site.META, Site.MWORG)),
	UPDATED("updated", java.util.EnumSet.of(Site.META, Site.MWORG)),
	VOTECOUNT("votecount", java.util.EnumSet.of(Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

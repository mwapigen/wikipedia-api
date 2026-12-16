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

/** Only list changes that touch the named slot. */
@Getter
@RequiredArgsConstructor
public enum QueryRecentchangesSlot {
	MAIN("main", Site.SET_ALL),
	/** supported by: COMMONS */
	MEDIAINFO("mediainfo", java.util.EnumSet.of(Site.COMMONS));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

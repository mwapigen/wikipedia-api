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
 * How to filter files uploaded by bots. Can only be used with aisort=timestamp. Cannot be used
 * together with aiuser.
 */
@Getter
@RequiredArgsConstructor
public enum QueryAllimagesFilterbots {
	ALL("all", Site.SET_ALL),
	BOTS("bots", Site.SET_ALL),
	NOBOTS("nobots", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

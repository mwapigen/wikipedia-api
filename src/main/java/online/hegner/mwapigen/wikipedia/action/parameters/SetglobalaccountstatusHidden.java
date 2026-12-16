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

/** Change whether this user is not hidden, hidden from the global users list, or suppressed. */
@Getter
@RequiredArgsConstructor
public enum SetglobalaccountstatusHidden {
	EMPTY("", Site.SET_ALL),
	LISTS("lists", Site.SET_ALL),
	SUPPRESSED("suppressed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

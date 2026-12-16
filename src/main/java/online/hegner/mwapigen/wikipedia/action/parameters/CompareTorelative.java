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
 * Use a revision relative to the revision determined from <var>fromtitle</var>, <var>fromid</var>
 * or <var>fromrev</var>. All of the other 'to' options will be ignored.
 */
@Getter
@RequiredArgsConstructor
public enum CompareTorelative {
	CUR("cur", Site.SET_ALL),
	NEXT("next", Site.SET_ALL),
	PREV("prev", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

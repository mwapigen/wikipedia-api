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

/** Filter protections based on cascadingness (ignored when apprtype isn't set). */
@Getter
@RequiredArgsConstructor
public enum QueryAllpagesPrfiltercascade {
	ALL("all", Site.SET_ALL),
	CASCADING("cascading", Site.SET_ALL),
	NONCASCADING("noncascading", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

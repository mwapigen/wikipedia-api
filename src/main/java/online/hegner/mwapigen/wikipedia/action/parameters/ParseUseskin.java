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
 * Apply the selected skin to the parser output. May affect the following properties:
 * <kbd>text</kbd>, <kbd>langlinks</kbd>, <kbd>headitems</kbd>, <kbd>modules</kbd>,
 * <kbd>jsconfigvars</kbd>, <kbd>indicators</kbd>.
 */
@Getter
@RequiredArgsConstructor
public enum ParseUseskin {
	APIOUTPUT("apioutput", Site.SET_ALL),
	AUTHENTICATION_POPUP("authentication-popup", Site.SET_ALL),
	COLOGNEBLUE("cologneblue", Site.SET_ALL),
	/** supported by: EN, DE, FR */
	CONTENTTRANSLATION("contenttranslation", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	FALLBACK("fallback", Site.SET_ALL),
	JSON("json", Site.SET_ALL),
	MINERVA("minerva", Site.SET_ALL),
	MODERN("modern", Site.SET_ALL),
	MONOBOOK("monobook", Site.SET_ALL),
	TIMELESS("timeless", Site.SET_ALL),
	VECTOR("vector", Site.SET_ALL),
	VECTOR_2022("vector-2022", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

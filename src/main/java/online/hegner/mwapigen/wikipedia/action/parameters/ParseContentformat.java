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

/** Content serialization format used for the input text. Only valid when used with text. */
@Getter
@RequiredArgsConstructor
public enum ParseContentformat {
	APPLICATION_JSON("application/json", Site.SET_ALL),
	APPLICATION_OCTET_STREAM("application/octet-stream", Site.SET_ALL),
	APPLICATION_UNKNOWN("application/unknown", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	APPLICATION_VND_PHP_SERIALIZED(
			"application/vnd.php.serialized", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	APPLICATION_VUE_PLUS_XML("application/vue+xml", Site.SET_ALL),
	APPLICATION_X_BINARY("application/x-binary", Site.SET_ALL),
	TEXT_CSS("text/css", Site.SET_ALL),
	TEXT_JAVASCRIPT("text/javascript", Site.SET_ALL),
	TEXT_PLAIN("text/plain", Site.SET_ALL),
	TEXT_UNKNOWN("text/unknown", Site.SET_ALL),
	TEXT_X_WIKI("text/x-wiki", Site.SET_ALL),
	UNKNOWN_UNKNOWN("unknown/unknown", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

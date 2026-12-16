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

/** The format of the output. */
@Getter
@RequiredArgsConstructor
public enum OpensearchFormat {
	JSON("json", Site.SET_ALL),
	JSONFM("jsonfm", Site.SET_ALL),
	XML("xml", Site.SET_ALL),
	XMLFM("xmlfm", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

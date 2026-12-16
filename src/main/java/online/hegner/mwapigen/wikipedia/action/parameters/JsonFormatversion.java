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

/** Output formatting */
@Getter
@RequiredArgsConstructor
public enum JsonFormatversion {
	V_1("1", Site.SET_ALL),
	V_2("2", Site.SET_ALL),
	LATEST("latest", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

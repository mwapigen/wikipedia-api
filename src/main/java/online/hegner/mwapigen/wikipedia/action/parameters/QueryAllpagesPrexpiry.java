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

/** Which protection expiry to filter the page on: */
@Getter
@RequiredArgsConstructor
public enum QueryAllpagesPrexpiry {
	ALL("all", Site.SET_ALL),
	DEFINITE("definite", Site.SET_ALL),
	INDEFINITE("indefinite", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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
 * Filter based on whether a page has langlinks. Note that this may not consider langlinks added by
 * extensions.
 */
@Getter
@RequiredArgsConstructor
public enum QueryAllpagesFilterlanglinks {
	ALL("all", Site.SET_ALL),
	WITHLANGLINKS("withlanglinks", Site.SET_ALL),
	WITHOUTLANGLINKS("withoutlanglinks", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

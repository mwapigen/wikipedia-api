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
 * Fetch information about the authentication requests needed for the specified authentication
 * action.
 */
@Getter
@RequiredArgsConstructor
public enum QueryAuthmanagerinfoRequestsfor {
	CHANGE("change", Site.SET_ALL),
	CREATE("create", Site.SET_ALL),
	CREATE_CONTINUE("create-continue", Site.SET_ALL),
	LINK("link", Site.SET_ALL),
	LINK_CONTINUE("link-continue", Site.SET_ALL),
	LOGIN("login", Site.SET_ALL),
	LOGIN_CONTINUE("login-continue", Site.SET_ALL),
	REMOVE("remove", Site.SET_ALL),
	UNLINK("unlink", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** Type of notifications to mark as seen: 'alert', 'message' or 'all'. */
@Getter
@RequiredArgsConstructor
public enum EchomarkseenType {
	ALERT("alert", Site.SET_ALL),
	ALL("all", Site.SET_ALL),
	MESSAGE("message", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

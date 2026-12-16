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

/** Which operation to perform: */
@Getter
@RequiredArgsConstructor
public enum ManagetagsOperation {
	ACTIVATE("activate", Site.SET_ALL),
	CREATE("create", Site.SET_ALL),
	DEACTIVATE("deactivate", Site.SET_ALL),
	DELETE("delete", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** The action to be checked. */
@Getter
@RequiredArgsConstructor
public enum TitleblacklistAction {
	CREATE("create", Site.SET_ALL),
	CREATEPAGE("createpage", Site.SET_ALL),
	CREATETALK("createtalk", Site.SET_ALL),
	EDIT("edit", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	NEW_ACCOUNT("new-account", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

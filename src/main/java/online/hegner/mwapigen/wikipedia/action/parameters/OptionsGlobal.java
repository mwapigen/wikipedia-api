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
 * What to do if the option was set globally using the GlobalPreferences extension.
 * <kbd>ignore</kbd>: Do nothing. The option remains with its previous value. <kbd>override</kbd>:
 * Add a local override. <kbd>update</kbd>: Update the option globally. <kbd>create</kbd>: Set the
 * option globally, overriding any local value.
 */
@Getter
@RequiredArgsConstructor
public enum OptionsGlobal {
	CREATE("create", Site.SET_ALL),
	IGNORE("ignore", Site.SET_ALL),
	OVERRIDE("override", Site.SET_ALL),
	UPDATE("update", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

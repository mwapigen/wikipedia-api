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
 * Automatically subscribe the user to any new talk page threads created by the edit. Use 'yes' or
 * 'no' to override a user's preference (the default).
 */
@Getter
@RequiredArgsConstructor
public enum EditDiscussiontoolsautosubscribe {
	NO("no", Site.SET_ALL),
	PREFERENCES("preferences", Site.SET_ALL),
	YES("yes", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

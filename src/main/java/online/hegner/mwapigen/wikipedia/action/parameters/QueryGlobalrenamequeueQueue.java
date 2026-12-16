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
 * Which queue to query: <kbd>open</kbd> for pending requests awaiting review, or <kbd>closed</kbd>
 * for requests that have been approved or rejected.
 */
@Getter
@RequiredArgsConstructor
public enum QueryGlobalrenamequeueQueue {
	CLOSED("closed", Site.SET_ALL),
	OPEN("open", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

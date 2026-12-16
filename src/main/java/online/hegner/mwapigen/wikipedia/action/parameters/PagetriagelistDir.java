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
 * The direction the list should be sorted in - oldestfirst, newestfirst, oldestreview or
 * newestreview.
 */
@Getter
@RequiredArgsConstructor
public enum PagetriagelistDir {
	NEWESTFIRST("newestfirst", java.util.EnumSet.of(Site.EN)),
	NEWESTREVIEW("newestreview", java.util.EnumSet.of(Site.EN)),
	OLDESTFIRST("oldestfirst", java.util.EnumSet.of(Site.EN)),
	OLDESTREVIEW("oldestreview", java.util.EnumSet.of(Site.EN));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

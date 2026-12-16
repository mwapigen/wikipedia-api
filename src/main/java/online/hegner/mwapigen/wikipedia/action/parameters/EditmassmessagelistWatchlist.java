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
 * Unconditionally add or remove the page from the current user's watchlist, use preferences
 * (ignored for bot users) or do not change watch.
 */
@Getter
@RequiredArgsConstructor
public enum EditmassmessagelistWatchlist {
	NOCHANGE("nochange", Site.SET_ALL),
	PREFERENCES("preferences", Site.SET_ALL),
	UNWATCH("unwatch", Site.SET_ALL),
	WATCH("watch", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

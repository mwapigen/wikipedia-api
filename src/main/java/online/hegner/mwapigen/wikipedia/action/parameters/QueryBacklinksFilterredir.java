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
 * How to filter for redirects. If set to <kbd>nonredirects</kbd> when <var>blredirect</var> is
 * enabled, this is only applied to the second level.
 */
@Getter
@RequiredArgsConstructor
public enum QueryBacklinksFilterredir {
	ALL("all", Site.SET_ALL),
	NONREDIRECTS("nonredirects", Site.SET_ALL),
	REDIRECTS("redirects", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** Wie nach Weiterleitungen gefiltert werden soll. */
@Getter
@RequiredArgsConstructor
public enum QueryUnreviewedpagesFilterredir {
	ALL("all", java.util.EnumSet.of(Site.DE)),
	NONREDIRECTS("nonredirects", java.util.EnumSet.of(Site.DE)),
	REDIRECTS("redirects", java.util.EnumSet.of(Site.DE));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

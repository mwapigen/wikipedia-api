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

/** Sortierrichtung. */
@Getter
@RequiredArgsConstructor
public enum QueryUnreviewedpagesDir {
	ASCENDING("ascending", java.util.EnumSet.of(Site.DE)),
	DESCENDING("descending", java.util.EnumSet.of(Site.DE));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

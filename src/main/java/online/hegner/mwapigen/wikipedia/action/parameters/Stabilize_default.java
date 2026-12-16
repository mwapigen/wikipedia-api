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

/** Anzuzeigende Standardversion. */
@Getter
@RequiredArgsConstructor
public enum Stabilize_default {
	/** supported by: DE */
	LATEST("latest", java.util.EnumSet.of(Site.DE)),
	/** supported by: DE */
	STABLE("stable", java.util.EnumSet.of(Site.DE));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

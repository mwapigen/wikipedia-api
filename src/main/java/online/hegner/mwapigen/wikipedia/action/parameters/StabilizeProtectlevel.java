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

/** The review-protection level. */
@Getter
@RequiredArgsConstructor
public enum StabilizeProtectlevel {
	/** supported by: EN */
	AUTOCONFIRMED("autoconfirmed", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	NONE("none", java.util.EnumSet.of(Site.EN));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

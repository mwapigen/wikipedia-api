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
 * Some intro messages come with optional wrapper frames. Use <kbd>moreframes</kbd> to include them
 * or <kbd>lessframes</kbd> to omit them.
 */
@Getter
@RequiredArgsConstructor
public enum QueryInfoEditintrostyle {
	LESSFRAMES("lessframes", Site.SET_ALL),
	MOREFRAMES("moreframes", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

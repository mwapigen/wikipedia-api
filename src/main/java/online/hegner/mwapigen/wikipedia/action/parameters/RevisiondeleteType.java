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

/** Type of revision deletion being performed. */
@Getter
@RequiredArgsConstructor
public enum RevisiondeleteType {
	ARCHIVE("archive", Site.SET_ALL),
	FILEARCHIVE("filearchive", Site.SET_ALL),
	LOGGING("logging", Site.SET_ALL),
	OLDIMAGE("oldimage", Site.SET_ALL),
	REVISION("revision", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

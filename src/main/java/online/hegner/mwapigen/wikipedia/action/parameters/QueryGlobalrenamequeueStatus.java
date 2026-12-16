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

/** Filter closed requests by status. Only used when <var>grqqueue</var> is <kbd>closed</kbd>. */
@Getter
@RequiredArgsConstructor
public enum QueryGlobalrenamequeueStatus {
	ALL("all", Site.SET_ALL),
	APPROVED("approved", Site.SET_ALL),
	REJECTED("rejected", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

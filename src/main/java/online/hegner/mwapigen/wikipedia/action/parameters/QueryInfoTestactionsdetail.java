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
 * Detail level for <var>intestactions</var>. Use the [[Special:ApiHelp/main|main module]]'s
 * <var>errorformat</var> and <var>errorlang</var> parameters to control the format of the messages
 * returned.
 */
@Getter
@RequiredArgsConstructor
public enum QueryInfoTestactionsdetail {
	BOOLEAN("boolean", Site.SET_ALL),
	FULL("full", Site.SET_ALL),
	QUICK("quick", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

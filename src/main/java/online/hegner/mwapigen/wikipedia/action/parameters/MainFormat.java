package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import online.hegner.mwapigen.wikipedia.action.modules.Json;
import online.hegner.mwapigen.wikipedia.action.modules.Jsonfm;
import online.hegner.mwapigen.wikipedia.action.modules.None;
import online.hegner.mwapigen.wikipedia.action.modules.Rawfm;
import online.hegner.mwapigen.wikipedia.action.modules.Xml;
import online.hegner.mwapigen.wikipedia.action.modules.Xmlfm;

/** The format of the output. */
@Getter
@RequiredArgsConstructor
public enum MainFormat {
	JSON("json", Json.class, Site.SET_ALL),
	JSONFM("jsonfm", Jsonfm.class, Site.SET_ALL),
	NONE("none", None.class, Site.SET_ALL),
	RAWFM("rawfm", Rawfm.class, Site.SET_ALL),
	XML("xml", Xml.class, Site.SET_ALL),
	XMLFM("xmlfm", Xmlfm.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends MainFormatModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface MainFormatModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE> {}

	public static class MainFormatSubmodule extends Submodule<MainFormat, MainFormatModule<?>> {
		public MainFormatSubmodule(MainFormat k, MainFormatModule<?> v) {
			super(k, v);
		}
	}

	public static MainFormatSubmodule createSubmodule(MainFormatModule<?> module) {
		return new MainFormatSubmodule(
				switch (module) {
					case Json g -> JSON;
					case Jsonfm g -> JSONFM;
					case None g -> NONE;
					case Rawfm g -> RAWFM;
					case Xml g -> XML;
					case Xmlfm g -> XMLFM;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<MainFormatSubmodule> createSubmodule(MainFormatModule<?>... modules) {
		var result = new ArrayList<MainFormatSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}
}

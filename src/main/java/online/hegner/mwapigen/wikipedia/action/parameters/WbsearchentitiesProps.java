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

/** Return these properties for each entity. */
@Getter
@RequiredArgsConstructor
public enum WbsearchentitiesProps {
	URL("url", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbsearchentitiesProps> set = EnumSet.noneOf(WbsearchentitiesProps.class);

		public WbsearchentitiesProps[] build() {
			return set.toArray(WbsearchentitiesProps[]::new);
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

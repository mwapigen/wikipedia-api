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
 * Which additional coordinate properties to return. (Properties that are always returned:
 * <var>lat</var>, <var>lon</var>, and either <var>primary</var> or <var>secondary</var> as a
 * boolean flag.)
 */
@Getter
@RequiredArgsConstructor
public enum QueryCoordinatesProp {
	COUNTRY(
			"country",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	DIM("dim", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	GLOBE("globe", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	NAME("name", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	REGION("region", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	TYPE("type", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCoordinatesProp> set = EnumSet.noneOf(QueryCoordinatesProp.class);

		public QueryCoordinatesProp[] build() {
			return set.toArray(QueryCoordinatesProp[]::new);
		}

		public Builder COUNTRY() {
			set.add(COUNTRY);
			return this;
		}

		public Builder DIM() {
			set.add(DIM);
			return this;
		}

		public Builder GLOBE() {
			set.add(GLOBE);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder REGION() {
			set.add(REGION);
			return this;
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}
	}
}

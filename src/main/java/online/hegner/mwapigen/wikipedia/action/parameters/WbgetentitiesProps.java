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
 * The names of the properties to get back from each entity. Will be further filtered by any
 * languages given.
 */
@Getter
@RequiredArgsConstructor
public enum WbgetentitiesProps {
	ALIASES("aliases", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CLAIMS("claims", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DATATYPE("datatype", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DESCRIPTIONS("descriptions", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	INFO("info", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LABELS("labels", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SITELINKS("sitelinks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SITELINKS_URLS("sitelinks/urls", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbgetentitiesProps> set = EnumSet.noneOf(WbgetentitiesProps.class);

		public WbgetentitiesProps[] build() {
			return set.toArray(WbgetentitiesProps[]::new);
		}

		public Builder ALIASES() {
			set.add(ALIASES);
			return this;
		}

		public Builder CLAIMS() {
			set.add(CLAIMS);
			return this;
		}

		public Builder DATATYPE() {
			set.add(DATATYPE);
			return this;
		}

		public Builder DESCRIPTIONS() {
			set.add(DESCRIPTIONS);
			return this;
		}

		public Builder INFO() {
			set.add(INFO);
			return this;
		}

		public Builder LABELS() {
			set.add(LABELS);
			return this;
		}

		public Builder SITELINKS() {
			set.add(SITELINKS);
			return this;
		}

		public Builder SITELINKS_URLS() {
			set.add(SITELINKS_URLS);
			return this;
		}
	}
}

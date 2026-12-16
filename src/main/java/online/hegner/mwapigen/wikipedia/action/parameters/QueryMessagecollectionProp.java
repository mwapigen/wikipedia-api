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

/** Which properties to get: */
@Getter
@RequiredArgsConstructor
public enum QueryMessagecollectionProp {
	DEFINITION(
			"definition", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	PROPERTIES(
			"properties", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	TAGS("tags", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	TRANSLATION(
			"translation",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryMessagecollectionProp> set =
				EnumSet.noneOf(QueryMessagecollectionProp.class);

		public QueryMessagecollectionProp[] build() {
			return set.toArray(QueryMessagecollectionProp[]::new);
		}

		public Builder DEFINITION() {
			set.add(DEFINITION);
			return this;
		}

		public Builder PROPERTIES() {
			set.add(PROPERTIES);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
			return this;
		}

		public Builder TRANSLATION() {
			set.add(TRANSLATION);
			return this;
		}
	}
}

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

/** Which translation helpers to include. */
@Getter
@RequiredArgsConstructor
public enum TranslationaidsProp {
	DEFINITION(
			"definition", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	DEFINITIONDIFF(
			"definitiondiff",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	DOCUMENTATION(
			"documentation",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	EDITSUMMARIES(
			"editsummaries",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	GETTEXT("gettext", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	GROUPS("groups", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	INOTHERLANGUAGES(
			"inotherlanguages",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	INSERTABLES(
			"insertables",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	MT("mt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	SUPPORT("support", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	TRANSLATION(
			"translation",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	TTMSERVER(
			"ttmserver", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<TranslationaidsProp> set = EnumSet.noneOf(TranslationaidsProp.class);

		public TranslationaidsProp[] build() {
			return set.toArray(TranslationaidsProp[]::new);
		}

		public Builder DEFINITION() {
			set.add(DEFINITION);
			return this;
		}

		public Builder DEFINITIONDIFF() {
			set.add(DEFINITIONDIFF);
			return this;
		}

		public Builder DOCUMENTATION() {
			set.add(DOCUMENTATION);
			return this;
		}

		public Builder EDITSUMMARIES() {
			set.add(EDITSUMMARIES);
			return this;
		}

		public Builder GETTEXT() {
			set.add(GETTEXT);
			return this;
		}

		public Builder GROUPS() {
			set.add(GROUPS);
			return this;
		}

		public Builder INOTHERLANGUAGES() {
			set.add(INOTHERLANGUAGES);
			return this;
		}

		public Builder INSERTABLES() {
			set.add(INSERTABLES);
			return this;
		}

		public Builder MT() {
			set.add(MT);
			return this;
		}

		public Builder SUPPORT() {
			set.add(SUPPORT);
			return this;
		}

		public Builder TRANSLATION() {
			set.add(TRANSLATION);
			return this;
		}

		public Builder TTMSERVER() {
			set.add(TTMSERVER);
			return this;
		}
	}
}

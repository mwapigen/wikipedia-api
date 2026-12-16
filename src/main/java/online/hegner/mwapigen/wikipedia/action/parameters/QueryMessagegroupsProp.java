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

/** What translation-related information to get: */
@Getter
@RequiredArgsConstructor
public enum QueryMessagegroupsProp {
	CLASS("class", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	DESCRIPTION(
			"description",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	EXISTS("exists", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	ICON("icon", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	ID("id", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	LABEL("label", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	NAMESPACE(
			"namespace", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	PRIORITY("priority", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	PRIORITYFORCE(
			"priorityforce",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	PRIORITYLANGS(
			"prioritylangs",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	SOURCELANGUAGE(
			"sourcelanguage",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	SUBSCRIPTION(
			"subscription",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	WORKFLOWSTATES(
			"workflowstates",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryMessagegroupsProp> set = EnumSet.noneOf(QueryMessagegroupsProp.class);

		public QueryMessagegroupsProp[] build() {
			return set.toArray(QueryMessagegroupsProp[]::new);
		}

		public Builder CLASS() {
			set.add(CLASS);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder EXISTS() {
			set.add(EXISTS);
			return this;
		}

		public Builder ICON() {
			set.add(ICON);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder LABEL() {
			set.add(LABEL);
			return this;
		}

		public Builder NAMESPACE() {
			set.add(NAMESPACE);
			return this;
		}

		public Builder PRIORITY() {
			set.add(PRIORITY);
			return this;
		}

		public Builder PRIORITYFORCE() {
			set.add(PRIORITYFORCE);
			return this;
		}

		public Builder PRIORITYLANGS() {
			set.add(PRIORITYLANGS);
			return this;
		}

		public Builder SOURCELANGUAGE() {
			set.add(SOURCELANGUAGE);
			return this;
		}

		public Builder SUBSCRIPTION() {
			set.add(SUBSCRIPTION);
			return this;
		}

		public Builder WORKFLOWSTATES() {
			set.add(WORKFLOWSTATES);
			return this;
		}
	}
}

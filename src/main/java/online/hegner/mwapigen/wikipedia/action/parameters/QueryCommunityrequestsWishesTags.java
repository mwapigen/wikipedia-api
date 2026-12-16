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

/** Limit results to wishes with at least one of the specified tags. */
@Getter
@RequiredArgsConstructor
public enum QueryCommunityrequestsWishesTags {
	ABSTRACT_WIKIPEDIA("abstract-wikipedia", java.util.EnumSet.of(Site.META, Site.MWORG)),
	ADMINS("admins", java.util.EnumSet.of(Site.META, Site.MWORG)),
	ANDROID("android", java.util.EnumSet.of(Site.META, Site.MWORG)),
	BOTSGADGETS("botsgadgets", java.util.EnumSet.of(Site.META, Site.MWORG)),
	CATEGORIES("categories", java.util.EnumSet.of(Site.META, Site.MWORG)),
	CHANGELISTS("changelists", java.util.EnumSet.of(Site.META, Site.MWORG)),
	CITATIONS("citations", java.util.EnumSet.of(Site.META, Site.MWORG)),
	EDITING("editing", java.util.EnumSet.of(Site.META, Site.MWORG)),
	HACKATHONABLE("hackathonable", java.util.EnumSet.of(Site.META, Site.MWORG)),
	IOS("ios", java.util.EnumSet.of(Site.META, Site.MWORG)),
	LARGE_WIKIPEDIAS("large-wikipedias", java.util.EnumSet.of(Site.META, Site.MWORG)),
	MOBILEWEB("mobileweb", java.util.EnumSet.of(Site.META, Site.MWORG)),
	MULTIMEDIA("multimedia", java.util.EnumSet.of(Site.META, Site.MWORG)),
	NEWCOMERS("newcomers", java.util.EnumSet.of(Site.META, Site.MWORG)),
	NOTIFICATIONS("notifications", java.util.EnumSet.of(Site.META, Site.MWORG)),
	OTHER_WIKIPEDIAS("other-wikipedias", java.util.EnumSet.of(Site.META, Site.MWORG)),
	PATROLLING("patrolling", java.util.EnumSet.of(Site.META, Site.MWORG)),
	READING("reading", java.util.EnumSet.of(Site.META, Site.MWORG)),
	SEARCH("search", java.util.EnumSet.of(Site.META, Site.MWORG)),
	SISTER_PROJECTS("sister-projects", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TALKPAGES("talkpages", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TEMPLATES("templates", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TRANSLATION("translation", java.util.EnumSet.of(Site.META, Site.MWORG)),
	WIKIDATA("wikidata", java.util.EnumSet.of(Site.META, Site.MWORG)),
	WIKISOURCE("wikisource", java.util.EnumSet.of(Site.META, Site.MWORG)),
	WIKTIONARY("wiktionary", java.util.EnumSet.of(Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCommunityrequestsWishesTags> set =
				EnumSet.noneOf(QueryCommunityrequestsWishesTags.class);

		public QueryCommunityrequestsWishesTags[] build() {
			return set.toArray(QueryCommunityrequestsWishesTags[]::new);
		}

		public Builder ABSTRACT_WIKIPEDIA() {
			set.add(ABSTRACT_WIKIPEDIA);
			return this;
		}

		public Builder ADMINS() {
			set.add(ADMINS);
			return this;
		}

		public Builder ANDROID() {
			set.add(ANDROID);
			return this;
		}

		public Builder BOTSGADGETS() {
			set.add(BOTSGADGETS);
			return this;
		}

		public Builder CATEGORIES() {
			set.add(CATEGORIES);
			return this;
		}

		public Builder CHANGELISTS() {
			set.add(CHANGELISTS);
			return this;
		}

		public Builder CITATIONS() {
			set.add(CITATIONS);
			return this;
		}

		public Builder EDITING() {
			set.add(EDITING);
			return this;
		}

		public Builder HACKATHONABLE() {
			set.add(HACKATHONABLE);
			return this;
		}

		public Builder IOS() {
			set.add(IOS);
			return this;
		}

		public Builder LARGE_WIKIPEDIAS() {
			set.add(LARGE_WIKIPEDIAS);
			return this;
		}

		public Builder MOBILEWEB() {
			set.add(MOBILEWEB);
			return this;
		}

		public Builder MULTIMEDIA() {
			set.add(MULTIMEDIA);
			return this;
		}

		public Builder NEWCOMERS() {
			set.add(NEWCOMERS);
			return this;
		}

		public Builder NOTIFICATIONS() {
			set.add(NOTIFICATIONS);
			return this;
		}

		public Builder OTHER_WIKIPEDIAS() {
			set.add(OTHER_WIKIPEDIAS);
			return this;
		}

		public Builder PATROLLING() {
			set.add(PATROLLING);
			return this;
		}

		public Builder READING() {
			set.add(READING);
			return this;
		}

		public Builder SEARCH() {
			set.add(SEARCH);
			return this;
		}

		public Builder SISTER_PROJECTS() {
			set.add(SISTER_PROJECTS);
			return this;
		}

		public Builder TALKPAGES() {
			set.add(TALKPAGES);
			return this;
		}

		public Builder TEMPLATES() {
			set.add(TEMPLATES);
			return this;
		}

		public Builder TRANSLATION() {
			set.add(TRANSLATION);
			return this;
		}

		public Builder WIKIDATA() {
			set.add(WIKIDATA);
			return this;
		}

		public Builder WIKISOURCE() {
			set.add(WIKISOURCE);
			return this;
		}

		public Builder WIKTIONARY() {
			set.add(WIKTIONARY);
			return this;
		}
	}
}

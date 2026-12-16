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
 * Optional filter to return only check results with the selected statuses. Note that only results
 * for the 'violation', 'warning', 'suggestion' and 'bad-parameters' statuses are cached, so
 * requests that select any statuses beyond those four do not benefit from caching.
 */
@Getter
@RequiredArgsConstructor
public enum WbcheckconstraintsStatus {
	BAD_PARAMETERS("bad-parameters", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COMPLIANCE("compliance", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEPRECATED("deprecated", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EXCEPTION("exception", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOT_IN_SCOPE("not-in-scope", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SUGGESTION("suggestion", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TODO("todo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIOLATION("violation", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WARNING("warning", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbcheckconstraintsStatus> set =
				EnumSet.noneOf(WbcheckconstraintsStatus.class);

		public WbcheckconstraintsStatus[] build() {
			return set.toArray(WbcheckconstraintsStatus[]::new);
		}

		public Builder BAD_PARAMETERS() {
			set.add(BAD_PARAMETERS);
			return this;
		}

		public Builder COMPLIANCE() {
			set.add(COMPLIANCE);
			return this;
		}

		public Builder DEPRECATED() {
			set.add(DEPRECATED);
			return this;
		}

		public Builder EXCEPTION() {
			set.add(EXCEPTION);
			return this;
		}

		public Builder NOT_IN_SCOPE() {
			set.add(NOT_IN_SCOPE);
			return this;
		}

		public Builder SUGGESTION() {
			set.add(SUGGESTION);
			return this;
		}

		public Builder TODO() {
			set.add(TODO);
			return this;
		}

		public Builder VIOLATION() {
			set.add(VIOLATION);
			return this;
		}

		public Builder WARNING() {
			set.add(WARNING);
			return this;
		}
	}
}

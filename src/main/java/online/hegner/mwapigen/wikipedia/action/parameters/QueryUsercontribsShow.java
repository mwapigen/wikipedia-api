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
 * Show only items that meet these criteria, e.g. non minor edits only: <kbd>$2show=!minor</kbd>. If
 * <kbd>$2show=patrolled</kbd> or <kbd>$2show=!patrolled</kbd> is set, revisions older than
 * <var>[[mw:Special:MyLanguage/Manual:$wgRCMaxAge|$wgRCMaxAge]]</var> (uc
 * {{PLURAL:uc|second|seconds}}) won't be shown.
 */
@Getter
@RequiredArgsConstructor
public enum QueryUsercontribsShow {
	NOT_AUTOPATROLLED("!autopatrolled", Site.SET_ALL),
	NOT_MINOR("!minor", Site.SET_ALL),
	NOT_NEW("!new", Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	NOT_ORESREVIEW("!oresreview", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	NOT_PATROLLED("!patrolled", Site.SET_ALL),
	NOT_TOP("!top", Site.SET_ALL),
	AUTOPATROLLED("autopatrolled", Site.SET_ALL),
	MINOR("minor", Site.SET_ALL),
	NEW("new", Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	ORESREVIEW("oresreview", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	PATROLLED("patrolled", Site.SET_ALL),
	TOP("top", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryUsercontribsShow> set = EnumSet.noneOf(QueryUsercontribsShow.class);

		public QueryUsercontribsShow[] build() {
			return set.toArray(QueryUsercontribsShow[]::new);
		}

		public Builder NOT_AUTOPATROLLED() {
			set.add(NOT_AUTOPATROLLED);
			return this;
		}

		public Builder NOT_MINOR() {
			set.add(NOT_MINOR);
			return this;
		}

		public Builder NOT_NEW() {
			set.add(NOT_NEW);
			return this;
		}

		/** supported by: EN, FR, WIKIDATA */
		public Builder NOT_ORESREVIEW() {
			set.add(NOT_ORESREVIEW);
			return this;
		}

		public Builder NOT_PATROLLED() {
			set.add(NOT_PATROLLED);
			return this;
		}

		public Builder NOT_TOP() {
			set.add(NOT_TOP);
			return this;
		}

		public Builder AUTOPATROLLED() {
			set.add(AUTOPATROLLED);
			return this;
		}

		public Builder MINOR() {
			set.add(MINOR);
			return this;
		}

		public Builder NEW() {
			set.add(NEW);
			return this;
		}

		/** supported by: EN, FR, WIKIDATA */
		public Builder ORESREVIEW() {
			set.add(ORESREVIEW);
			return this;
		}

		public Builder PATROLLED() {
			set.add(PATROLLED);
			return this;
		}

		public Builder TOP() {
			set.add(TOP);
			return this;
		}
	}
}

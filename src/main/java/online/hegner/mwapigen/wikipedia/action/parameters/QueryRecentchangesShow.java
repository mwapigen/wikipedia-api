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
 * Show only items that meet these criteria. For example, to see only minor edits done by logged-in
 * users, set rcshow=minor|!anon.
 */
@Getter
@RequiredArgsConstructor
public enum QueryRecentchangesShow {
	NOT_ANON("!anon", Site.SET_ALL),
	NOT_AUTOPATROLLED("!autopatrolled", Site.SET_ALL),
	NOT_BOT("!bot", Site.SET_ALL),
	NOT_MINOR("!minor", Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	NOT_ORESREVIEW("!oresreview", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	NOT_PATROLLED("!patrolled", Site.SET_ALL),
	NOT_REDIRECT("!redirect", Site.SET_ALL),
	ANON("anon", Site.SET_ALL),
	AUTOPATROLLED("autopatrolled", Site.SET_ALL),
	BOT("bot", Site.SET_ALL),
	MINOR("minor", Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	ORESREVIEW("oresreview", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	PATROLLED("patrolled", Site.SET_ALL),
	REDIRECT("redirect", Site.SET_ALL),
	UNPATROLLED("unpatrolled", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRecentchangesShow> set = EnumSet.noneOf(QueryRecentchangesShow.class);

		public QueryRecentchangesShow[] build() {
			return set.toArray(QueryRecentchangesShow[]::new);
		}

		public Builder NOT_ANON() {
			set.add(NOT_ANON);
			return this;
		}

		public Builder NOT_AUTOPATROLLED() {
			set.add(NOT_AUTOPATROLLED);
			return this;
		}

		public Builder NOT_BOT() {
			set.add(NOT_BOT);
			return this;
		}

		public Builder NOT_MINOR() {
			set.add(NOT_MINOR);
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

		public Builder NOT_REDIRECT() {
			set.add(NOT_REDIRECT);
			return this;
		}

		public Builder ANON() {
			set.add(ANON);
			return this;
		}

		public Builder AUTOPATROLLED() {
			set.add(AUTOPATROLLED);
			return this;
		}

		public Builder BOT() {
			set.add(BOT);
			return this;
		}

		public Builder MINOR() {
			set.add(MINOR);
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

		public Builder REDIRECT() {
			set.add(REDIRECT);
			return this;
		}

		public Builder UNPATROLLED() {
			set.add(UNPATROLLED);
			return this;
		}
	}
}

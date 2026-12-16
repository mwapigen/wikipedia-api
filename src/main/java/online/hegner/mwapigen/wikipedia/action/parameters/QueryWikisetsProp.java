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

/** Which pieces of information to include: */
@Getter
@RequiredArgsConstructor
public enum QueryWikisetsProp {
	TYPE("type", Site.SET_ALL),
	WIKISINCLUDED("wikisincluded", Site.SET_ALL),
	WIKISNOTINCLUDED("wikisnotincluded", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWikisetsProp> set = EnumSet.noneOf(QueryWikisetsProp.class);

		public QueryWikisetsProp[] build() {
			return set.toArray(QueryWikisetsProp[]::new);
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}

		public Builder WIKISINCLUDED() {
			set.add(WIKISINCLUDED);
			return this;
		}

		public Builder WIKISNOTINCLUDED() {
			set.add(WIKISNOTINCLUDED);
			return this;
		}
	}
}

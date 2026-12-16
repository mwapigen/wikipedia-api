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

/** Which types of changes to show. */
@Getter
@RequiredArgsConstructor
public enum QueryRecentchangesType {
	CATEGORIZE("categorize", Site.SET_ALL),
	EDIT("edit", Site.SET_ALL),
	EXTERNAL("external", Site.SET_ALL),
	LOG("log", Site.SET_ALL),
	NEW("new", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRecentchangesType> set = EnumSet.noneOf(QueryRecentchangesType.class);

		public QueryRecentchangesType[] build() {
			return set.toArray(QueryRecentchangesType[]::new);
		}

		public Builder CATEGORIZE() {
			set.add(CATEGORIZE);
			return this;
		}

		public Builder EDIT() {
			set.add(EDIT);
			return this;
		}

		public Builder EXTERNAL() {
			set.add(EXTERNAL);
			return this;
		}

		public Builder LOG() {
			set.add(LOG);
			return this;
		}

		public Builder NEW() {
			set.add(NEW);
			return this;
		}
	}
}

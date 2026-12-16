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

/** Which additional properties to get for each category: */
@Getter
@RequiredArgsConstructor
public enum QueryCategoriesProp {
	HIDDEN("hidden", Site.SET_ALL),
	SORTKEY("sortkey", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategoriesProp> set = EnumSet.noneOf(QueryCategoriesProp.class);

		public QueryCategoriesProp[] build() {
			return set.toArray(QueryCategoriesProp[]::new);
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}

		public Builder SORTKEY() {
			set.add(SORTKEY);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}
	}
}

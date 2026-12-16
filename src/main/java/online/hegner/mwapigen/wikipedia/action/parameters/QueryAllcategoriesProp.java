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
public enum QueryAllcategoriesProp {
	HIDDEN("hidden", Site.SET_ALL),
	SIZE("size", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllcategoriesProp> set = EnumSet.noneOf(QueryAllcategoriesProp.class);

		public QueryAllcategoriesProp[] build() {
			return set.toArray(QueryAllcategoriesProp[]::new);
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}
	}
}

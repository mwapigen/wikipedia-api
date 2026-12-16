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

/** Which prererences to include: */
@Getter
@RequiredArgsConstructor
public enum QueryGlobalpreferencesProp {
	LOCALOVERRIDES("localoverrides", Site.SET_ALL),
	PREFERENCES("preferences", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalpreferencesProp> set =
				EnumSet.noneOf(QueryGlobalpreferencesProp.class);

		public QueryGlobalpreferencesProp[] build() {
			return set.toArray(QueryGlobalpreferencesProp[]::new);
		}

		public Builder LOCALOVERRIDES() {
			set.add(LOCALOVERRIDES);
			return this;
		}

		public Builder PREFERENCES() {
			set.add(PREFERENCES);
			return this;
		}
	}
}

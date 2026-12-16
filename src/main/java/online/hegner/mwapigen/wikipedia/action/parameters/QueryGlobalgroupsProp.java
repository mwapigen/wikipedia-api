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

/** Which pieces of information to include. */
@Getter
@RequiredArgsConstructor
public enum QueryGlobalgroupsProp {
	RIGHTS("rights", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalgroupsProp> set = EnumSet.noneOf(QueryGlobalgroupsProp.class);

		public QueryGlobalgroupsProp[] build() {
			return set.toArray(QueryGlobalgroupsProp[]::new);
		}

		public Builder RIGHTS() {
			set.add(RIGHTS);
			return this;
		}
	}
}

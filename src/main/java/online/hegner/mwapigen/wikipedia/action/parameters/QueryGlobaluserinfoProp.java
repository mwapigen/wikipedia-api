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
public enum QueryGlobaluserinfoProp {
	EDITCOUNT("editcount", Site.SET_ALL),
	GROUPS("groups", Site.SET_ALL),
	MERGED("merged", Site.SET_ALL),
	RIGHTS("rights", Site.SET_ALL),
	UNATTACHED("unattached", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobaluserinfoProp> set =
				EnumSet.noneOf(QueryGlobaluserinfoProp.class);

		public QueryGlobaluserinfoProp[] build() {
			return set.toArray(QueryGlobaluserinfoProp[]::new);
		}

		public Builder EDITCOUNT() {
			set.add(EDITCOUNT);
			return this;
		}

		public Builder GROUPS() {
			set.add(GROUPS);
			return this;
		}

		public Builder MERGED() {
			set.add(MERGED);
			return this;
		}

		public Builder RIGHTS() {
			set.add(RIGHTS);
			return this;
		}

		public Builder UNATTACHED() {
			set.add(UNATTACHED);
			return this;
		}
	}
}

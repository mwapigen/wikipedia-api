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
public enum QueryGlobalusersProp {
	EDITCOUNT("editcount", Site.SET_ALL),
	GROUPMEMBERSHIPS("groupmemberships", Site.SET_ALL),
	GROUPS("groups", Site.SET_ALL),
	LOCALINFO("localinfo", Site.SET_ALL),
	LOCKED("locked", Site.SET_ALL),
	REGISTRATION("registration", Site.SET_ALL),
	RIGHTS("rights", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalusersProp> set = EnumSet.noneOf(QueryGlobalusersProp.class);

		public QueryGlobalusersProp[] build() {
			return set.toArray(QueryGlobalusersProp[]::new);
		}

		public Builder EDITCOUNT() {
			set.add(EDITCOUNT);
			return this;
		}

		public Builder GROUPMEMBERSHIPS() {
			set.add(GROUPMEMBERSHIPS);
			return this;
		}

		public Builder GROUPS() {
			set.add(GROUPS);
			return this;
		}

		public Builder LOCALINFO() {
			set.add(LOCALINFO);
			return this;
		}

		public Builder LOCKED() {
			set.add(LOCKED);
			return this;
		}

		public Builder REGISTRATION() {
			set.add(REGISTRATION);
			return this;
		}

		public Builder RIGHTS() {
			set.add(RIGHTS);
			return this;
		}
	}
}

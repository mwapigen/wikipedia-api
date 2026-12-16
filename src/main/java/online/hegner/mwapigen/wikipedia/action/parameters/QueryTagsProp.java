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
public enum QueryTagsProp {
	ACTIVE("active", Site.SET_ALL),
	DEFINED("defined", Site.SET_ALL),
	DESCRIPTION("description", Site.SET_ALL),
	DISPLAYNAME("displayname", Site.SET_ALL),
	HITCOUNT("hitcount", Site.SET_ALL),
	SOURCE("source", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryTagsProp> set = EnumSet.noneOf(QueryTagsProp.class);

		public QueryTagsProp[] build() {
			return set.toArray(QueryTagsProp[]::new);
		}

		public Builder ACTIVE() {
			set.add(ACTIVE);
			return this;
		}

		public Builder DEFINED() {
			set.add(DEFINED);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder DISPLAYNAME() {
			set.add(DISPLAYNAME);
			return this;
		}

		public Builder HITCOUNT() {
			set.add(HITCOUNT);
			return this;
		}

		public Builder SOURCE() {
			set.add(SOURCE);
			return this;
		}
	}
}

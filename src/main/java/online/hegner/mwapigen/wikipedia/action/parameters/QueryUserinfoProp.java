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
public enum QueryUserinfoProp {
	ACCEPTLANG("acceptlang", Site.SET_ALL),
	BLOCKINFO("blockinfo", Site.SET_ALL),
	CANCREATEACCOUNT("cancreateaccount", Site.SET_ALL),
	CENTRALIDS("centralids", Site.SET_ALL),
	CHANGEABLEGROUPS("changeablegroups", Site.SET_ALL),
	EDITCOUNT("editcount", Site.SET_ALL),
	EMAIL("email", Site.SET_ALL),
	GROUPMEMBERSHIPS("groupmemberships", Site.SET_ALL),
	GROUPS("groups", Site.SET_ALL),
	HASMSG("hasmsg", Site.SET_ALL),
	IMPLICITGROUPS("implicitgroups", Site.SET_ALL),
	LATESTCONTRIB("latestcontrib", Site.SET_ALL),
	OPTIONS("options", Site.SET_ALL),
	RATELIMITS("ratelimits", Site.SET_ALL),
	REALNAME("realname", Site.SET_ALL),
	REGISTRATIONDATE("registrationdate", Site.SET_ALL),
	RIGHTS("rights", Site.SET_ALL),
	THEORETICALRATELIMITS("theoreticalratelimits", Site.SET_ALL),
	UNREADCOUNT("unreadcount", Site.SET_ALL),
	WATCHLISTLABELS("watchlistlabels", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryUserinfoProp> set = EnumSet.noneOf(QueryUserinfoProp.class);

		public QueryUserinfoProp[] build() {
			return set.toArray(QueryUserinfoProp[]::new);
		}

		public Builder ACCEPTLANG() {
			set.add(ACCEPTLANG);
			return this;
		}

		public Builder BLOCKINFO() {
			set.add(BLOCKINFO);
			return this;
		}

		public Builder CANCREATEACCOUNT() {
			set.add(CANCREATEACCOUNT);
			return this;
		}

		public Builder CENTRALIDS() {
			set.add(CENTRALIDS);
			return this;
		}

		public Builder CHANGEABLEGROUPS() {
			set.add(CHANGEABLEGROUPS);
			return this;
		}

		public Builder EDITCOUNT() {
			set.add(EDITCOUNT);
			return this;
		}

		public Builder EMAIL() {
			set.add(EMAIL);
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

		public Builder HASMSG() {
			set.add(HASMSG);
			return this;
		}

		public Builder IMPLICITGROUPS() {
			set.add(IMPLICITGROUPS);
			return this;
		}

		public Builder LATESTCONTRIB() {
			set.add(LATESTCONTRIB);
			return this;
		}

		public Builder OPTIONS() {
			set.add(OPTIONS);
			return this;
		}

		public Builder RATELIMITS() {
			set.add(RATELIMITS);
			return this;
		}

		public Builder REALNAME() {
			set.add(REALNAME);
			return this;
		}

		public Builder REGISTRATIONDATE() {
			set.add(REGISTRATIONDATE);
			return this;
		}

		public Builder RIGHTS() {
			set.add(RIGHTS);
			return this;
		}

		public Builder THEORETICALRATELIMITS() {
			set.add(THEORETICALRATELIMITS);
			return this;
		}

		public Builder UNREADCOUNT() {
			set.add(UNREADCOUNT);
			return this;
		}

		public Builder WATCHLISTLABELS() {
			set.add(WATCHLISTLABELS);
			return this;
		}
	}
}

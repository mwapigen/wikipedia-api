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

/** Exclude users in given global groups. */
@Getter
@RequiredArgsConstructor
public enum QueryGlobalallusersExcludegroup {
	ABUSEFILTER_HELPER("abusefilter-helper", Site.SET_ALL),
	ABUSEFILTER_MAINTAINER("abusefilter-maintainer", Site.SET_ALL),
	APIHIGHLIMITS_REQUESTOR("apihighlimits-requestor", Site.SET_ALL),
	CAPTCHA_EXEMPT("captcha-exempt", Site.SET_ALL),
	EMAIL_BLOCK_OVERRIDE("email-block-override", Site.SET_ALL),
	FOUNDER("founder", Site.SET_ALL),
	GLOBAL_BOT("global-bot", Site.SET_ALL),
	GLOBAL_DELETER("global-deleter", Site.SET_ALL),
	GLOBAL_FLOW_CREATE("global-flow-create", Site.SET_ALL),
	GLOBAL_INTERFACE_EDITOR("global-interface-editor", Site.SET_ALL),
	GLOBAL_IPBLOCK_EXEMPT("global-ipblock-exempt", Site.SET_ALL),
	GLOBAL_ROLLBACKER("global-rollbacker", Site.SET_ALL),
	GLOBAL_SYSOP("global-sysop", Site.SET_ALL),
	GLOBAL_TEMPORARY_ACCOUNT_VIEWER("global-temporary-account-viewer", Site.SET_ALL),
	LOCAL_BOT("local-bot", Site.SET_ALL),
	NEW_WIKIS_IMPORTER("new-wikis-importer", Site.SET_ALL),
	OMBUDS("ombuds", Site.SET_ALL),
	PSI_VOLUNTEER_TESTERS("psi-volunteer-testers", Site.SET_ALL),
	RECURSIVE_EXPORT("recursive-export", Site.SET_ALL),
	STAFF("staff", Site.SET_ALL),
	STEWARD("steward", Site.SET_ALL),
	SYSADMIN("sysadmin", Site.SET_ALL),
	U4C_MEMBER("u4c-member", Site.SET_ALL),
	VRT_PERMISSIONS("vrt-permissions", Site.SET_ALL),
	WMF_ANTIABUSE_RESTRICTED("wmf-antiabuse-restricted", Site.SET_ALL),
	WMF_LEGAL("wmf-legal", Site.SET_ALL),
	WMF_RESEARCHER("wmf-researcher", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalallusersExcludegroup> set =
				EnumSet.noneOf(QueryGlobalallusersExcludegroup.class);

		public QueryGlobalallusersExcludegroup[] build() {
			return set.toArray(QueryGlobalallusersExcludegroup[]::new);
		}

		public Builder ABUSEFILTER_HELPER() {
			set.add(ABUSEFILTER_HELPER);
			return this;
		}

		public Builder ABUSEFILTER_MAINTAINER() {
			set.add(ABUSEFILTER_MAINTAINER);
			return this;
		}

		public Builder APIHIGHLIMITS_REQUESTOR() {
			set.add(APIHIGHLIMITS_REQUESTOR);
			return this;
		}

		public Builder CAPTCHA_EXEMPT() {
			set.add(CAPTCHA_EXEMPT);
			return this;
		}

		public Builder EMAIL_BLOCK_OVERRIDE() {
			set.add(EMAIL_BLOCK_OVERRIDE);
			return this;
		}

		public Builder FOUNDER() {
			set.add(FOUNDER);
			return this;
		}

		public Builder GLOBAL_BOT() {
			set.add(GLOBAL_BOT);
			return this;
		}

		public Builder GLOBAL_DELETER() {
			set.add(GLOBAL_DELETER);
			return this;
		}

		public Builder GLOBAL_FLOW_CREATE() {
			set.add(GLOBAL_FLOW_CREATE);
			return this;
		}

		public Builder GLOBAL_INTERFACE_EDITOR() {
			set.add(GLOBAL_INTERFACE_EDITOR);
			return this;
		}

		public Builder GLOBAL_IPBLOCK_EXEMPT() {
			set.add(GLOBAL_IPBLOCK_EXEMPT);
			return this;
		}

		public Builder GLOBAL_ROLLBACKER() {
			set.add(GLOBAL_ROLLBACKER);
			return this;
		}

		public Builder GLOBAL_SYSOP() {
			set.add(GLOBAL_SYSOP);
			return this;
		}

		public Builder GLOBAL_TEMPORARY_ACCOUNT_VIEWER() {
			set.add(GLOBAL_TEMPORARY_ACCOUNT_VIEWER);
			return this;
		}

		public Builder LOCAL_BOT() {
			set.add(LOCAL_BOT);
			return this;
		}

		public Builder NEW_WIKIS_IMPORTER() {
			set.add(NEW_WIKIS_IMPORTER);
			return this;
		}

		public Builder OMBUDS() {
			set.add(OMBUDS);
			return this;
		}

		public Builder PSI_VOLUNTEER_TESTERS() {
			set.add(PSI_VOLUNTEER_TESTERS);
			return this;
		}

		public Builder RECURSIVE_EXPORT() {
			set.add(RECURSIVE_EXPORT);
			return this;
		}

		public Builder STAFF() {
			set.add(STAFF);
			return this;
		}

		public Builder STEWARD() {
			set.add(STEWARD);
			return this;
		}

		public Builder SYSADMIN() {
			set.add(SYSADMIN);
			return this;
		}

		public Builder U4C_MEMBER() {
			set.add(U4C_MEMBER);
			return this;
		}

		public Builder VRT_PERMISSIONS() {
			set.add(VRT_PERMISSIONS);
			return this;
		}

		public Builder WMF_ANTIABUSE_RESTRICTED() {
			set.add(WMF_ANTIABUSE_RESTRICTED);
			return this;
		}

		public Builder WMF_LEGAL() {
			set.add(WMF_LEGAL);
			return this;
		}

		public Builder WMF_RESEARCHER() {
			set.add(WMF_RESEARCHER);
			return this;
		}
	}
}

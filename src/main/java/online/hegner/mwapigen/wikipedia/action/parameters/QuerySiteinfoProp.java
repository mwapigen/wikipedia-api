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

/** Which information to get: */
@Getter
@RequiredArgsConstructor
public enum QuerySiteinfoProp {
	AUTOCREATETEMPUSER("autocreatetempuser", Site.SET_ALL),
	AUTOPROMOTE("autopromote", Site.SET_ALL),
	AUTOPROMOTEONCE("autopromoteonce", Site.SET_ALL),
	CLIENTLIBRARIES("clientlibraries", Site.SET_ALL),
	COPYUPLOADDOMAINS("copyuploaddomains", Site.SET_ALL),
	CROSSSITEAJAXDOMAINS("crosssiteajaxdomains", Site.SET_ALL),
	DBREPLLAG("dbrepllag", Site.SET_ALL),
	DEFAULTOPTIONS("defaultoptions", Site.SET_ALL),
	DOUBLEUNDERSCORES("doubleunderscores", Site.SET_ALL),
	EXTENSIONS("extensions", Site.SET_ALL),
	EXTENSIONTAGS("extensiontags", Site.SET_ALL),
	FILEEXTENSIONS("fileextensions", Site.SET_ALL),
	FUNCTIONHOOKS("functionhooks", Site.SET_ALL),
	GENERAL("general", Site.SET_ALL),
	INTERWIKIMAP("interwikimap", Site.SET_ALL),
	LANGUAGES("languages", Site.SET_ALL),
	LANGUAGEVARIANTS("languagevariants", Site.SET_ALL),
	LIBRARIES("libraries", Site.SET_ALL),
	MAGICWORDS("magicwords", Site.SET_ALL),
	NAMESPACEALIASES("namespacealiases", Site.SET_ALL),
	NAMESPACES("namespaces", Site.SET_ALL),
	PROTOCOLS("protocols", Site.SET_ALL),
	RESTRICTIONS("restrictions", Site.SET_ALL),
	RIGHTSINFO("rightsinfo", Site.SET_ALL),
	SBOM("sbom", Site.SET_ALL),
	SHOWHOOKS("showhooks", Site.SET_ALL),
	SKINS("skins", Site.SET_ALL),
	SPECIALPAGEALIASES("specialpagealiases", Site.SET_ALL),
	STATISTICS("statistics", Site.SET_ALL),
	UPLOADDIALOG("uploaddialog", Site.SET_ALL),
	USERGROUPS("usergroups", Site.SET_ALL),
	VARIABLES("variables", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QuerySiteinfoProp> set = EnumSet.noneOf(QuerySiteinfoProp.class);

		public QuerySiteinfoProp[] build() {
			return set.toArray(QuerySiteinfoProp[]::new);
		}

		public Builder AUTOCREATETEMPUSER() {
			set.add(AUTOCREATETEMPUSER);
			return this;
		}

		public Builder AUTOPROMOTE() {
			set.add(AUTOPROMOTE);
			return this;
		}

		public Builder AUTOPROMOTEONCE() {
			set.add(AUTOPROMOTEONCE);
			return this;
		}

		public Builder CLIENTLIBRARIES() {
			set.add(CLIENTLIBRARIES);
			return this;
		}

		public Builder COPYUPLOADDOMAINS() {
			set.add(COPYUPLOADDOMAINS);
			return this;
		}

		public Builder CROSSSITEAJAXDOMAINS() {
			set.add(CROSSSITEAJAXDOMAINS);
			return this;
		}

		public Builder DBREPLLAG() {
			set.add(DBREPLLAG);
			return this;
		}

		public Builder DEFAULTOPTIONS() {
			set.add(DEFAULTOPTIONS);
			return this;
		}

		public Builder DOUBLEUNDERSCORES() {
			set.add(DOUBLEUNDERSCORES);
			return this;
		}

		public Builder EXTENSIONS() {
			set.add(EXTENSIONS);
			return this;
		}

		public Builder EXTENSIONTAGS() {
			set.add(EXTENSIONTAGS);
			return this;
		}

		public Builder FILEEXTENSIONS() {
			set.add(FILEEXTENSIONS);
			return this;
		}

		public Builder FUNCTIONHOOKS() {
			set.add(FUNCTIONHOOKS);
			return this;
		}

		public Builder GENERAL() {
			set.add(GENERAL);
			return this;
		}

		public Builder INTERWIKIMAP() {
			set.add(INTERWIKIMAP);
			return this;
		}

		public Builder LANGUAGES() {
			set.add(LANGUAGES);
			return this;
		}

		public Builder LANGUAGEVARIANTS() {
			set.add(LANGUAGEVARIANTS);
			return this;
		}

		public Builder LIBRARIES() {
			set.add(LIBRARIES);
			return this;
		}

		public Builder MAGICWORDS() {
			set.add(MAGICWORDS);
			return this;
		}

		public Builder NAMESPACEALIASES() {
			set.add(NAMESPACEALIASES);
			return this;
		}

		public Builder NAMESPACES() {
			set.add(NAMESPACES);
			return this;
		}

		public Builder PROTOCOLS() {
			set.add(PROTOCOLS);
			return this;
		}

		public Builder RESTRICTIONS() {
			set.add(RESTRICTIONS);
			return this;
		}

		public Builder RIGHTSINFO() {
			set.add(RIGHTSINFO);
			return this;
		}

		public Builder SBOM() {
			set.add(SBOM);
			return this;
		}

		public Builder SHOWHOOKS() {
			set.add(SHOWHOOKS);
			return this;
		}

		public Builder SKINS() {
			set.add(SKINS);
			return this;
		}

		public Builder SPECIALPAGEALIASES() {
			set.add(SPECIALPAGEALIASES);
			return this;
		}

		public Builder STATISTICS() {
			set.add(STATISTICS);
			return this;
		}

		public Builder UPLOADDIALOG() {
			set.add(UPLOADDIALOG);
			return this;
		}

		public Builder USERGROUPS() {
			set.add(USERGROUPS);
			return this;
		}

		public Builder VARIABLES() {
			set.add(VARIABLES);
			return this;
		}
	}
}

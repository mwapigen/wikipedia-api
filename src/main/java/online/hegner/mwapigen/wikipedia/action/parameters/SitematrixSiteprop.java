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

/** Which information about a site to return. */
@Getter
@RequiredArgsConstructor
public enum SitematrixSiteprop {
	CODE("code", Site.SET_ALL),
	DBNAME("dbname", Site.SET_ALL),
	LANG("lang", Site.SET_ALL),
	SITENAME("sitename", Site.SET_ALL),
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<SitematrixSiteprop> set = EnumSet.noneOf(SitematrixSiteprop.class);

		public SitematrixSiteprop[] build() {
			return set.toArray(SitematrixSiteprop[]::new);
		}

		public Builder CODE() {
			set.add(CODE);
			return this;
		}

		public Builder DBNAME() {
			set.add(DBNAME);
			return this;
		}

		public Builder LANG() {
			set.add(LANG);
			return this;
		}

		public Builder SITENAME() {
			set.add(SITENAME);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

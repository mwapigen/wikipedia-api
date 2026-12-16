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

/** Which information about a language to return. */
@Getter
@RequiredArgsConstructor
public enum SitematrixLangprop {
	CODE("code", Site.SET_ALL),
	DIR("dir", Site.SET_ALL),
	LOCALNAME("localname", Site.SET_ALL),
	NAME("name", Site.SET_ALL),
	SITE("site", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<SitematrixLangprop> set = EnumSet.noneOf(SitematrixLangprop.class);

		public SitematrixLangprop[] build() {
			return set.toArray(SitematrixLangprop[]::new);
		}

		public Builder CODE() {
			set.add(CODE);
			return this;
		}

		public Builder DIR() {
			set.add(DIR);
			return this;
		}

		public Builder LOCALNAME() {
			set.add(LOCALNAME);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder SITE() {
			set.add(SITE);
			return this;
		}
	}
}

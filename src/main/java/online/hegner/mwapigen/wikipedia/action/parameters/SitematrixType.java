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

/** Filter the Site Matrix by type: */
@Getter
@RequiredArgsConstructor
public enum SitematrixType {
	LANGUAGE("language", Site.SET_ALL),
	SPECIAL("special", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<SitematrixType> set = EnumSet.noneOf(SitematrixType.class);

		public SitematrixType[] build() {
			return set.toArray(SitematrixType[]::new);
		}

		public Builder LANGUAGE() {
			set.add(LANGUAGE);
			return this;
		}

		public Builder SPECIAL() {
			set.add(SPECIAL);
			return this;
		}
	}
}

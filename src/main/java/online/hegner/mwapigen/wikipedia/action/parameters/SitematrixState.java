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

/** Filter the Site Matrix by wiki state. */
@Getter
@RequiredArgsConstructor
public enum SitematrixState {
	ALL("all", Site.SET_ALL),
	CLOSED("closed", Site.SET_ALL),
	FISHBOWL("fishbowl", Site.SET_ALL),
	NONGLOBAL("nonglobal", Site.SET_ALL),
	PRIVATE("private", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<SitematrixState> set = EnumSet.noneOf(SitematrixState.class);

		public SitematrixState[] build() {
			return set.toArray(SitematrixState[]::new);
		}

		public Builder ALL() {
			set.add(ALL);
			return this;
		}

		public Builder CLOSED() {
			set.add(CLOSED);
			return this;
		}

		public Builder FISHBOWL() {
			set.add(FISHBOWL);
			return this;
		}

		public Builder NONGLOBAL() {
			set.add(NONGLOBAL);
			return this;
		}

		public Builder PRIVATE() {
			set.add(PRIVATE);
			return this;
		}
	}
}

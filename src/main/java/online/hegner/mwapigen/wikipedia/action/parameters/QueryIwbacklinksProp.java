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
public enum QueryIwbacklinksProp {
	IWPREFIX("iwprefix", Site.SET_ALL),
	IWTITLE("iwtitle", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryIwbacklinksProp> set = EnumSet.noneOf(QueryIwbacklinksProp.class);

		public QueryIwbacklinksProp[] build() {
			return set.toArray(QueryIwbacklinksProp[]::new);
		}

		public Builder IWPREFIX() {
			set.add(IWPREFIX);
			return this;
		}

		public Builder IWTITLE() {
			set.add(IWTITLE);
			return this;
		}
	}
}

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

/** Details to request. */
@Getter
@RequiredArgsConstructor
public enum QueryNotificationsProp {
	COUNT("count", Site.SET_ALL),
	LIST("list", Site.SET_ALL),
	SEENTIME("seenTime", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsProp> set = EnumSet.noneOf(QueryNotificationsProp.class);

		public QueryNotificationsProp[] build() {
			return set.toArray(QueryNotificationsProp[]::new);
		}

		public Builder COUNT() {
			set.add(COUNT);
			return this;
		}

		public Builder LIST() {
			set.add(LIST);
			return this;
		}

		public Builder SEENTIME() {
			set.add(SEENTIME);
			return this;
		}
	}
}

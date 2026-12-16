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

/** The notification sections to query (i.e. some combination of 'alert' and 'message'). */
@Getter
@RequiredArgsConstructor
public enum QueryNotificationsSections {
	ALERT("alert", Site.SET_ALL),
	MESSAGE("message", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsSections> set =
				EnumSet.noneOf(QueryNotificationsSections.class);

		public QueryNotificationsSections[] build() {
			return set.toArray(QueryNotificationsSections[]::new);
		}

		public Builder ALERT() {
			set.add(ALERT);
			return this;
		}

		public Builder MESSAGE() {
			set.add(MESSAGE);
			return this;
		}
	}
}

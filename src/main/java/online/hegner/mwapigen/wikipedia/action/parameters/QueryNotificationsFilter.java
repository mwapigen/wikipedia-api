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

/** Filter notifications returned. */
@Getter
@RequiredArgsConstructor
public enum QueryNotificationsFilter {
	NOT_READ("!read", Site.SET_ALL),
	READ("read", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsFilter> set =
				EnumSet.noneOf(QueryNotificationsFilter.class);

		public QueryNotificationsFilter[] build() {
			return set.toArray(QueryNotificationsFilter[]::new);
		}

		public Builder NOT_READ() {
			set.add(NOT_READ);
			return this;
		}

		public Builder READ() {
			set.add(READ);
			return this;
		}
	}
}

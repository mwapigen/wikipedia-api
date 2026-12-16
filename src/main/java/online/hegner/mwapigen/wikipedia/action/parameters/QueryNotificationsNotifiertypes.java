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

/** Notifier types for which to return notifications. */
@Getter
@RequiredArgsConstructor
public enum QueryNotificationsNotifiertypes {
	EMAIL("email", Site.SET_ALL),
	/** supported by: EN, DE, FR */
	PUSH("push", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	WEB("web", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsNotifiertypes> set =
				EnumSet.noneOf(QueryNotificationsNotifiertypes.class);

		public QueryNotificationsNotifiertypes[] build() {
			return set.toArray(QueryNotificationsNotifiertypes[]::new);
		}

		public Builder EMAIL() {
			set.add(EMAIL);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder PUSH() {
			set.add(PUSH);
			return this;
		}

		public Builder WEB() {
			set.add(WEB);
			return this;
		}
	}
}

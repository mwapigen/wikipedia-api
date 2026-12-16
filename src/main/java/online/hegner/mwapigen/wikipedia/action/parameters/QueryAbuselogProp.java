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

/** Which properties to get. */
@Getter
@RequiredArgsConstructor
public enum QueryAbuselogProp {
	ACTION("action", Site.SET_ALL),
	DETAILS("details", Site.SET_ALL),
	FILTER("filter", Site.SET_ALL),
	HIDDEN("hidden", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	RESULT("result", Site.SET_ALL),
	REVID("revid", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	/** supported by: META */
	WIKI("wiki", java.util.EnumSet.of(Site.META));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAbuselogProp> set = EnumSet.noneOf(QueryAbuselogProp.class);

		public QueryAbuselogProp[] build() {
			return set.toArray(QueryAbuselogProp[]::new);
		}

		public Builder ACTION() {
			set.add(ACTION);
			return this;
		}

		public Builder DETAILS() {
			set.add(DETAILS);
			return this;
		}

		public Builder FILTER() {
			set.add(FILTER);
			return this;
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder RESULT() {
			set.add(RESULT);
			return this;
		}

		public Builder REVID() {
			set.add(REVID);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}

		/** supported by: META */
		public Builder WIKI() {
			set.add(WIKI);
			return this;
		}
	}
}

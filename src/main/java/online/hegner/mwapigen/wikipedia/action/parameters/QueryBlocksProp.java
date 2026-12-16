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
public enum QueryBlocksProp {
	BY("by", Site.SET_ALL),
	BYID("byid", Site.SET_ALL),
	EXPIRY("expiry", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	ID("id", Site.SET_ALL),
	PARSEDREASON("parsedreason", Site.SET_ALL),
	RANGE("range", Site.SET_ALL),
	REASON("reason", Site.SET_ALL),
	RESTRICTIONS("restrictions", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryBlocksProp> set = EnumSet.noneOf(QueryBlocksProp.class);

		public QueryBlocksProp[] build() {
			return set.toArray(QueryBlocksProp[]::new);
		}

		public Builder BY() {
			set.add(BY);
			return this;
		}

		public Builder BYID() {
			set.add(BYID);
			return this;
		}

		public Builder EXPIRY() {
			set.add(EXPIRY);
			return this;
		}

		public Builder FLAGS() {
			set.add(FLAGS);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder PARSEDREASON() {
			set.add(PARSEDREASON);
			return this;
		}

		public Builder RANGE() {
			set.add(RANGE);
			return this;
		}

		public Builder REASON() {
			set.add(REASON);
			return this;
		}

		public Builder RESTRICTIONS() {
			set.add(RESTRICTIONS);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}

		public Builder USERID() {
			set.add(USERID);
			return this;
		}
	}
}

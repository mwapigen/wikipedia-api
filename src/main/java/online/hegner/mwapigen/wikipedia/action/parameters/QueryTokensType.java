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

/** Types of token to request. */
@Getter
@RequiredArgsConstructor
public enum QueryTokensType {
	CREATEACCOUNT("createaccount", Site.SET_ALL),
	CSRF("csrf", Site.SET_ALL),
	DELETEGLOBALACCOUNT("deleteglobalaccount", Site.SET_ALL),
	LOGIN("login", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	ROLLBACK("rollback", Site.SET_ALL),
	SETGLOBALACCOUNTSTATUS("setglobalaccountstatus", Site.SET_ALL),
	USERRIGHTS("userrights", Site.SET_ALL),
	WATCH("watch", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryTokensType> set = EnumSet.noneOf(QueryTokensType.class);

		public QueryTokensType[] build() {
			return set.toArray(QueryTokensType[]::new);
		}

		public Builder CREATEACCOUNT() {
			set.add(CREATEACCOUNT);
			return this;
		}

		public Builder CSRF() {
			set.add(CSRF);
			return this;
		}

		public Builder DELETEGLOBALACCOUNT() {
			set.add(DELETEGLOBALACCOUNT);
			return this;
		}

		public Builder LOGIN() {
			set.add(LOGIN);
			return this;
		}

		public Builder PATROL() {
			set.add(PATROL);
			return this;
		}

		public Builder ROLLBACK() {
			set.add(ROLLBACK);
			return this;
		}

		public Builder SETGLOBALACCOUNTSTATUS() {
			set.add(SETGLOBALACCOUNTSTATUS);
			return this;
		}

		public Builder USERRIGHTS() {
			set.add(USERRIGHTS);
			return this;
		}

		public Builder WATCH() {
			set.add(WATCH);
			return this;
		}
	}
}

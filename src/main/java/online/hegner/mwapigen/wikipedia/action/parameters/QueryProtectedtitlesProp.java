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
public enum QueryProtectedtitlesProp {
	COMMENT("comment", Site.SET_ALL),
	EXPIRY("expiry", Site.SET_ALL),
	LEVEL("level", Site.SET_ALL),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryProtectedtitlesProp> set =
				EnumSet.noneOf(QueryProtectedtitlesProp.class);

		public QueryProtectedtitlesProp[] build() {
			return set.toArray(QueryProtectedtitlesProp[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder EXPIRY() {
			set.add(EXPIRY);
			return this;
		}

		public Builder LEVEL() {
			set.add(LEVEL);
			return this;
		}

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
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

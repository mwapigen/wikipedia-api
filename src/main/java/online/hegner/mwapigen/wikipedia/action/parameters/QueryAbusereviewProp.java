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
public enum QueryAbusereviewProp {
	ATTRIBUTION("attribution", Site.SET_ALL),
	COMMENT("comment", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	STATUS("status", Site.SET_ALL),
	TAGS("tags", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAbusereviewProp> set = EnumSet.noneOf(QueryAbusereviewProp.class);

		public QueryAbusereviewProp[] build() {
			return set.toArray(QueryAbusereviewProp[]::new);
		}

		public Builder ATTRIBUTION() {
			set.add(ATTRIBUTION);
			return this;
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder STATUS() {
			set.add(STATUS);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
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

		public Builder USERID() {
			set.add(USERID);
			return this;
		}
	}
}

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

/** Which additional properties to get: */
@Getter
@RequiredArgsConstructor
public enum QueryWatchlistProp {
	COMMENT("comment", Site.SET_ALL),
	EXPIRY("expiry", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	LABELS("labels", Site.SET_ALL),
	LOGINFO("loginfo", Site.SET_ALL),
	NOTIFICATIONTIMESTAMP("notificationtimestamp", Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	ORESSCORES("oresscores", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	SIZES("sizes", Site.SET_ALL),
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
		private EnumSet<QueryWatchlistProp> set = EnumSet.noneOf(QueryWatchlistProp.class);

		public QueryWatchlistProp[] build() {
			return set.toArray(QueryWatchlistProp[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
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

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder LABELS() {
			set.add(LABELS);
			return this;
		}

		public Builder LOGINFO() {
			set.add(LOGINFO);
			return this;
		}

		public Builder NOTIFICATIONTIMESTAMP() {
			set.add(NOTIFICATIONTIMESTAMP);
			return this;
		}

		/** supported by: EN, FR, WIKIDATA */
		public Builder ORESSCORES() {
			set.add(ORESSCORES);
			return this;
		}

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
			return this;
		}

		public Builder PATROL() {
			set.add(PATROL);
			return this;
		}

		public Builder SIZES() {
			set.add(SIZES);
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

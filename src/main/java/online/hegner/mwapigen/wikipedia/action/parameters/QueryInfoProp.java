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
public enum QueryInfoProp {
	ASSOCIATEDPAGE("associatedpage", Site.SET_ALL),
	DISPLAYTITLE("displaytitle", Site.SET_ALL),
	EDITINTRO("editintro", Site.SET_ALL),
	LINKCLASSES("linkclasses", Site.SET_ALL),
	NOTIFICATIONTIMESTAMP("notificationtimestamp", Site.SET_ALL),
	PRELOADCONTENT("preloadcontent", Site.SET_ALL),
	PROTECTION("protection", Site.SET_ALL),
	SUBJECTID("subjectid", Site.SET_ALL),
	TALKID("talkid", Site.SET_ALL),
	URL("url", Site.SET_ALL),
	VARIANTTITLES("varianttitles", Site.SET_ALL),
	VISITINGWATCHERS("visitingwatchers", Site.SET_ALL),
	WATCHED("watched", Site.SET_ALL),
	WATCHERS("watchers", Site.SET_ALL),
	WATCHLISTLABELS("watchlistlabels", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryInfoProp> set = EnumSet.noneOf(QueryInfoProp.class);

		public QueryInfoProp[] build() {
			return set.toArray(QueryInfoProp[]::new);
		}

		public Builder ASSOCIATEDPAGE() {
			set.add(ASSOCIATEDPAGE);
			return this;
		}

		public Builder DISPLAYTITLE() {
			set.add(DISPLAYTITLE);
			return this;
		}

		public Builder EDITINTRO() {
			set.add(EDITINTRO);
			return this;
		}

		public Builder LINKCLASSES() {
			set.add(LINKCLASSES);
			return this;
		}

		public Builder NOTIFICATIONTIMESTAMP() {
			set.add(NOTIFICATIONTIMESTAMP);
			return this;
		}

		public Builder PRELOADCONTENT() {
			set.add(PRELOADCONTENT);
			return this;
		}

		public Builder PROTECTION() {
			set.add(PROTECTION);
			return this;
		}

		public Builder SUBJECTID() {
			set.add(SUBJECTID);
			return this;
		}

		public Builder TALKID() {
			set.add(TALKID);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}

		public Builder VARIANTTITLES() {
			set.add(VARIANTTITLES);
			return this;
		}

		public Builder VISITINGWATCHERS() {
			set.add(VISITINGWATCHERS);
			return this;
		}

		public Builder WATCHED() {
			set.add(WATCHED);
			return this;
		}

		public Builder WATCHERS() {
			set.add(WATCHERS);
			return this;
		}

		public Builder WATCHLISTLABELS() {
			set.add(WATCHLISTLABELS);
			return this;
		}
	}
}

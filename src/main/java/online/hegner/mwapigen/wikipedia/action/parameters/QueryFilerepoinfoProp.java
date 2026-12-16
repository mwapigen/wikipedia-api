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

/** Which repository properties to get (properties available may vary on other wikis). */
@Getter
@RequiredArgsConstructor
public enum QueryFilerepoinfoProp {
	CANUPLOAD("canUpload", Site.SET_ALL),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
	DESCBASEURL(
			"descBaseUrl",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
	DESCRIPTIONCACHEEXPIRY(
			"descriptionCacheExpiry",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	DISPLAYNAME("displayname", Site.SET_ALL),
	FAVICON("favicon", Site.SET_ALL),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
	FETCHDESCRIPTION(
			"fetchDescription",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	INITIALCAPITAL("initialCapital", Site.SET_ALL),
	LOCAL("local", Site.SET_ALL),
	NAME("name", Site.SET_ALL),
	ROOTURL("rootUrl", Site.SET_ALL),
	SCRIPTDIRURL("scriptDirUrl", Site.SET_ALL),
	THUMBURL("thumbUrl", Site.SET_ALL),
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryFilerepoinfoProp> set = EnumSet.noneOf(QueryFilerepoinfoProp.class);

		public QueryFilerepoinfoProp[] build() {
			return set.toArray(QueryFilerepoinfoProp[]::new);
		}

		public Builder CANUPLOAD() {
			set.add(CANUPLOAD);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
		public Builder DESCBASEURL() {
			set.add(DESCBASEURL);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
		public Builder DESCRIPTIONCACHEEXPIRY() {
			set.add(DESCRIPTIONCACHEEXPIRY);
			return this;
		}

		public Builder DISPLAYNAME() {
			set.add(DISPLAYNAME);
			return this;
		}

		public Builder FAVICON() {
			set.add(FAVICON);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
		public Builder FETCHDESCRIPTION() {
			set.add(FETCHDESCRIPTION);
			return this;
		}

		public Builder INITIALCAPITAL() {
			set.add(INITIALCAPITAL);
			return this;
		}

		public Builder LOCAL() {
			set.add(LOCAL);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder ROOTURL() {
			set.add(ROOTURL);
			return this;
		}

		public Builder SCRIPTDIRURL() {
			set.add(SCRIPTDIRURL);
			return this;
		}

		public Builder THUMBURL() {
			set.add(THUMBURL);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

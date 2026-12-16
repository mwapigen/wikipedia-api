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

@Getter
@RequiredArgsConstructor
public enum QueryRevisionsProp {
	COMMENT("comment", Site.SET_ALL),
	CONTENT("content", Site.SET_ALL),
	CONTENTMODEL("contentmodel", Site.SET_ALL),
	/** supported by: EN, DE */
	FLAGGED("flagged", java.util.EnumSet.of(Site.EN, Site.DE)),
	FLAGS("flags", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	/** supported by: EN, FR, WIKIDATA */
	ORESSCORES("oresscores", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	ROLES("roles", Site.SET_ALL),
	SHA1("sha1", Site.SET_ALL),
	SIZE("size", Site.SET_ALL),
	SLOTSHA1("slotsha1", Site.SET_ALL),
	SLOTSIZE("slotsize", Site.SET_ALL),
	TAGS("tags", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRevisionsProp> set = EnumSet.noneOf(QueryRevisionsProp.class);

		public QueryRevisionsProp[] build() {
			return set.toArray(QueryRevisionsProp[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder CONTENT() {
			set.add(CONTENT);
			return this;
		}

		public Builder CONTENTMODEL() {
			set.add(CONTENTMODEL);
			return this;
		}

		/** supported by: EN, DE */
		public Builder FLAGGED() {
			set.add(FLAGGED);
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

		/** supported by: EN, FR, WIKIDATA */
		public Builder ORESSCORES() {
			set.add(ORESSCORES);
			return this;
		}

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
			return this;
		}

		public Builder ROLES() {
			set.add(ROLES);
			return this;
		}

		public Builder SHA1() {
			set.add(SHA1);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}

		public Builder SLOTSHA1() {
			set.add(SLOTSHA1);
			return this;
		}

		public Builder SLOTSIZE() {
			set.add(SLOTSIZE);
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

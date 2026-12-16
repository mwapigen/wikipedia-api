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

/** Filter protections based on protection level (must be used with apprtype= parameter). */
@Getter
@RequiredArgsConstructor
public enum QueryAllpagesPrlevel {
	EMPTY("", Site.SET_ALL),
	AUTOCONFIRMED("autoconfirmed", Site.SET_ALL),
	/** supported by: META */
	BANNER_PROTECT("banner-protect", java.util.EnumSet.of(Site.META)),
	/** supported by: META */
	CENTRALNOTICE_ADMIN("centralnotice-admin", java.util.EnumSet.of(Site.META)),
	/** supported by: EN_WIKTIONARY, COMMONS */
	EDITAUTOPATROLPROTECTED(
			"editautopatrolprotected", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.COMMONS)),
	/** supported by: DE */
	EDITEDITORPROTECTED("editeditorprotected", java.util.EnumSet.of(Site.DE)),
	/** supported by: FR */
	EDITEXTENDEDSEMIPROTECTED("editextendedsemiprotected", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	EXTENDEDCONFIRMED("extendedconfirmed", java.util.EnumSet.of(Site.EN)),
	SYSOP("sysop", Site.SET_ALL),
	/** supported by: EN, EN_WIKTIONARY, COMMONS */
	TEMPLATEEDITOR(
			"templateeditor", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.COMMONS));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllpagesPrlevel> set = EnumSet.noneOf(QueryAllpagesPrlevel.class);

		public QueryAllpagesPrlevel[] build() {
			return set.toArray(QueryAllpagesPrlevel[]::new);
		}

		public Builder EMPTY() {
			set.add(EMPTY);
			return this;
		}

		public Builder AUTOCONFIRMED() {
			set.add(AUTOCONFIRMED);
			return this;
		}

		/** supported by: META */
		public Builder BANNER_PROTECT() {
			set.add(BANNER_PROTECT);
			return this;
		}

		/** supported by: META */
		public Builder CENTRALNOTICE_ADMIN() {
			set.add(CENTRALNOTICE_ADMIN);
			return this;
		}

		/** supported by: EN_WIKTIONARY, COMMONS */
		public Builder EDITAUTOPATROLPROTECTED() {
			set.add(EDITAUTOPATROLPROTECTED);
			return this;
		}

		/** supported by: DE */
		public Builder EDITEDITORPROTECTED() {
			set.add(EDITEDITORPROTECTED);
			return this;
		}

		/** supported by: FR */
		public Builder EDITEXTENDEDSEMIPROTECTED() {
			set.add(EDITEXTENDEDSEMIPROTECTED);
			return this;
		}

		/** supported by: EN */
		public Builder EXTENDEDCONFIRMED() {
			set.add(EXTENDEDCONFIRMED);
			return this;
		}

		public Builder SYSOP() {
			set.add(SYSOP);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, COMMONS */
		public Builder TEMPLATEEDITOR() {
			set.add(TEMPLATEEDITOR);
			return this;
		}
	}
}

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

/** The properties that should be returned about each language. */
@Getter
@RequiredArgsConstructor
public enum QueryWbcontentlanguagesProp {
	AUTONYM("autonym", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CODE("code", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAME("name", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWbcontentlanguagesProp> set =
				EnumSet.noneOf(QueryWbcontentlanguagesProp.class);

		public QueryWbcontentlanguagesProp[] build() {
			return set.toArray(QueryWbcontentlanguagesProp[]::new);
		}

		public Builder AUTONYM() {
			set.add(AUTONYM);
			return this;
		}

		public Builder CODE() {
			set.add(CODE);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}
	}
}

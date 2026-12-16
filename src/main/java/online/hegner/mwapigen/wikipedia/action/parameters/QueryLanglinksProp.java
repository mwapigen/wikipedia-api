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

/** Which additional properties to get for each interlanguage link: */
@Getter
@RequiredArgsConstructor
public enum QueryLanglinksProp {
	AUTONYM("autonym", Site.SET_ALL),
	LANGNAME("langname", Site.SET_ALL),
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryLanglinksProp> set = EnumSet.noneOf(QueryLanglinksProp.class);

		public QueryLanglinksProp[] build() {
			return set.toArray(QueryLanglinksProp[]::new);
		}

		public Builder AUTONYM() {
			set.add(AUTONYM);
			return this;
		}

		public Builder LANGNAME() {
			set.add(LANGNAME);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

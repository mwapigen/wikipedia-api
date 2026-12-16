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

/** Properties to add to result */
@Getter
@RequiredArgsConstructor
public enum QueryWbsubscribersProp {
	URL("url", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWbsubscribersProp> set = EnumSet.noneOf(QueryWbsubscribersProp.class);

		public QueryWbsubscribersProp[] build() {
			return set.toArray(QueryWbsubscribersProp[]::new);
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

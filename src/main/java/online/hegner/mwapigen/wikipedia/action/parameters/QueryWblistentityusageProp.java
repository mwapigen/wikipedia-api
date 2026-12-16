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

/** Properties to add to the result. */
@Getter
@RequiredArgsConstructor
public enum QueryWblistentityusageProp {
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWblistentityusageProp> set =
				EnumSet.noneOf(QueryWblistentityusageProp.class);

		public QueryWblistentityusageProp[] build() {
			return set.toArray(QueryWblistentityusageProp[]::new);
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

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

/** Which properties to return: */
@Getter
@RequiredArgsConstructor
public enum QueryGlobalusageProp {
	NAMESPACE("namespace", Site.SET_ALL),
	PAGEID("pageid", Site.SET_ALL),
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalusageProp> set = EnumSet.noneOf(QueryGlobalusageProp.class);

		public QueryGlobalusageProp[] build() {
			return set.toArray(QueryGlobalusageProp[]::new);
		}

		public Builder NAMESPACE() {
			set.add(NAMESPACE);
			return this;
		}

		public Builder PAGEID() {
			set.add(PAGEID);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}

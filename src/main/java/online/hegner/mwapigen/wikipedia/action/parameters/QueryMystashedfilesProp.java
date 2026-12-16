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

/** Which properties to fetch for the files. */
@Getter
@RequiredArgsConstructor
public enum QueryMystashedfilesProp {
	SIZE("size", Site.SET_ALL),
	TYPE("type", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryMystashedfilesProp> set =
				EnumSet.noneOf(QueryMystashedfilesProp.class);

		public QueryMystashedfilesProp[] build() {
			return set.toArray(QueryMystashedfilesProp[]::new);
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}
	}
}

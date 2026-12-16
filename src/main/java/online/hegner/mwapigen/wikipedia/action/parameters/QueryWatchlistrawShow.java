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

/** Only list items that meet these criteria. */
@Getter
@RequiredArgsConstructor
public enum QueryWatchlistrawShow {
	NOT_CHANGED("!changed", Site.SET_ALL),
	CHANGED("changed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWatchlistrawShow> set = EnumSet.noneOf(QueryWatchlistrawShow.class);

		public QueryWatchlistrawShow[] build() {
			return set.toArray(QueryWatchlistrawShow[]::new);
		}

		public Builder NOT_CHANGED() {
			set.add(NOT_CHANGED);
			return this;
		}

		public Builder CHANGED() {
			set.add(CHANGED);
			return this;
		}
	}
}

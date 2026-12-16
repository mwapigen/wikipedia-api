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

/** Which type of category members to include. Ignored when <kbd>cmsort=timestamp</kbd> is set. */
@Getter
@RequiredArgsConstructor
public enum QueryCategorymembersType {
	FILE("file", Site.SET_ALL),
	PAGE("page", Site.SET_ALL),
	SUBCAT("subcat", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategorymembersType> set =
				EnumSet.noneOf(QueryCategorymembersType.class);

		public QueryCategorymembersType[] build() {
			return set.toArray(QueryCategorymembersType[]::new);
		}

		public Builder FILE() {
			set.add(FILE);
			return this;
		}

		public Builder PAGE() {
			set.add(PAGE);
			return this;
		}

		public Builder SUBCAT() {
			set.add(SUBCAT);
			return this;
		}
	}
}

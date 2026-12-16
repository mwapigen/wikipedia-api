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

/** Show only items that meet these criteria: */
@Getter
@RequiredArgsConstructor
public enum QueryRedirectsShow {
	NOT_FRAGMENT("!fragment", Site.SET_ALL),
	FRAGMENT("fragment", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRedirectsShow> set = EnumSet.noneOf(QueryRedirectsShow.class);

		public QueryRedirectsShow[] build() {
			return set.toArray(QueryRedirectsShow[]::new);
		}

		public Builder NOT_FRAGMENT() {
			set.add(NOT_FRAGMENT);
			return this;
		}

		public Builder FRAGMENT() {
			set.add(FRAGMENT);
			return this;
		}
	}
}

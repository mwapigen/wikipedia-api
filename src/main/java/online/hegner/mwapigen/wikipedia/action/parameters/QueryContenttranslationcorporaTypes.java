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

/**
 * By default you will get all three of following if available: source text, machine translation and
 * the postedited translation by the user. This parameter allows you not return some of these types.
 */
@Getter
@RequiredArgsConstructor
public enum QueryContenttranslationcorporaTypes {
	MT("mt", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	SOURCE("source", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	USER("user", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryContenttranslationcorporaTypes> set =
				EnumSet.noneOf(QueryContenttranslationcorporaTypes.class);

		public QueryContenttranslationcorporaTypes[] build() {
			return set.toArray(QueryContenttranslationcorporaTypes[]::new);
		}

		public Builder MT() {
			set.add(MT);
			return this;
		}

		public Builder SOURCE() {
			set.add(SOURCE);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}
	}
}

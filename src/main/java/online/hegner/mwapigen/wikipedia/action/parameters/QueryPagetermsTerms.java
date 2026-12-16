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
 * The types of terms to get, e.g. 'description', each returned as an array of strings keyed by
 * their type, e.g. {"description": ["foo"]}. If not specified, all types are returned.
 */
@Getter
@RequiredArgsConstructor
public enum QueryPagetermsTerms {
	ALIAS("alias", Site.SET_ALL),
	DESCRIPTION("description", Site.SET_ALL),
	LABEL("label", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryPagetermsTerms> set = EnumSet.noneOf(QueryPagetermsTerms.class);

		public QueryPagetermsTerms[] build() {
			return set.toArray(QueryPagetermsTerms[]::new);
		}

		public Builder ALIAS() {
			set.add(ALIAS);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder LABEL() {
			set.add(LABEL);
			return this;
		}
	}
}

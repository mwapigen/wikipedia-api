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

/** What gadget information to get: */
@Getter
@RequiredArgsConstructor
public enum QueryGadgetsProp {
	DESC("desc", Site.SET_ALL),
	ID("id", Site.SET_ALL),
	METADATA("metadata", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGadgetsProp> set = EnumSet.noneOf(QueryGadgetsProp.class);

		public QueryGadgetsProp[] build() {
			return set.toArray(QueryGadgetsProp[]::new);
		}

		public Builder DESC() {
			set.add(DESC);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder METADATA() {
			set.add(METADATA);
			return this;
		}
	}
}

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

/** The wish properties to get. */
@Getter
@RequiredArgsConstructor
public enum QueryCommunityrequestsWishesProp {
	AUDIENCE("audience", java.util.EnumSet.of(Site.META, Site.MWORG)),
	BASELANG("baselang", java.util.EnumSet.of(Site.META, Site.MWORG)),
	CREATED("created", java.util.EnumSet.of(Site.META, Site.MWORG)),
	DESCRIPTION("description", java.util.EnumSet.of(Site.META, Site.MWORG)),
	FOCUSAREA("focusarea", java.util.EnumSet.of(Site.META, Site.MWORG)),
	LANGINFO("langinfo", java.util.EnumSet.of(Site.META, Site.MWORG)),
	PHABTASKS("phabtasks", java.util.EnumSet.of(Site.META, Site.MWORG)),
	PROPOSER("proposer", java.util.EnumSet.of(Site.META, Site.MWORG)),
	STATUS("status", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TAGS("tags", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TITLE("title", java.util.EnumSet.of(Site.META, Site.MWORG)),
	TYPE("type", java.util.EnumSet.of(Site.META, Site.MWORG)),
	UPDATED("updated", java.util.EnumSet.of(Site.META, Site.MWORG)),
	VOTECOUNT("votecount", java.util.EnumSet.of(Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCommunityrequestsWishesProp> set =
				EnumSet.noneOf(QueryCommunityrequestsWishesProp.class);

		public QueryCommunityrequestsWishesProp[] build() {
			return set.toArray(QueryCommunityrequestsWishesProp[]::new);
		}

		public Builder AUDIENCE() {
			set.add(AUDIENCE);
			return this;
		}

		public Builder BASELANG() {
			set.add(BASELANG);
			return this;
		}

		public Builder CREATED() {
			set.add(CREATED);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder FOCUSAREA() {
			set.add(FOCUSAREA);
			return this;
		}

		public Builder LANGINFO() {
			set.add(LANGINFO);
			return this;
		}

		public Builder PHABTASKS() {
			set.add(PHABTASKS);
			return this;
		}

		public Builder PROPOSER() {
			set.add(PROPOSER);
			return this;
		}

		public Builder STATUS() {
			set.add(STATUS);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}

		public Builder UPDATED() {
			set.add(UPDATED);
			return this;
		}

		public Builder VOTECOUNT() {
			set.add(VOTECOUNT);
			return this;
		}
	}
}

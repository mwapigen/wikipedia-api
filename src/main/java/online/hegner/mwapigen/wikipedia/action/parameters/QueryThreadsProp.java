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

/** Which properties to get. */
@Getter
@RequiredArgsConstructor
public enum QueryThreadsProp {
	ANCESTOR("ancestor", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	AUTHOR("author", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	CREATED("created", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	ID("id", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	MODIFIED("modified", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	PAGE("page", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	PARENT("parent", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	REPLIES("replies", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	ROOTID("rootid", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	SIGNATURE("signature", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	SUBJECT("subject", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	SUMMARYID("summaryid", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	TYPE("type", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryThreadsProp> set = EnumSet.noneOf(QueryThreadsProp.class);

		public QueryThreadsProp[] build() {
			return set.toArray(QueryThreadsProp[]::new);
		}

		public Builder ANCESTOR() {
			set.add(ANCESTOR);
			return this;
		}

		public Builder AUTHOR() {
			set.add(AUTHOR);
			return this;
		}

		public Builder CREATED() {
			set.add(CREATED);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder MODIFIED() {
			set.add(MODIFIED);
			return this;
		}

		public Builder PAGE() {
			set.add(PAGE);
			return this;
		}

		public Builder PARENT() {
			set.add(PARENT);
			return this;
		}

		public Builder REPLIES() {
			set.add(REPLIES);
			return this;
		}

		public Builder ROOTID() {
			set.add(ROOTID);
			return this;
		}

		public Builder SIGNATURE() {
			set.add(SIGNATURE);
			return this;
		}

		public Builder SUBJECT() {
			set.add(SUBJECT);
			return this;
		}

		public Builder SUMMARYID() {
			set.add(SUMMARYID);
			return this;
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}
	}
}

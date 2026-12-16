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

/** Limit results to only those wishes with one of these statuses. */
@Getter
@RequiredArgsConstructor
public enum QueryCommunityrequestsWishesStatuses {
	COMMUNITY_OPPORTUNITY("community-opportunity", java.util.EnumSet.of(Site.META, Site.MWORG)),
	DECLINED("declined", java.util.EnumSet.of(Site.META, Site.MWORG)),
	DONE("done", java.util.EnumSet.of(Site.META, Site.MWORG)),
	IN_PROGRESS("in-progress", java.util.EnumSet.of(Site.META, Site.MWORG)),
	NEEDS_CLARIFICATION("needs-clarification", java.util.EnumSet.of(Site.META, Site.MWORG)),
	PRIORITIZED("prioritized", java.util.EnumSet.of(Site.META, Site.MWORG)),
	UNDER_REVIEW("under-review", java.util.EnumSet.of(Site.META, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCommunityrequestsWishesStatuses> set =
				EnumSet.noneOf(QueryCommunityrequestsWishesStatuses.class);

		public QueryCommunityrequestsWishesStatuses[] build() {
			return set.toArray(QueryCommunityrequestsWishesStatuses[]::new);
		}

		public Builder COMMUNITY_OPPORTUNITY() {
			set.add(COMMUNITY_OPPORTUNITY);
			return this;
		}

		public Builder DECLINED() {
			set.add(DECLINED);
			return this;
		}

		public Builder DONE() {
			set.add(DONE);
			return this;
		}

		public Builder IN_PROGRESS() {
			set.add(IN_PROGRESS);
			return this;
		}

		public Builder NEEDS_CLARIFICATION() {
			set.add(NEEDS_CLARIFICATION);
			return this;
		}

		public Builder PRIORITIZED() {
			set.add(PRIORITIZED);
			return this;
		}

		public Builder UNDER_REVIEW() {
			set.add(UNDER_REVIEW);
			return this;
		}
	}
}

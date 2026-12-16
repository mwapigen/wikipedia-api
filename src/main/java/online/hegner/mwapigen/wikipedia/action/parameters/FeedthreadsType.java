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

/** Types of posts to show. */
@Getter
@RequiredArgsConstructor
public enum FeedthreadsType {
	NEWTHREADS("newthreads", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	REPLIES("replies", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<FeedthreadsType> set = EnumSet.noneOf(FeedthreadsType.class);

		public FeedthreadsType[] build() {
			return set.toArray(FeedthreadsType[]::new);
		}

		public Builder NEWTHREADS() {
			set.add(NEWTHREADS);
			return this;
		}

		public Builder REPLIES() {
			set.add(REPLIES);
			return this;
		}
	}
}

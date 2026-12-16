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
public enum QueryTranscludedinShow {
	NOT_REDIRECT("!redirect", Site.SET_ALL),
	REDIRECT("redirect", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryTranscludedinShow> set = EnumSet.noneOf(QueryTranscludedinShow.class);

		public QueryTranscludedinShow[] build() {
			return set.toArray(QueryTranscludedinShow[]::new);
		}

		public Builder NOT_REDIRECT() {
			set.add(NOT_REDIRECT);
			return this;
		}

		public Builder REDIRECT() {
			set.add(REDIRECT);
			return this;
		}
	}
}

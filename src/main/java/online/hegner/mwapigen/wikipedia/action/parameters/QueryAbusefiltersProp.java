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

/** Which pieces of information to include: */
@Getter
@RequiredArgsConstructor
public enum QueryAbusefiltersProp {
	ACTIONS("actions", Site.SET_ALL),
	COMMENTS("comments", Site.SET_ALL),
	DESCRIPTION("description", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	HITS("hits", Site.SET_ALL),
	ID("id", Site.SET_ALL),
	LASTEDITOR("lasteditor", Site.SET_ALL),
	LASTEDITTIME("lastedittime", Site.SET_ALL),
	PATTERN("pattern", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAbusefiltersProp> set = EnumSet.noneOf(QueryAbusefiltersProp.class);

		public QueryAbusefiltersProp[] build() {
			return set.toArray(QueryAbusefiltersProp[]::new);
		}

		public Builder ACTIONS() {
			set.add(ACTIONS);
			return this;
		}

		public Builder COMMENTS() {
			set.add(COMMENTS);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder FLAGS() {
			set.add(FLAGS);
			return this;
		}

		public Builder HITS() {
			set.add(HITS);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder LASTEDITOR() {
			set.add(LASTEDITOR);
			return this;
		}

		public Builder LASTEDITTIME() {
			set.add(LASTEDITTIME);
			return this;
		}

		public Builder PATTERN() {
			set.add(PATTERN);
			return this;
		}
	}
}

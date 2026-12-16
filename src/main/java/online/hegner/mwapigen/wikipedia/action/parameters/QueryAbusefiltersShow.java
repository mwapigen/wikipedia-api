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

/** Show only filters which meet these criteria. */
@Getter
@RequiredArgsConstructor
public enum QueryAbusefiltersShow {
	NOT_DELETED("!deleted", Site.SET_ALL),
	NOT_ENABLED("!enabled", Site.SET_ALL),
	NOT_PRIVATE("!private", Site.SET_ALL),
	NOT_PROTECTED("!protected", Site.SET_ALL),
	NOT_SUPPRESSED("!suppressed", Site.SET_ALL),
	DELETED("deleted", Site.SET_ALL),
	ENABLED("enabled", Site.SET_ALL),
	PRIVATE("private", Site.SET_ALL),
	PROTECTED("protected", Site.SET_ALL),
	SUPPRESSED("suppressed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAbusefiltersShow> set = EnumSet.noneOf(QueryAbusefiltersShow.class);

		public QueryAbusefiltersShow[] build() {
			return set.toArray(QueryAbusefiltersShow[]::new);
		}

		public Builder NOT_DELETED() {
			set.add(NOT_DELETED);
			return this;
		}

		public Builder NOT_ENABLED() {
			set.add(NOT_ENABLED);
			return this;
		}

		public Builder NOT_PRIVATE() {
			set.add(NOT_PRIVATE);
			return this;
		}

		public Builder NOT_PROTECTED() {
			set.add(NOT_PROTECTED);
			return this;
		}

		public Builder NOT_SUPPRESSED() {
			set.add(NOT_SUPPRESSED);
			return this;
		}

		public Builder DELETED() {
			set.add(DELETED);
			return this;
		}

		public Builder ENABLED() {
			set.add(ENABLED);
			return this;
		}

		public Builder PRIVATE() {
			set.add(PRIVATE);
			return this;
		}

		public Builder PROTECTED() {
			set.add(PROTECTED);
			return this;
		}

		public Builder SUPPRESSED() {
			set.add(SUPPRESSED);
			return this;
		}
	}
}

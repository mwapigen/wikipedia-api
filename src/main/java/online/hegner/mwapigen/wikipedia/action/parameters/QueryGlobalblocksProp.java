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
public enum QueryGlobalblocksProp {
	BY("by", Site.SET_ALL),
	EXPIRY("expiry", Site.SET_ALL),
	ID("id", Site.SET_ALL),
	LOCALSTATUS("localstatus", Site.SET_ALL),
	RANGE("range", Site.SET_ALL),
	REASON("reason", Site.SET_ALL),
	TARGET("target", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalblocksProp> set = EnumSet.noneOf(QueryGlobalblocksProp.class);

		public QueryGlobalblocksProp[] build() {
			return set.toArray(QueryGlobalblocksProp[]::new);
		}

		public Builder BY() {
			set.add(BY);
			return this;
		}

		public Builder EXPIRY() {
			set.add(EXPIRY);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder LOCALSTATUS() {
			set.add(LOCALSTATUS);
			return this;
		}

		public Builder RANGE() {
			set.add(RANGE);
			return this;
		}

		public Builder REASON() {
			set.add(REASON);
			return this;
		}

		public Builder TARGET() {
			set.add(TARGET);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}
	}
}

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
public enum QueryGlobalallusersProp {
	EXISTSLOCALLY("existslocally", Site.SET_ALL),
	GROUPS("groups", Site.SET_ALL),
	LOCKINFO("lockinfo", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGlobalallusersProp> set =
				EnumSet.noneOf(QueryGlobalallusersProp.class);

		public QueryGlobalallusersProp[] build() {
			return set.toArray(QueryGlobalallusersProp[]::new);
		}

		public Builder EXISTSLOCALLY() {
			set.add(EXISTSLOCALLY);
			return this;
		}

		public Builder GROUPS() {
			set.add(GROUPS);
			return this;
		}

		public Builder LOCKINFO() {
			set.add(LOCKINFO);
			return this;
		}
	}
}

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

/** Which properties to return: */
@Getter
@RequiredArgsConstructor
public enum QuerySearchProp {
	CATEGORYSNIPPET("categorysnippet", Site.SET_ALL),
	EXTENSIONDATA("extensiondata", Site.SET_ALL),
	ISFILEMATCH("isfilematch", Site.SET_ALL),
	REDIRECTSNIPPET("redirectsnippet", Site.SET_ALL),
	REDIRECTTITLE("redirecttitle", Site.SET_ALL),
	SECTIONSNIPPET("sectionsnippet", Site.SET_ALL),
	SECTIONTITLE("sectiontitle", Site.SET_ALL),
	SIZE("size", Site.SET_ALL),
	SNIPPET("snippet", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLESNIPPET("titlesnippet", Site.SET_ALL),
	WORDCOUNT("wordcount", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QuerySearchProp> set = EnumSet.noneOf(QuerySearchProp.class);

		public QuerySearchProp[] build() {
			return set.toArray(QuerySearchProp[]::new);
		}

		public Builder CATEGORYSNIPPET() {
			set.add(CATEGORYSNIPPET);
			return this;
		}

		public Builder EXTENSIONDATA() {
			set.add(EXTENSIONDATA);
			return this;
		}

		public Builder ISFILEMATCH() {
			set.add(ISFILEMATCH);
			return this;
		}

		public Builder REDIRECTSNIPPET() {
			set.add(REDIRECTSNIPPET);
			return this;
		}

		public Builder REDIRECTTITLE() {
			set.add(REDIRECTTITLE);
			return this;
		}

		public Builder SECTIONSNIPPET() {
			set.add(SECTIONSNIPPET);
			return this;
		}

		public Builder SECTIONTITLE() {
			set.add(SECTIONTITLE);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}

		public Builder SNIPPET() {
			set.add(SNIPPET);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder TITLESNIPPET() {
			set.add(TITLESNIPPET);
			return this;
		}

		public Builder WORDCOUNT() {
			set.add(WORDCOUNT);
			return this;
		}
	}
}

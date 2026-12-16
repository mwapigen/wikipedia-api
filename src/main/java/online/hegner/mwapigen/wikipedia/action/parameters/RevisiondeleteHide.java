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

/** What to hide for each revision. */
@Getter
@RequiredArgsConstructor
public enum RevisiondeleteHide {
	COMMENT("comment", Site.SET_ALL),
	CONTENT("content", Site.SET_ALL),
	USER("user", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<RevisiondeleteHide> set = EnumSet.noneOf(RevisiondeleteHide.class);

		public RevisiondeleteHide[] build() {
			return set.toArray(RevisiondeleteHide[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder CONTENT() {
			set.add(CONTENT);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}
	}
}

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
public enum QueryAllredirectsProp {
	FRAGMENT("fragment", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	INTERWIKI("interwiki", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllredirectsProp> set = EnumSet.noneOf(QueryAllredirectsProp.class);

		public QueryAllredirectsProp[] build() {
			return set.toArray(QueryAllredirectsProp[]::new);
		}

		public Builder FRAGMENT() {
			set.add(FRAGMENT);
			return this;
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder INTERWIKI() {
			set.add(INTERWIKI);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}
	}
}

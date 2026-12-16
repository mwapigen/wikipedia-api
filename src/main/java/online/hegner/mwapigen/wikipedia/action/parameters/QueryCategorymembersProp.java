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
public enum QueryCategorymembersProp {
	IDS("ids", Site.SET_ALL),
	SORTKEY("sortkey", Site.SET_ALL),
	SORTKEYPREFIX("sortkeyprefix", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	TYPE("type", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategorymembersProp> set =
				EnumSet.noneOf(QueryCategorymembersProp.class);

		public QueryCategorymembersProp[] build() {
			return set.toArray(QueryCategorymembersProp[]::new);
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder SORTKEY() {
			set.add(SORTKEY);
			return this;
		}

		public Builder SORTKEYPREFIX() {
			set.add(SORTKEYPREFIX);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}
	}
}

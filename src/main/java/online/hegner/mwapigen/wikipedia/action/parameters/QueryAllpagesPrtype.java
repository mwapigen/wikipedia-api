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

/** Limit to protected pages only. */
@Getter
@RequiredArgsConstructor
public enum QueryAllpagesPrtype {
	EDIT("edit", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllpagesPrtype> set = EnumSet.noneOf(QueryAllpagesPrtype.class);

		public QueryAllpagesPrtype[] build() {
			return set.toArray(QueryAllpagesPrtype[]::new);
		}

		public Builder EDIT() {
			set.add(EDIT);
			return this;
		}

		public Builder MOVE() {
			set.add(MOVE);
			return this;
		}

		public Builder UPLOAD() {
			set.add(UPLOAD);
			return this;
		}
	}
}

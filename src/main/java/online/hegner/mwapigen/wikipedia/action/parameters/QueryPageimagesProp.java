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

/** Which information to return: */
@Getter
@RequiredArgsConstructor
public enum QueryPageimagesProp {
	NAME("name", Site.SET_ALL),
	ORIGINAL("original", Site.SET_ALL),
	THUMBNAIL("thumbnail", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryPageimagesProp> set = EnumSet.noneOf(QueryPageimagesProp.class);

		public QueryPageimagesProp[] build() {
			return set.toArray(QueryPageimagesProp[]::new);
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder ORIGINAL() {
			set.add(ORIGINAL);
			return this;
		}

		public Builder THUMBNAIL() {
			set.add(THUMBNAIL);
			return this;
		}
	}
}

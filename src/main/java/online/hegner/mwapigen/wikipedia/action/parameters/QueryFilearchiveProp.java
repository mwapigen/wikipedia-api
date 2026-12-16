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

/** Which image information to get: */
@Getter
@RequiredArgsConstructor
public enum QueryFilearchiveProp {
	ARCHIVENAME("archivename", Site.SET_ALL),
	BITDEPTH("bitdepth", Site.SET_ALL),
	DESCRIPTION("description", Site.SET_ALL),
	DIMENSIONS("dimensions", Site.SET_ALL),
	MEDIATYPE("mediatype", Site.SET_ALL),
	METADATA("metadata", Site.SET_ALL),
	MIME("mime", Site.SET_ALL),
	PARSEDDESCRIPTION("parseddescription", Site.SET_ALL),
	SHA1("sha1", Site.SET_ALL),
	SIZE("size", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	USER("user", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryFilearchiveProp> set = EnumSet.noneOf(QueryFilearchiveProp.class);

		public QueryFilearchiveProp[] build() {
			return set.toArray(QueryFilearchiveProp[]::new);
		}

		public Builder ARCHIVENAME() {
			set.add(ARCHIVENAME);
			return this;
		}

		public Builder BITDEPTH() {
			set.add(BITDEPTH);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder DIMENSIONS() {
			set.add(DIMENSIONS);
			return this;
		}

		public Builder MEDIATYPE() {
			set.add(MEDIATYPE);
			return this;
		}

		public Builder METADATA() {
			set.add(METADATA);
			return this;
		}

		public Builder MIME() {
			set.add(MIME);
			return this;
		}

		public Builder PARSEDDESCRIPTION() {
			set.add(PARSEDDESCRIPTION);
			return this;
		}

		public Builder SHA1() {
			set.add(SHA1);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}
	}
}

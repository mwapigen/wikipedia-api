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

@Getter
@RequiredArgsConstructor
public enum QueryVideoinfoProp {
	ARCHIVENAME("archivename", Site.SET_ALL),
	BADFILE("badfile", Site.SET_ALL),
	BITDEPTH("bitdepth", Site.SET_ALL),
	CANONICALTITLE("canonicaltitle", Site.SET_ALL),
	COMMENT("comment", Site.SET_ALL),
	COMMONMETADATA("commonmetadata", Site.SET_ALL),
	DERIVATIVES("derivatives", Site.SET_ALL),
	DIMENSIONS("dimensions", Site.SET_ALL),
	EXTMETADATA("extmetadata", Site.SET_ALL),
	MEDIATYPE("mediatype", Site.SET_ALL),
	METADATA("metadata", Site.SET_ALL),
	MIME("mime", Site.SET_ALL),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	SHA1("sha1", Site.SET_ALL),
	SIZE("size", Site.SET_ALL),
	THUMBMIME("thumbmime", Site.SET_ALL),
	THUMBURLS("thumburls", Site.SET_ALL),
	TIMEDTEXT("timedtext", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	UPLOADWARNING("uploadwarning", Site.SET_ALL),
	URL("url", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryVideoinfoProp> set = EnumSet.noneOf(QueryVideoinfoProp.class);

		public QueryVideoinfoProp[] build() {
			return set.toArray(QueryVideoinfoProp[]::new);
		}

		public Builder ARCHIVENAME() {
			set.add(ARCHIVENAME);
			return this;
		}

		public Builder BADFILE() {
			set.add(BADFILE);
			return this;
		}

		public Builder BITDEPTH() {
			set.add(BITDEPTH);
			return this;
		}

		public Builder CANONICALTITLE() {
			set.add(CANONICALTITLE);
			return this;
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder COMMONMETADATA() {
			set.add(COMMONMETADATA);
			return this;
		}

		public Builder DERIVATIVES() {
			set.add(DERIVATIVES);
			return this;
		}

		public Builder DIMENSIONS() {
			set.add(DIMENSIONS);
			return this;
		}

		public Builder EXTMETADATA() {
			set.add(EXTMETADATA);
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

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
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

		public Builder THUMBMIME() {
			set.add(THUMBMIME);
			return this;
		}

		public Builder THUMBURLS() {
			set.add(THUMBURLS);
			return this;
		}

		public Builder TIMEDTEXT() {
			set.add(TIMEDTEXT);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder UPLOADWARNING() {
			set.add(UPLOADWARNING);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}

		public Builder USERID() {
			set.add(USERID);
			return this;
		}
	}
}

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

/** Which pieces of information to get: */
@Getter
@RequiredArgsConstructor
public enum ParseProp {
	CATEGORIES("categories", Site.SET_ALL),
	CATEGORIESHTML("categorieshtml", Site.SET_ALL),
	DISPLAYTITLE("displaytitle", Site.SET_ALL),
	ENCODEDJSCONFIGVARS("encodedjsconfigvars", Site.SET_ALL),
	EXTERNALLINKS("externallinks", Site.SET_ALL),
	HEADHTML("headhtml", Site.SET_ALL),
	IMAGES("images", Site.SET_ALL),
	INDICATORS("indicators", Site.SET_ALL),
	IWLINKS("iwlinks", Site.SET_ALL),
	JSCONFIGVARS("jsconfigvars", Site.SET_ALL),
	LANGLINKS("langlinks", Site.SET_ALL),
	LIMITREPORTDATA("limitreportdata", Site.SET_ALL),
	LIMITREPORTHTML("limitreporthtml", Site.SET_ALL),
	LINKS("links", Site.SET_ALL),
	MODULES("modules", Site.SET_ALL),
	PARSEROUTPUT("parseroutput", Site.SET_ALL),
	PARSETREE("parsetree", Site.SET_ALL),
	PARSEWARNINGS("parsewarnings", Site.SET_ALL),
	PARSEWARNINGSHTML("parsewarningshtml", Site.SET_ALL),
	PROPERTIES("properties", Site.SET_ALL),
	REVID("revid", Site.SET_ALL),
	SUBTITLE("subtitle", Site.SET_ALL),
	TEMPLATES("templates", Site.SET_ALL),
	TEXT("text", Site.SET_ALL),
	TOCDATA("tocdata", Site.SET_ALL),
	WIKITEXT("wikitext", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<ParseProp> set = EnumSet.noneOf(ParseProp.class);

		public ParseProp[] build() {
			return set.toArray(ParseProp[]::new);
		}

		public Builder CATEGORIES() {
			set.add(CATEGORIES);
			return this;
		}

		public Builder CATEGORIESHTML() {
			set.add(CATEGORIESHTML);
			return this;
		}

		public Builder DISPLAYTITLE() {
			set.add(DISPLAYTITLE);
			return this;
		}

		public Builder ENCODEDJSCONFIGVARS() {
			set.add(ENCODEDJSCONFIGVARS);
			return this;
		}

		public Builder EXTERNALLINKS() {
			set.add(EXTERNALLINKS);
			return this;
		}

		public Builder HEADHTML() {
			set.add(HEADHTML);
			return this;
		}

		public Builder IMAGES() {
			set.add(IMAGES);
			return this;
		}

		public Builder INDICATORS() {
			set.add(INDICATORS);
			return this;
		}

		public Builder IWLINKS() {
			set.add(IWLINKS);
			return this;
		}

		public Builder JSCONFIGVARS() {
			set.add(JSCONFIGVARS);
			return this;
		}

		public Builder LANGLINKS() {
			set.add(LANGLINKS);
			return this;
		}

		public Builder LIMITREPORTDATA() {
			set.add(LIMITREPORTDATA);
			return this;
		}

		public Builder LIMITREPORTHTML() {
			set.add(LIMITREPORTHTML);
			return this;
		}

		public Builder LINKS() {
			set.add(LINKS);
			return this;
		}

		public Builder MODULES() {
			set.add(MODULES);
			return this;
		}

		public Builder PARSEROUTPUT() {
			set.add(PARSEROUTPUT);
			return this;
		}

		public Builder PARSETREE() {
			set.add(PARSETREE);
			return this;
		}

		public Builder PARSEWARNINGS() {
			set.add(PARSEWARNINGS);
			return this;
		}

		public Builder PARSEWARNINGSHTML() {
			set.add(PARSEWARNINGSHTML);
			return this;
		}

		public Builder PROPERTIES() {
			set.add(PROPERTIES);
			return this;
		}

		public Builder REVID() {
			set.add(REVID);
			return this;
		}

		public Builder SUBTITLE() {
			set.add(SUBTITLE);
			return this;
		}

		public Builder TEMPLATES() {
			set.add(TEMPLATES);
			return this;
		}

		public Builder TEXT() {
			set.add(TEXT);
			return this;
		}

		public Builder TOCDATA() {
			set.add(TOCDATA);
			return this;
		}

		public Builder WIKITEXT() {
			set.add(WIKITEXT);
			return this;
		}
	}
}

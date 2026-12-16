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

/** Categories of lint errors */
@Getter
@RequiredArgsConstructor
public enum QueryLinterrorsCategories {
	BOGUS_IMAGE_OPTIONS("bogus-image-options", Site.SET_ALL),
	DELETABLE_TABLE_TAG("deletable-table-tag", Site.SET_ALL),
	DUPLICATE_IDS("duplicate-ids", Site.SET_ALL),
	EMPTY_HEADING("empty-heading", Site.SET_ALL),
	FOSTERED("fostered", Site.SET_ALL),
	FOSTERED_TRANSPARENT("fostered-transparent", Site.SET_ALL),
	HTML5_MISNESTING("html5-misnesting", Site.SET_ALL),
	LARGE_TABLES("large-tables", Site.SET_ALL),
	MISC_TIDY_REPLACEMENT_ISSUES("misc-tidy-replacement-issues", Site.SET_ALL),
	MISNESTED_TAG("misnested-tag", Site.SET_ALL),
	MISSING_END_TAG("missing-end-tag", Site.SET_ALL),
	MISSING_END_TAG_IN_HEADING("missing-end-tag-in-heading", Site.SET_ALL),
	MULTI_COLON_ESCAPE("multi-colon-escape", Site.SET_ALL),
	MULTILINE_HTML_TABLE_IN_LIST("multiline-html-table-in-list", Site.SET_ALL),
	MULTIPLE_UNCLOSED_FORMATTING_TAGS("multiple-unclosed-formatting-tags", Site.SET_ALL),
	NIGHT_MODE_UNAWARE_BACKGROUND_COLOR("night-mode-unaware-background-color", Site.SET_ALL),
	OBSOLETE_TAG("obsolete-tag", Site.SET_ALL),
	PRE_EXPANSION("pre-expansion", Site.SET_ALL),
	PWRAP_BUG_WORKAROUND("pwrap-bug-workaround", Site.SET_ALL),
	SELF_CLOSED_TAG("self-closed-tag", Site.SET_ALL),
	STRIPPED_TAG("stripped-tag", Site.SET_ALL),
	TEMPLATE_ARG_IN_EXTENSION_TAG("template-arg-in-extension-tag", Site.SET_ALL),
	TIDY_FONT_BUG("tidy-font-bug", Site.SET_ALL),
	TIDY_WHITESPACE_BUG("tidy-whitespace-bug", Site.SET_ALL),
	UNCLOSED_QUOTES_IN_HEADING("unclosed-quotes-in-heading", Site.SET_ALL),
	WIKILINK_IN_EXTLINK("wikilink-in-extlink", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryLinterrorsCategories> set =
				EnumSet.noneOf(QueryLinterrorsCategories.class);

		public QueryLinterrorsCategories[] build() {
			return set.toArray(QueryLinterrorsCategories[]::new);
		}

		public Builder BOGUS_IMAGE_OPTIONS() {
			set.add(BOGUS_IMAGE_OPTIONS);
			return this;
		}

		public Builder DELETABLE_TABLE_TAG() {
			set.add(DELETABLE_TABLE_TAG);
			return this;
		}

		public Builder DUPLICATE_IDS() {
			set.add(DUPLICATE_IDS);
			return this;
		}

		public Builder EMPTY_HEADING() {
			set.add(EMPTY_HEADING);
			return this;
		}

		public Builder FOSTERED() {
			set.add(FOSTERED);
			return this;
		}

		public Builder FOSTERED_TRANSPARENT() {
			set.add(FOSTERED_TRANSPARENT);
			return this;
		}

		public Builder HTML5_MISNESTING() {
			set.add(HTML5_MISNESTING);
			return this;
		}

		public Builder LARGE_TABLES() {
			set.add(LARGE_TABLES);
			return this;
		}

		public Builder MISC_TIDY_REPLACEMENT_ISSUES() {
			set.add(MISC_TIDY_REPLACEMENT_ISSUES);
			return this;
		}

		public Builder MISNESTED_TAG() {
			set.add(MISNESTED_TAG);
			return this;
		}

		public Builder MISSING_END_TAG() {
			set.add(MISSING_END_TAG);
			return this;
		}

		public Builder MISSING_END_TAG_IN_HEADING() {
			set.add(MISSING_END_TAG_IN_HEADING);
			return this;
		}

		public Builder MULTI_COLON_ESCAPE() {
			set.add(MULTI_COLON_ESCAPE);
			return this;
		}

		public Builder MULTILINE_HTML_TABLE_IN_LIST() {
			set.add(MULTILINE_HTML_TABLE_IN_LIST);
			return this;
		}

		public Builder MULTIPLE_UNCLOSED_FORMATTING_TAGS() {
			set.add(MULTIPLE_UNCLOSED_FORMATTING_TAGS);
			return this;
		}

		public Builder NIGHT_MODE_UNAWARE_BACKGROUND_COLOR() {
			set.add(NIGHT_MODE_UNAWARE_BACKGROUND_COLOR);
			return this;
		}

		public Builder OBSOLETE_TAG() {
			set.add(OBSOLETE_TAG);
			return this;
		}

		public Builder PRE_EXPANSION() {
			set.add(PRE_EXPANSION);
			return this;
		}

		public Builder PWRAP_BUG_WORKAROUND() {
			set.add(PWRAP_BUG_WORKAROUND);
			return this;
		}

		public Builder SELF_CLOSED_TAG() {
			set.add(SELF_CLOSED_TAG);
			return this;
		}

		public Builder STRIPPED_TAG() {
			set.add(STRIPPED_TAG);
			return this;
		}

		public Builder TEMPLATE_ARG_IN_EXTENSION_TAG() {
			set.add(TEMPLATE_ARG_IN_EXTENSION_TAG);
			return this;
		}

		public Builder TIDY_FONT_BUG() {
			set.add(TIDY_FONT_BUG);
			return this;
		}

		public Builder TIDY_WHITESPACE_BUG() {
			set.add(TIDY_WHITESPACE_BUG);
			return this;
		}

		public Builder UNCLOSED_QUOTES_IN_HEADING() {
			set.add(UNCLOSED_QUOTES_IN_HEADING);
			return this;
		}

		public Builder WIKILINK_IN_EXTLINK() {
			set.add(WIKILINK_IN_EXTLINK);
			return this;
		}
	}
}

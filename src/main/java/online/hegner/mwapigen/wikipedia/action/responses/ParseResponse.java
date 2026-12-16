package online.hegner.mwapigen.wikipedia.action.responses;

import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonUnwrapped;

import online.hegner.mwapigen.wikipedia.common.AnyJson;
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.PageRef;
import online.hegner.mwapigen.wikipedia.common.PageTitle;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import tools.jackson.databind.JsonNode;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Parsing_wikitext">action=parse</a>.
 * See <a href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiParse.php">includes/Api/ApiParse.php</a>.
 * Which fields are present depends on the requested {@code prop} values;
 * unmodeled ones remain available through {@link AnyJson#get(String)}.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ParseResponse extends AnyJson implements ApiResponse, ContainsPageRef {

	@JsonUnwrapped
	private @Nullable PageRef page;
	private @Nullable Long revid;

	private @Nullable String text;
	private @Nullable String wikitext;
	private @Nullable String psttext;
	private @Nullable String parsedsummary;

	/** page properties, e.g. {@code wikibase_item} or {@code page_image_free} */
	private @Nullable Map<String, String> properties;
	private @Nullable List<ParseCategory> categories;
	private @Nullable List<ParseLink> links;
	private @Nullable List<ParseLink> templates;
	private @Nullable List<ParseLangLink> langlinks;
	private @Nullable List<ParseIWLink> iwlinks;
	private @Nullable List<String> images;
	private @Nullable List<String> externallinks;
	private @Nullable List<ParseSection> sections;
	private @Nullable List<ParseHeadItem> headitems;

	private @Nullable String displaytitle;
	private @Nullable String subtitle;
	private @Nullable String headhtml;
	private @Nullable Map<String, JsonNode> jsconfigvars;
	private @Nullable String encodedjsconfigvars;
	private @Nullable Map<String, String> indicators;
	private @Nullable List<String> modules;
	private @Nullable List<String> modulescripts;
	private @Nullable List<String> modulestyles;
	private @Nullable JsonNode limitreportdata;
	private @Nullable String limitreporthtml;
	private @Nullable JsonNode tocdata;
	private @Nullable Boolean showtoc;
	private @Nullable List<String> parsewarnings;
	private @Nullable List<String> parsewarningshtml;
	private @Nullable String parsetree;
	private @Nullable String categorieshtml;

	private @Nullable Boolean textdeleted;
	private @Nullable Boolean textsuppressed;

	@Override
	public @Nullable PageRef toPageRef() {
		return page;
	}

	@Getter
	@Setter
	@ToString
	@EqualsAndHashCode
	public static class ParseCategory {
		private @Nullable String sortkey;
		private @Nullable String category;
		private @Nullable Boolean hidden;
		private @Nullable Boolean missing;
		private @Nullable Boolean known;
	}

	@Getter
	@Setter
	@ToString
	@EqualsAndHashCode
	public static class ParseLink {
		private @Nullable NS ns;
		private @Nullable PageTitle title;
		private @Nullable Boolean exists;
	}

	@Getter
	@Setter
	@ToString
	@EqualsAndHashCode
	public static class ParseLangLink {
		private @Nullable String lang;
		private @Nullable String url;
		private @Nullable String langname;
		private @Nullable String autonym;
		private @Nullable String title;
	}

	@Getter
	@Setter
	@ToString
	@EqualsAndHashCode
	public static class ParseIWLink {
		private @Nullable String prefix;
		private @Nullable String url;
		private @Nullable String title;
	}

	@Getter
	@Setter
	@ToString
	@EqualsAndHashCode
	public static class ParseSection {
		private @Nullable Integer toclevel;
		private @Nullable Integer level;
		private @Nullable String line;
		private @Nullable String number;
		private @Nullable String index;
		private @Nullable Integer byteoffset;
		private @Nullable String anchor;
	}

	@Getter
	@Setter
	@ToString
	@EqualsAndHashCode
	public static class ParseHeadItem {
		private @Nullable String tag;
		private @Nullable String content;
	}
}

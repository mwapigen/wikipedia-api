package online.hegner.mwapigen.wikipedia.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Module.RequestContext;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.action.common.TokenModule;
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.action.responses.ParseResponse;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseContentformat;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseContentmodel;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseParser;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseProp;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseTemplatesandboxcontentformat;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseTemplatesandboxcontentmodel;
import online.hegner.mwapigen.wikipedia.action.parameters.ParseUseskin;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Parses content and returns parser output.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Parsing_wikitext">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Parsing_wikitext</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiParse.php">includes/Api/ApiParse.php</a>
 */
public class Parse implements Module, MainActionModule, ResponseAction<ParseResponse> {
	public static Parse create() {
		return new Parse();
	}

	private Parse() {}

	private @Nullable ParseContentformat contentformat;
	private @Nullable ParseContentmodel contentmodel;
	private @Nullable Boolean disableeditsection;
	private @Nullable Boolean disablelimitreport;
	private @Nullable Boolean disablestylededuplication;
	private @Nullable Boolean disabletoc;
	private @Nullable Boolean mobileformat;
	private @Nullable Long oldid;
	private @Nullable Boolean onlypst;
	private @Nullable ParseParser parser;
	private @Nullable Boolean preview;
	private @Nullable List<ParseProp> prop;
	private @Nullable Boolean pst;
	private @Nullable Boolean redirects;
	private @Nullable Long revid;
	private @Nullable String section;
	private @Nullable Boolean sectionpreview;
	private @Nullable String sectiontitle;
	private @Nullable Boolean showstrategykeys;
	private @Nullable String summary;
	private @Nullable ParseTemplatesandboxcontentformat templatesandboxcontentformat;
	private @Nullable ParseTemplatesandboxcontentmodel templatesandboxcontentmodel;
	private @Nullable List<String> templatesandboxprefix;
	private @Nullable String templatesandboxtext;
	private @Nullable String templatesandboxtitle;
	private @Nullable String text;
	private @Nullable String title;
	private @Nullable Boolean usearticle;
	private @Nullable ParseUseskin useskin;
	private @Nullable String wrapoutputclass;
	private @Nullable ContainsPageRef page;

	/** Content serialization format used for the input text. Only valid when used with text. */
	public Parse contentformat(ParseContentformat contentformat) {
		this.contentformat = contentformat;
		return this;
	}

	/** Content serialization format used for the input text. Only valid when used with text. */
	public @Nullable ParseContentformat getContentformat() {
		return this.contentformat;
	}

	/**
	 * Content model of the input text. If omitted, title must be specified, and default will be the
	 * model of the specified title. Only valid when used with text.
	 */
	public Parse contentmodel(ParseContentmodel contentmodel) {
		this.contentmodel = contentmodel;
		return this;
	}

	/**
	 * Content model of the input text. If omitted, title must be specified, and default will be the
	 * model of the specified title. Only valid when used with text.
	 */
	public @Nullable ParseContentmodel getContentmodel() {
		return this.contentmodel;
	}

	/** Omit edit section links from the parser output. */
	public Parse disableeditsection(Boolean disableeditsection) {
		this.disableeditsection = disableeditsection;
		return this;
	}

	/** Omit edit section links from the parser output. */
	public @Nullable Boolean getDisableeditsection() {
		return this.disableeditsection;
	}

	/** Omit the limit report ("NewPP limit report") from the parser output. */
	public Parse disablelimitreport(Boolean disablelimitreport) {
		this.disablelimitreport = disablelimitreport;
		return this;
	}

	/** Omit the limit report ("NewPP limit report") from the parser output. */
	public @Nullable Boolean getDisablelimitreport() {
		return this.disablelimitreport;
	}

	/** Do not deduplicate inline stylesheets in the parser output. */
	public Parse disablestylededuplication(Boolean disablestylededuplication) {
		this.disablestylededuplication = disablestylededuplication;
		return this;
	}

	/** Do not deduplicate inline stylesheets in the parser output. */
	public @Nullable Boolean getDisablestylededuplication() {
		return this.disablestylededuplication;
	}

	/** Omit table of contents in output. */
	public Parse disabletoc(Boolean disabletoc) {
		this.disabletoc = disabletoc;
		return this;
	}

	/** Omit table of contents in output. */
	public @Nullable Boolean getDisabletoc() {
		return this.disabletoc;
	}

	/** Return parse output in a format suitable for mobile devices. */
	public Parse mobileformat(Boolean mobileformat) {
		this.mobileformat = mobileformat;
		return this;
	}

	/** Return parse output in a format suitable for mobile devices. */
	public @Nullable Boolean getMobileformat() {
		return this.mobileformat;
	}

	/** Parse the content of this revision. Overrides <var>page</var> and <var>pageid</var>. */
	public Parse oldid(Long oldid) {
		this.oldid = oldid;
		return this;
	}

	/** Parse the content of this revision. Overrides <var>page</var> and <var>pageid</var>. */
	public @Nullable Long getOldid() {
		return this.oldid;
	}

	/**
	 * Do a pre-save transform (PST) on the input, but don't parse it. Returns the same wikitext,
	 * after a PST has been applied. Only valid when used with <var>text</var>.
	 */
	public Parse onlypst(Boolean onlypst) {
		this.onlypst = onlypst;
		return this;
	}

	/**
	 * Do a pre-save transform (PST) on the input, but don't parse it. Returns the same wikitext,
	 * after a PST has been applied. Only valid when used with <var>text</var>.
	 */
	public @Nullable Boolean getOnlypst() {
		return this.onlypst;
	}

	/** Which wikitext parser to use: */
	public Parse parser(ParseParser parser) {
		this.parser = parser;
		return this;
	}

	/** Which wikitext parser to use: */
	public @Nullable ParseParser getParser() {
		return this.parser;
	}

	/** Parse in preview mode. */
	public Parse preview(Boolean preview) {
		this.preview = preview;
		return this;
	}

	/** Parse in preview mode. */
	public @Nullable Boolean getPreview() {
		return this.preview;
	}

	/** Which pieces of information to get: */
	public Parse prop(ParseProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to get: */
	public Parse prop(ParseProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to get: */
	public @Nullable List<ParseProp> getProp() {
		return this.prop;
	}

	/** Do a pre-save transform on the input before parsing it. Only valid when used with text. */
	public Parse pst(Boolean pst) {
		this.pst = pst;
		return this;
	}

	/** Do a pre-save transform on the input before parsing it. Only valid when used with text. */
	public @Nullable Boolean getPst() {
		return this.pst;
	}

	/** If <var>page</var> or <var>pageid</var> is set to a redirect, resolve it. */
	public Parse redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	/** If <var>page</var> or <var>pageid</var> is set to a redirect, resolve it. */
	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	/** Revision ID, for <code><nowiki>{{REVISIONID}}</nowiki></code> and similar variables. */
	public Parse revid(Long revid) {
		this.revid = revid;
		return this;
	}

	/** Revision ID, for <code><nowiki>{{REVISIONID}}</nowiki></code> and similar variables. */
	public @Nullable Long getRevid() {
		return this.revid;
	}

	/**
	 * Only parse the content of the section with this identifier. When <kbd>new</kbd>, parse
	 * <var>text</var> and <var>sectiontitle</var> as if adding a new section to the page.
	 * <kbd>new</kbd> is allowed only when specifying <var>text</var>.
	 */
	public Parse section(String section) {
		this.section = section;
		return this;
	}

	/**
	 * Only parse the content of the section with this identifier. When <kbd>new</kbd>, parse
	 * <var>text</var> and <var>sectiontitle</var> as if adding a new section to the page.
	 * <kbd>new</kbd> is allowed only when specifying <var>text</var>.
	 */
	public @Nullable String getSection() {
		return this.section;
	}

	/** Parse in section preview mode (enables preview mode too). */
	public Parse sectionpreview(Boolean sectionpreview) {
		this.sectionpreview = sectionpreview;
		return this;
	}

	/** Parse in section preview mode (enables preview mode too). */
	public @Nullable Boolean getSectionpreview() {
		return this.sectionpreview;
	}

	/**
	 * New section title when <var>section</var> is <kbd>new</kbd>. Unlike page editing, this does
	 * not fall back to <var>summary</var> when omitted or empty.
	 */
	public Parse sectiontitle(String sectiontitle) {
		this.sectiontitle = sectiontitle;
		return this;
	}

	/**
	 * New section title when <var>section</var> is <kbd>new</kbd>. Unlike page editing, this does
	 * not fall back to <var>summary</var> when omitted or empty.
	 */
	public @Nullable String getSectiontitle() {
		return this.sectiontitle;
	}

	/** Whether to include internal merge strategy information in jsconfigvars. */
	public Parse showstrategykeys(Boolean showstrategykeys) {
		this.showstrategykeys = showstrategykeys;
		return this;
	}

	/** Whether to include internal merge strategy information in jsconfigvars. */
	public @Nullable Boolean getShowstrategykeys() {
		return this.showstrategykeys;
	}

	/** Summary to parse. */
	public Parse summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Summary to parse. */
	public @Nullable String getSummary() {
		return this.summary;
	}

	public Parse templatesandboxcontentformat(
			ParseTemplatesandboxcontentformat templatesandboxcontentformat) {
		this.templatesandboxcontentformat = templatesandboxcontentformat;
		return this;
	}

	public @Nullable ParseTemplatesandboxcontentformat getTemplatesandboxcontentformat() {
		return this.templatesandboxcontentformat;
	}

	public Parse templatesandboxcontentmodel(
			ParseTemplatesandboxcontentmodel templatesandboxcontentmodel) {
		this.templatesandboxcontentmodel = templatesandboxcontentmodel;
		return this;
	}

	public @Nullable ParseTemplatesandboxcontentmodel getTemplatesandboxcontentmodel() {
		return this.templatesandboxcontentmodel;
	}

	public Parse templatesandboxprefix(String templatesandboxprefix) {
		this.templatesandboxprefix = List.of(templatesandboxprefix);
		return this;
	}

	public Parse templatesandboxprefix(String... templatesandboxprefix) {
		this.templatesandboxprefix = List.of(templatesandboxprefix);
		return this;
	}

	public @Nullable List<String> getTemplatesandboxprefix() {
		return this.templatesandboxprefix;
	}

	public Parse templatesandboxtext(String templatesandboxtext) {
		this.templatesandboxtext = templatesandboxtext;
		return this;
	}

	public @Nullable String getTemplatesandboxtext() {
		return this.templatesandboxtext;
	}

	public Parse templatesandboxtitle(String templatesandboxtitle) {
		this.templatesandboxtitle = templatesandboxtitle;
		return this;
	}

	public @Nullable String getTemplatesandboxtitle() {
		return this.templatesandboxtitle;
	}

	/**
	 * Text to parse. Use <var>title</var> or <var>contentmodel</var> to control the content model.
	 */
	public Parse text(String text) {
		this.text = text;
		return this;
	}

	/**
	 * Text to parse. Use <var>title</var> or <var>contentmodel</var> to control the content model.
	 */
	public @Nullable String getText() {
		return this.text;
	}

	/**
	 * Title of page the text belongs to. If omitted, <var>contentmodel</var> must be specified, and
	 * [[API]] will be used as the title.
	 */
	public Parse title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Title of page the text belongs to. If omitted, <var>contentmodel</var> must be specified, and
	 * [[API]] will be used as the title.
	 */
	public @Nullable String getTitle() {
		return this.title;
	}

	/**
	 * Use the ArticleParserOptions hook to ensure the options used match those used for article
	 * page views
	 */
	public Parse usearticle(Boolean usearticle) {
		this.usearticle = usearticle;
		return this;
	}

	/**
	 * Use the ArticleParserOptions hook to ensure the options used match those used for article
	 * page views
	 */
	public @Nullable Boolean getUsearticle() {
		return this.usearticle;
	}

	/**
	 * Apply the selected skin to the parser output. May affect the following properties:
	 * <kbd>text</kbd>, <kbd>langlinks</kbd>, <kbd>headitems</kbd>, <kbd>modules</kbd>,
	 * <kbd>jsconfigvars</kbd>, <kbd>indicators</kbd>.
	 */
	public Parse useskin(ParseUseskin useskin) {
		this.useskin = useskin;
		return this;
	}

	/**
	 * Apply the selected skin to the parser output. May affect the following properties:
	 * <kbd>text</kbd>, <kbd>langlinks</kbd>, <kbd>headitems</kbd>, <kbd>modules</kbd>,
	 * <kbd>jsconfigvars</kbd>, <kbd>indicators</kbd>.
	 */
	public @Nullable ParseUseskin getUseskin() {
		return this.useskin;
	}

	/** CSS class to use to wrap the parser output. */
	public Parse wrapoutputclass(String wrapoutputclass) {
		this.wrapoutputclass = wrapoutputclass;
		return this;
	}

	/** CSS class to use to wrap the parser output. */
	public @Nullable String getWrapoutputclass() {
		return this.wrapoutputclass;
	}

	public Parse page(ContainsPageRef page) {
		this.page = page;
		return this;
	}

	public @Nullable ContainsPageRef getPage() {
		return this.page;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<ParseResponse> responseType() {
		return ParseResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Parse(");
		{
			var __page_page = page;
			if (__page_page != null) {
				sb.append("page=").append(__page_page).append(", ");
			}
		}
		{
			var __value_contentformat = contentformat;
			if (__value_contentformat != null) {
				sb.append("contentformat").append("=").append(__value_contentformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				sb.append("contentmodel").append("=").append(__value_contentmodel.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_disableeditsection = disableeditsection;
			if (__value_disableeditsection != null) {
				sb.append("disableeditsection")
						.append("=")
						.append(__value_disableeditsection.toString());
				sb.append(", ");
			}
		}
		{
			var __value_disablelimitreport = disablelimitreport;
			if (__value_disablelimitreport != null) {
				sb.append("disablelimitreport")
						.append("=")
						.append(__value_disablelimitreport.toString());
				sb.append(", ");
			}
		}
		{
			var __value_disablestylededuplication = disablestylededuplication;
			if (__value_disablestylededuplication != null) {
				sb.append("disablestylededuplication")
						.append("=")
						.append(__value_disablestylededuplication.toString());
				sb.append(", ");
			}
		}
		{
			var __value_disabletoc = disabletoc;
			if (__value_disabletoc != null) {
				sb.append("disabletoc").append("=").append(__value_disabletoc.toString());
				sb.append(", ");
			}
		}
		{
			var __value_mobileformat = mobileformat;
			if (__value_mobileformat != null) {
				sb.append("mobileformat").append("=").append(__value_mobileformat.toString());
				sb.append(", ");
			}
		}
		{
			var __value_oldid = oldid;
			if (__value_oldid != null) {
				sb.append("oldid").append("=").append(__value_oldid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_onlypst = onlypst;
			if (__value_onlypst != null) {
				sb.append("onlypst").append("=").append(__value_onlypst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_parser = parser;
			if (__value_parser != null) {
				sb.append("parser").append("=").append(__value_parser.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_preview = preview;
			if (__value_preview != null) {
				sb.append("preview").append("=").append(__value_preview.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("prop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_pst = pst;
			if (__value_pst != null) {
				sb.append("pst").append("=").append(__value_pst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.toString());
				sb.append(", ");
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				sb.append("revid").append("=").append(__value_revid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				sb.append("section").append("=").append(__value_section);
				sb.append(", ");
			}
		}
		{
			var __value_sectionpreview = sectionpreview;
			if (__value_sectionpreview != null) {
				sb.append("sectionpreview").append("=").append(__value_sectionpreview.toString());
				sb.append(", ");
			}
		}
		{
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				sb.append("sectiontitle").append("=").append(__value_sectiontitle);
				sb.append(", ");
			}
		}
		{
			var __value_showstrategykeys = showstrategykeys;
			if (__value_showstrategykeys != null) {
				sb.append("showstrategykeys")
						.append("=")
						.append(__value_showstrategykeys.toString());
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
				sb.append(", ");
			}
		}
		{
			var __value_templatesandboxcontentformat = templatesandboxcontentformat;
			if (__value_templatesandboxcontentformat != null) {
				sb.append("templatesandboxcontentformat")
						.append("=")
						.append(__value_templatesandboxcontentformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_templatesandboxcontentmodel = templatesandboxcontentmodel;
			if (__value_templatesandboxcontentmodel != null) {
				sb.append("templatesandboxcontentmodel")
						.append("=")
						.append(__value_templatesandboxcontentmodel.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_templatesandboxprefix = templatesandboxprefix;
			if (__value_templatesandboxprefix != null) {
				sb.append("templatesandboxprefix")
						.append("=")
						.append(
								__value_templatesandboxprefix.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_templatesandboxtext = templatesandboxtext;
			if (__value_templatesandboxtext != null) {
				sb.append("templatesandboxtext").append("=").append(__value_templatesandboxtext);
				sb.append(", ");
			}
		}
		{
			var __value_templatesandboxtitle = templatesandboxtitle;
			if (__value_templatesandboxtitle != null) {
				sb.append("templatesandboxtitle").append("=").append(__value_templatesandboxtitle);
				sb.append(", ");
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_usearticle = usearticle;
			if (__value_usearticle != null) {
				sb.append("usearticle").append("=").append(__value_usearticle.toString());
				sb.append(", ");
			}
		}
		{
			var __value_useskin = useskin;
			if (__value_useskin != null) {
				sb.append("useskin").append("=").append(__value_useskin.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_wrapoutputclass = wrapoutputclass;
			if (__value_wrapoutputclass != null) {
				sb.append("wrapoutputclass").append("=").append(__value_wrapoutputclass);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __page_page = page;
			if (__page_page != null) {
				var ref = __page_page.requirePageRef();
				if (ref.hasId()) {
					ctx.addParameter("pageid", ref.getId());
				} else {
					ctx.addParameter("page", __page_page.requirePageTitle().toFullTitle());
				}
			}
		}
		{
			var __value_contentformat = contentformat;
			if (__value_contentformat != null) {
				var __supported = __value_contentformat.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("contentformat", __supported);
				ctx.addParameter("contentformat", __value_contentformat.getJsonValue());
			}
		}
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				var __supported = __value_contentmodel.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("contentmodel", __supported);
				ctx.addParameter("contentmodel", __value_contentmodel.getJsonValue());
			}
		}
		{
			var __value_disableeditsection = disableeditsection;
			if (__value_disableeditsection != null) {
				ctx.addParameter("disableeditsection", __value_disableeditsection.toString());
			}
		}
		{
			var __value_disablelimitreport = disablelimitreport;
			if (__value_disablelimitreport != null) {
				ctx.addParameter("disablelimitreport", __value_disablelimitreport.toString());
			}
		}
		{
			var __value_disablestylededuplication = disablestylededuplication;
			if (__value_disablestylededuplication != null) {
				ctx.addParameter(
						"disablestylededuplication", __value_disablestylededuplication.toString());
			}
		}
		{
			var __value_disabletoc = disabletoc;
			if (__value_disabletoc != null) {
				ctx.addParameter("disabletoc", __value_disabletoc.toString());
			}
		}
		{
			var __value_mobileformat = mobileformat;
			if (__value_mobileformat != null) {
				ctx.addParameter("mobileformat", __value_mobileformat.toString());
			}
		}
		{
			var __value_oldid = oldid;
			if (__value_oldid != null) {
				ctx.addParameter("oldid", __value_oldid.toString());
			}
		}
		{
			var __value_onlypst = onlypst;
			if (__value_onlypst != null) {
				ctx.addParameter("onlypst", __value_onlypst.toString());
			}
		}
		{
			var __value_parser = parser;
			if (__value_parser != null) {
				ctx.addParameter("parser", __value_parser.getJsonValue());
			}
		}
		{
			var __value_preview = preview;
			if (__value_preview != null) {
				ctx.addParameter("preview", __value_preview.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"prop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_pst = pst;
			if (__value_pst != null) {
				ctx.addParameter("pst", __value_pst.toString());
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.toString());
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter("revid", __value_revid.toString());
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("section", __value_section);
			}
		}
		{
			var __value_sectionpreview = sectionpreview;
			if (__value_sectionpreview != null) {
				ctx.addParameter("sectionpreview", __value_sectionpreview.toString());
			}
		}
		{
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				ctx.addParameter("sectiontitle", __value_sectiontitle);
			}
		}
		{
			var __value_showstrategykeys = showstrategykeys;
			if (__value_showstrategykeys != null) {
				ctx.addParameter("showstrategykeys", __value_showstrategykeys.toString());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
			}
		}
		{
			var __value_templatesandboxcontentformat = templatesandboxcontentformat;
			if (__value_templatesandboxcontentformat != null) {
				var __supported = __value_templatesandboxcontentformat.getSupportedSites();
				if (__supported != Site.SET_ALL)
					ctx.checkSupported("templatesandboxcontentformat", __supported);
				ctx.addParameter(
						"templatesandboxcontentformat",
						__value_templatesandboxcontentformat.getJsonValue());
			}
		}
		{
			var __value_templatesandboxcontentmodel = templatesandboxcontentmodel;
			if (__value_templatesandboxcontentmodel != null) {
				var __supported = __value_templatesandboxcontentmodel.getSupportedSites();
				if (__supported != Site.SET_ALL)
					ctx.checkSupported("templatesandboxcontentmodel", __supported);
				ctx.addParameter(
						"templatesandboxcontentmodel",
						__value_templatesandboxcontentmodel.getJsonValue());
			}
		}
		{
			var __value_templatesandboxprefix = templatesandboxprefix;
			if (__value_templatesandboxprefix != null) {
				ctx.addParameter(
						"templatesandboxprefix",
						__value_templatesandboxprefix.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_templatesandboxtext = templatesandboxtext;
			if (__value_templatesandboxtext != null) {
				ctx.addParameter("templatesandboxtext", __value_templatesandboxtext);
			}
		}
		{
			var __value_templatesandboxtitle = templatesandboxtitle;
			if (__value_templatesandboxtitle != null) {
				ctx.addParameter("templatesandboxtitle", __value_templatesandboxtitle);
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
			}
		}
		{
			var __value_usearticle = usearticle;
			if (__value_usearticle != null) {
				ctx.addParameter("usearticle", __value_usearticle.toString());
			}
		}
		{
			var __value_useskin = useskin;
			if (__value_useskin != null) {
				var __supported = __value_useskin.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("useskin", __supported);
				ctx.addParameter("useskin", __value_useskin.getJsonValue());
			}
		}
		{
			var __value_wrapoutputclass = wrapoutputclass;
			if (__value_wrapoutputclass != null) {
				ctx.addParameter("wrapoutputclass", __value_wrapoutputclass);
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module> c) {
			c.accept(Parse.this);
		}

		@Override
		public <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Parse.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.common.pageref.PageId;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.ExpandtemplatesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.ExpandtemplatesTemplatesandboxcontentformat;
import online.hegner.mwapigen.wikipedia.action.parameters.ExpandtemplatesTemplatesandboxcontentmodel;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Expands all templates within wikitext.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Expandtemplates">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Expandtemplates</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiExpandTemplates.php">includes/Api/ApiExpandTemplates.php</a>
 */
public class Expandtemplates implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param text Wikitext to convert.
	 */
	public static Expandtemplates create(@NonNull String text) {
		return new Expandtemplates(text);
	}

	private Expandtemplates(@NonNull String text) {
		this.text = text;
	}

	private @Nullable Boolean includecomments;
	private @Nullable List<ExpandtemplatesProp> prop;
	private @Nullable Long revid;
	private @Nullable Boolean showstrategykeys;
	private @Nullable ExpandtemplatesTemplatesandboxcontentformat templatesandboxcontentformat;
	private @Nullable ExpandtemplatesTemplatesandboxcontentmodel templatesandboxcontentmodel;
	private @Nullable List<String> templatesandboxprefix;
	private @Nullable String templatesandboxtext;
	private @Nullable String templatesandboxtitle;
	private String text;
	private @Nullable String title;

	/** Whether to include HTML comments in the output. */
	public Expandtemplates includecomments(Boolean includecomments) {
		this.includecomments = includecomments;
		return this;
	}

	/** Whether to include HTML comments in the output. */
	public @Nullable Boolean getIncludecomments() {
		return this.includecomments;
	}

	/**
	 * Which pieces of information to get. Note that if no values are selected, the result will
	 * contain the wikitext, but the output will be in a deprecated format.
	 */
	public Expandtemplates prop(ExpandtemplatesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/**
	 * Which pieces of information to get. Note that if no values are selected, the result will
	 * contain the wikitext, but the output will be in a deprecated format.
	 */
	public Expandtemplates prop(ExpandtemplatesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/**
	 * Which pieces of information to get. Note that if no values are selected, the result will
	 * contain the wikitext, but the output will be in a deprecated format.
	 */
	public @Nullable List<ExpandtemplatesProp> getProp() {
		return this.prop;
	}

	/** Revision ID, for <code><nowiki>{{REVISIONID}}</nowiki></code> and similar variables. */
	public Expandtemplates revid(Long revid) {
		this.revid = revid;
		return this;
	}

	/** Revision ID, for <code><nowiki>{{REVISIONID}}</nowiki></code> and similar variables. */
	public @Nullable Long getRevid() {
		return this.revid;
	}

	/** Whether to include internal merge strategy information in jsconfigvars. */
	public Expandtemplates showstrategykeys(Boolean showstrategykeys) {
		this.showstrategykeys = showstrategykeys;
		return this;
	}

	/** Whether to include internal merge strategy information in jsconfigvars. */
	public @Nullable Boolean getShowstrategykeys() {
		return this.showstrategykeys;
	}

	public Expandtemplates templatesandboxcontentformat(
			ExpandtemplatesTemplatesandboxcontentformat templatesandboxcontentformat) {
		this.templatesandboxcontentformat = templatesandboxcontentformat;
		return this;
	}

	public @Nullable ExpandtemplatesTemplatesandboxcontentformat getTemplatesandboxcontentformat() {
		return this.templatesandboxcontentformat;
	}

	public Expandtemplates templatesandboxcontentmodel(
			ExpandtemplatesTemplatesandboxcontentmodel templatesandboxcontentmodel) {
		this.templatesandboxcontentmodel = templatesandboxcontentmodel;
		return this;
	}

	public @Nullable ExpandtemplatesTemplatesandboxcontentmodel getTemplatesandboxcontentmodel() {
		return this.templatesandboxcontentmodel;
	}

	public Expandtemplates templatesandboxprefix(String templatesandboxprefix) {
		this.templatesandboxprefix = List.of(templatesandboxprefix);
		return this;
	}

	public Expandtemplates templatesandboxprefix(String... templatesandboxprefix) {
		this.templatesandboxprefix = List.of(templatesandboxprefix);
		return this;
	}

	public @Nullable List<String> getTemplatesandboxprefix() {
		return this.templatesandboxprefix;
	}

	public Expandtemplates templatesandboxtext(String templatesandboxtext) {
		this.templatesandboxtext = templatesandboxtext;
		return this;
	}

	public @Nullable String getTemplatesandboxtext() {
		return this.templatesandboxtext;
	}

	public Expandtemplates templatesandboxtitle(String templatesandboxtitle) {
		this.templatesandboxtitle = templatesandboxtitle;
		return this;
	}

	public @Nullable String getTemplatesandboxtitle() {
		return this.templatesandboxtitle;
	}

	/** Wikitext to convert. */
	public String getText() {
		return this.text;
	}

	/** Title of the page. */
	public Expandtemplates title(String title) {
		this.title = title;
		return this;
	}

	/** Title of the page. */
	public @Nullable String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Expandtemplates(");
		{
			var __value_includecomments = includecomments;
			if (__value_includecomments != null) {
				sb.append("includecomments").append("=").append(__value_includecomments.toString());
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
			var __value_revid = revid;
			if (__value_revid != null) {
				sb.append("revid").append("=").append(__value_revid.toString());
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_includecomments = includecomments;
			if (__value_includecomments != null) {
				ctx.addParameter("includecomments", __value_includecomments.toString());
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
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter("revid", __value_revid.toString());
			}
		}
		{
			var __value_showstrategykeys = showstrategykeys;
			if (__value_showstrategykeys != null) {
				ctx.addParameter("showstrategykeys", __value_showstrategykeys.toString());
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
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Expandtemplates.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Expandtemplates.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

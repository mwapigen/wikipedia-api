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
import online.hegner.mwapigen.wikipedia.action.parameters.MarkfortranslationTransclusion;
import online.hegner.mwapigen.wikipedia.action.parameters.MarkfortranslationTranslatetitle;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Mark a page for translation */
public class Markfortranslation
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Markfortranslation create() {
		return new Markfortranslation();
	}

	private Markfortranslation() {}

	private @Nullable Boolean forcelatestsyntaxversion;
	private @Nullable Boolean forcepriority;
	private @Nullable List<String> fuzzyunits;
	private @Nullable List<String> nofuzzyunits;
	private @Nullable Long pageid;
	private @Nullable List<String> prioritylanguages;
	private @Nullable String priorityreason;
	private @Nullable Long revid;
	private @Nullable String title;
	private @Nullable String token;
	private @Nullable MarkfortranslationTransclusion transclusion;
	private @Nullable MarkfortranslationTranslatetitle translatetitle;

	/**
	 * If <kbd>false</kbd>, do not use latest syntax version for this page. If absent, latest syntax
	 * version is used.
	 */
	public Markfortranslation forcelatestsyntaxversion(Boolean forcelatestsyntaxversion) {
		this.forcelatestsyntaxversion = forcelatestsyntaxversion;
		return this;
	}

	/**
	 * If <kbd>false</kbd>, do not use latest syntax version for this page. If absent, latest syntax
	 * version is used.
	 */
	public @Nullable Boolean getForcelatestsyntaxversion() {
		return this.forcelatestsyntaxversion;
	}

	/**
	 * This parameter is ignored unless the <var>prioritylanguages</var> parameter is present. If
	 * <kbd>true</kbd>, prevent translations to languages other than the priority languages.
	 */
	public Markfortranslation forcepriority(Boolean forcepriority) {
		this.forcepriority = forcepriority;
		return this;
	}

	/**
	 * This parameter is ignored unless the <var>prioritylanguages</var> parameter is present. If
	 * <kbd>true</kbd>, prevent translations to languages other than the priority languages.
	 */
	public @Nullable Boolean getForcepriority() {
		return this.forcepriority;
	}

	/**
	 * A list of translation unit IDs which should be fuzzied. This is only useful to override the
	 * default and allows fuzzying even units with only tvar changes.
	 */
	public Markfortranslation fuzzyunits(String fuzzyunits) {
		this.fuzzyunits = List.of(fuzzyunits);
		return this;
	}

	/**
	 * A list of translation unit IDs which should be fuzzied. This is only useful to override the
	 * default and allows fuzzying even units with only tvar changes.
	 */
	public Markfortranslation fuzzyunits(String... fuzzyunits) {
		this.fuzzyunits = List.of(fuzzyunits);
		return this;
	}

	/**
	 * A list of translation unit IDs which should be fuzzied. This is only useful to override the
	 * default and allows fuzzying even units with only tvar changes.
	 */
	public @Nullable List<String> getFuzzyunits() {
		return this.fuzzyunits;
	}

	/**
	 * A list of translation unit IDs which should not be fuzzied. This will be merged with the
	 * default list, in which any units with only tvar changes will not be fuzzied.
	 */
	public Markfortranslation nofuzzyunits(String nofuzzyunits) {
		this.nofuzzyunits = List.of(nofuzzyunits);
		return this;
	}

	/**
	 * A list of translation unit IDs which should not be fuzzied. This will be merged with the
	 * default list, in which any units with only tvar changes will not be fuzzied.
	 */
	public Markfortranslation nofuzzyunits(String... nofuzzyunits) {
		this.nofuzzyunits = List.of(nofuzzyunits);
		return this;
	}

	/**
	 * A list of translation unit IDs which should not be fuzzied. This will be merged with the
	 * default list, in which any units with only tvar changes will not be fuzzied.
	 */
	public @Nullable List<String> getNofuzzyunits() {
		return this.nofuzzyunits;
	}

	/**
	 * The page ID of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public Markfortranslation pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/**
	 * The page ID of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/**
	 * A list of priority language codes. If this is absent, any previously set value will be
	 * retained.
	 */
	public Markfortranslation prioritylanguages(String prioritylanguages) {
		this.prioritylanguages = List.of(prioritylanguages);
		return this;
	}

	/**
	 * A list of priority language codes. If this is absent, any previously set value will be
	 * retained.
	 */
	public Markfortranslation prioritylanguages(String... prioritylanguages) {
		this.prioritylanguages = List.of(prioritylanguages);
		return this;
	}

	/**
	 * A list of priority language codes. If this is absent, any previously set value will be
	 * retained.
	 */
	public @Nullable List<String> getPrioritylanguages() {
		return this.prioritylanguages;
	}

	/**
	 * This parameter is ignored unless the <var>prioritylanguages</var> parameter is present. A
	 * string giving the reason for priority translation.
	 */
	public Markfortranslation priorityreason(String priorityreason) {
		this.priorityreason = priorityreason;
		return this;
	}

	/**
	 * This parameter is ignored unless the <var>prioritylanguages</var> parameter is present. A
	 * string giving the reason for priority translation.
	 */
	public @Nullable String getPriorityreason() {
		return this.priorityreason;
	}

	/**
	 * Assert that the current version of the page has this revision ID before continuing. If the
	 * page has been updated, exit with an error.
	 */
	public Markfortranslation revid(Long revid) {
		this.revid = revid;
		return this;
	}

	/**
	 * Assert that the current version of the page has this revision ID before continuing. If the
	 * page has been updated, exit with an error.
	 */
	public @Nullable Long getRevid() {
		return this.revid;
	}

	/**
	 * The title of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public Markfortranslation title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * The title of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public @Nullable String getTitle() {
		return this.title;
	}

	public Markfortranslation token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/**
	 * If <kbd>yes</kbd> or absent, enable translation aware transclusion for this page. If
	 * <kbd>no</kbd>, disable transclusion.
	 */
	public Markfortranslation transclusion(MarkfortranslationTransclusion transclusion) {
		this.transclusion = transclusion;
		return this;
	}

	/**
	 * If <kbd>yes</kbd> or absent, enable translation aware transclusion for this page. If
	 * <kbd>no</kbd>, disable transclusion.
	 */
	public @Nullable MarkfortranslationTransclusion getTransclusion() {
		return this.transclusion;
	}

	/**
	 * If <kbd>yes</kbd>, allow translation of the display title. If <kbd>no</kbd>, do not allow
	 * translation. If absent, allow translation unless the page previously disallowed translation,
	 * or if the page is a template.
	 */
	public Markfortranslation translatetitle(MarkfortranslationTranslatetitle translatetitle) {
		this.translatetitle = translatetitle;
		return this;
	}

	/**
	 * If <kbd>yes</kbd>, allow translation of the display title. If <kbd>no</kbd>, do not allow
	 * translation. If absent, allow translation unless the page previously disallowed translation,
	 * or if the page is a template.
	 */
	public @Nullable MarkfortranslationTranslatetitle getTranslatetitle() {
		return this.translatetitle;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Markfortranslation(");
		{
			var __value_forcelatestsyntaxversion = forcelatestsyntaxversion;
			if (__value_forcelatestsyntaxversion != null) {
				sb.append("forcelatestsyntaxversion")
						.append("=")
						.append(__value_forcelatestsyntaxversion.toString());
				sb.append(", ");
			}
		}
		{
			var __value_forcepriority = forcepriority;
			if (__value_forcepriority != null) {
				sb.append("forcepriority").append("=").append(__value_forcepriority.toString());
				sb.append(", ");
			}
		}
		{
			var __value_fuzzyunits = fuzzyunits;
			if (__value_fuzzyunits != null) {
				sb.append("fuzzyunits")
						.append("=")
						.append(
								__value_fuzzyunits.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_nofuzzyunits = nofuzzyunits;
			if (__value_nofuzzyunits != null) {
				sb.append("nofuzzyunits")
						.append("=")
						.append(
								__value_nofuzzyunits.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				sb.append("pageid").append("=").append(__value_pageid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prioritylanguages = prioritylanguages;
			if (__value_prioritylanguages != null) {
				sb.append("prioritylanguages")
						.append("=")
						.append(
								__value_prioritylanguages.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_priorityreason = priorityreason;
			if (__value_priorityreason != null) {
				sb.append("priorityreason").append("=").append(__value_priorityreason);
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
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_transclusion = transclusion;
			if (__value_transclusion != null) {
				sb.append("transclusion").append("=").append(__value_transclusion.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_translatetitle = translatetitle;
			if (__value_translatetitle != null) {
				sb.append("translatetitle")
						.append("=")
						.append(__value_translatetitle.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_forcelatestsyntaxversion = forcelatestsyntaxversion;
			if (__value_forcelatestsyntaxversion != null) {
				ctx.addParameter(
						"forcelatestsyntaxversion", __value_forcelatestsyntaxversion.toString());
			}
		}
		{
			var __value_forcepriority = forcepriority;
			if (__value_forcepriority != null) {
				ctx.addParameter("forcepriority", __value_forcepriority.toString());
			}
		}
		{
			var __value_fuzzyunits = fuzzyunits;
			if (__value_fuzzyunits != null) {
				ctx.addParameter(
						"fuzzyunits",
						__value_fuzzyunits.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_nofuzzyunits = nofuzzyunits;
			if (__value_nofuzzyunits != null) {
				ctx.addParameter(
						"nofuzzyunits",
						__value_nofuzzyunits.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_prioritylanguages = prioritylanguages;
			if (__value_prioritylanguages != null) {
				ctx.addParameter(
						"prioritylanguages",
						__value_prioritylanguages.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_priorityreason = priorityreason;
			if (__value_priorityreason != null) {
				ctx.addParameter("priorityreason", __value_priorityreason);
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter("revid", __value_revid.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_transclusion = transclusion;
			if (__value_transclusion != null) {
				ctx.addParameter("transclusion", __value_transclusion.getJsonValue());
			}
		}
		{
			var __value_translatetitle = translatetitle;
			if (__value_translatetitle != null) {
				ctx.addParameter("translatetitle", __value_translatetitle.getJsonValue());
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
			c.accept(Markfortranslation.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Markfortranslation.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.Discouragetranslation_do;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Mark a translatable page as discouraged or not discouraged.
 * [https://www.mediawiki.org/wiki/Special:MyLanguage/Help:Extension:Translate/Page_translation_administration#discourage
 * Discouraged pages] are hidden from the translation interface when searching for pages to
 * translate, but can still be translated directly.
 */
public class Discouragetranslation
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param _do The desired action to perform to the page.
	 */
	public static Discouragetranslation create(@NonNull Discouragetranslation_do _do) {
		return new Discouragetranslation(_do);
	}

	private Discouragetranslation(@NonNull Discouragetranslation_do _do) {
		this._do = _do;
	}

	private Discouragetranslation_do _do;
	private @Nullable Long pageid;
	private @Nullable String reason;
	private @Nullable String title;
	private @Nullable String token;

	/** The desired action to perform to the page. */
	public Discouragetranslation_do get_do() {
		return this._do;
	}

	/**
	 * The page ID of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public Discouragetranslation pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/**
	 * The page ID of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/** Log summary to use when logging to [[Special:Log/pagetranslation]] */
	public Discouragetranslation reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Log summary to use when logging to [[Special:Log/pagetranslation]] */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * The title of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public Discouragetranslation title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * The title of the page to act on. Either <var>title</var> or <var>pageid</var> must be set.
	 */
	public @Nullable String getTitle() {
		return this.title;
	}

	public Discouragetranslation token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Discouragetranslation(");
		{
			var __value__do = _do;
			if (__value__do != null) {
				sb.append("do").append("=").append(__value__do.getJsonValue());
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
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value__do = _do;
			if (__value__do != null) {
				ctx.addParameter("do", __value__do.getJsonValue());
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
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
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Discouragetranslation.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discouragetranslation.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

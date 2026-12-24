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
import online.hegner.mwapigen.wikipedia.action.parameters.SetpagelanguageLang;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Change the language of a page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:SetPageLanguage">https://www.mediawiki.org/wiki/Special:MyLanguage/API:SetPageLanguage</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiSetPageLanguage.php">includes/Api/ApiSetPageLanguage.php</a>
 */
public class Setpagelanguage
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param lang Language code of the language to change the page to. Use <kbd>default</kbd> to
	 *	 reset the page to the wiki's default content language.
	 */
	public static Setpagelanguage create(@NonNull SetpagelanguageLang lang) {
		return new Setpagelanguage(lang);
	}

	private Setpagelanguage(@NonNull SetpagelanguageLang lang) {
		this.lang = lang;
	}

	private SetpagelanguageLang lang;
	private @Nullable Long pageid;
	private @Nullable String reason;
	private @Nullable List<String> tags;
	private @Nullable String title;
	private @Nullable String token;

	/**
	 * Language code of the language to change the page to. Use <kbd>default</kbd> to reset the page
	 * to the wiki's default content language.
	 */
	public SetpagelanguageLang getLang() {
		return this.lang;
	}

	/**
	 * Page ID of the page whose language you wish to change. Cannot be used together with
	 * <var>title</var>.
	 */
	public Setpagelanguage pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/**
	 * Page ID of the page whose language you wish to change. Cannot be used together with
	 * <var>title</var>.
	 */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/** Reason for the change. */
	public Setpagelanguage reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the change. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Change tags to apply to the log entry resulting from this action. */
	public Setpagelanguage tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entry resulting from this action. */
	public Setpagelanguage tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entry resulting from this action. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page whose language you wish to change. Cannot be used together with
	 * <var>pageid</var>.
	 */
	public Setpagelanguage title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Title of the page whose language you wish to change. Cannot be used together with
	 * <var>pageid</var>.
	 */
	public @Nullable String getTitle() {
		return this.title;
	}

	public Setpagelanguage token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Setpagelanguage(");
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				sb.append("lang").append("=").append(__value_lang.getJsonValue());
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
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_lang = lang;
			if (__value_lang != null) {
				var __supported = __value_lang.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("lang", __supported);
				ctx.addParameter("lang", __value_lang.getJsonValue());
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
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Setpagelanguage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Setpagelanguage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

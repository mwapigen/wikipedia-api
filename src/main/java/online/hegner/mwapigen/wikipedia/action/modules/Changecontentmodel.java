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
import online.hegner.mwapigen.wikipedia.action.parameters.ChangecontentmodelModel;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Change the content model of a page
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Help:ChangeContentModel">https://www.mediawiki.org/wiki/Special:MyLanguage/Help:ChangeContentModel</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiChangeContentModel.php">includes/Api/ApiChangeContentModel.php</a>
 */
public class Changecontentmodel
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param model Content model of the new content.
	 */
	public static Changecontentmodel create(@NonNull ChangecontentmodelModel model) {
		return new Changecontentmodel(model);
	}

	private Changecontentmodel(@NonNull ChangecontentmodelModel model) {
		this.model = model;
	}

	private @Nullable Boolean bot;
	private ChangecontentmodelModel model;
	private @Nullable Long pageid;
	private @Nullable String summary;
	private @Nullable List<String> tags;
	private @Nullable String title;
	private @Nullable String token;

	/** Mark the content model change with a bot flag. */
	public Changecontentmodel bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/** Mark the content model change with a bot flag. */
	public @Nullable Boolean getBot() {
		return this.bot;
	}

	/** Content model of the new content. */
	public ChangecontentmodelModel getModel() {
		return this.model;
	}

	/**
	 * Page ID of the page to change the contentmodel of. Cannot be used together with
	 * <var>title</var>.
	 */
	public Changecontentmodel pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/**
	 * Page ID of the page to change the contentmodel of. Cannot be used together with
	 * <var>title</var>.
	 */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/** Edit summary and log entry reason */
	public Changecontentmodel summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Edit summary and log entry reason */
	public @Nullable String getSummary() {
		return this.summary;
	}

	/** Change tags to apply to the log entry and edit. */
	public Changecontentmodel tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entry and edit. */
	public Changecontentmodel tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entry and edit. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page to change the contentmodel of. Cannot be used together with
	 * <var>pageid</var>.
	 */
	public Changecontentmodel title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Title of the page to change the contentmodel of. Cannot be used together with
	 * <var>pageid</var>.
	 */
	public @Nullable String getTitle() {
		return this.title;
	}

	public Changecontentmodel token(String token) {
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
		var sb = new StringBuilder().append("Changecontentmodel(");
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_model = model;
			if (__value_model != null) {
				sb.append("model").append("=").append(__value_model.getJsonValue());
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
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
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
			var __value_bot = bot;
			if (__value_bot != null) {
				ctx.addParameter("bot", __value_bot.toString());
			}
		}
		{
			var __value_model = model;
			if (__value_model != null) {
				var __supported = __value_model.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("model", __supported);
				ctx.addParameter("model", __value_model.getJsonValue());
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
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
			c.accept(Changecontentmodel.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Changecontentmodel.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

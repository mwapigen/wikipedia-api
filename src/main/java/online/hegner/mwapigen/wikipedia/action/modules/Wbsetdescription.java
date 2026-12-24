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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetdescriptionLanguage;
import online.hegner.mwapigen.wikipedia.action.parameters.Wbsetdescription_new;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetdescriptionSite;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetdescriptionTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Sets a description for a single Wikibase entity. */
public class Wbsetdescription
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param language Language of the description
	 */
	public static Wbsetdescription create(@NonNull WbsetdescriptionLanguage language) {
		return new Wbsetdescription(language);
	}

	private Wbsetdescription(@NonNull WbsetdescriptionLanguage language) {
		this.language = language;
	}

	private @Nullable Long baserevid;
	private @Nullable Boolean bot;
	private @Nullable String id;
	private WbsetdescriptionLanguage language;
	private @Nullable Wbsetdescription_new _new;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable WbsetdescriptionSite site;
	private @Nullable String summary;
	private @Nullable List<WbsetdescriptionTags> tags;
	private @Nullable String title;
	private @Nullable String token;
	private @Nullable String value;

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public Wbsetdescription baserevid(Long baserevid) {
		this.baserevid = baserevid;
		return this;
	}

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public @Nullable Long getBaserevid() {
		return this.baserevid;
	}

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "{{int:group-bot}}".
	 */
	public Wbsetdescription bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "{{int:group-bot}}".
	 */
	public @Nullable Boolean getBot() {
		return this.bot;
	}

	/**
	 * The identifier for the entity, including the prefix. Use either <var>id</var> or
	 * <var>site</var> and <var>title</var> together.
	 */
	public Wbsetdescription id(String id) {
		this.id = id;
		return this;
	}

	/**
	 * The identifier for the entity, including the prefix. Use either <var>id</var> or
	 * <var>site</var> and <var>title</var> together.
	 */
	public @Nullable String getId() {
		return this.id;
	}

	/** Language of the description */
	public WbsetdescriptionLanguage getLanguage() {
		return this.language;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity you want to create.
	 */
	public Wbsetdescription _new(Wbsetdescription_new _new) {
		this._new = _new;
		return this;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity you want to create.
	 */
	public @Nullable Wbsetdescription_new get_new() {
		return this._new;
	}

	public Wbsetdescription returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbsetdescription returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbsetdescription returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>title</var> to
	 * make a complete sitelink.
	 */
	public Wbsetdescription site(WbsetdescriptionSite site) {
		this.site = site;
		return this;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>title</var> to
	 * make a complete sitelink.
	 */
	public @Nullable WbsetdescriptionSite getSite() {
		return this.site;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbsetdescription summary(String summary) {
		this.summary = summary;
		return this;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public @Nullable String getSummary() {
		return this.summary;
	}

	/** Change tags to apply to the revision. */
	public Wbsetdescription tags(WbsetdescriptionTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wbsetdescription tags(WbsetdescriptionTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WbsetdescriptionTags> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page to associate. Use together with <var>site</var> to make a complete
	 * sitelink.
	 */
	public Wbsetdescription title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Title of the page to associate. Use together with <var>site</var> to make a complete
	 * sitelink.
	 */
	public @Nullable String getTitle() {
		return this.title;
	}

	public Wbsetdescription token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** The value to set for the description */
	public Wbsetdescription value(String value) {
		this.value = value;
		return this;
	}

	/** The value to set for the description */
	public @Nullable String getValue() {
		return this.value;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbsetdescription(");
		{
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				sb.append("baserevid").append("=").append(__value_baserevid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("id").append("=").append(__value_id);
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value__new = _new;
			if (__value__new != null) {
				sb.append("new").append("=").append(__value__new.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_returnto = returnto;
			if (__value_returnto != null) {
				sb.append("returnto").append("=").append(__value_returnto);
				sb.append(", ");
			}
		}
		{
			var __value_returntoanchor = returntoanchor;
			if (__value_returntoanchor != null) {
				sb.append("returntoanchor").append("=").append(__value_returntoanchor);
				sb.append(", ");
			}
		}
		{
			var __value_returntoquery = returntoquery;
			if (__value_returntoquery != null) {
				sb.append("returntoquery").append("=").append(__value_returntoquery);
				sb.append(", ");
			}
		}
		{
			var __value_site = site;
			if (__value_site != null) {
				sb.append("site").append("=").append(__value_site.getJsonValue());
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
						.append(
								__value_tags.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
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
			var __value_value = value;
			if (__value_value != null) {
				sb.append("value").append("=").append(__value_value);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				ctx.addParameter("baserevid", __value_baserevid.toString());
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				ctx.addParameter("bot", __value_bot.toString());
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id);
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language.getJsonValue());
			}
		}
		{
			var __value__new = _new;
			if (__value__new != null) {
				var __supported = __value__new.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("new", __supported);
				ctx.addParameter("new", __value__new.getJsonValue());
			}
		}
		{
			var __value_returnto = returnto;
			if (__value_returnto != null) {
				ctx.addParameter("returnto", __value_returnto);
			}
		}
		{
			var __value_returntoanchor = returntoanchor;
			if (__value_returntoanchor != null) {
				ctx.addParameter("returntoanchor", __value_returntoanchor);
			}
		}
		{
			var __value_returntoquery = returntoquery;
			if (__value_returntoquery != null) {
				ctx.addParameter("returntoquery", __value_returntoquery);
			}
		}
		{
			var __value_site = site;
			if (__value_site != null) {
				ctx.addParameter("site", __value_site.getJsonValue());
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
				__value_tags.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("tags", __supported);
				});
				ctx.addParameter(
						"tags",
						__value_tags.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			var __value_value = value;
			if (__value_value != null) {
				ctx.addParameter("value", __value_value);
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
			c.accept(Wbsetdescription.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsetdescription.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

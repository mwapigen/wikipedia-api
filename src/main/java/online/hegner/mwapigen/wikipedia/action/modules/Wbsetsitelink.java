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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetsitelinkLinksite;
import online.hegner.mwapigen.wikipedia.action.parameters.Wbsetsitelink_new;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetsitelinkSite;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetsitelinkTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Associates a page on a wiki with a Wikibase item or removes an already made such association. */
public class Wbsetsitelink
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param linksite The identifier of the site on which the page to link resides
	 */
	public static Wbsetsitelink create(@NonNull WbsetsitelinkLinksite linksite) {
		return new Wbsetsitelink(linksite);
	}

	private Wbsetsitelink(@NonNull WbsetsitelinkLinksite linksite) {
		this.linksite = linksite;
	}

	private @Nullable List<String> badges;
	private @Nullable Long baserevid;
	private @Nullable Boolean bot;
	private @Nullable String id;
	private WbsetsitelinkLinksite linksite;
	private @Nullable String linktitle;
	private @Nullable Wbsetsitelink_new _new;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable WbsetsitelinkSite site;
	private @Nullable String summary;
	private @Nullable List<WbsetsitelinkTags> tags;
	private @Nullable String title;
	private @Nullable String token;

	/**
	 * The IDs of items to be set as badges. They will replace the current ones. If this parameter
	 * is not set, the badges will not be changed
	 */
	public Wbsetsitelink badges(String badges) {
		this.badges = List.of(badges);
		return this;
	}

	/**
	 * The IDs of items to be set as badges. They will replace the current ones. If this parameter
	 * is not set, the badges will not be changed
	 */
	public Wbsetsitelink badges(String... badges) {
		this.badges = List.of(badges);
		return this;
	}

	/**
	 * The IDs of items to be set as badges. They will replace the current ones. If this parameter
	 * is not set, the badges will not be changed
	 */
	public @Nullable List<String> getBadges() {
		return this.badges;
	}

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public Wbsetsitelink baserevid(Long baserevid) {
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
	 * "bot".
	 */
	public Wbsetsitelink bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "bot".
	 */
	public @Nullable Boolean getBot() {
		return this.bot;
	}

	/**
	 * The identifier for the entity, including the prefix. Use either <var>id</var> or
	 * <var>site</var> and <var>title</var> together.
	 */
	public Wbsetsitelink id(String id) {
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

	/** The identifier of the site on which the page to link resides */
	public WbsetsitelinkLinksite getLinksite() {
		return this.linksite;
	}

	/**
	 * The title of the page to link. If this parameter is an empty string or both
	 * <var>linktitle</var> and <var>badges</var> are not set, the link will be removed.
	 */
	public Wbsetsitelink linktitle(String linktitle) {
		this.linktitle = linktitle;
		return this;
	}

	/**
	 * The title of the page to link. If this parameter is an empty string or both
	 * <var>linktitle</var> and <var>badges</var> are not set, the link will be removed.
	 */
	public @Nullable String getLinktitle() {
		return this.linktitle;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity you want to create.
	 */
	public Wbsetsitelink _new(Wbsetsitelink_new _new) {
		this._new = _new;
		return this;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity you want to create.
	 */
	public @Nullable Wbsetsitelink_new get_new() {
		return this._new;
	}

	public Wbsetsitelink returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbsetsitelink returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbsetsitelink returntoquery(String returntoquery) {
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
	public Wbsetsitelink site(WbsetsitelinkSite site) {
		this.site = site;
		return this;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>title</var> to
	 * make a complete sitelink.
	 */
	public @Nullable WbsetsitelinkSite getSite() {
		return this.site;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbsetsitelink summary(String summary) {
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
	public Wbsetsitelink tags(WbsetsitelinkTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wbsetsitelink tags(WbsetsitelinkTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WbsetsitelinkTags> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page to associate. Use together with <var>site</var> to make a complete
	 * sitelink.
	 */
	public Wbsetsitelink title(String title) {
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

	public Wbsetsitelink token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbsetsitelink(");
		{
			var __value_badges = badges;
			if (__value_badges != null) {
				sb.append("badges")
						.append("=")
						.append(
								__value_badges.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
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
			var __value_linksite = linksite;
			if (__value_linksite != null) {
				sb.append("linksite").append("=").append(__value_linksite.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_linktitle = linktitle;
			if (__value_linktitle != null) {
				sb.append("linktitle").append("=").append(__value_linktitle);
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_badges = badges;
			if (__value_badges != null) {
				ctx.addParameter(
						"badges",
						__value_badges.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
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
			var __value_linksite = linksite;
			if (__value_linksite != null) {
				ctx.addParameter("linksite", __value_linksite.getJsonValue());
			}
		}
		{
			var __value_linktitle = linktitle;
			if (__value_linktitle != null) {
				ctx.addParameter("linktitle", __value_linktitle);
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
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Wbsetsitelink.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsetsitelink.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

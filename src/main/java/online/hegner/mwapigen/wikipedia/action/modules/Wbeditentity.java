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
import online.hegner.mwapigen.wikipedia.action.parameters.Wbeditentity_new;
import online.hegner.mwapigen.wikipedia.action.parameters.WbeditentitySite;
import online.hegner.mwapigen.wikipedia.action.parameters.WbeditentityTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Creates a single new Wikibase entity and modifies it with serialised information. */
public class Wbeditentity
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param data The serialized object that is used as the data source. A newly created entity
	 *	 will be assigned an 'id'.
	 */
	public static Wbeditentity create(@NonNull String data) {
		return new Wbeditentity(data);
	}

	private Wbeditentity(@NonNull String data) {
		this.data = data;
	}

	private @Nullable Long baserevid;
	private @Nullable Boolean bot;
	private @Nullable Boolean clear;
	private String data;
	private @Nullable String id;
	private @Nullable Wbeditentity_new _new;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable WbeditentitySite site;
	private @Nullable String summary;
	private @Nullable List<WbeditentityTags> tags;
	private @Nullable String title;
	private @Nullable String token;

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public Wbeditentity baserevid(Long baserevid) {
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
	public Wbeditentity bot(Boolean bot) {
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
	 * If set, the complete entity is emptied before proceeding. The entity will not be saved before
	 * it is filled with the "<code>data</code>", possibly with parts excluded.
	 */
	public Wbeditentity clear(Boolean clear) {
		this.clear = clear;
		return this;
	}

	/**
	 * If set, the complete entity is emptied before proceeding. The entity will not be saved before
	 * it is filled with the "<code>data</code>", possibly with parts excluded.
	 */
	public @Nullable Boolean getClear() {
		return this.clear;
	}

	/**
	 * The serialized object that is used as the data source. A newly created entity will be
	 * assigned an 'id'.
	 */
	public String getData() {
		return this.data;
	}

	/**
	 * The identifier for the entity, including the prefix. Use either <var>id</var> or
	 * <var>site</var> and <var>title</var> together.
	 */
	public Wbeditentity id(String id) {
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

	/**
	 * If set, a new entity will be created. Set this to the type of the entity to be created. It is
	 * not allowed to have this set when <var>id</var> is also set.
	 */
	public Wbeditentity _new(Wbeditentity_new _new) {
		this._new = _new;
		return this;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity to be created. It is
	 * not allowed to have this set when <var>id</var> is also set.
	 */
	public @Nullable Wbeditentity_new get_new() {
		return this._new;
	}

	public Wbeditentity returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbeditentity returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbeditentity returntoquery(String returntoquery) {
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
	public Wbeditentity site(WbeditentitySite site) {
		this.site = site;
		return this;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>title</var> to
	 * make a complete sitelink.
	 */
	public @Nullable WbeditentitySite getSite() {
		return this.site;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbeditentity summary(String summary) {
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
	public Wbeditentity tags(WbeditentityTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wbeditentity tags(WbeditentityTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WbeditentityTags> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page to associate. Use together with <var>site</var> to make a complete
	 * sitelink.
	 */
	public Wbeditentity title(String title) {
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

	public Wbeditentity token(String token) {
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
		var sb = new StringBuilder().append("Wbeditentity(");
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
			var __value_clear = clear;
			if (__value_clear != null) {
				sb.append("clear").append("=").append(__value_clear.toString());
				sb.append(", ");
			}
		}
		{
			var __value_data = data;
			if (__value_data != null) {
				sb.append("data").append("=").append(__value_data);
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
			var __value_clear = clear;
			if (__value_clear != null) {
				ctx.addParameter("clear", __value_clear.toString());
			}
		}
		{
			var __value_data = data;
			if (__value_data != null) {
				ctx.addParameter("data", __value_data);
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id);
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
			c.accept(Wbeditentity.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbeditentity.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

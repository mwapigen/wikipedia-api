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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetaliasesLanguage;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetaliasesSite;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetaliasesTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Sets the aliases for a Wikibase entity. */
public class Wbsetaliases
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param language The language for which to set the aliases
	 */
	public static Wbsetaliases create(@NonNull WbsetaliasesLanguage language) {
		return new Wbsetaliases(language);
	}

	private Wbsetaliases(@NonNull WbsetaliasesLanguage language) {
		this.language = language;
	}

	private @Nullable List<String> add;
	private @Nullable Long baserevid;
	private @Nullable Boolean bot;
	private @Nullable String id;
	private WbsetaliasesLanguage language;
	private @Nullable String _new;
	private @Nullable List<String> remove;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable List<String> set;
	private @Nullable WbsetaliasesSite site;
	private @Nullable String summary;
	private @Nullable List<WbsetaliasesTags> tags;
	private @Nullable String title;
	private @Nullable String token;

	/** List of aliases to add (can be combined with <var>remove</var>) */
	public Wbsetaliases add(String add) {
		this.add = List.of(add);
		return this;
	}

	/** List of aliases to add (can be combined with <var>remove</var>) */
	public Wbsetaliases add(String... add) {
		this.add = List.of(add);
		return this;
	}

	/** List of aliases to add (can be combined with <var>remove</var>) */
	public @Nullable List<String> getAdd() {
		return this.add;
	}

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public Wbsetaliases baserevid(Long baserevid) {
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
	public Wbsetaliases bot(Boolean bot) {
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
	public Wbsetaliases id(String id) {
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

	/** The language for which to set the aliases */
	public WbsetaliasesLanguage getLanguage() {
		return this.language;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity you want to create.
	 */
	public Wbsetaliases _new(String _new) {
		this._new = _new;
		return this;
	}

	/**
	 * If set, a new entity will be created. Set this to the type of the entity you want to create.
	 */
	public @Nullable String get_new() {
		return this._new;
	}

	/** List of aliases to remove (can be combined with <var>add</var>) */
	public Wbsetaliases remove(String remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** List of aliases to remove (can be combined with <var>add</var>) */
	public Wbsetaliases remove(String... remove) {
		this.remove = List.of(remove);
		return this;
	}

	/** List of aliases to remove (can be combined with <var>add</var>) */
	public @Nullable List<String> getRemove() {
		return this.remove;
	}

	public Wbsetaliases returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbsetaliases returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbsetaliases returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * A list of aliases that will replace the current list (cannot be combined with neither
	 * <var>add</var> nor <var>remove</var>)
	 */
	public Wbsetaliases set(String set) {
		this.set = List.of(set);
		return this;
	}

	/**
	 * A list of aliases that will replace the current list (cannot be combined with neither
	 * <var>add</var> nor <var>remove</var>)
	 */
	public Wbsetaliases set(String... set) {
		this.set = List.of(set);
		return this;
	}

	/**
	 * A list of aliases that will replace the current list (cannot be combined with neither
	 * <var>add</var> nor <var>remove</var>)
	 */
	public @Nullable List<String> getSet() {
		return this.set;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>title</var> to
	 * make a complete sitelink.
	 */
	public Wbsetaliases site(WbsetaliasesSite site) {
		this.site = site;
		return this;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>title</var> to
	 * make a complete sitelink.
	 */
	public @Nullable WbsetaliasesSite getSite() {
		return this.site;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbsetaliases summary(String summary) {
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
	public Wbsetaliases tags(WbsetaliasesTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wbsetaliases tags(WbsetaliasesTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WbsetaliasesTags> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page to associate. Use together with <var>site</var> to make a complete
	 * sitelink.
	 */
	public Wbsetaliases title(String title) {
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

	public Wbsetaliases token(String token) {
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
		var sb = new StringBuilder().append("Wbsetaliases(");
		{
			var __value_add = add;
			if (__value_add != null) {
				sb.append("add")
						.append("=")
						.append(__value_add.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value__new = _new;
			if (__value__new != null) {
				sb.append("new").append("=").append(__value__new);
				sb.append(", ");
			}
		}
		{
			var __value_remove = remove;
			if (__value_remove != null) {
				sb.append("remove")
						.append("=")
						.append(
								__value_remove.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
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
			var __value_set = set;
			if (__value_set != null) {
				sb.append("set")
						.append("=")
						.append(__value_set.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_add = add;
			if (__value_add != null) {
				ctx.addParameter(
						"add", __value_add.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language.getJsonValue());
			}
		}
		{
			var __value__new = _new;
			if (__value__new != null) {
				ctx.addParameter("new", __value__new);
			}
		}
		{
			var __value_remove = remove;
			if (__value_remove != null) {
				ctx.addParameter(
						"remove",
						__value_remove.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_set = set;
			if (__value_set != null) {
				ctx.addParameter(
						"set", __value_set.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Wbsetaliases.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsetaliases.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

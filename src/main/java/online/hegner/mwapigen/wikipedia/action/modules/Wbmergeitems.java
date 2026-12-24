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
import online.hegner.mwapigen.wikipedia.action.parameters.WbmergeitemsIgnoreconflicts;
import online.hegner.mwapigen.wikipedia.action.parameters.WbmergeitemsTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Merges multiple items. */
public class Wbmergeitems
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param fromid The ID to merge from
	 * @param toid The ID to merge to
	 */
	public static Wbmergeitems create(@NonNull String fromid, @NonNull String toid) {
		return new Wbmergeitems(fromid, toid);
	}

	private Wbmergeitems(@NonNull String fromid, @NonNull String toid) {
		this.fromid = fromid;
		this.toid = toid;
	}

	private @Nullable Boolean bot;
	private String fromid;
	private @Nullable List<WbmergeitemsIgnoreconflicts> ignoreconflicts;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable String summary;
	private @Nullable List<WbmergeitemsTags> tags;
	private String toid;
	private @Nullable String token;

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "bot".
	 */
	public Wbmergeitems bot(Boolean bot) {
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

	/** The ID to merge from */
	public String getFromid() {
		return this.fromid;
	}

	/**
	 * Array of elements of the item to ignore conflicts for. Can only contain values of
	 * "<var>description</var>", "<var>sitelink</var>" and "<var>statement</var>"
	 */
	public Wbmergeitems ignoreconflicts(WbmergeitemsIgnoreconflicts ignoreconflicts) {
		this.ignoreconflicts = List.of(ignoreconflicts);
		return this;
	}

	/**
	 * Array of elements of the item to ignore conflicts for. Can only contain values of
	 * "<var>description</var>", "<var>sitelink</var>" and "<var>statement</var>"
	 */
	public Wbmergeitems ignoreconflicts(WbmergeitemsIgnoreconflicts... ignoreconflicts) {
		this.ignoreconflicts = List.of(ignoreconflicts);
		return this;
	}

	/**
	 * Array of elements of the item to ignore conflicts for. Can only contain values of
	 * "<var>description</var>", "<var>sitelink</var>" and "<var>statement</var>"
	 */
	public @Nullable List<WbmergeitemsIgnoreconflicts> getIgnoreconflicts() {
		return this.ignoreconflicts;
	}

	public Wbmergeitems returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbmergeitems returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbmergeitems returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbmergeitems summary(String summary) {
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

	/** Change tags to apply to the revisions. */
	public Wbmergeitems tags(WbmergeitemsTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revisions. */
	public Wbmergeitems tags(WbmergeitemsTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revisions. */
	public @Nullable List<WbmergeitemsTags> getTags() {
		return this.tags;
	}

	/** The ID to merge to */
	public String getToid() {
		return this.toid;
	}

	public Wbmergeitems token(String token) {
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
		var sb = new StringBuilder().append("Wbmergeitems(");
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				sb.append("fromid").append("=").append(__value_fromid);
				sb.append(", ");
			}
		}
		{
			var __value_ignoreconflicts = ignoreconflicts;
			if (__value_ignoreconflicts != null) {
				sb.append("ignoreconflicts")
						.append("=")
						.append(
								__value_ignoreconflicts.stream()
										.map(v -> v.getJsonValue())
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
			var __value_toid = toid;
			if (__value_toid != null) {
				sb.append("toid").append("=").append(__value_toid);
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
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				ctx.addParameter("fromid", __value_fromid);
			}
		}
		{
			var __value_ignoreconflicts = ignoreconflicts;
			if (__value_ignoreconflicts != null) {
				ctx.addParameter(
						"ignoreconflicts",
						__value_ignoreconflicts.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			var __value_toid = toid;
			if (__value_toid != null) {
				ctx.addParameter("toid", __value_toid);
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
			c.accept(Wbmergeitems.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbmergeitems.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

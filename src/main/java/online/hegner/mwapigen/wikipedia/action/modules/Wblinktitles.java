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
import online.hegner.mwapigen.wikipedia.action.parameters.WblinktitlesFromsite;
import online.hegner.mwapigen.wikipedia.action.parameters.WblinktitlesTosite;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Associates two pages on two different wikis with a Wikibase item. */
public class Wblinktitles
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param fromsite An identifier for the site on which the page resides. Use together with
	 *	 <var>fromtitle</var> to make a complete sitelink.
	 * @param fromtitle Title of the page to associate. Use together with <var>fromsite</var> to
	 *	 make a complete sitelink.
	 * @param tosite An identifier for the site on which the page resides. Use together with
	 *	 <var>totitle</var> to make a complete sitelink.
	 * @param totitle Title of the page to associate. Use together with <var>tosite</var> to make a
	 *	 complete sitelink.
	 */
	public static Wblinktitles create(
			@NonNull WblinktitlesFromsite fromsite,
			@NonNull String fromtitle,
			@NonNull WblinktitlesTosite tosite,
			@NonNull String totitle) {
		return new Wblinktitles(fromsite, fromtitle, tosite, totitle);
	}

	private Wblinktitles(
			@NonNull WblinktitlesFromsite fromsite,
			@NonNull String fromtitle,
			@NonNull WblinktitlesTosite tosite,
			@NonNull String totitle) {
		this.fromsite = fromsite;
		this.fromtitle = fromtitle;
		this.tosite = tosite;
		this.totitle = totitle;
	}

	private @Nullable Boolean bot;
	private WblinktitlesFromsite fromsite;
	private String fromtitle;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable String token;
	private WblinktitlesTosite tosite;
	private String totitle;

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "bot".
	 */
	public Wblinktitles bot(Boolean bot) {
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
	 * An identifier for the site on which the page resides. Use together with <var>fromtitle</var>
	 * to make a complete sitelink.
	 */
	public WblinktitlesFromsite getFromsite() {
		return this.fromsite;
	}

	/**
	 * Title of the page to associate. Use together with <var>fromsite</var> to make a complete
	 * sitelink.
	 */
	public String getFromtitle() {
		return this.fromtitle;
	}

	public Wblinktitles returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wblinktitles returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wblinktitles returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	public Wblinktitles token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/**
	 * An identifier for the site on which the page resides. Use together with <var>totitle</var> to
	 * make a complete sitelink.
	 */
	public WblinktitlesTosite getTosite() {
		return this.tosite;
	}

	/**
	 * Title of the page to associate. Use together with <var>tosite</var> to make a complete
	 * sitelink.
	 */
	public String getTotitle() {
		return this.totitle;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wblinktitles(");
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_fromsite = fromsite;
			if (__value_fromsite != null) {
				sb.append("fromsite").append("=").append(__value_fromsite.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_fromtitle = fromtitle;
			if (__value_fromtitle != null) {
				sb.append("fromtitle").append("=").append(__value_fromtitle);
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
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_tosite = tosite;
			if (__value_tosite != null) {
				sb.append("tosite").append("=").append(__value_tosite.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_totitle = totitle;
			if (__value_totitle != null) {
				sb.append("totitle").append("=").append(__value_totitle);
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
			var __value_fromsite = fromsite;
			if (__value_fromsite != null) {
				ctx.addParameter("fromsite", __value_fromsite.getJsonValue());
			}
		}
		{
			var __value_fromtitle = fromtitle;
			if (__value_fromtitle != null) {
				ctx.addParameter("fromtitle", __value_fromtitle);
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
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_tosite = tosite;
			if (__value_tosite != null) {
				ctx.addParameter("tosite", __value_tosite.getJsonValue());
			}
		}
		{
			var __value_totitle = totitle;
			if (__value_totitle != null) {
				ctx.addParameter("totitle", __value_totitle);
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
			c.accept(Wblinktitles.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wblinktitles.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

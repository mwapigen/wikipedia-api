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
import online.hegner.mwapigen.wikipedia.action.parameters.DiscussiontoolseditPaction;
import online.hegner.mwapigen.wikipedia.action.parameters.DiscussiontoolseditUseskin;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Post a message on a discussion page. */
public class Discussiontoolsedit
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Discussiontoolsedit create(
			@NonNull DiscussiontoolseditPaction paction, @NonNull String page) {
		return new Discussiontoolsedit(paction, page);
	}

	private Discussiontoolsedit(@NonNull DiscussiontoolseditPaction paction, @NonNull String page) {
		this.paction = paction;
		this.page = page;
	}

	private @Nullable Boolean allownosectiontitle;
	private @Nullable String captchaid;
	private @Nullable String captchaword;
	private @Nullable String checkuserclienthints;
	private @Nullable String commentid;
	private @Nullable String commentname;
	private @Nullable String formtoken;
	private @Nullable String html;
	private @Nullable Boolean mobileformat;
	private @Nullable String nocontent;
	private DiscussiontoolseditPaction paction;
	private String page;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable String sectiontitle;
	private @Nullable String summary;
	private @Nullable List<String> tags;
	private @Nullable String token;
	private @Nullable DiscussiontoolseditUseskin useskin;
	private @Nullable String watchlist;
	private @Nullable String wikitext;

	/** Allow posting a new section without a title. */
	public Discussiontoolsedit allownosectiontitle(Boolean allownosectiontitle) {
		this.allownosectiontitle = allownosectiontitle;
		return this;
	}

	/** Allow posting a new section without a title. */
	public @Nullable Boolean getAllownosectiontitle() {
		return this.allownosectiontitle;
	}

	public Discussiontoolsedit captchaid(String captchaid) {
		this.captchaid = captchaid;
		return this;
	}

	public @Nullable String getCaptchaid() {
		return this.captchaid;
	}

	public Discussiontoolsedit captchaword(String captchaword) {
		this.captchaword = captchaword;
		return this;
	}

	public @Nullable String getCaptchaword() {
		return this.captchaword;
	}

	public Discussiontoolsedit checkuserclienthints(String checkuserclienthints) {
		this.checkuserclienthints = checkuserclienthints;
		return this;
	}

	public @Nullable String getCheckuserclienthints() {
		return this.checkuserclienthints;
	}

	/**
	 * ID of the comment to reply to. Only used when <var>paction</var> is <var>addcomment</var>.
	 * Overrides <var>commentname</var>.
	 */
	public Discussiontoolsedit commentid(String commentid) {
		this.commentid = commentid;
		return this;
	}

	/**
	 * ID of the comment to reply to. Only used when <var>paction</var> is <var>addcomment</var>.
	 * Overrides <var>commentname</var>.
	 */
	public @Nullable String getCommentid() {
		return this.commentid;
	}

	/**
	 * Name of the comment to reply to. Only used when <var>paction</var> is <var>addcomment</var>.
	 */
	public Discussiontoolsedit commentname(String commentname) {
		this.commentname = commentname;
		return this;
	}

	/**
	 * Name of the comment to reply to. Only used when <var>paction</var> is <var>addcomment</var>.
	 */
	public @Nullable String getCommentname() {
		return this.commentname;
	}

	/** An optional unique ID generated in the client to prevent double-posting. */
	public Discussiontoolsedit formtoken(String formtoken) {
		this.formtoken = formtoken;
		return this;
	}

	/** An optional unique ID generated in the client to prevent double-posting. */
	public @Nullable String getFormtoken() {
		return this.formtoken;
	}

	/** Content to post, as HTML. Cannot be used together with <var>wikitext</var>. */
	public Discussiontoolsedit html(String html) {
		this.html = html;
		return this;
	}

	/** Content to post, as HTML. Cannot be used together with <var>wikitext</var>. */
	public @Nullable String getHtml() {
		return this.html;
	}

	public Discussiontoolsedit mobileformat(Boolean mobileformat) {
		this.mobileformat = mobileformat;
		return this;
	}

	public @Nullable Boolean getMobileformat() {
		return this.mobileformat;
	}

	public Discussiontoolsedit nocontent(String nocontent) {
		this.nocontent = nocontent;
		return this;
	}

	public @Nullable String getNocontent() {
		return this.nocontent;
	}

	public DiscussiontoolseditPaction getPaction() {
		return this.paction;
	}

	public String getPage() {
		return this.page;
	}

	public Discussiontoolsedit returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Discussiontoolsedit returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Discussiontoolsedit returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * {{int:apihelp-edit-param-sectiontitle}} Only used when <var>paction</var> is
	 * <var>addtopic</var>.
	 */
	public Discussiontoolsedit sectiontitle(String sectiontitle) {
		this.sectiontitle = sectiontitle;
		return this;
	}

	/**
	 * {{int:apihelp-edit-param-sectiontitle}} Only used when <var>paction</var> is
	 * <var>addtopic</var>.
	 */
	public @Nullable String getSectiontitle() {
		return this.sectiontitle;
	}

	public Discussiontoolsedit summary(String summary) {
		this.summary = summary;
		return this;
	}

	public @Nullable String getSummary() {
		return this.summary;
	}

	public Discussiontoolsedit tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	public Discussiontoolsedit tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Discussiontoolsedit token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	public Discussiontoolsedit useskin(DiscussiontoolseditUseskin useskin) {
		this.useskin = useskin;
		return this;
	}

	public @Nullable DiscussiontoolseditUseskin getUseskin() {
		return this.useskin;
	}

	public Discussiontoolsedit watchlist(String watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	public @Nullable String getWatchlist() {
		return this.watchlist;
	}

	/** Content to post, as wikitext. Cannot be used together with <var>html</var>. */
	public Discussiontoolsedit wikitext(String wikitext) {
		this.wikitext = wikitext;
		return this;
	}

	/** Content to post, as wikitext. Cannot be used together with <var>html</var>. */
	public @Nullable String getWikitext() {
		return this.wikitext;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Discussiontoolsedit(");
		{
			var __value_allownosectiontitle = allownosectiontitle;
			if (__value_allownosectiontitle != null) {
				sb.append("allownosectiontitle")
						.append("=")
						.append(__value_allownosectiontitle.toString());
				sb.append(", ");
			}
		}
		{
			var __value_captchaid = captchaid;
			if (__value_captchaid != null) {
				sb.append("captchaid").append("=").append(__value_captchaid);
				sb.append(", ");
			}
		}
		{
			var __value_captchaword = captchaword;
			if (__value_captchaword != null) {
				sb.append("captchaword").append("=").append(__value_captchaword);
				sb.append(", ");
			}
		}
		{
			var __value_checkuserclienthints = checkuserclienthints;
			if (__value_checkuserclienthints != null) {
				sb.append("checkuserclienthints").append("=").append(__value_checkuserclienthints);
				sb.append(", ");
			}
		}
		{
			var __value_commentid = commentid;
			if (__value_commentid != null) {
				sb.append("commentid").append("=").append(__value_commentid);
				sb.append(", ");
			}
		}
		{
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				sb.append("commentname").append("=").append(__value_commentname);
				sb.append(", ");
			}
		}
		{
			var __value_formtoken = formtoken;
			if (__value_formtoken != null) {
				sb.append("formtoken").append("=").append(__value_formtoken);
				sb.append(", ");
			}
		}
		{
			var __value_html = html;
			if (__value_html != null) {
				sb.append("html").append("=").append(__value_html);
				sb.append(", ");
			}
		}
		{
			var __value_mobileformat = mobileformat;
			if (__value_mobileformat != null) {
				sb.append("mobileformat").append("=").append(__value_mobileformat.toString());
				sb.append(", ");
			}
		}
		{
			var __value_nocontent = nocontent;
			if (__value_nocontent != null) {
				sb.append("nocontent").append("=").append(__value_nocontent);
				sb.append(", ");
			}
		}
		{
			var __value_paction = paction;
			if (__value_paction != null) {
				sb.append("paction").append("=").append(__value_paction.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("page").append("=").append(__value_page);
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
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				sb.append("sectiontitle").append("=").append(__value_sectiontitle);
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
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_useskin = useskin;
			if (__value_useskin != null) {
				sb.append("useskin").append("=").append(__value_useskin.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				sb.append("watchlist").append("=").append(__value_watchlist);
				sb.append(", ");
			}
		}
		{
			var __value_wikitext = wikitext;
			if (__value_wikitext != null) {
				sb.append("wikitext").append("=").append(__value_wikitext);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_allownosectiontitle = allownosectiontitle;
			if (__value_allownosectiontitle != null) {
				ctx.addParameter("allownosectiontitle", __value_allownosectiontitle.toString());
			}
		}
		{
			var __value_captchaid = captchaid;
			if (__value_captchaid != null) {
				ctx.addParameter("captchaid", __value_captchaid);
			}
		}
		{
			var __value_captchaword = captchaword;
			if (__value_captchaword != null) {
				ctx.addParameter("captchaword", __value_captchaword);
			}
		}
		{
			var __value_checkuserclienthints = checkuserclienthints;
			if (__value_checkuserclienthints != null) {
				ctx.addParameter("checkuserclienthints", __value_checkuserclienthints);
			}
		}
		{
			var __value_commentid = commentid;
			if (__value_commentid != null) {
				ctx.addParameter("commentid", __value_commentid);
			}
		}
		{
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				ctx.addParameter("commentname", __value_commentname);
			}
		}
		{
			var __value_formtoken = formtoken;
			if (__value_formtoken != null) {
				ctx.addParameter("formtoken", __value_formtoken);
			}
		}
		{
			var __value_html = html;
			if (__value_html != null) {
				ctx.addParameter("html", __value_html);
			}
		}
		{
			var __value_mobileformat = mobileformat;
			if (__value_mobileformat != null) {
				ctx.addParameter("mobileformat", __value_mobileformat.toString());
			}
		}
		{
			var __value_nocontent = nocontent;
			if (__value_nocontent != null) {
				ctx.addParameter("nocontent", __value_nocontent);
			}
		}
		{
			var __value_paction = paction;
			if (__value_paction != null) {
				ctx.addParameter("paction", __value_paction.getJsonValue());
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("page", __value_page);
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
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				ctx.addParameter("sectiontitle", __value_sectiontitle);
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
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_useskin = useskin;
			if (__value_useskin != null) {
				var __supported = __value_useskin.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("useskin", __supported);
				ctx.addParameter("useskin", __value_useskin.getJsonValue());
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				ctx.addParameter("watchlist", __value_watchlist);
			}
		}
		{
			var __value_wikitext = wikitext;
			if (__value_wikitext != null) {
				ctx.addParameter("wikitext", __value_wikitext);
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
			c.accept(Discussiontoolsedit.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discussiontoolsedit.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

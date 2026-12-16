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
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.action.responses.EditResponse;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.EditContentformat;
import online.hegner.mwapigen.wikipedia.action.parameters.EditContentmodel;
import online.hegner.mwapigen.wikipedia.action.parameters.EditDiscussiontoolsautosubscribe;
import online.hegner.mwapigen.wikipedia.action.parameters.EditWatchlist;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Create and edit pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Edit">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Edit</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiEditPage.php">includes/Api/ApiEditPage.php</a>
 */
public class Edit implements Module, TokenModule, MainActionModule, ResponseAction<EditResponse> {
	/**
	 * @param title Title of the page to edit. Cannot be used together with <var>pageid</var>.
	 */
	public static Edit create(@NonNull ContainsPageRef title) {
		return new Edit(title);
	}

	private Edit(@NonNull ContainsPageRef title) {
		this.title = title;
	}

	private @Nullable String appendtext;
	private @Nullable Boolean articleguidance;
	private @Nullable Long baserevid;
	private @Nullable Instant basetimestamp;
	private @Nullable Boolean bot;
	private @Nullable String captchaid;
	private @Nullable String captchaword;
	private @Nullable String checkuserclienthints;
	private @Nullable EditContentformat contentformat;
	private @Nullable EditContentmodel contentmodel;
	private @Nullable Boolean createonly;
	private @Nullable EditDiscussiontoolsautosubscribe discussiontoolsautosubscribe;
	private @Nullable String editorinterface;
	private @Nullable String md5;
	private @Nullable Boolean minor;
	private @Nullable Boolean nocreate;
	private @Nullable Boolean notminor;
	private @Nullable String prependtext;
	private @Nullable Boolean recreate;
	private @Nullable Boolean redirect;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable String section;
	private @Nullable String sectiontitle;
	private @Nullable Instant starttimestamp;
	private @Nullable String summary;
	private @Nullable List<String> tags;
	private @Nullable String text;
	private @Nullable String token;
	private @Nullable Long undo;
	private @Nullable Long undoafter;
	private @Nullable EditWatchlist watchlist;
	private @Nullable Instant watchlistexpiry;
	private @Nullable Boolean wgConfirmEditForceShowCaptcha;
	private ContainsPageRef title;

	/**
	 * Add this text to the end of the page or section. Overrides text. Use section=new to append a
	 * new section, rather than this parameter.
	 */
	public Edit appendtext(String appendtext) {
		this.appendtext = appendtext;
		return this;
	}

	/**
	 * Add this text to the end of the page or section. Overrides text. Use section=new to append a
	 * new section, rather than this parameter.
	 */
	public @Nullable String getAppendtext() {
		return this.appendtext;
	}

	/**
	 * Record that this edit was made through <kbd>[[Special:NewArticle|Article guidance]]</kbd>, so
	 * it can be tagged accordingly.
	 */
	public Edit articleguidance(Boolean articleguidance) {
		this.articleguidance = articleguidance;
		return this;
	}

	/**
	 * Record that this edit was made through <kbd>[[Special:NewArticle|Article guidance]]</kbd>, so
	 * it can be tagged accordingly.
	 */
	public @Nullable Boolean getArticleguidance() {
		return this.articleguidance;
	}

	/**
	 * ID of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions]]. Self-conflicts cause the
	 * edit to fail unless basetimestamp is set.
	 */
	public Edit baserevid(Long baserevid) {
		this.baserevid = baserevid;
		return this;
	}

	/**
	 * ID of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions]]. Self-conflicts cause the
	 * edit to fail unless basetimestamp is set.
	 */
	public @Nullable Long getBaserevid() {
		return this.baserevid;
	}

	/**
	 * Timestamp of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions&rvprop=timestamp]].
	 * Self-conflicts are ignored.
	 */
	public Edit basetimestamp(Instant basetimestamp) {
		this.basetimestamp = basetimestamp;
		return this;
	}

	/**
	 * Timestamp of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions&rvprop=timestamp]].
	 * Self-conflicts are ignored.
	 */
	public @Nullable Instant getBasetimestamp() {
		return this.basetimestamp;
	}

	/** Mark this edit as a bot edit. */
	public Edit bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/** Mark this edit as a bot edit. */
	public @Nullable Boolean getBot() {
		return this.bot;
	}

	public Edit captchaid(String captchaid) {
		this.captchaid = captchaid;
		return this;
	}

	public @Nullable String getCaptchaid() {
		return this.captchaid;
	}

	public Edit captchaword(String captchaword) {
		this.captchaword = captchaword;
		return this;
	}

	public @Nullable String getCaptchaword() {
		return this.captchaword;
	}

	public Edit checkuserclienthints(String checkuserclienthints) {
		this.checkuserclienthints = checkuserclienthints;
		return this;
	}

	public @Nullable String getCheckuserclienthints() {
		return this.checkuserclienthints;
	}

	/** Content serialization format used for the input text. */
	public Edit contentformat(EditContentformat contentformat) {
		this.contentformat = contentformat;
		return this;
	}

	/** Content serialization format used for the input text. */
	public @Nullable EditContentformat getContentformat() {
		return this.contentformat;
	}

	/** Content model of the new content. */
	public Edit contentmodel(EditContentmodel contentmodel) {
		this.contentmodel = contentmodel;
		return this;
	}

	/** Content model of the new content. */
	public @Nullable EditContentmodel getContentmodel() {
		return this.contentmodel;
	}

	/** Don't edit the page if it already exists. */
	public Edit createonly(Boolean createonly) {
		this.createonly = createonly;
		return this;
	}

	/** Don't edit the page if it already exists. */
	public @Nullable Boolean getCreateonly() {
		return this.createonly;
	}

	/**
	 * Automatically subscribe the user to any new talk page threads created by the edit. Use 'yes'
	 * or 'no' to override a user's preference (the default).
	 */
	public Edit discussiontoolsautosubscribe(
			EditDiscussiontoolsautosubscribe discussiontoolsautosubscribe) {
		this.discussiontoolsautosubscribe = discussiontoolsautosubscribe;
		return this;
	}

	/**
	 * Automatically subscribe the user to any new talk page threads created by the edit. Use 'yes'
	 * or 'no' to override a user's preference (the default).
	 */
	public @Nullable EditDiscussiontoolsautosubscribe getDiscussiontoolsautosubscribe() {
		return this.discussiontoolsautosubscribe;
	}

	/** Name of the editor interface used (such as MobileFrontend-SourceEditor) */
	public Edit editorinterface(String editorinterface) {
		this.editorinterface = editorinterface;
		return this;
	}

	/** Name of the editor interface used (such as MobileFrontend-SourceEditor) */
	public @Nullable String getEditorinterface() {
		return this.editorinterface;
	}

	/**
	 * The MD5 hash of the text parameter, or the prependtext and appendtext parameters
	 * concatenated. If set, the edit won't be done unless the hash is correct.
	 */
	public Edit md5(String md5) {
		this.md5 = md5;
		return this;
	}

	/**
	 * The MD5 hash of the text parameter, or the prependtext and appendtext parameters
	 * concatenated. If set, the edit won't be done unless the hash is correct.
	 */
	public @Nullable String getMd5() {
		return this.md5;
	}

	/** Mark this edit as a minor edit. */
	public Edit minor(Boolean minor) {
		this.minor = minor;
		return this;
	}

	/** Mark this edit as a minor edit. */
	public @Nullable Boolean getMinor() {
		return this.minor;
	}

	/** Throw an error if the page doesn't exist. */
	public Edit nocreate(Boolean nocreate) {
		this.nocreate = nocreate;
		return this;
	}

	/** Throw an error if the page doesn't exist. */
	public @Nullable Boolean getNocreate() {
		return this.nocreate;
	}

	/**
	 * Do not mark this edit as a minor edit even if the "{{int:tog-minordefault}}" user preference
	 * is set.
	 */
	public Edit notminor(Boolean notminor) {
		this.notminor = notminor;
		return this;
	}

	/**
	 * Do not mark this edit as a minor edit even if the "{{int:tog-minordefault}}" user preference
	 * is set.
	 */
	public @Nullable Boolean getNotminor() {
		return this.notminor;
	}

	/** Add this text to the beginning of the page or section. Overrides text. */
	public Edit prependtext(String prependtext) {
		this.prependtext = prependtext;
		return this;
	}

	/** Add this text to the beginning of the page or section. Overrides text. */
	public @Nullable String getPrependtext() {
		return this.prependtext;
	}

	/** Override any errors about the page having been deleted in the meantime. */
	public Edit recreate(Boolean recreate) {
		this.recreate = recreate;
		return this;
	}

	/** Override any errors about the page having been deleted in the meantime. */
	public @Nullable Boolean getRecreate() {
		return this.recreate;
	}

	/** Automatically resolve redirects. */
	public Edit redirect(Boolean redirect) {
		this.redirect = redirect;
		return this;
	}

	/** Automatically resolve redirects. */
	public @Nullable Boolean getRedirect() {
		return this.redirect;
	}

	/**
	 * Page title. If saving the edit created a temporary account, the API may respond with an URL
	 * that the client should visit to complete logging in. If this parameter is provided, the URL
	 * will redirect to the given page, instead of the page that was edited.
	 */
	public Edit returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	/**
	 * Page title. If saving the edit created a temporary account, the API may respond with an URL
	 * that the client should visit to complete logging in. If this parameter is provided, the URL
	 * will redirect to the given page, instead of the page that was edited.
	 */
	public @Nullable String getReturnto() {
		return this.returnto;
	}

	/**
	 * URL fragment (with leading <kbd>#</kbd>). If saving the edit created a temporary account, the
	 * API may respond with an URL that the client should visit to complete logging in. If this
	 * parameter is provided, the URL will redirect to a page with the given fragment.
	 */
	public Edit returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	/**
	 * URL fragment (with leading <kbd>#</kbd>). If saving the edit created a temporary account, the
	 * API may respond with an URL that the client should visit to complete logging in. If this
	 * parameter is provided, the URL will redirect to a page with the given fragment.
	 */
	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	/**
	 * URL query parameters (with leading <kbd>?</kbd>). If saving the edit created a temporary
	 * account, the API may respond with an URL that the client should visit to complete logging in.
	 * If this parameter is provided, the URL will redirect to a page with the given query
	 * parameters.
	 */
	public Edit returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	/**
	 * URL query parameters (with leading <kbd>?</kbd>). If saving the edit created a temporary
	 * account, the API may respond with an URL that the client should visit to complete logging in.
	 * If this parameter is provided, the URL will redirect to a page with the given query
	 * parameters.
	 */
	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * Section identifier. <kbd>0</kbd> for the top section, <kbd>new</kbd> for a new section. Often
	 * a positive integer, but can also be non-numeric.
	 */
	public Edit section(String section) {
		this.section = section;
		return this;
	}

	/**
	 * Section identifier. <kbd>0</kbd> for the top section, <kbd>new</kbd> for a new section. Often
	 * a positive integer, but can also be non-numeric.
	 */
	public @Nullable String getSection() {
		return this.section;
	}

	/** The title for a new section when using <var>section=new</var>. */
	public Edit sectiontitle(String sectiontitle) {
		this.sectiontitle = sectiontitle;
		return this;
	}

	/** The title for a new section when using <var>section=new</var>. */
	public @Nullable String getSectiontitle() {
		return this.sectiontitle;
	}

	/**
	 * Timestamp when the editing process began, used to detect edit conflicts. An appropriate value
	 * may be obtained using <var>[[Special:ApiHelp/main|curtimestamp]]</var> when beginning the
	 * edit process (e.g. when loading the page content to edit).
	 */
	public Edit starttimestamp(Instant starttimestamp) {
		this.starttimestamp = starttimestamp;
		return this;
	}

	/**
	 * Timestamp when the editing process began, used to detect edit conflicts. An appropriate value
	 * may be obtained using <var>[[Special:ApiHelp/main|curtimestamp]]</var> when beginning the
	 * edit process (e.g. when loading the page content to edit).
	 */
	public @Nullable Instant getStarttimestamp() {
		return this.starttimestamp;
	}

	/**
	 * Edit summary. When this parameter is not provided or empty,
	 * [[mw:Special:MyLanguage/Autosummary|an edit summary may be generated automatically]]. When
	 * using <var>section=new</var> and <var>sectiontitle</var> is not provided, the value of this
	 * parameter is used for the section title instead, and an edit summary is generated
	 * automatically.
	 */
	public Edit summary(String summary) {
		this.summary = summary;
		return this;
	}

	/**
	 * Edit summary. When this parameter is not provided or empty,
	 * [[mw:Special:MyLanguage/Autosummary|an edit summary may be generated automatically]]. When
	 * using <var>section=new</var> and <var>sectiontitle</var> is not provided, the value of this
	 * parameter is used for the section title instead, and an edit summary is generated
	 * automatically.
	 */
	public @Nullable String getSummary() {
		return this.summary;
	}

	/** Change tags to apply to the revision. */
	public Edit tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Edit tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/** Page content. */
	public Edit text(String text) {
		this.text = text;
		return this;
	}

	/** Page content. */
	public @Nullable String getText() {
		return this.text;
	}

	/**
	 * The token should always be sent as the last parameter, or at least after the text parameter.
	 */
	public Edit token(String token) {
		this.token = token;
		return this;
	}

	/**
	 * The token should always be sent as the last parameter, or at least after the text parameter.
	 */
	public @Nullable String getToken() {
		return this.token;
	}

	/** Undo this revision. Overrides text, prependtext and appendtext. */
	public Edit undo(Long undo) {
		this.undo = undo;
		return this;
	}

	/** Undo this revision. Overrides text, prependtext and appendtext. */
	public @Nullable Long getUndo() {
		return this.undo;
	}

	/** Undo all revisions from undo to this one. If not set, just undo one revision. */
	public Edit undoafter(Long undoafter) {
		this.undoafter = undoafter;
		return this;
	}

	/** Undo all revisions from undo to this one. If not set, just undo one revision. */
	public @Nullable Long getUndoafter() {
		return this.undoafter;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Edit watchlist(EditWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public @Nullable EditWatchlist getWatchlist() {
		return this.watchlist;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Edit watchlistexpiry(Instant watchlistexpiry) {
		this.watchlistexpiry = watchlistexpiry;
		return this;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public @Nullable Instant getWatchlistexpiry() {
		return this.watchlistexpiry;
	}

	public Edit wgConfirmEditForceShowCaptcha(Boolean wgConfirmEditForceShowCaptcha) {
		this.wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
		return this;
	}

	public @Nullable Boolean getWgConfirmEditForceShowCaptcha() {
		return this.wgConfirmEditForceShowCaptcha;
	}

	public ContainsPageRef getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<EditResponse> responseType() {
		return EditResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Edit(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_appendtext = appendtext;
			if (__value_appendtext != null) {
				sb.append("appendtext").append("=").append(__value_appendtext);
				sb.append(", ");
			}
		}
		{
			var __value_articleguidance = articleguidance;
			if (__value_articleguidance != null) {
				sb.append("articleguidance").append("=").append(__value_articleguidance.toString());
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
			var __value_basetimestamp = basetimestamp;
			if (__value_basetimestamp != null) {
				sb.append("basetimestamp")
						.append("=")
						.append(
								__value_basetimestamp
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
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
			var __value_contentformat = contentformat;
			if (__value_contentformat != null) {
				sb.append("contentformat").append("=").append(__value_contentformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				sb.append("contentmodel").append("=").append(__value_contentmodel.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_createonly = createonly;
			if (__value_createonly != null) {
				sb.append("createonly").append("=").append(__value_createonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_discussiontoolsautosubscribe = discussiontoolsautosubscribe;
			if (__value_discussiontoolsautosubscribe != null) {
				sb.append("discussiontoolsautosubscribe")
						.append("=")
						.append(__value_discussiontoolsautosubscribe.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_editorinterface = editorinterface;
			if (__value_editorinterface != null) {
				sb.append("editorinterface").append("=").append(__value_editorinterface);
				sb.append(", ");
			}
		}
		{
			var __value_md5 = md5;
			if (__value_md5 != null) {
				sb.append("md5").append("=").append(__value_md5);
				sb.append(", ");
			}
		}
		{
			var __value_minor = minor;
			if (__value_minor != null) {
				sb.append("minor").append("=").append(__value_minor.toString());
				sb.append(", ");
			}
		}
		{
			var __value_nocreate = nocreate;
			if (__value_nocreate != null) {
				sb.append("nocreate").append("=").append(__value_nocreate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_notminor = notminor;
			if (__value_notminor != null) {
				sb.append("notminor").append("=").append(__value_notminor.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prependtext = prependtext;
			if (__value_prependtext != null) {
				sb.append("prependtext").append("=").append(__value_prependtext);
				sb.append(", ");
			}
		}
		{
			var __value_recreate = recreate;
			if (__value_recreate != null) {
				sb.append("recreate").append("=").append(__value_recreate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_redirect = redirect;
			if (__value_redirect != null) {
				sb.append("redirect").append("=").append(__value_redirect.toString());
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
			var __value_section = section;
			if (__value_section != null) {
				sb.append("section").append("=").append(__value_section);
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
			var __value_starttimestamp = starttimestamp;
			if (__value_starttimestamp != null) {
				sb.append("starttimestamp")
						.append("=")
						.append(
								__value_starttimestamp
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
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
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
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
			var __value_undo = undo;
			if (__value_undo != null) {
				sb.append("undo").append("=").append(__value_undo.toString());
				sb.append(", ");
			}
		}
		{
			var __value_undoafter = undoafter;
			if (__value_undoafter != null) {
				sb.append("undoafter").append("=").append(__value_undoafter.toString());
				sb.append(", ");
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				sb.append("watchlist").append("=").append(__value_watchlist.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_watchlistexpiry = watchlistexpiry;
			if (__value_watchlistexpiry != null) {
				sb.append("watchlistexpiry")
						.append("=")
						.append(
								__value_watchlistexpiry
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
			if (__value_wgConfirmEditForceShowCaptcha != null) {
				sb.append("wgConfirmEditForceShowCaptcha")
						.append("=")
						.append(__value_wgConfirmEditForceShowCaptcha.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __page_title = title;
			if (__page_title != null) {
				var ref = __page_title.requirePageRef();
				if (ref.hasId()) {
					ctx.addParameter("pageid", ref.getId());
				} else {
					ctx.addParameter("title", __page_title.requirePageTitle().toFullTitle());
				}
			}
		}
		{
			var __value_appendtext = appendtext;
			if (__value_appendtext != null) {
				ctx.addParameter("appendtext", __value_appendtext);
			}
		}
		{
			var __value_articleguidance = articleguidance;
			if (__value_articleguidance != null) {
				ctx.checkSupported("articleguidance", Site.EN, Site.DE, Site.FR);
				ctx.addParameter("articleguidance", __value_articleguidance.toString());
			}
		}
		{
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				ctx.addParameter("baserevid", __value_baserevid.toString());
			}
		}
		{
			var __value_basetimestamp = basetimestamp;
			if (__value_basetimestamp != null) {
				ctx.addParameter(
						"basetimestamp",
						__value_basetimestamp
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				ctx.addParameter("bot", __value_bot.toString());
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
			var __value_contentformat = contentformat;
			if (__value_contentformat != null) {
				var __supported = __value_contentformat.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("contentformat", __supported);
				ctx.addParameter("contentformat", __value_contentformat.getJsonValue());
			}
		}
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				var __supported = __value_contentmodel.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("contentmodel", __supported);
				ctx.addParameter("contentmodel", __value_contentmodel.getJsonValue());
			}
		}
		{
			var __value_createonly = createonly;
			if (__value_createonly != null) {
				ctx.addParameter("createonly", __value_createonly.toString());
			}
		}
		{
			var __value_discussiontoolsautosubscribe = discussiontoolsautosubscribe;
			if (__value_discussiontoolsautosubscribe != null) {
				ctx.addParameter(
						"discussiontoolsautosubscribe",
						__value_discussiontoolsautosubscribe.getJsonValue());
			}
		}
		{
			var __value_editorinterface = editorinterface;
			if (__value_editorinterface != null) {
				ctx.addParameter("editorinterface", __value_editorinterface);
			}
		}
		{
			var __value_md5 = md5;
			if (__value_md5 != null) {
				ctx.addParameter("md5", __value_md5);
			}
		}
		{
			var __value_minor = minor;
			if (__value_minor != null) {
				ctx.addParameter("minor", __value_minor.toString());
			}
		}
		{
			var __value_nocreate = nocreate;
			if (__value_nocreate != null) {
				ctx.addParameter("nocreate", __value_nocreate.toString());
			}
		}
		{
			var __value_notminor = notminor;
			if (__value_notminor != null) {
				ctx.addParameter("notminor", __value_notminor.toString());
			}
		}
		{
			var __value_prependtext = prependtext;
			if (__value_prependtext != null) {
				ctx.addParameter("prependtext", __value_prependtext);
			}
		}
		{
			var __value_recreate = recreate;
			if (__value_recreate != null) {
				ctx.addParameter("recreate", __value_recreate.toString());
			}
		}
		{
			var __value_redirect = redirect;
			if (__value_redirect != null) {
				ctx.addParameter("redirect", __value_redirect.toString());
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
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("section", __value_section);
			}
		}
		{
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				ctx.addParameter("sectiontitle", __value_sectiontitle);
			}
		}
		{
			var __value_starttimestamp = starttimestamp;
			if (__value_starttimestamp != null) {
				ctx.addParameter(
						"starttimestamp",
						__value_starttimestamp
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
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
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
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
			var __value_undo = undo;
			if (__value_undo != null) {
				ctx.addParameter("undo", __value_undo.toString());
			}
		}
		{
			var __value_undoafter = undoafter;
			if (__value_undoafter != null) {
				ctx.addParameter("undoafter", __value_undoafter.toString());
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				ctx.addParameter("watchlist", __value_watchlist.getJsonValue());
			}
		}
		{
			var __value_watchlistexpiry = watchlistexpiry;
			if (__value_watchlistexpiry != null) {
				ctx.addParameter(
						"watchlistexpiry",
						__value_watchlistexpiry
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
			if (__value_wgConfirmEditForceShowCaptcha != null) {
				ctx.addParameter(
						"wgConfirmEditForceShowCaptcha",
						__value_wgConfirmEditForceShowCaptcha.toString());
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
		public void forEachModule(Consumer<Module> c) {
			c.accept(Edit.this);
		}

		@Override
		public <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Edit.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

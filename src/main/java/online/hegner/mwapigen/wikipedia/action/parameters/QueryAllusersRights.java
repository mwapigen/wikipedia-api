package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Only include users with the given rights. Does not include rights granted by implicit or
 * auto-promoted groups like *, user, or autoconfirmed.
 */
@Getter
@RequiredArgsConstructor
public enum QueryAllusersRights {
	ABUSEFILTER_ACCESS_PROTECTED_VARS("abusefilter-access-protected-vars", Site.SET_ALL),
	ABUSEFILTER_BLOCKED_EXTERNAL_DOMAINS_LOG(
			"abusefilter-blocked-external-domains-log", Site.SET_ALL),
	ABUSEFILTER_BYPASS_BLOCKED_EXTERNAL_DOMAINS(
			"abusefilter-bypass-blocked-external-domains", Site.SET_ALL),
	ABUSEFILTER_HIDDEN_LOG("abusefilter-hidden-log", Site.SET_ALL),
	ABUSEFILTER_HIDE_LOG("abusefilter-hide-log", Site.SET_ALL),
	ABUSEFILTER_LOG("abusefilter-log", Site.SET_ALL),
	ABUSEFILTER_LOG_DETAIL("abusefilter-log-detail", Site.SET_ALL),
	ABUSEFILTER_LOG_PRIVATE("abusefilter-log-private", Site.SET_ALL),
	ABUSEFILTER_MODIFY("abusefilter-modify", Site.SET_ALL),
	ABUSEFILTER_MODIFY_BLOCKED_EXTERNAL_DOMAINS(
			"abusefilter-modify-blocked-external-domains", Site.SET_ALL),
	ABUSEFILTER_MODIFY_GLOBAL("abusefilter-modify-global", Site.SET_ALL),
	ABUSEFILTER_MODIFY_RESTRICTED("abusefilter-modify-restricted", Site.SET_ALL),
	ABUSEFILTER_PRIVATEDETAILS("abusefilter-privatedetails", Site.SET_ALL),
	ABUSEFILTER_PRIVATEDETAILS_LOG("abusefilter-privatedetails-log", Site.SET_ALL),
	ABUSEFILTER_PROTECTED_VARS_LOG("abusefilter-protected-vars-log", Site.SET_ALL),
	ABUSEFILTER_REVERT("abusefilter-revert", Site.SET_ALL),
	ABUSEFILTER_VIEW("abusefilter-view", Site.SET_ALL),
	ABUSEFILTER_VIEW_PRIVATE("abusefilter-view-private", Site.SET_ALL),
	ABUSEREVIEW_VANDALISM_ALPHA_TESTER("abusereview-vandalism-alpha-tester", Site.SET_ALL),
	APIHIGHLIMITS("apihighlimits", Site.SET_ALL),
	APPLYCHANGETAGS("applychangetags", Site.SET_ALL),
	/** supported by: EN, DE, FR */
	ARTICLEGUIDANCE_OUTLINE_DRAFT(
			"articleguidance-outline-draft", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	AUTOCONFIRMED("autoconfirmed", Site.SET_ALL),
	AUTOCREATEACCOUNT("autocreateaccount", Site.SET_ALL),
	AUTOPATROL("autopatrol", Site.SET_ALL),
	AUTOREVIEW("autoreview", Site.SET_ALL),
	AUTOREVIEWRESTORE("autoreviewrestore", Site.SET_ALL),
	BADCAPTCHA("badcaptcha", Site.SET_ALL),
	BADOATH("badoath", Site.SET_ALL),
	BADOATH_LONG("badoath-long", Site.SET_ALL),
	/** supported by: META */
	BANNER_PROTECT("banner-protect", java.util.EnumSet.of(Site.META)),
	BIGDELETE("bigdelete", Site.SET_ALL),
	BLOCK("block", Site.SET_ALL),
	BLOCKEMAIL("blockemail", Site.SET_ALL),
	BOT("bot", Site.SET_ALL),
	BROWSEARCHIVE("browsearchive", Site.SET_ALL),
	CAMPAIGNEVENTS_DELETE_REGISTRATION("campaignevents-delete-registration", Site.SET_ALL),
	CAMPAIGNEVENTS_EMAIL_PARTICIPANTS("campaignevents-email-participants", Site.SET_ALL),
	CAMPAIGNEVENTS_ENABLE_REGISTRATION("campaignevents-enable-registration", Site.SET_ALL),
	CAMPAIGNEVENTS_GENERATE_INVITATION_LISTS(
			"campaignevents-generate-invitation-lists", Site.SET_ALL),
	CAMPAIGNEVENTS_ORGANIZE_EVENTS("campaignevents-organize-events", Site.SET_ALL),
	CAMPAIGNEVENTS_PAGES_QUALITY("campaignevents-pages-quality", Site.SET_ALL),
	CAMPAIGNEVENTS_VIEW_PRIVATE_PARTICIPANTS(
			"campaignevents-view-private-participants", Site.SET_ALL),
	CENTRALAUTH_CREATELOCAL("centralauth-createlocal", Site.SET_ALL),
	CENTRALAUTH_LOCK("centralauth-lock", Site.SET_ALL),
	CENTRALAUTH_MERGE("centralauth-merge", Site.SET_ALL),
	CENTRALAUTH_RENAME("centralauth-rename", Site.SET_ALL),
	CENTRALAUTH_SUPPRESS("centralauth-suppress", Site.SET_ALL),
	CENTRALAUTH_UNMERGE("centralauth-unmerge", Site.SET_ALL),
	/** supported by: META */
	CENTRALNOTICE_ADMIN("centralnotice-admin", java.util.EnumSet.of(Site.META)),
	CHANGEEMAIL("changeemail", Site.SET_ALL),
	CHANGETAGS("changetags", Site.SET_ALL),
	CHECKUSER("checkuser", Site.SET_ALL),
	CHECKUSER_LOG("checkuser-log", Site.SET_ALL),
	CHECKUSER_SUGGESTED_INVESTIGATIONS("checkuser-suggested-investigations", Site.SET_ALL),
	CHECKUSER_TEMPORARY_ACCOUNT("checkuser-temporary-account", Site.SET_ALL),
	CHECKUSER_TEMPORARY_ACCOUNT_AUTO_REVEAL(
			"checkuser-temporary-account-auto-reveal", Site.SET_ALL),
	CHECKUSER_TEMPORARY_ACCOUNT_LOG("checkuser-temporary-account-log", Site.SET_ALL),
	CHECKUSER_TEMPORARY_ACCOUNT_NO_PREFERENCE(
			"checkuser-temporary-account-no-preference", Site.SET_ALL),
	CHECKUSER_USERINFO("checkuser-userinfo", Site.SET_ALL),
	COLLECTIONSAVEASCOMMUNITYPAGE("collectionsaveascommunitypage", Site.SET_ALL),
	COLLECTIONSAVEASUSERPAGE("collectionsaveasuserpage", Site.SET_ALL),
	CONFIRMEMAIL("confirmemail", Site.SET_ALL),
	CREATEACCOUNT("createaccount", Site.SET_ALL),
	CREATEPAGE("createpage", Site.SET_ALL),
	/** supported by: EN */
	CREATEPAGEMAINNS("createpagemainns", java.util.EnumSet.of(Site.EN)),
	CREATEPREVIOUSLYRENAMEDACCOUNT("createpreviouslyrenamedaccount", Site.SET_ALL),
	CREATETALK("createtalk", Site.SET_ALL),
	CREATEWITHCONTENTMODEL("createwithcontentmodel", Site.SET_ALL),
	DEFERREDBLOCK("deferredblock", Site.SET_ALL),
	DELETE("delete", Site.SET_ALL),
	DELETE_REDIRECT("delete-redirect", Site.SET_ALL),
	DELETECHANGETAGS("deletechangetags", Site.SET_ALL),
	DELETEDHISTORY("deletedhistory", Site.SET_ALL),
	DELETEDTEXT("deletedtext", Site.SET_ALL),
	DELETELOGENTRY("deletelogentry", Site.SET_ALL),
	DELETEREVISION("deleterevision", Site.SET_ALL),
	DISABLEOATH("disableoath", Site.SET_ALL),
	ECHO_CREATE("echo-create", Site.SET_ALL),
	ECHO_READ_NOTIFICATIONS("echo-read-notifications", Site.SET_ALL),
	EDIT("edit", Site.SET_ALL),
	EDITALLUSERPAGES("editalluserpages", Site.SET_ALL),
	EDITAUTOPATROLPROTECTED("editautopatrolprotected", Site.SET_ALL),
	EDITAUTOREVIEWPROTECTED("editautoreviewprotected", Site.SET_ALL),
	EDITCONTENTMODEL("editcontentmodel", Site.SET_ALL),
	EDITEDITORPROTECTED("editeditorprotected", Site.SET_ALL),
	EDITEXTENDEDSEMIPROTECTED("editextendedsemiprotected", Site.SET_ALL),
	EDITINTERFACE("editinterface", Site.SET_ALL),
	EDITMYOPTIONS("editmyoptions", Site.SET_ALL),
	EDITMYPRIVATEINFO("editmyprivateinfo", Site.SET_ALL),
	EDITMYUSERCSS("editmyusercss", Site.SET_ALL),
	EDITMYUSERJS("editmyuserjs", Site.SET_ALL),
	EDITMYUSERJSON("editmyuserjson", Site.SET_ALL),
	EDITMYUSERJSREDIRECT("editmyuserjsredirect", Site.SET_ALL),
	EDITMYWATCHLIST("editmywatchlist", Site.SET_ALL),
	EDITPATROLPROTECTED("editpatrolprotected", Site.SET_ALL),
	EDITPROTECTED("editprotected", Site.SET_ALL),
	EDITSEMIPROTECTED("editsemiprotected", Site.SET_ALL),
	EDITSITECSS("editsitecss", Site.SET_ALL),
	EDITSITEJS("editsitejs", Site.SET_ALL),
	EDITSITEJSON("editsitejson", Site.SET_ALL),
	EDITTRUSTEDPROTECTED("edittrustedprotected", Site.SET_ALL),
	EDITUSERCSS("editusercss", Site.SET_ALL),
	EDITUSERJS("edituserjs", Site.SET_ALL),
	EDITUSERJSON("edituserjson", Site.SET_ALL),
	EMAILAUTHEMAILS("emailauthemails", Site.SET_ALL),
	ENROLLASMENTOR("enrollasmentor", Site.SET_ALL),
	EXTENDEDCONFIRMED("extendedconfirmed", Site.SET_ALL),
	FLOW_CREATE_BOARD("flow-create-board", Site.SET_ALL),
	FLOW_DELETE("flow-delete", Site.SET_ALL),
	FLOW_EDIT_POST("flow-edit-post", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	FLOW_EDIT_TITLE(
			"flow-edit-title",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	FLOW_HIDE("flow-hide", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	FLOW_LOCK(
			"flow-lock",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	FLOW_SUPPRESS("flow-suppress", Site.SET_ALL),
	GLOBALBLOCK("globalblock", Site.SET_ALL),
	GLOBALBLOCK_EXEMPT("globalblock-exempt", Site.SET_ALL),
	GLOBALBLOCK_LOCAL_STATUS("globalblock-local-status", Site.SET_ALL),
	GLOBALGROUPMEMBERSHIP("globalgroupmembership", Site.SET_ALL),
	GLOBALGROUPPERMISSIONS("globalgrouppermissions", Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_APIQUERYIMAGESUGGESTIONDATA(
			"growthexperiments-apiqueryimagesuggestiondata",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTSUSERIMPACTHANDLER(
			"growthexperimentsuserimpacthandler",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTORDASHBOARDUPDATEDATA(
			"growthmentordashboardupdatedata",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	HIDEUSER("hideuser", Site.SET_ALL),
	IGNORE_RESTRICTED_GROUPS("ignore-restricted-groups", Site.SET_ALL),
	IMPORT("import", Site.SET_ALL),
	IMPORTUPLOAD("importupload", Site.SET_ALL),
	INTERWIKI("interwiki", Site.SET_ALL),
	IPBLOCK_EXEMPT("ipblock-exempt", Site.SET_ALL),
	IPINFO("ipinfo", Site.SET_ALL),
	IPINFO_IP_LOOKUP("ipinfo-ip-lookup", Site.SET_ALL),
	IPINFO_VIEW_ARBITRARY_IP("ipinfo-view-arbitrary-ip", Site.SET_ALL),
	IPINFO_VIEW_BASIC("ipinfo-view-basic", Site.SET_ALL),
	IPINFO_VIEW_FULL("ipinfo-view-full", Site.SET_ALL),
	IPINFO_VIEW_LOG("ipinfo-view-log", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	ITEM_MERGE("item-merge", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	ITEM_REDIRECT("item-redirect", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	ITEM_TERM("item-term", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LINKPURGE("linkpurge", Site.SET_ALL),
	LOGENTRYIMPORT("logentryimport", Site.SET_ALL),
	LOGOUT("logout", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	LQT_MERGE("lqt-merge", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, MWORG */
	LQT_SPLIT("lqt-split", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	MAILPASSWORD("mailpassword", Site.SET_ALL),
	MANAGE_ALL_PUSH_SUBSCRIPTIONS("manage-all-push-subscriptions", Site.SET_ALL),
	/** supported by: META, MWORG */
	MANAGE_WISHLIST("manage-wishlist", java.util.EnumSet.of(Site.META, Site.MWORG)),
	MANAGECHANGETAGS("managechangetags", Site.SET_ALL),
	MANAGEMENTORS("managementors", Site.SET_ALL),
	/** supported by: META, MWORG */
	MANUALLY_EDIT_WISHLIST("manually-edit-wishlist", java.util.EnumSet.of(Site.META, Site.MWORG)),
	MARKBOTEDITS("markbotedits", Site.SET_ALL),
	/** supported by: COMMONS */
	MASS_UPLOAD("mass-upload", java.util.EnumSet.of(Site.COMMONS)),
	MASSMESSAGE("massmessage", Site.SET_ALL),
	/** supported by: COMMONS */
	MEDIAINFO_TERM("mediainfo-term", java.util.EnumSet.of(Site.COMMONS)),
	MERGEHISTORY("mergehistory", Site.SET_ALL),
	MINOREDIT("minoredit", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	MOVE_CATEGORYPAGES("move-categorypages", Site.SET_ALL),
	MOVE_ROOTUSERPAGES("move-rootuserpages", Site.SET_ALL),
	MOVE_SUBPAGES("move-subpages", Site.SET_ALL),
	MOVEFILE("movefile", Site.SET_ALL),
	MOVESTABLE("movestable", Site.SET_ALL),
	MWOAUTHMANAGECONSUMER("mwoauthmanageconsumer", Site.SET_ALL),
	MWOAUTHMANAGEMYGRANTS("mwoauthmanagemygrants", Site.SET_ALL),
	MWOAUTHPROPOSECONSUMER("mwoauthproposeconsumer", Site.SET_ALL),
	MWOAUTHSUPPRESS("mwoauthsuppress", Site.SET_ALL),
	MWOAUTHUPDATEOWNCONSUMER("mwoauthupdateownconsumer", Site.SET_ALL),
	MWOAUTHVIEWPRIVATE("mwoauthviewprivate", Site.SET_ALL),
	MWOAUTHVIEWSUPPRESSED("mwoauthviewsuppressed", Site.SET_ALL),
	/** supported by: MWORG */
	NEWSLETTER("newsletter", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: MWORG */
	NEWSLETTER_ANNOUNCE("newsletter-announce", java.util.EnumSet.of(Site.MWORG)),
	NEWSLETTER_CREATE("newsletter-create", Site.SET_ALL),
	NEWSLETTER_DELETE("newsletter-delete", Site.SET_ALL),
	NEWSLETTER_MANAGE("newsletter-manage", Site.SET_ALL),
	NEWSLETTER_RESTORE("newsletter-restore", Site.SET_ALL),
	NOMINORNEWTALK("nominornewtalk", Site.SET_ALL),
	NORATELIMIT("noratelimit", Site.SET_ALL),
	NUKE("nuke", Site.SET_ALL),
	OATHAUTH_DISABLE_FOR_USER("oathauth-disable-for-user", Site.SET_ALL),
	OATHAUTH_ENABLE("oathauth-enable", Site.SET_ALL),
	OATHAUTH_RECOVER_FOR_USER("oathauth-recover-for-user", Site.SET_ALL),
	OATHAUTH_VERIFY_USER("oathauth-verify-user", Site.SET_ALL),
	OATHAUTH_VIEW_LOG("oathauth-view-log", Site.SET_ALL),
	OVERRIDE_ANTISPOOF("override-antispoof", Site.SET_ALL),
	OVERRIDE_EXPORT_DEPTH("override-export-depth", Site.SET_ALL),
	PAGELANG("pagelang", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION(
			"pagetranslation",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: EN */
	PAGETRIAGE_COPYVIO("pagetriage-copyvio", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_MARK_ACTION("pagetriage-mark-action", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_TAGGING_ACTION("pagetriage-tagging-action", java.util.EnumSet.of(Site.EN)),
	PATROL("patrol", Site.SET_ALL),
	PATROLMARKS("patrolmarks", Site.SET_ALL),
	POST_HCAPTCHA_TOKEN("post-hcaptcha-token", Site.SET_ALL),
	/** supported by: MWORG */
	PRODUNTO_UPDATE("produnto-update", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA */
	PROPERTY_CREATE("property-create", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	PROPERTY_TERM("property-term", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PROTECT("protect", Site.SET_ALL),
	PURGE("purge", Site.SET_ALL),
	READ("read", Site.SET_ALL),
	RECOVER_2FA("recover-2fa", Site.SET_ALL),
	RENAMEUSER("renameuser", Site.SET_ALL),
	RENAMEUSER_GLOBAL("renameuser-global", Site.SET_ALL),
	RENDERFILE("renderfile", Site.SET_ALL),
	RENDERFILE_NONSTANDARD("renderfile-nonstandard", Site.SET_ALL),
	/** supported by: EN */
	REPORTINCIDENT("reportincident", java.util.EnumSet.of(Site.EN)),
	REUPLOAD("reupload", Site.SET_ALL),
	REUPLOAD_OWN("reupload-own", Site.SET_ALL),
	REUPLOAD_SHARED("reupload-shared", Site.SET_ALL),
	REVIEW("review", Site.SET_ALL),
	ROLLBACK("rollback", Site.SET_ALL),
	SBOVERRIDE("sboverride", Site.SET_ALL),
	SECUREPOLL_CREATE_POLL("securepoll-create-poll", Site.SET_ALL),
	SECUREPOLL_EDIT_POLL("securepoll-edit-poll", Site.SET_ALL),
	SECUREPOLL_VIEW_VOTER_PII("securepoll-view-voter-pii", Site.SET_ALL),
	SENDEMAIL("sendemail", Site.SET_ALL),
	SETMENTOR("setmentor", Site.SET_ALL),
	SITEADMIN("siteadmin", Site.SET_ALL),
	SKIPCAPTCHA("skipcaptcha", Site.SET_ALL),
	SPAMBLACKLISTLOG("spamblacklistlog", Site.SET_ALL),
	STABLESETTINGS("stablesettings", Site.SET_ALL),
	STASHBASEHTML("stashbasehtml", Site.SET_ALL),
	STASHEDIT("stashedit", Site.SET_ALL),
	SUPPRESSIONLOG("suppressionlog", Site.SET_ALL),
	SUPPRESSREDIRECT("suppressredirect", Site.SET_ALL),
	SUPPRESSREVISION("suppressrevision", Site.SET_ALL),
	TBOVERRIDE("tboverride", Site.SET_ALL),
	TBOVERRIDE_ACCOUNT("tboverride-account", Site.SET_ALL),
	TEMPLATEEDITOR("templateeditor", Site.SET_ALL),
	THANKS_NOTIFICATION("thanks-notification", Site.SET_ALL),
	TITLEBLACKLISTLOG("titleblacklistlog", Site.SET_ALL),
	TORUNBLOCKED("torunblocked", Site.SET_ALL),
	TRANSCODE_RESET("transcode-reset", Site.SET_ALL),
	TRANSCODE_STATUS("transcode-status", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE(
			"translate", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_EMPTY_CATEGORY(
			"translate-empty-category",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_GROUPREVIEW(
			"translate-groupreview",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_IMPORT(
			"translate-import",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_MANAGE(
			"translate-manage",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_MESSAGEREVIEW(
			"translate-messagereview",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UNBLOCKSELF("unblockself", Site.SET_ALL),
	UNDELETE("undelete", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	UNFUZZY("unfuzzy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UNREVIEWEDPAGES("unreviewedpages", Site.SET_ALL),
	UNWATCHEDPAGES("unwatchedpages", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL),
	UPLOAD_BY_URL("upload_by_url", Site.SET_ALL),
	/** supported by: COMMONS */
	UPWIZCAMPAIGNS("upwizcampaigns", java.util.EnumSet.of(Site.COMMONS)),
	URLSHORTCODE("urlshortcode", Site.SET_ALL),
	URLSHORTENER_CREATE_URL("urlshortener-create-url", Site.SET_ALL),
	URLSHORTENER_MANAGE_URL("urlshortener-manage-url", Site.SET_ALL),
	URLSHORTENER_VIEW_LOG("urlshortener-view-log", Site.SET_ALL),
	USERRIGHTS("userrights", Site.SET_ALL),
	USERRIGHTS_INTERWIKI("userrights-interwiki", Site.SET_ALL),
	USERRIGHTS_LIMITED("userrights-limited", Site.SET_ALL),
	VALIDATE("validate", Site.SET_ALL),
	VERIFY_2FA("verify-2fa", Site.SET_ALL),
	VIEWDELETEDFILE("viewdeletedfile", Site.SET_ALL),
	VIEWMYPRIVATEINFO("viewmyprivateinfo", Site.SET_ALL),
	VIEWMYWATCHLIST("viewmywatchlist", Site.SET_ALL),
	VIEWSUPPRESSED("viewsuppressed", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	WBQC_CHECK_CONSTRAINTS(
			"wbqc-check-constraints", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBQC_CHECK_CONSTRAINTS_UNCACHED(
			"wbqc-check-constraints-uncached", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIBASE_IDGENERATOR("wikibase-idgenerator", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKILAMBDA_ABSTRACT_OPTIN("wikilambda-abstract-optin", Site.SET_ALL),
	WIKIMEDIAEVENTS_HCAPTCHA_DIFF_LOGGING("wikimediaevents-hcaptcha-diff-logging", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllusersRights> set = EnumSet.noneOf(QueryAllusersRights.class);

		public QueryAllusersRights[] build() {
			return set.toArray(QueryAllusersRights[]::new);
		}

		public Builder ABUSEFILTER_ACCESS_PROTECTED_VARS() {
			set.add(ABUSEFILTER_ACCESS_PROTECTED_VARS);
			return this;
		}

		public Builder ABUSEFILTER_BLOCKED_EXTERNAL_DOMAINS_LOG() {
			set.add(ABUSEFILTER_BLOCKED_EXTERNAL_DOMAINS_LOG);
			return this;
		}

		public Builder ABUSEFILTER_BYPASS_BLOCKED_EXTERNAL_DOMAINS() {
			set.add(ABUSEFILTER_BYPASS_BLOCKED_EXTERNAL_DOMAINS);
			return this;
		}

		public Builder ABUSEFILTER_HIDDEN_LOG() {
			set.add(ABUSEFILTER_HIDDEN_LOG);
			return this;
		}

		public Builder ABUSEFILTER_HIDE_LOG() {
			set.add(ABUSEFILTER_HIDE_LOG);
			return this;
		}

		public Builder ABUSEFILTER_LOG() {
			set.add(ABUSEFILTER_LOG);
			return this;
		}

		public Builder ABUSEFILTER_LOG_DETAIL() {
			set.add(ABUSEFILTER_LOG_DETAIL);
			return this;
		}

		public Builder ABUSEFILTER_LOG_PRIVATE() {
			set.add(ABUSEFILTER_LOG_PRIVATE);
			return this;
		}

		public Builder ABUSEFILTER_MODIFY() {
			set.add(ABUSEFILTER_MODIFY);
			return this;
		}

		public Builder ABUSEFILTER_MODIFY_BLOCKED_EXTERNAL_DOMAINS() {
			set.add(ABUSEFILTER_MODIFY_BLOCKED_EXTERNAL_DOMAINS);
			return this;
		}

		public Builder ABUSEFILTER_MODIFY_GLOBAL() {
			set.add(ABUSEFILTER_MODIFY_GLOBAL);
			return this;
		}

		public Builder ABUSEFILTER_MODIFY_RESTRICTED() {
			set.add(ABUSEFILTER_MODIFY_RESTRICTED);
			return this;
		}

		public Builder ABUSEFILTER_PRIVATEDETAILS() {
			set.add(ABUSEFILTER_PRIVATEDETAILS);
			return this;
		}

		public Builder ABUSEFILTER_PRIVATEDETAILS_LOG() {
			set.add(ABUSEFILTER_PRIVATEDETAILS_LOG);
			return this;
		}

		public Builder ABUSEFILTER_PROTECTED_VARS_LOG() {
			set.add(ABUSEFILTER_PROTECTED_VARS_LOG);
			return this;
		}

		public Builder ABUSEFILTER_REVERT() {
			set.add(ABUSEFILTER_REVERT);
			return this;
		}

		public Builder ABUSEFILTER_VIEW() {
			set.add(ABUSEFILTER_VIEW);
			return this;
		}

		public Builder ABUSEFILTER_VIEW_PRIVATE() {
			set.add(ABUSEFILTER_VIEW_PRIVATE);
			return this;
		}

		public Builder ABUSEREVIEW_VANDALISM_ALPHA_TESTER() {
			set.add(ABUSEREVIEW_VANDALISM_ALPHA_TESTER);
			return this;
		}

		public Builder APIHIGHLIMITS() {
			set.add(APIHIGHLIMITS);
			return this;
		}

		public Builder APPLYCHANGETAGS() {
			set.add(APPLYCHANGETAGS);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder ARTICLEGUIDANCE_OUTLINE_DRAFT() {
			set.add(ARTICLEGUIDANCE_OUTLINE_DRAFT);
			return this;
		}

		public Builder AUTOCONFIRMED() {
			set.add(AUTOCONFIRMED);
			return this;
		}

		public Builder AUTOCREATEACCOUNT() {
			set.add(AUTOCREATEACCOUNT);
			return this;
		}

		public Builder AUTOPATROL() {
			set.add(AUTOPATROL);
			return this;
		}

		public Builder AUTOREVIEW() {
			set.add(AUTOREVIEW);
			return this;
		}

		public Builder AUTOREVIEWRESTORE() {
			set.add(AUTOREVIEWRESTORE);
			return this;
		}

		public Builder BADCAPTCHA() {
			set.add(BADCAPTCHA);
			return this;
		}

		public Builder BADOATH() {
			set.add(BADOATH);
			return this;
		}

		public Builder BADOATH_LONG() {
			set.add(BADOATH_LONG);
			return this;
		}

		/** supported by: META */
		public Builder BANNER_PROTECT() {
			set.add(BANNER_PROTECT);
			return this;
		}

		public Builder BIGDELETE() {
			set.add(BIGDELETE);
			return this;
		}

		public Builder BLOCK() {
			set.add(BLOCK);
			return this;
		}

		public Builder BLOCKEMAIL() {
			set.add(BLOCKEMAIL);
			return this;
		}

		public Builder BOT() {
			set.add(BOT);
			return this;
		}

		public Builder BROWSEARCHIVE() {
			set.add(BROWSEARCHIVE);
			return this;
		}

		public Builder CAMPAIGNEVENTS_DELETE_REGISTRATION() {
			set.add(CAMPAIGNEVENTS_DELETE_REGISTRATION);
			return this;
		}

		public Builder CAMPAIGNEVENTS_EMAIL_PARTICIPANTS() {
			set.add(CAMPAIGNEVENTS_EMAIL_PARTICIPANTS);
			return this;
		}

		public Builder CAMPAIGNEVENTS_ENABLE_REGISTRATION() {
			set.add(CAMPAIGNEVENTS_ENABLE_REGISTRATION);
			return this;
		}

		public Builder CAMPAIGNEVENTS_GENERATE_INVITATION_LISTS() {
			set.add(CAMPAIGNEVENTS_GENERATE_INVITATION_LISTS);
			return this;
		}

		public Builder CAMPAIGNEVENTS_ORGANIZE_EVENTS() {
			set.add(CAMPAIGNEVENTS_ORGANIZE_EVENTS);
			return this;
		}

		public Builder CAMPAIGNEVENTS_PAGES_QUALITY() {
			set.add(CAMPAIGNEVENTS_PAGES_QUALITY);
			return this;
		}

		public Builder CAMPAIGNEVENTS_VIEW_PRIVATE_PARTICIPANTS() {
			set.add(CAMPAIGNEVENTS_VIEW_PRIVATE_PARTICIPANTS);
			return this;
		}

		public Builder CENTRALAUTH_CREATELOCAL() {
			set.add(CENTRALAUTH_CREATELOCAL);
			return this;
		}

		public Builder CENTRALAUTH_LOCK() {
			set.add(CENTRALAUTH_LOCK);
			return this;
		}

		public Builder CENTRALAUTH_MERGE() {
			set.add(CENTRALAUTH_MERGE);
			return this;
		}

		public Builder CENTRALAUTH_RENAME() {
			set.add(CENTRALAUTH_RENAME);
			return this;
		}

		public Builder CENTRALAUTH_SUPPRESS() {
			set.add(CENTRALAUTH_SUPPRESS);
			return this;
		}

		public Builder CENTRALAUTH_UNMERGE() {
			set.add(CENTRALAUTH_UNMERGE);
			return this;
		}

		/** supported by: META */
		public Builder CENTRALNOTICE_ADMIN() {
			set.add(CENTRALNOTICE_ADMIN);
			return this;
		}

		public Builder CHANGEEMAIL() {
			set.add(CHANGEEMAIL);
			return this;
		}

		public Builder CHANGETAGS() {
			set.add(CHANGETAGS);
			return this;
		}

		public Builder CHECKUSER() {
			set.add(CHECKUSER);
			return this;
		}

		public Builder CHECKUSER_LOG() {
			set.add(CHECKUSER_LOG);
			return this;
		}

		public Builder CHECKUSER_SUGGESTED_INVESTIGATIONS() {
			set.add(CHECKUSER_SUGGESTED_INVESTIGATIONS);
			return this;
		}

		public Builder CHECKUSER_TEMPORARY_ACCOUNT() {
			set.add(CHECKUSER_TEMPORARY_ACCOUNT);
			return this;
		}

		public Builder CHECKUSER_TEMPORARY_ACCOUNT_AUTO_REVEAL() {
			set.add(CHECKUSER_TEMPORARY_ACCOUNT_AUTO_REVEAL);
			return this;
		}

		public Builder CHECKUSER_TEMPORARY_ACCOUNT_LOG() {
			set.add(CHECKUSER_TEMPORARY_ACCOUNT_LOG);
			return this;
		}

		public Builder CHECKUSER_TEMPORARY_ACCOUNT_NO_PREFERENCE() {
			set.add(CHECKUSER_TEMPORARY_ACCOUNT_NO_PREFERENCE);
			return this;
		}

		public Builder CHECKUSER_USERINFO() {
			set.add(CHECKUSER_USERINFO);
			return this;
		}

		public Builder COLLECTIONSAVEASCOMMUNITYPAGE() {
			set.add(COLLECTIONSAVEASCOMMUNITYPAGE);
			return this;
		}

		public Builder COLLECTIONSAVEASUSERPAGE() {
			set.add(COLLECTIONSAVEASUSERPAGE);
			return this;
		}

		public Builder CONFIRMEMAIL() {
			set.add(CONFIRMEMAIL);
			return this;
		}

		public Builder CREATEACCOUNT() {
			set.add(CREATEACCOUNT);
			return this;
		}

		public Builder CREATEPAGE() {
			set.add(CREATEPAGE);
			return this;
		}

		/** supported by: EN */
		public Builder CREATEPAGEMAINNS() {
			set.add(CREATEPAGEMAINNS);
			return this;
		}

		public Builder CREATEPREVIOUSLYRENAMEDACCOUNT() {
			set.add(CREATEPREVIOUSLYRENAMEDACCOUNT);
			return this;
		}

		public Builder CREATETALK() {
			set.add(CREATETALK);
			return this;
		}

		public Builder CREATEWITHCONTENTMODEL() {
			set.add(CREATEWITHCONTENTMODEL);
			return this;
		}

		public Builder DEFERREDBLOCK() {
			set.add(DEFERREDBLOCK);
			return this;
		}

		public Builder DELETE() {
			set.add(DELETE);
			return this;
		}

		public Builder DELETE_REDIRECT() {
			set.add(DELETE_REDIRECT);
			return this;
		}

		public Builder DELETECHANGETAGS() {
			set.add(DELETECHANGETAGS);
			return this;
		}

		public Builder DELETEDHISTORY() {
			set.add(DELETEDHISTORY);
			return this;
		}

		public Builder DELETEDTEXT() {
			set.add(DELETEDTEXT);
			return this;
		}

		public Builder DELETELOGENTRY() {
			set.add(DELETELOGENTRY);
			return this;
		}

		public Builder DELETEREVISION() {
			set.add(DELETEREVISION);
			return this;
		}

		public Builder DISABLEOATH() {
			set.add(DISABLEOATH);
			return this;
		}

		public Builder ECHO_CREATE() {
			set.add(ECHO_CREATE);
			return this;
		}

		public Builder ECHO_READ_NOTIFICATIONS() {
			set.add(ECHO_READ_NOTIFICATIONS);
			return this;
		}

		public Builder EDIT() {
			set.add(EDIT);
			return this;
		}

		public Builder EDITALLUSERPAGES() {
			set.add(EDITALLUSERPAGES);
			return this;
		}

		public Builder EDITAUTOPATROLPROTECTED() {
			set.add(EDITAUTOPATROLPROTECTED);
			return this;
		}

		public Builder EDITAUTOREVIEWPROTECTED() {
			set.add(EDITAUTOREVIEWPROTECTED);
			return this;
		}

		public Builder EDITCONTENTMODEL() {
			set.add(EDITCONTENTMODEL);
			return this;
		}

		public Builder EDITEDITORPROTECTED() {
			set.add(EDITEDITORPROTECTED);
			return this;
		}

		public Builder EDITEXTENDEDSEMIPROTECTED() {
			set.add(EDITEXTENDEDSEMIPROTECTED);
			return this;
		}

		public Builder EDITINTERFACE() {
			set.add(EDITINTERFACE);
			return this;
		}

		public Builder EDITMYOPTIONS() {
			set.add(EDITMYOPTIONS);
			return this;
		}

		public Builder EDITMYPRIVATEINFO() {
			set.add(EDITMYPRIVATEINFO);
			return this;
		}

		public Builder EDITMYUSERCSS() {
			set.add(EDITMYUSERCSS);
			return this;
		}

		public Builder EDITMYUSERJS() {
			set.add(EDITMYUSERJS);
			return this;
		}

		public Builder EDITMYUSERJSON() {
			set.add(EDITMYUSERJSON);
			return this;
		}

		public Builder EDITMYUSERJSREDIRECT() {
			set.add(EDITMYUSERJSREDIRECT);
			return this;
		}

		public Builder EDITMYWATCHLIST() {
			set.add(EDITMYWATCHLIST);
			return this;
		}

		public Builder EDITPATROLPROTECTED() {
			set.add(EDITPATROLPROTECTED);
			return this;
		}

		public Builder EDITPROTECTED() {
			set.add(EDITPROTECTED);
			return this;
		}

		public Builder EDITSEMIPROTECTED() {
			set.add(EDITSEMIPROTECTED);
			return this;
		}

		public Builder EDITSITECSS() {
			set.add(EDITSITECSS);
			return this;
		}

		public Builder EDITSITEJS() {
			set.add(EDITSITEJS);
			return this;
		}

		public Builder EDITSITEJSON() {
			set.add(EDITSITEJSON);
			return this;
		}

		public Builder EDITTRUSTEDPROTECTED() {
			set.add(EDITTRUSTEDPROTECTED);
			return this;
		}

		public Builder EDITUSERCSS() {
			set.add(EDITUSERCSS);
			return this;
		}

		public Builder EDITUSERJS() {
			set.add(EDITUSERJS);
			return this;
		}

		public Builder EDITUSERJSON() {
			set.add(EDITUSERJSON);
			return this;
		}

		public Builder EMAILAUTHEMAILS() {
			set.add(EMAILAUTHEMAILS);
			return this;
		}

		public Builder ENROLLASMENTOR() {
			set.add(ENROLLASMENTOR);
			return this;
		}

		public Builder EXTENDEDCONFIRMED() {
			set.add(EXTENDEDCONFIRMED);
			return this;
		}

		public Builder FLOW_CREATE_BOARD() {
			set.add(FLOW_CREATE_BOARD);
			return this;
		}

		public Builder FLOW_DELETE() {
			set.add(FLOW_DELETE);
			return this;
		}

		public Builder FLOW_EDIT_POST() {
			set.add(FLOW_EDIT_POST);
			return this;
		}

		/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
		public Builder FLOW_EDIT_TITLE() {
			set.add(FLOW_EDIT_TITLE);
			return this;
		}

		public Builder FLOW_HIDE() {
			set.add(FLOW_HIDE);
			return this;
		}

		/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
		public Builder FLOW_LOCK() {
			set.add(FLOW_LOCK);
			return this;
		}

		public Builder FLOW_SUPPRESS() {
			set.add(FLOW_SUPPRESS);
			return this;
		}

		public Builder GLOBALBLOCK() {
			set.add(GLOBALBLOCK);
			return this;
		}

		public Builder GLOBALBLOCK_EXEMPT() {
			set.add(GLOBALBLOCK_EXEMPT);
			return this;
		}

		public Builder GLOBALBLOCK_LOCAL_STATUS() {
			set.add(GLOBALBLOCK_LOCAL_STATUS);
			return this;
		}

		public Builder GLOBALGROUPMEMBERSHIP() {
			set.add(GLOBALGROUPMEMBERSHIP);
			return this;
		}

		public Builder GLOBALGROUPPERMISSIONS() {
			set.add(GLOBALGROUPPERMISSIONS);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHEXPERIMENTS_APIQUERYIMAGESUGGESTIONDATA() {
			set.add(GROWTHEXPERIMENTS_APIQUERYIMAGESUGGESTIONDATA);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHEXPERIMENTSUSERIMPACTHANDLER() {
			set.add(GROWTHEXPERIMENTSUSERIMPACTHANDLER);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder GROWTHMENTORDASHBOARDUPDATEDATA() {
			set.add(GROWTHMENTORDASHBOARDUPDATEDATA);
			return this;
		}

		public Builder HIDEUSER() {
			set.add(HIDEUSER);
			return this;
		}

		public Builder IGNORE_RESTRICTED_GROUPS() {
			set.add(IGNORE_RESTRICTED_GROUPS);
			return this;
		}

		public Builder IMPORT() {
			set.add(IMPORT);
			return this;
		}

		public Builder IMPORTUPLOAD() {
			set.add(IMPORTUPLOAD);
			return this;
		}

		public Builder INTERWIKI() {
			set.add(INTERWIKI);
			return this;
		}

		public Builder IPBLOCK_EXEMPT() {
			set.add(IPBLOCK_EXEMPT);
			return this;
		}

		public Builder IPINFO() {
			set.add(IPINFO);
			return this;
		}

		public Builder IPINFO_IP_LOOKUP() {
			set.add(IPINFO_IP_LOOKUP);
			return this;
		}

		public Builder IPINFO_VIEW_ARBITRARY_IP() {
			set.add(IPINFO_VIEW_ARBITRARY_IP);
			return this;
		}

		public Builder IPINFO_VIEW_BASIC() {
			set.add(IPINFO_VIEW_BASIC);
			return this;
		}

		public Builder IPINFO_VIEW_FULL() {
			set.add(IPINFO_VIEW_FULL);
			return this;
		}

		public Builder IPINFO_VIEW_LOG() {
			set.add(IPINFO_VIEW_LOG);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder ITEM_MERGE() {
			set.add(ITEM_MERGE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder ITEM_REDIRECT() {
			set.add(ITEM_REDIRECT);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder ITEM_TERM() {
			set.add(ITEM_TERM);
			return this;
		}

		public Builder LINKPURGE() {
			set.add(LINKPURGE);
			return this;
		}

		public Builder LOGENTRYIMPORT() {
			set.add(LOGENTRYIMPORT);
			return this;
		}

		public Builder LOGOUT() {
			set.add(LOGOUT);
			return this;
		}

		/** supported by: EN_WIKTIONARY, MWORG */
		public Builder LQT_MERGE() {
			set.add(LQT_MERGE);
			return this;
		}

		/** supported by: EN_WIKTIONARY, MWORG */
		public Builder LQT_SPLIT() {
			set.add(LQT_SPLIT);
			return this;
		}

		public Builder MAILPASSWORD() {
			set.add(MAILPASSWORD);
			return this;
		}

		public Builder MANAGE_ALL_PUSH_SUBSCRIPTIONS() {
			set.add(MANAGE_ALL_PUSH_SUBSCRIPTIONS);
			return this;
		}

		/** supported by: META, MWORG */
		public Builder MANAGE_WISHLIST() {
			set.add(MANAGE_WISHLIST);
			return this;
		}

		public Builder MANAGECHANGETAGS() {
			set.add(MANAGECHANGETAGS);
			return this;
		}

		public Builder MANAGEMENTORS() {
			set.add(MANAGEMENTORS);
			return this;
		}

		/** supported by: META, MWORG */
		public Builder MANUALLY_EDIT_WISHLIST() {
			set.add(MANUALLY_EDIT_WISHLIST);
			return this;
		}

		public Builder MARKBOTEDITS() {
			set.add(MARKBOTEDITS);
			return this;
		}

		/** supported by: COMMONS */
		public Builder MASS_UPLOAD() {
			set.add(MASS_UPLOAD);
			return this;
		}

		public Builder MASSMESSAGE() {
			set.add(MASSMESSAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder MEDIAINFO_TERM() {
			set.add(MEDIAINFO_TERM);
			return this;
		}

		public Builder MERGEHISTORY() {
			set.add(MERGEHISTORY);
			return this;
		}

		public Builder MINOREDIT() {
			set.add(MINOREDIT);
			return this;
		}

		public Builder MOVE() {
			set.add(MOVE);
			return this;
		}

		public Builder MOVE_CATEGORYPAGES() {
			set.add(MOVE_CATEGORYPAGES);
			return this;
		}

		public Builder MOVE_ROOTUSERPAGES() {
			set.add(MOVE_ROOTUSERPAGES);
			return this;
		}

		public Builder MOVE_SUBPAGES() {
			set.add(MOVE_SUBPAGES);
			return this;
		}

		public Builder MOVEFILE() {
			set.add(MOVEFILE);
			return this;
		}

		public Builder MOVESTABLE() {
			set.add(MOVESTABLE);
			return this;
		}

		public Builder MWOAUTHMANAGECONSUMER() {
			set.add(MWOAUTHMANAGECONSUMER);
			return this;
		}

		public Builder MWOAUTHMANAGEMYGRANTS() {
			set.add(MWOAUTHMANAGEMYGRANTS);
			return this;
		}

		public Builder MWOAUTHPROPOSECONSUMER() {
			set.add(MWOAUTHPROPOSECONSUMER);
			return this;
		}

		public Builder MWOAUTHSUPPRESS() {
			set.add(MWOAUTHSUPPRESS);
			return this;
		}

		public Builder MWOAUTHUPDATEOWNCONSUMER() {
			set.add(MWOAUTHUPDATEOWNCONSUMER);
			return this;
		}

		public Builder MWOAUTHVIEWPRIVATE() {
			set.add(MWOAUTHVIEWPRIVATE);
			return this;
		}

		public Builder MWOAUTHVIEWSUPPRESSED() {
			set.add(MWOAUTHVIEWSUPPRESSED);
			return this;
		}

		/** supported by: MWORG */
		public Builder NEWSLETTER() {
			set.add(NEWSLETTER);
			return this;
		}

		/** supported by: MWORG */
		public Builder NEWSLETTER_ANNOUNCE() {
			set.add(NEWSLETTER_ANNOUNCE);
			return this;
		}

		public Builder NEWSLETTER_CREATE() {
			set.add(NEWSLETTER_CREATE);
			return this;
		}

		public Builder NEWSLETTER_DELETE() {
			set.add(NEWSLETTER_DELETE);
			return this;
		}

		public Builder NEWSLETTER_MANAGE() {
			set.add(NEWSLETTER_MANAGE);
			return this;
		}

		public Builder NEWSLETTER_RESTORE() {
			set.add(NEWSLETTER_RESTORE);
			return this;
		}

		public Builder NOMINORNEWTALK() {
			set.add(NOMINORNEWTALK);
			return this;
		}

		public Builder NORATELIMIT() {
			set.add(NORATELIMIT);
			return this;
		}

		public Builder NUKE() {
			set.add(NUKE);
			return this;
		}

		public Builder OATHAUTH_DISABLE_FOR_USER() {
			set.add(OATHAUTH_DISABLE_FOR_USER);
			return this;
		}

		public Builder OATHAUTH_ENABLE() {
			set.add(OATHAUTH_ENABLE);
			return this;
		}

		public Builder OATHAUTH_RECOVER_FOR_USER() {
			set.add(OATHAUTH_RECOVER_FOR_USER);
			return this;
		}

		public Builder OATHAUTH_VERIFY_USER() {
			set.add(OATHAUTH_VERIFY_USER);
			return this;
		}

		public Builder OATHAUTH_VIEW_LOG() {
			set.add(OATHAUTH_VIEW_LOG);
			return this;
		}

		public Builder OVERRIDE_ANTISPOOF() {
			set.add(OVERRIDE_ANTISPOOF);
			return this;
		}

		public Builder OVERRIDE_EXPORT_DEPTH() {
			set.add(OVERRIDE_EXPORT_DEPTH);
			return this;
		}

		public Builder PAGELANG() {
			set.add(PAGELANG);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder PAGETRANSLATION() {
			set.add(PAGETRANSLATION);
			return this;
		}

		/** supported by: EN */
		public Builder PAGETRIAGE_COPYVIO() {
			set.add(PAGETRIAGE_COPYVIO);
			return this;
		}

		/** supported by: EN */
		public Builder PAGETRIAGE_MARK_ACTION() {
			set.add(PAGETRIAGE_MARK_ACTION);
			return this;
		}

		/** supported by: EN */
		public Builder PAGETRIAGE_TAGGING_ACTION() {
			set.add(PAGETRIAGE_TAGGING_ACTION);
			return this;
		}

		public Builder PATROL() {
			set.add(PATROL);
			return this;
		}

		public Builder PATROLMARKS() {
			set.add(PATROLMARKS);
			return this;
		}

		public Builder POST_HCAPTCHA_TOKEN() {
			set.add(POST_HCAPTCHA_TOKEN);
			return this;
		}

		/** supported by: MWORG */
		public Builder PRODUNTO_UPDATE() {
			set.add(PRODUNTO_UPDATE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder PROPERTY_CREATE() {
			set.add(PROPERTY_CREATE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder PROPERTY_TERM() {
			set.add(PROPERTY_TERM);
			return this;
		}

		public Builder PROTECT() {
			set.add(PROTECT);
			return this;
		}

		public Builder PURGE() {
			set.add(PURGE);
			return this;
		}

		public Builder READ() {
			set.add(READ);
			return this;
		}

		public Builder RECOVER_2FA() {
			set.add(RECOVER_2FA);
			return this;
		}

		public Builder RENAMEUSER() {
			set.add(RENAMEUSER);
			return this;
		}

		public Builder RENAMEUSER_GLOBAL() {
			set.add(RENAMEUSER_GLOBAL);
			return this;
		}

		public Builder RENDERFILE() {
			set.add(RENDERFILE);
			return this;
		}

		public Builder RENDERFILE_NONSTANDARD() {
			set.add(RENDERFILE_NONSTANDARD);
			return this;
		}

		/** supported by: EN */
		public Builder REPORTINCIDENT() {
			set.add(REPORTINCIDENT);
			return this;
		}

		public Builder REUPLOAD() {
			set.add(REUPLOAD);
			return this;
		}

		public Builder REUPLOAD_OWN() {
			set.add(REUPLOAD_OWN);
			return this;
		}

		public Builder REUPLOAD_SHARED() {
			set.add(REUPLOAD_SHARED);
			return this;
		}

		public Builder REVIEW() {
			set.add(REVIEW);
			return this;
		}

		public Builder ROLLBACK() {
			set.add(ROLLBACK);
			return this;
		}

		public Builder SBOVERRIDE() {
			set.add(SBOVERRIDE);
			return this;
		}

		public Builder SECUREPOLL_CREATE_POLL() {
			set.add(SECUREPOLL_CREATE_POLL);
			return this;
		}

		public Builder SECUREPOLL_EDIT_POLL() {
			set.add(SECUREPOLL_EDIT_POLL);
			return this;
		}

		public Builder SECUREPOLL_VIEW_VOTER_PII() {
			set.add(SECUREPOLL_VIEW_VOTER_PII);
			return this;
		}

		public Builder SENDEMAIL() {
			set.add(SENDEMAIL);
			return this;
		}

		public Builder SETMENTOR() {
			set.add(SETMENTOR);
			return this;
		}

		public Builder SITEADMIN() {
			set.add(SITEADMIN);
			return this;
		}

		public Builder SKIPCAPTCHA() {
			set.add(SKIPCAPTCHA);
			return this;
		}

		public Builder SPAMBLACKLISTLOG() {
			set.add(SPAMBLACKLISTLOG);
			return this;
		}

		public Builder STABLESETTINGS() {
			set.add(STABLESETTINGS);
			return this;
		}

		public Builder STASHBASEHTML() {
			set.add(STASHBASEHTML);
			return this;
		}

		public Builder STASHEDIT() {
			set.add(STASHEDIT);
			return this;
		}

		public Builder SUPPRESSIONLOG() {
			set.add(SUPPRESSIONLOG);
			return this;
		}

		public Builder SUPPRESSREDIRECT() {
			set.add(SUPPRESSREDIRECT);
			return this;
		}

		public Builder SUPPRESSREVISION() {
			set.add(SUPPRESSREVISION);
			return this;
		}

		public Builder TBOVERRIDE() {
			set.add(TBOVERRIDE);
			return this;
		}

		public Builder TBOVERRIDE_ACCOUNT() {
			set.add(TBOVERRIDE_ACCOUNT);
			return this;
		}

		public Builder TEMPLATEEDITOR() {
			set.add(TEMPLATEEDITOR);
			return this;
		}

		public Builder THANKS_NOTIFICATION() {
			set.add(THANKS_NOTIFICATION);
			return this;
		}

		public Builder TITLEBLACKLISTLOG() {
			set.add(TITLEBLACKLISTLOG);
			return this;
		}

		public Builder TORUNBLOCKED() {
			set.add(TORUNBLOCKED);
			return this;
		}

		public Builder TRANSCODE_RESET() {
			set.add(TRANSCODE_RESET);
			return this;
		}

		public Builder TRANSCODE_STATUS() {
			set.add(TRANSCODE_STATUS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE() {
			set.add(TRANSLATE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_EMPTY_CATEGORY() {
			set.add(TRANSLATE_EMPTY_CATEGORY);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_GROUPREVIEW() {
			set.add(TRANSLATE_GROUPREVIEW);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_IMPORT() {
			set.add(TRANSLATE_IMPORT);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_MANAGE() {
			set.add(TRANSLATE_MANAGE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_MESSAGEREVIEW() {
			set.add(TRANSLATE_MESSAGEREVIEW);
			return this;
		}

		public Builder UNBLOCKSELF() {
			set.add(UNBLOCKSELF);
			return this;
		}

		public Builder UNDELETE() {
			set.add(UNDELETE);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder UNFUZZY() {
			set.add(UNFUZZY);
			return this;
		}

		public Builder UNREVIEWEDPAGES() {
			set.add(UNREVIEWEDPAGES);
			return this;
		}

		public Builder UNWATCHEDPAGES() {
			set.add(UNWATCHEDPAGES);
			return this;
		}

		public Builder UPLOAD() {
			set.add(UPLOAD);
			return this;
		}

		public Builder UPLOAD_BY_URL() {
			set.add(UPLOAD_BY_URL);
			return this;
		}

		/** supported by: COMMONS */
		public Builder UPWIZCAMPAIGNS() {
			set.add(UPWIZCAMPAIGNS);
			return this;
		}

		public Builder URLSHORTCODE() {
			set.add(URLSHORTCODE);
			return this;
		}

		public Builder URLSHORTENER_CREATE_URL() {
			set.add(URLSHORTENER_CREATE_URL);
			return this;
		}

		public Builder URLSHORTENER_MANAGE_URL() {
			set.add(URLSHORTENER_MANAGE_URL);
			return this;
		}

		public Builder URLSHORTENER_VIEW_LOG() {
			set.add(URLSHORTENER_VIEW_LOG);
			return this;
		}

		public Builder USERRIGHTS() {
			set.add(USERRIGHTS);
			return this;
		}

		public Builder USERRIGHTS_INTERWIKI() {
			set.add(USERRIGHTS_INTERWIKI);
			return this;
		}

		public Builder USERRIGHTS_LIMITED() {
			set.add(USERRIGHTS_LIMITED);
			return this;
		}

		public Builder VALIDATE() {
			set.add(VALIDATE);
			return this;
		}

		public Builder VERIFY_2FA() {
			set.add(VERIFY_2FA);
			return this;
		}

		public Builder VIEWDELETEDFILE() {
			set.add(VIEWDELETEDFILE);
			return this;
		}

		public Builder VIEWMYPRIVATEINFO() {
			set.add(VIEWMYPRIVATEINFO);
			return this;
		}

		public Builder VIEWMYWATCHLIST() {
			set.add(VIEWMYWATCHLIST);
			return this;
		}

		public Builder VIEWSUPPRESSED() {
			set.add(VIEWSUPPRESSED);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WBQC_CHECK_CONSTRAINTS() {
			set.add(WBQC_CHECK_CONSTRAINTS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WBQC_CHECK_CONSTRAINTS_UNCACHED() {
			set.add(WBQC_CHECK_CONSTRAINTS_UNCACHED);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WIKIBASE_IDGENERATOR() {
			set.add(WIKIBASE_IDGENERATOR);
			return this;
		}

		public Builder WIKILAMBDA_ABSTRACT_OPTIN() {
			set.add(WIKILAMBDA_ABSTRACT_OPTIN);
			return this;
		}

		public Builder WIKIMEDIAEVENTS_HCAPTCHA_DIFF_LOGGING() {
			set.add(WIKIMEDIAEVENTS_HCAPTCHA_DIFF_LOGGING);
			return this;
		}
	}
}

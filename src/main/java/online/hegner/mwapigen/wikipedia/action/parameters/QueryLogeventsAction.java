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
 * Filter log actions to only this action. Overrides <var>letype</var>. In the list of possible
 * values, values with the asterisk wildcard such as <kbd>action/*</kbd> can have different strings
 * after the slash (/).
 */
@Getter
@RequiredArgsConstructor
public enum QueryLogeventsAction {
	ABUSEFILTER_PROTECTED_VARS("abusefilter-protected-vars/*", Site.SET_ALL),
	ABUSEFILTER_CREATE("abusefilter/create", Site.SET_ALL),
	ABUSEFILTER_HIT("abusefilter/hit", Site.SET_ALL),
	ABUSEFILTER_MODIFY("abusefilter/modify", Site.SET_ALL),
	ABUSEFILTERBLOCKEDDOMAINHIT("abusefilterblockeddomainhit/*", Site.SET_ALL),
	ABUSEFILTERPRIVATEDETAILS_ACCESS("abusefilterprivatedetails/access", Site.SET_ALL),
	BLOCK_BLOCK("block/block", Site.SET_ALL),
	BLOCK_REBLOCK("block/reblock", Site.SET_ALL),
	BLOCK_UNBLOCK("block/unblock", Site.SET_ALL),
	CHECKUSER_PRIVATE_EVENT("checkuser-private-event/*", Site.SET_ALL),
	CHECKUSER_TEMPORARY_ACCOUNT("checkuser-temporary-account/*", Site.SET_ALL),
	/** supported by: META, MWORG */
	COMMUNITYREQUESTS("communityrequests/*", java.util.EnumSet.of(Site.META, Site.MWORG)),
	CONTENTMODEL_CHANGE("contentmodel/change", Site.SET_ALL),
	CONTENTMODEL_NEW("contentmodel/new", Site.SET_ALL),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, META, MWORG */
	CREATE_CREATE(
			"create/create",
			java.util.EnumSet.of(
					Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.META, Site.MWORG)),
	DEFERREDBLOCK_BLOCK("deferredblock/block", Site.SET_ALL),
	DEFERREDBLOCK_MATERIALIZE("deferredblock/materialize", Site.SET_ALL),
	DEFERREDBLOCK_REBLOCK("deferredblock/reblock", Site.SET_ALL),
	DEFERREDBLOCK_UNBLOCK("deferredblock/unblock", Site.SET_ALL),
	DELETE_DELETE("delete/delete", Site.SET_ALL),
	DELETE_DELETE_REDIR("delete/delete_redir", Site.SET_ALL),
	DELETE_DELETE_REDIR2("delete/delete_redir2", Site.SET_ALL),
	DELETE_EVENT("delete/event", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	DELETE_FLOW_DELETE_POST(
			"delete/flow-delete-post",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	DELETE_FLOW_DELETE_TOPIC(
			"delete/flow-delete-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	DELETE_FLOW_RESTORE_POST(
			"delete/flow-restore-post",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	DELETE_FLOW_RESTORE_TOPIC(
			"delete/flow-restore-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	DELETE_RESTORE("delete/restore", Site.SET_ALL),
	DELETE_REVISION("delete/revision", Site.SET_ALL),
	EMAILAUTH("emailauth/*", Site.SET_ALL),
	GBLBLOCK("gblblock/*", Site.SET_ALL),
	GBLBLOCK_GUNBLOCK("gblblock/gunblock", Site.SET_ALL),
	GBLRENAME_MERGE("gblrename/merge", Site.SET_ALL),
	GBLRENAME_PROMOTE("gblrename/promote", Site.SET_ALL),
	GBLRENAME_RENAME("gblrename/rename", Site.SET_ALL),
	GBLRIGHTS_DELETESET("gblrights/deleteset", Site.SET_ALL),
	GBLRIGHTS_GROUPPERMS("gblrights/groupperms", Site.SET_ALL),
	GBLRIGHTS_GROUPPRMS2("gblrights/groupprms2", Site.SET_ALL),
	GBLRIGHTS_GROUPPRMS3("gblrights/groupprms3", Site.SET_ALL),
	GBLRIGHTS_GROUPRENAME("gblrights/grouprename", Site.SET_ALL),
	GBLRIGHTS_NEWSET("gblrights/newset", Site.SET_ALL),
	GBLRIGHTS_SETCHANGE("gblrights/setchange", Site.SET_ALL),
	GBLRIGHTS_SETNEWTYPE("gblrights/setnewtype", Site.SET_ALL),
	GBLRIGHTS_SETRENAME("gblrights/setrename", Site.SET_ALL),
	GBLRIGHTS_USERGROUPS("gblrights/usergroups", Site.SET_ALL),
	GLOBALAUTH_DELETE("globalauth/delete", Site.SET_ALL),
	GLOBALAUTH_HIDE("globalauth/hide", Site.SET_ALL),
	GLOBALAUTH_LOCK("globalauth/lock", Site.SET_ALL),
	GLOBALAUTH_LOCKANDHID("globalauth/lockandhid", Site.SET_ALL),
	GLOBALAUTH_SETSTATUS("globalauth/setstatus", Site.SET_ALL),
	GLOBALAUTH_UNHIDE("globalauth/unhide", Site.SET_ALL),
	GLOBALAUTH_UNLOCK("globalauth/unlock", Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_ADDIMAGE(
			"growthexperiments/addimage",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_ADDLINK(
			"growthexperiments/addlink",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_ADDSECTIONIMAGE(
			"growthexperiments/addsectionimage",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_CLAIMMENTEE(
			"growthexperiments/claimmentee",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_CLAIMMENTEE_NO_PREVIOUS_MENTOR(
			"growthexperiments/claimmentee-no-previous-mentor",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_SETMENTOR(
			"growthexperiments/setmentor",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS_SETMENTOR_NO_PREVIOUS_MENTOR(
			"growthexperiments/setmentor-no-previous-mentor",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	IMPORT_INTERWIKI("import/interwiki", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	IMPORT_LQT_TO_FLOW_TOPIC(
			"import/lqt-to-flow-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	IMPORT_TRANSLATABLE_BUNDLE(
			"import/translatable-bundle",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	IMPORT_UPLOAD("import/upload", Site.SET_ALL),
	INTERWIKI_IW_ADD("interwiki/iw_add", Site.SET_ALL),
	INTERWIKI_IW_DELETE("interwiki/iw_delete", Site.SET_ALL),
	INTERWIKI_IW_EDIT("interwiki/iw_edit", Site.SET_ALL),
	IPINFO("ipinfo/*", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS_MERGE(
			"liquidthreads/merge", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS_MOVE("liquidthreads/move", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS_RESORT(
			"liquidthreads/resort", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS_SIGNATUREEDIT(
			"liquidthreads/signatureedit", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS_SPLIT(
			"liquidthreads/split", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS_SUBJECTEDIT(
			"liquidthreads/subjectedit", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	LOCK_FLOW_LOCK_TOPIC(
			"lock/flow-lock-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	LOCK_FLOW_RESTORE_TOPIC(
			"lock/flow-restore-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	MANAGETAGS_ACTIVATE("managetags/activate", Site.SET_ALL),
	MANAGETAGS_CREATE("managetags/create", Site.SET_ALL),
	MANAGETAGS_DEACTIVATE("managetags/deactivate", Site.SET_ALL),
	MANAGETAGS_DELETE("managetags/delete", Site.SET_ALL),
	MASSMESSAGE("massmessage/*", Site.SET_ALL),
	MASSMESSAGE_FAILURE("massmessage/failure", Site.SET_ALL),
	MASSMESSAGE_SEND("massmessage/send", Site.SET_ALL),
	MASSMESSAGE_SKIPBADNS("massmessage/skipbadns", Site.SET_ALL),
	MASSMESSAGE_SKIPLOCKED("massmessage/skiplocked", Site.SET_ALL),
	MASSMESSAGE_SKIPNOUSER("massmessage/skipnouser", Site.SET_ALL),
	MASSMESSAGE_SKIPOPTOUT("massmessage/skipoptout", Site.SET_ALL),
	MERGE_MERGE("merge/merge", Site.SET_ALL),
	MERGE_MERGE_INTO("merge/merge-into", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEBUNDLE_DELETEFNOK(
			"messagebundle/deletefnok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEBUNDLE_DELETEFOK(
			"messagebundle/deletefok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEBUNDLE_MOVENOK(
			"messagebundle/movenok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEBUNDLE_MOVEOK(
			"messagebundle/moveok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	MOVE_MOVE("move/move", Site.SET_ALL),
	MOVE_MOVE_REDIR("move/move_redir", Site.SET_ALL),
	/** supported by: META */
	MWOAUTHCONSUMER("mwoauthconsumer/*", java.util.EnumSet.of(Site.META)),
	MWOAUTHCONSUMER_AUTHORIZE("mwoauthconsumer/authorize", Site.SET_ALL),
	/** supported by: MWORG */
	NEWSLETTER("newsletter/*", java.util.EnumSet.of(Site.MWORG)),
	NEWUSERS_AUTOCREATE("newusers/autocreate", Site.SET_ALL),
	NEWUSERS_BYEMAIL("newusers/byemail", Site.SET_ALL),
	NEWUSERS_CREATE("newusers/create", Site.SET_ALL),
	NEWUSERS_CREATE2("newusers/create2", Site.SET_ALL),
	NEWUSERS_FORCECREATELOCAL("newusers/forcecreatelocal", Site.SET_ALL),
	NEWUSERS_NEWUSERS("newusers/newusers", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	NOTIFYTRANSLATORS_SENT(
			"notifytranslators/sent",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	OATH("oath/*", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGELANG_PAGELANG(
			"pagelang/pagelang",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_ASSOCIATE(
			"pagetranslation/associate",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_DELETEFNOK(
			"pagetranslation/deletefnok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_DELETEFOK(
			"pagetranslation/deletefok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_DELETELNOK(
			"pagetranslation/deletelnok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_DELETELOK(
			"pagetranslation/deletelok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_DISCOURAGE(
			"pagetranslation/discourage",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_DISSOCIATE(
			"pagetranslation/dissociate",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_ENCOURAGE(
			"pagetranslation/encourage",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_MARK(
			"pagetranslation/mark",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_MOVENOK(
			"pagetranslation/movenok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_MOVEOK(
			"pagetranslation/moveok",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_PRIORITYLANGUAGES(
			"pagetranslation/prioritylanguages",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION_UNMARK(
			"pagetranslation/unmark",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: EN */
	PAGETRIAGE_COPYVIO_DELETE("pagetriage-copyvio/delete", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_COPYVIO_INSERT("pagetriage-copyvio/insert", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_DELETE("pagetriage-curation/delete", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_ENQUEUE("pagetriage-curation/enqueue", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_REVIEWED("pagetriage-curation/reviewed", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_REVIEWED_ARTICLE(
			"pagetriage-curation/reviewed-article", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_REVIEWED_REDIRECT(
			"pagetriage-curation/reviewed-redirect", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_TAG("pagetriage-curation/tag", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_UNREVIEWED("pagetriage-curation/unreviewed", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_UNREVIEWED_ARTICLE(
			"pagetriage-curation/unreviewed-article", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION_UNREVIEWED_REDIRECT(
			"pagetriage-curation/unreviewed-redirect", java.util.EnumSet.of(Site.EN)),
	PATROL_AUTOPATROL("patrol/autopatrol", Site.SET_ALL),
	PATROL_PATROL("patrol/patrol", Site.SET_ALL),
	PROTECT_MODIFY("protect/modify", Site.SET_ALL),
	PROTECT_MOVE_PROT("protect/move_prot", Site.SET_ALL),
	PROTECT_PROTECT("protect/protect", Site.SET_ALL),
	PROTECT_UNPROTECT("protect/unprotect", Site.SET_ALL),
	RENAMEUSER_RENAMEUSER("renameuser/renameuser", Site.SET_ALL),
	/** supported by: EN, DE */
	REVIEW("review/*", java.util.EnumSet.of(Site.EN, Site.DE)),
	RIGHTS_AUTOPROMOTE("rights/autopromote", Site.SET_ALL),
	RIGHTS_BLOCKAUTOPROMOTE("rights/blockautopromote", Site.SET_ALL),
	/** supported by: EN, DE */
	RIGHTS_EREVOKE("rights/erevoke", java.util.EnumSet.of(Site.EN, Site.DE)),
	RIGHTS_RESTOREAUTOPROMOTE("rights/restoreautopromote", Site.SET_ALL),
	RIGHTS_RIGHTS("rights/rights", Site.SET_ALL),
	SPAMBLACKLIST("spamblacklist/*", Site.SET_ALL),
	/** supported by: EN, DE */
	STABLE_CONFIG("stable/config", java.util.EnumSet.of(Site.EN, Site.DE)),
	/** supported by: EN, DE */
	STABLE_MODIFY("stable/modify", java.util.EnumSet.of(Site.EN, Site.DE)),
	/** supported by: EN, DE */
	STABLE_MOVE_STABLE("stable/move_stable", java.util.EnumSet.of(Site.EN, Site.DE)),
	/** supported by: EN, DE */
	STABLE_RESET("stable/reset", java.util.EnumSet.of(Site.EN, Site.DE)),
	SUPPRESS_BLOCK("suppress/block", Site.SET_ALL),
	SUPPRESS_CADELETE("suppress/cadelete", Site.SET_ALL),
	SUPPRESS_DELETE("suppress/delete", Site.SET_ALL),
	SUPPRESS_EVENT("suppress/event", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	SUPPRESS_FLOW_RESTORE_POST(
			"suppress/flow-restore-post",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	SUPPRESS_FLOW_RESTORE_TOPIC(
			"suppress/flow-restore-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	SUPPRESS_FLOW_SUPPRESS_POST(
			"suppress/flow-suppress-post",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	SUPPRESS_FLOW_SUPPRESS_TOPIC(
			"suppress/flow-suppress-topic",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	SUPPRESS_HIDE_AFL("suppress/hide-afl", Site.SET_ALL),
	SUPPRESS_MATERIALIZE("suppress/materialize", Site.SET_ALL),
	SUPPRESS_REBLOCK("suppress/reblock", Site.SET_ALL),
	SUPPRESS_REVISION("suppress/revision", Site.SET_ALL),
	SUPPRESS_SETSTATUS("suppress/setstatus", Site.SET_ALL),
	SUPPRESS_UNBLOCK("suppress/unblock", Site.SET_ALL),
	SUPPRESS_UNHIDE_AFL("suppress/unhide-afl", Site.SET_ALL),
	TAG_UPDATE("tag/update", Site.SET_ALL),
	THANKS("thanks/*", Site.SET_ALL),
	TIMEDMEDIAHANDLER_RESETTRANSCODE("timedmediahandler/resettranscode", Site.SET_ALL),
	TITLEBLACKLIST("titleblacklist/*", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONREVIEW_GROUP(
			"translationreview/group",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONREVIEW_MESSAGE(
			"translationreview/message",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONREVIEW_UNFUZZY(
			"translationreview/unfuzzy",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UPLOAD_OVERWRITE("upload/overwrite", Site.SET_ALL),
	UPLOAD_REVERT("upload/revert", Site.SET_ALL),
	UPLOAD_UPLOAD("upload/upload", Site.SET_ALL),
	URLSHORTENER("urlshortener/*", Site.SET_ALL),
	USERMERGE("usermerge/*", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

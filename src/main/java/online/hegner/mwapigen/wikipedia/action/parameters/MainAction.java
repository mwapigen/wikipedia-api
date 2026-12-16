package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import online.hegner.mwapigen.wikipedia.action.modules.Abusefiltercheckmatch;
import online.hegner.mwapigen.wikipedia.action.modules.Abusefilterchecksyntax;
import online.hegner.mwapigen.wikipedia.action.modules.Abusefilterevalexpression;
import online.hegner.mwapigen.wikipedia.action.modules.Abusefilterunblockautopromote;
import online.hegner.mwapigen.wikipedia.action.modules.Abuselogprivatedetails;
import online.hegner.mwapigen.wikipedia.action.modules.Acquiretempusername;
import online.hegner.mwapigen.wikipedia.action.modules.Aggregategroups;
import online.hegner.mwapigen.wikipedia.action.modules.Antispoof;
import online.hegner.mwapigen.wikipedia.action.modules.Block;
import online.hegner.mwapigen.wikipedia.action.modules.Centralauthtoken;
import online.hegner.mwapigen.wikipedia.action.modules.Centralnoticecdncacheupdatebanner;
import online.hegner.mwapigen.wikipedia.action.modules.Centralnoticechoicedata;
import online.hegner.mwapigen.wikipedia.action.modules.Centralnoticequerycampaign;
import online.hegner.mwapigen.wikipedia.action.modules.Changeauthenticationdata;
import online.hegner.mwapigen.wikipedia.action.modules.Changecontentmodel;
import online.hegner.mwapigen.wikipedia.action.modules.Checktoken;
import online.hegner.mwapigen.wikipedia.action.modules.Clearhasmsg;
import online.hegner.mwapigen.wikipedia.action.modules.Clientlogin;
import online.hegner.mwapigen.wikipedia.action.modules.Communityconfigurationedit;
import online.hegner.mwapigen.wikipedia.action.modules.Compare;
import online.hegner.mwapigen.wikipedia.action.modules.Createaccount;
import online.hegner.mwapigen.wikipedia.action.modules.Createlocalaccount;
import online.hegner.mwapigen.wikipedia.action.modules.Cxdelete;
import online.hegner.mwapigen.wikipedia.action.modules.Cxtoken;
import online.hegner.mwapigen.wikipedia.action.modules.Delete;
import online.hegner.mwapigen.wikipedia.action.modules.Deleteglobalaccount;
import online.hegner.mwapigen.wikipedia.action.modules.Discouragetranslation;
import online.hegner.mwapigen.wikipedia.action.modules.Discussiontoolsedit;
import online.hegner.mwapigen.wikipedia.action.modules.Discussiontoolsfindcomment;
import online.hegner.mwapigen.wikipedia.action.modules.Discussiontoolsgetsubscriptions;
import online.hegner.mwapigen.wikipedia.action.modules.Discussiontoolssubscribe;
import online.hegner.mwapigen.wikipedia.action.modules.Discussiontoolsthank;
import online.hegner.mwapigen.wikipedia.action.modules.Echocreateevent;
import online.hegner.mwapigen.wikipedia.action.modules.Echomarkread;
import online.hegner.mwapigen.wikipedia.action.modules.Echomarkseen;
import online.hegner.mwapigen.wikipedia.action.modules.Echomute;
import online.hegner.mwapigen.wikipedia.action.modules.Edit;
import online.hegner.mwapigen.wikipedia.action.modules.Editmassmessagelist;
import online.hegner.mwapigen.wikipedia.action.modules.Emailuser;
import online.hegner.mwapigen.wikipedia.action.modules.Expandtemplates;
import online.hegner.mwapigen.wikipedia.action.modules.Featuredfeed;
import online.hegner.mwapigen.wikipedia.action.modules.Feedcontributions;
import online.hegner.mwapigen.wikipedia.action.modules.Feedrecentchanges;
import online.hegner.mwapigen.wikipedia.action.modules.Feedthreads;
import online.hegner.mwapigen.wikipedia.action.modules.Feedwatchlist;
import online.hegner.mwapigen.wikipedia.action.modules.Filerevert;
import online.hegner.mwapigen.wikipedia.action.modules.Flagconfig;
import online.hegner.mwapigen.wikipedia.action.modules.Flickrblacklist;
import online.hegner.mwapigen.wikipedia.action.modules.Flow;
import online.hegner.mwapigen.wikipedia.action.modules.FlowParsoidUtils;
import online.hegner.mwapigen.wikipedia.action.modules.Flowthank;
import online.hegner.mwapigen.wikipedia.action.modules.Globalblock;
import online.hegner.mwapigen.wikipedia.action.modules.Globalpreferenceoverrides;
import online.hegner.mwapigen.wikipedia.action.modules.Globalpreferences;
import online.hegner.mwapigen.wikipedia.action.modules.Globaluserrights;
import online.hegner.mwapigen.wikipedia.action.modules.Groupreview;
import online.hegner.mwapigen.wikipedia.action.modules.Growthmanagementorlist;
import online.hegner.mwapigen.wikipedia.action.modules.Growthmentordashboardupdatedata;
import online.hegner.mwapigen.wikipedia.action.modules.Growthsetmenteestatus;
import online.hegner.mwapigen.wikipedia.action.modules.Growthsetmentor;
import online.hegner.mwapigen.wikipedia.action.modules.Growthstarmentee;
import online.hegner.mwapigen.wikipedia.action.modules.Help;
import online.hegner.mwapigen.wikipedia.action.modules.Homepagequestionstore;
import online.hegner.mwapigen.wikipedia.action.modules.Imagerotate;
import online.hegner.mwapigen.wikipedia.action.modules.Import;
import online.hegner.mwapigen.wikipedia.action.modules.Jsonconfig;
import online.hegner.mwapigen.wikipedia.action.modules.Jsonschema;
import online.hegner.mwapigen.wikipedia.action.modules.Languagesearch;
import online.hegner.mwapigen.wikipedia.action.modules.Linkaccount;
import online.hegner.mwapigen.wikipedia.action.modules.Login;
import online.hegner.mwapigen.wikipedia.action.modules.Logout;
import online.hegner.mwapigen.wikipedia.action.modules.Managetags;
import online.hegner.mwapigen.wikipedia.action.modules.Markfortranslation;
import online.hegner.mwapigen.wikipedia.action.modules.Massmessage;
import online.hegner.mwapigen.wikipedia.action.modules.Mediadetection;
import online.hegner.mwapigen.wikipedia.action.modules.Mergehistory;
import online.hegner.mwapigen.wikipedia.action.modules.Move;
import online.hegner.mwapigen.wikipedia.action.modules.Newslettersubscribe;
import online.hegner.mwapigen.wikipedia.action.modules.Opensearch;
import online.hegner.mwapigen.wikipedia.action.modules.Options;
import online.hegner.mwapigen.wikipedia.action.modules.Pagetriageaction;
import online.hegner.mwapigen.wikipedia.action.modules.Pagetriagelist;
import online.hegner.mwapigen.wikipedia.action.modules.Pagetriagestats;
import online.hegner.mwapigen.wikipedia.action.modules.Pagetriagetagcopyvio;
import online.hegner.mwapigen.wikipedia.action.modules.Pagetriagetagging;
import online.hegner.mwapigen.wikipedia.action.modules.Paraminfo;
import online.hegner.mwapigen.wikipedia.action.modules.Parse;
import online.hegner.mwapigen.wikipedia.action.modules.Patrol;
import online.hegner.mwapigen.wikipedia.action.modules.Protect;
import online.hegner.mwapigen.wikipedia.action.modules.Purge;
import online.hegner.mwapigen.wikipedia.action.modules.Query;
import online.hegner.mwapigen.wikipedia.action.modules.Removeauthenticationdata;
import online.hegner.mwapigen.wikipedia.action.modules.Resetpassword;
import online.hegner.mwapigen.wikipedia.action.modules.Review;
import online.hegner.mwapigen.wikipedia.action.modules.Revisiondelete;
import online.hegner.mwapigen.wikipedia.action.modules.Rollback;
import online.hegner.mwapigen.wikipedia.action.modules.Rsd;
import online.hegner.mwapigen.wikipedia.action.modules.Searchtranslations;
import online.hegner.mwapigen.wikipedia.action.modules.Setglobalaccountstatus;
import online.hegner.mwapigen.wikipedia.action.modules.Setnotificationtimestamp;
import online.hegner.mwapigen.wikipedia.action.modules.Setpagelanguage;
import online.hegner.mwapigen.wikipedia.action.modules.Shortenurl;
import online.hegner.mwapigen.wikipedia.action.modules.Sitematrix;
import online.hegner.mwapigen.wikipedia.action.modules.Spamblacklist;
import online.hegner.mwapigen.wikipedia.action.modules.Stabilize;
import online.hegner.mwapigen.wikipedia.action.modules.Streamconfigs;
import online.hegner.mwapigen.wikipedia.action.modules.Strikevote;
import online.hegner.mwapigen.wikipedia.action.modules.Sxdelete;
import online.hegner.mwapigen.wikipedia.action.modules.Tag;
import online.hegner.mwapigen.wikipedia.action.modules.Templatedata;
import online.hegner.mwapigen.wikipedia.action.modules.Thank;
import online.hegner.mwapigen.wikipedia.action.modules.Threadaction;
import online.hegner.mwapigen.wikipedia.action.modules.Titleblacklist;
import online.hegner.mwapigen.wikipedia.action.modules.Torblock;
import online.hegner.mwapigen.wikipedia.action.modules.Transcodereset;
import online.hegner.mwapigen.wikipedia.action.modules.Translationaids;
import online.hegner.mwapigen.wikipedia.action.modules.Translationreview;
import online.hegner.mwapigen.wikipedia.action.modules.Translationstats;
import online.hegner.mwapigen.wikipedia.action.modules.Ttmserver;
import online.hegner.mwapigen.wikipedia.action.modules.Unblock;
import online.hegner.mwapigen.wikipedia.action.modules.Undelete;
import online.hegner.mwapigen.wikipedia.action.modules.Unlinkaccount;
import online.hegner.mwapigen.wikipedia.action.modules.Upload;
import online.hegner.mwapigen.wikipedia.action.modules.Userrights;
import online.hegner.mwapigen.wikipedia.action.modules.Validatepassword;
import online.hegner.mwapigen.wikipedia.action.modules.Watch;
import online.hegner.mwapigen.wikipedia.action.modules.Wbavailablebadges;
import online.hegner.mwapigen.wikipedia.action.modules.Wbcheckconstraintparameters;
import online.hegner.mwapigen.wikipedia.action.modules.Wbcheckconstraints;
import online.hegner.mwapigen.wikipedia.action.modules.Wbcreateclaim;
import online.hegner.mwapigen.wikipedia.action.modules.Wbcreateredirect;
import online.hegner.mwapigen.wikipedia.action.modules.Wbeditentity;
import online.hegner.mwapigen.wikipedia.action.modules.Wbformatentities;
import online.hegner.mwapigen.wikipedia.action.modules.Wbformatvalue;
import online.hegner.mwapigen.wikipedia.action.modules.Wbgetclaims;
import online.hegner.mwapigen.wikipedia.action.modules.Wbgetentities;
import online.hegner.mwapigen.wikipedia.action.modules.Wbgraphql;
import online.hegner.mwapigen.wikipedia.action.modules.Wblinktitles;
import online.hegner.mwapigen.wikipedia.action.modules.Wblmergelexemes;
import online.hegner.mwapigen.wikipedia.action.modules.Wbmergeitems;
import online.hegner.mwapigen.wikipedia.action.modules.Wbparsevalue;
import online.hegner.mwapigen.wikipedia.action.modules.Wbremoveclaims;
import online.hegner.mwapigen.wikipedia.action.modules.Wbremovequalifiers;
import online.hegner.mwapigen.wikipedia.action.modules.Wbremovereferences;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsearchentities;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetaliases;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetclaim;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetclaimvalue;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetdescription;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetlabel;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetqualifier;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetreference;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsetsitelink;
import online.hegner.mwapigen.wikipedia.action.modules.Wbsgetsuggestions;
import online.hegner.mwapigen.wikipedia.action.modules.WebappManifest;
import online.hegner.mwapigen.wikipedia.action.modules.Webauthn;
import online.hegner.mwapigen.wikipedia.action.modules.Wikilove;

/**
 * Which action to perform. This parameter should be sent as part of the request URL (not the POST
 * body) for ease of use in debugging, analytics, and request routing or filtering.
 */
@Getter
@RequiredArgsConstructor
public enum MainAction {
	ABUSEFILTERCHECKMATCH("abusefiltercheckmatch", Abusefiltercheckmatch.class, Site.SET_ALL),
	ABUSEFILTERCHECKSYNTAX("abusefilterchecksyntax", Abusefilterchecksyntax.class, Site.SET_ALL),
	ABUSEFILTEREVALEXPRESSION(
			"abusefilterevalexpression", Abusefilterevalexpression.class, Site.SET_ALL),
	ABUSEFILTERUNBLOCKAUTOPROMOTE(
			"abusefilterunblockautopromote", Abusefilterunblockautopromote.class, Site.SET_ALL),
	ABUSELOGPRIVATEDETAILS("abuselogprivatedetails", Abuselogprivatedetails.class, Site.SET_ALL),
	ACQUIRETEMPUSERNAME("acquiretempusername", Acquiretempusername.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	AGGREGATEGROUPS(
			"aggregategroups",
			Aggregategroups.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	ANTISPOOF("antispoof", Antispoof.class, Site.SET_ALL),
	BLOCK("block", Block.class, Site.SET_ALL),
	CENTRALAUTHTOKEN("centralauthtoken", Centralauthtoken.class, Site.SET_ALL),
	CENTRALNOTICECDNCACHEUPDATEBANNER(
			"centralnoticecdncacheupdatebanner",
			Centralnoticecdncacheupdatebanner.class,
			Site.SET_ALL),
	CENTRALNOTICECHOICEDATA("centralnoticechoicedata", Centralnoticechoicedata.class, Site.SET_ALL),
	CENTRALNOTICEQUERYCAMPAIGN(
			"centralnoticequerycampaign", Centralnoticequerycampaign.class, Site.SET_ALL),
	CHANGEAUTHENTICATIONDATA(
			"changeauthenticationdata", Changeauthenticationdata.class, Site.SET_ALL),
	CHANGECONTENTMODEL("changecontentmodel", Changecontentmodel.class, Site.SET_ALL),
	CHECKTOKEN("checktoken", Checktoken.class, Site.SET_ALL),
	CLEARHASMSG("clearhasmsg", Clearhasmsg.class, Site.SET_ALL),
	CLIENTLOGIN("clientlogin", Clientlogin.class, Site.SET_ALL),
	COMMUNITYCONFIGURATIONEDIT(
			"communityconfigurationedit", Communityconfigurationedit.class, Site.SET_ALL),
	COMPARE("compare", Compare.class, Site.SET_ALL),
	CREATEACCOUNT("createaccount", Createaccount.class, Site.SET_ALL),
	CREATELOCALACCOUNT("createlocalaccount", Createlocalaccount.class, Site.SET_ALL),
	/** supported by: EN, DE, FR */
	CXDELETE("cxdelete", Cxdelete.class, java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	CXTOKEN("cxtoken", Cxtoken.class, java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	DELETE("delete", Delete.class, Site.SET_ALL),
	DELETEGLOBALACCOUNT("deleteglobalaccount", Deleteglobalaccount.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	DISCOURAGETRANSLATION(
			"discouragetranslation",
			Discouragetranslation.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	DISCUSSIONTOOLSEDIT("discussiontoolsedit", Discussiontoolsedit.class, Site.SET_ALL),
	DISCUSSIONTOOLSFINDCOMMENT(
			"discussiontoolsfindcomment", Discussiontoolsfindcomment.class, Site.SET_ALL),
	DISCUSSIONTOOLSGETSUBSCRIPTIONS(
			"discussiontoolsgetsubscriptions", Discussiontoolsgetsubscriptions.class, Site.SET_ALL),
	DISCUSSIONTOOLSSUBSCRIBE(
			"discussiontoolssubscribe", Discussiontoolssubscribe.class, Site.SET_ALL),
	DISCUSSIONTOOLSTHANK("discussiontoolsthank", Discussiontoolsthank.class, Site.SET_ALL),
	ECHOCREATEEVENT("echocreateevent", Echocreateevent.class, Site.SET_ALL),
	ECHOMARKREAD("echomarkread", Echomarkread.class, Site.SET_ALL),
	ECHOMARKSEEN("echomarkseen", Echomarkseen.class, Site.SET_ALL),
	ECHOMUTE("echomute", Echomute.class, Site.SET_ALL),
	EDIT("edit", Edit.class, Site.SET_ALL),
	EDITMASSMESSAGELIST("editmassmessagelist", Editmassmessagelist.class, Site.SET_ALL),
	EMAILUSER("emailuser", Emailuser.class, Site.SET_ALL),
	EXPANDTEMPLATES("expandtemplates", Expandtemplates.class, Site.SET_ALL),
	FEATUREDFEED("featuredfeed", Featuredfeed.class, Site.SET_ALL),
	FEEDCONTRIBUTIONS("feedcontributions", Feedcontributions.class, Site.SET_ALL),
	FEEDRECENTCHANGES("feedrecentchanges", Feedrecentchanges.class, Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	FEEDTHREADS(
			"feedthreads", Feedthreads.class, java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	FEEDWATCHLIST("feedwatchlist", Feedwatchlist.class, Site.SET_ALL),
	FILEREVERT("filerevert", Filerevert.class, Site.SET_ALL),
	/** supported by: EN, DE */
	FLAGCONFIG("flagconfig", Flagconfig.class, java.util.EnumSet.of(Site.EN, Site.DE)),
	/** supported by: COMMONS */
	FLICKRBLACKLIST("flickrblacklist", Flickrblacklist.class, java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	FLOW(
			"flow",
			Flow.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	FLOW_PARSOID_UTILS(
			"flow-parsoid-utils",
			FlowParsoidUtils.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY, FR, COMMONS, WIKIDATA, MWORG */
	FLOWTHANK(
			"flowthank",
			Flowthank.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	GLOBALBLOCK("globalblock", Globalblock.class, Site.SET_ALL),
	GLOBALPREFERENCEOVERRIDES(
			"globalpreferenceoverrides", Globalpreferenceoverrides.class, Site.SET_ALL),
	GLOBALPREFERENCES("globalpreferences", Globalpreferences.class, Site.SET_ALL),
	GLOBALUSERRIGHTS("globaluserrights", Globaluserrights.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	GROUPREVIEW(
			"groupreview",
			Groupreview.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMANAGEMENTORLIST(
			"growthmanagementorlist",
			Growthmanagementorlist.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHMENTORDASHBOARDUPDATEDATA(
			"growthmentordashboardupdatedata",
			Growthmentordashboardupdatedata.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHSETMENTEESTATUS(
			"growthsetmenteestatus",
			Growthsetmenteestatus.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHSETMENTOR(
			"growthsetmentor",
			Growthsetmentor.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHSTARMENTEE(
			"growthstarmentee",
			Growthstarmentee.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	HELP("help", Help.class, Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	HOMEPAGEQUESTIONSTORE(
			"homepagequestionstore",
			Homepagequestionstore.class,
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	IMAGEROTATE("imagerotate", Imagerotate.class, Site.SET_ALL),
	IMPORT("import", Import.class, Site.SET_ALL),
	JSONCONFIG("jsonconfig", Jsonconfig.class, Site.SET_ALL),
	/** supported by: META */
	JSONSCHEMA("jsonschema", Jsonschema.class, java.util.EnumSet.of(Site.META)),
	LANGUAGESEARCH("languagesearch", Languagesearch.class, Site.SET_ALL),
	LINKACCOUNT("linkaccount", Linkaccount.class, Site.SET_ALL),
	LOGIN("login", Login.class, Site.SET_ALL),
	LOGOUT("logout", Logout.class, Site.SET_ALL),
	MANAGETAGS("managetags", Managetags.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MARKFORTRANSLATION(
			"markfortranslation",
			Markfortranslation.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	MASSMESSAGE("massmessage", Massmessage.class, Site.SET_ALL),
	/** supported by: COMMONS */
	MEDIADETECTION("mediadetection", Mediadetection.class, java.util.EnumSet.of(Site.COMMONS)),
	MERGEHISTORY("mergehistory", Mergehistory.class, Site.SET_ALL),
	MOVE("move", Move.class, Site.SET_ALL),
	/** supported by: MWORG */
	NEWSLETTERSUBSCRIBE(
			"newslettersubscribe", Newslettersubscribe.class, java.util.EnumSet.of(Site.MWORG)),
	OPENSEARCH("opensearch", Opensearch.class, Site.SET_ALL),
	OPTIONS("options", Options.class, Site.SET_ALL),
	/** supported by: EN */
	PAGETRIAGEACTION("pagetriageaction", Pagetriageaction.class, java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGELIST("pagetriagelist", Pagetriagelist.class, java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGESTATS("pagetriagestats", Pagetriagestats.class, java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGETAGCOPYVIO(
			"pagetriagetagcopyvio", Pagetriagetagcopyvio.class, java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGETAGGING("pagetriagetagging", Pagetriagetagging.class, java.util.EnumSet.of(Site.EN)),
	PARAMINFO("paraminfo", Paraminfo.class, Site.SET_ALL),
	PARSE("parse", Parse.class, Site.SET_ALL),
	PATROL("patrol", Patrol.class, Site.SET_ALL),
	PROTECT("protect", Protect.class, Site.SET_ALL),
	PURGE("purge", Purge.class, Site.SET_ALL),
	QUERY("query", Query.class, Site.SET_ALL),
	REMOVEAUTHENTICATIONDATA(
			"removeauthenticationdata", Removeauthenticationdata.class, Site.SET_ALL),
	RESETPASSWORD("resetpassword", Resetpassword.class, Site.SET_ALL),
	/** supported by: EN, DE */
	REVIEW("review", Review.class, java.util.EnumSet.of(Site.EN, Site.DE)),
	REVISIONDELETE("revisiondelete", Revisiondelete.class, Site.SET_ALL),
	ROLLBACK("rollback", Rollback.class, Site.SET_ALL),
	RSD("rsd", Rsd.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	SEARCHTRANSLATIONS(
			"searchtranslations",
			Searchtranslations.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	SETGLOBALACCOUNTSTATUS("setglobalaccountstatus", Setglobalaccountstatus.class, Site.SET_ALL),
	SETNOTIFICATIONTIMESTAMP(
			"setnotificationtimestamp", Setnotificationtimestamp.class, Site.SET_ALL),
	SETPAGELANGUAGE("setpagelanguage", Setpagelanguage.class, Site.SET_ALL),
	SHORTENURL("shortenurl", Shortenurl.class, Site.SET_ALL),
	SITEMATRIX("sitematrix", Sitematrix.class, Site.SET_ALL),
	SPAMBLACKLIST("spamblacklist", Spamblacklist.class, Site.SET_ALL),
	/** supported by: EN, DE */
	STABILIZE("stabilize", Stabilize.class, java.util.EnumSet.of(Site.EN, Site.DE)),
	STREAMCONFIGS("streamconfigs", Streamconfigs.class, Site.SET_ALL),
	STRIKEVOTE("strikevote", Strikevote.class, Site.SET_ALL),
	/** supported by: EN, DE, FR */
	SXDELETE("sxdelete", Sxdelete.class, java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	TAG("tag", Tag.class, Site.SET_ALL),
	TEMPLATEDATA("templatedata", Templatedata.class, Site.SET_ALL),
	THANK("thank", Thank.class, Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	THREADACTION(
			"threadaction",
			Threadaction.class,
			java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	TITLEBLACKLIST("titleblacklist", Titleblacklist.class, Site.SET_ALL),
	TORBLOCK("torblock", Torblock.class, Site.SET_ALL),
	TRANSCODERESET("transcodereset", Transcodereset.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONAIDS(
			"translationaids",
			Translationaids.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONREVIEW(
			"translationreview",
			Translationreview.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONSTATS(
			"translationstats",
			Translationstats.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TTMSERVER(
			"ttmserver",
			Ttmserver.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UNBLOCK("unblock", Unblock.class, Site.SET_ALL),
	UNDELETE("undelete", Undelete.class, Site.SET_ALL),
	UNLINKACCOUNT("unlinkaccount", Unlinkaccount.class, Site.SET_ALL),
	UPLOAD("upload", Upload.class, Site.SET_ALL),
	USERRIGHTS("userrights", Userrights.class, Site.SET_ALL),
	VALIDATEPASSWORD("validatepassword", Validatepassword.class, Site.SET_ALL),
	WATCH("watch", Watch.class, Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA */
	WBAVAILABLEBADGES(
			"wbavailablebadges",
			Wbavailablebadges.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBCHECKCONSTRAINTPARAMETERS(
			"wbcheckconstraintparameters",
			Wbcheckconstraintparameters.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBCHECKCONSTRAINTS(
			"wbcheckconstraints",
			Wbcheckconstraints.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBCREATECLAIM(
			"wbcreateclaim",
			Wbcreateclaim.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBCREATEREDIRECT(
			"wbcreateredirect",
			Wbcreateredirect.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBEDITENTITY(
			"wbeditentity", Wbeditentity.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBFORMATENTITIES(
			"wbformatentities",
			Wbformatentities.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBFORMATVALUE(
			"wbformatvalue",
			Wbformatvalue.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBGETCLAIMS(
			"wbgetclaims", Wbgetclaims.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBGETENTITIES(
			"wbgetentities",
			Wbgetentities.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WBGRAPHQL("wbgraphql", Wbgraphql.class, java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBLINKTITLES(
			"wblinktitles", Wblinktitles.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WBLMERGELEXEMES("wblmergelexemes", Wblmergelexemes.class, java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBMERGEITEMS(
			"wbmergeitems", Wbmergeitems.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBPARSEVALUE(
			"wbparsevalue", Wbparsevalue.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBREMOVECLAIMS(
			"wbremoveclaims",
			Wbremoveclaims.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBREMOVEQUALIFIERS(
			"wbremovequalifiers",
			Wbremovequalifiers.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBREMOVEREFERENCES(
			"wbremovereferences",
			Wbremovereferences.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSEARCHENTITIES(
			"wbsearchentities",
			Wbsearchentities.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETALIASES(
			"wbsetaliases", Wbsetaliases.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETCLAIM("wbsetclaim", Wbsetclaim.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETCLAIMVALUE(
			"wbsetclaimvalue",
			Wbsetclaimvalue.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETDESCRIPTION(
			"wbsetdescription",
			Wbsetdescription.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETLABEL("wbsetlabel", Wbsetlabel.class, java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETQUALIFIER(
			"wbsetqualifier",
			Wbsetqualifier.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETREFERENCE(
			"wbsetreference",
			Wbsetreference.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WBSETSITELINK(
			"wbsetsitelink",
			Wbsetsitelink.class,
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WBSGETSUGGESTIONS(
			"wbsgetsuggestions", Wbsgetsuggestions.class, java.util.EnumSet.of(Site.WIKIDATA)),
	WEBAPP_MANIFEST("webapp-manifest", WebappManifest.class, Site.SET_ALL),
	WEBAUTHN("webauthn", Webauthn.class, Site.SET_ALL),
	/** supported by: EN, COMMONS, MWORG */
	WIKILOVE("wikilove", Wikilove.class, java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.MWORG));
	private final String jsonValue;
	private final Class<? extends MainActionModule> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface MainActionModule extends Module {}

	public static interface ResponseAction<T extends ApiResponse> extends MainActionModule {
		Class<T> responseType();
	}

	public static class MainActionSubmodule extends Submodule<MainAction, MainActionModule> {
		public MainActionSubmodule(MainAction k, MainActionModule v) {
			super(k, v);
		}
	}

	public static MainActionSubmodule createSubmodule(MainActionModule module) {
		return new MainActionSubmodule(
				switch (module) {
					case Abusefiltercheckmatch g -> ABUSEFILTERCHECKMATCH;
					case Abusefilterchecksyntax g -> ABUSEFILTERCHECKSYNTAX;
					case Abusefilterevalexpression g -> ABUSEFILTEREVALEXPRESSION;
					case Abusefilterunblockautopromote g -> ABUSEFILTERUNBLOCKAUTOPROMOTE;
					case Abuselogprivatedetails g -> ABUSELOGPRIVATEDETAILS;
					case Acquiretempusername g -> ACQUIRETEMPUSERNAME;
					case Aggregategroups g -> AGGREGATEGROUPS;
					case Antispoof g -> ANTISPOOF;
					case Block g -> BLOCK;
					case Centralauthtoken g -> CENTRALAUTHTOKEN;
					case Centralnoticecdncacheupdatebanner g -> CENTRALNOTICECDNCACHEUPDATEBANNER;
					case Centralnoticechoicedata g -> CENTRALNOTICECHOICEDATA;
					case Centralnoticequerycampaign g -> CENTRALNOTICEQUERYCAMPAIGN;
					case Changeauthenticationdata g -> CHANGEAUTHENTICATIONDATA;
					case Changecontentmodel g -> CHANGECONTENTMODEL;
					case Checktoken g -> CHECKTOKEN;
					case Clearhasmsg g -> CLEARHASMSG;
					case Clientlogin g -> CLIENTLOGIN;
					case Communityconfigurationedit g -> COMMUNITYCONFIGURATIONEDIT;
					case Compare g -> COMPARE;
					case Createaccount g -> CREATEACCOUNT;
					case Createlocalaccount g -> CREATELOCALACCOUNT;
					case Cxdelete g -> CXDELETE;
					case Cxtoken g -> CXTOKEN;
					case Delete g -> DELETE;
					case Deleteglobalaccount g -> DELETEGLOBALACCOUNT;
					case Discouragetranslation g -> DISCOURAGETRANSLATION;
					case Discussiontoolsedit g -> DISCUSSIONTOOLSEDIT;
					case Discussiontoolsfindcomment g -> DISCUSSIONTOOLSFINDCOMMENT;
					case Discussiontoolsgetsubscriptions g -> DISCUSSIONTOOLSGETSUBSCRIPTIONS;
					case Discussiontoolssubscribe g -> DISCUSSIONTOOLSSUBSCRIBE;
					case Discussiontoolsthank g -> DISCUSSIONTOOLSTHANK;
					case Echocreateevent g -> ECHOCREATEEVENT;
					case Echomarkread g -> ECHOMARKREAD;
					case Echomarkseen g -> ECHOMARKSEEN;
					case Echomute g -> ECHOMUTE;
					case Edit g -> EDIT;
					case Editmassmessagelist g -> EDITMASSMESSAGELIST;
					case Emailuser g -> EMAILUSER;
					case Expandtemplates g -> EXPANDTEMPLATES;
					case Featuredfeed g -> FEATUREDFEED;
					case Feedcontributions g -> FEEDCONTRIBUTIONS;
					case Feedrecentchanges g -> FEEDRECENTCHANGES;
					case Feedthreads g -> FEEDTHREADS;
					case Feedwatchlist g -> FEEDWATCHLIST;
					case Filerevert g -> FILEREVERT;
					case Flagconfig g -> FLAGCONFIG;
					case Flickrblacklist g -> FLICKRBLACKLIST;
					case Flow g -> FLOW;
					case FlowParsoidUtils g -> FLOW_PARSOID_UTILS;
					case Flowthank g -> FLOWTHANK;
					case Globalblock g -> GLOBALBLOCK;
					case Globalpreferenceoverrides g -> GLOBALPREFERENCEOVERRIDES;
					case Globalpreferences g -> GLOBALPREFERENCES;
					case Globaluserrights g -> GLOBALUSERRIGHTS;
					case Groupreview g -> GROUPREVIEW;
					case Growthmanagementorlist g -> GROWTHMANAGEMENTORLIST;
					case Growthmentordashboardupdatedata g -> GROWTHMENTORDASHBOARDUPDATEDATA;
					case Growthsetmenteestatus g -> GROWTHSETMENTEESTATUS;
					case Growthsetmentor g -> GROWTHSETMENTOR;
					case Growthstarmentee g -> GROWTHSTARMENTEE;
					case Help g -> HELP;
					case Homepagequestionstore g -> HOMEPAGEQUESTIONSTORE;
					case Imagerotate g -> IMAGEROTATE;
					case Import g -> IMPORT;
					case Jsonconfig g -> JSONCONFIG;
					case Jsonschema g -> JSONSCHEMA;
					case Languagesearch g -> LANGUAGESEARCH;
					case Linkaccount g -> LINKACCOUNT;
					case Login g -> LOGIN;
					case Logout g -> LOGOUT;
					case Managetags g -> MANAGETAGS;
					case Markfortranslation g -> MARKFORTRANSLATION;
					case Massmessage g -> MASSMESSAGE;
					case Mediadetection g -> MEDIADETECTION;
					case Mergehistory g -> MERGEHISTORY;
					case Move g -> MOVE;
					case Newslettersubscribe g -> NEWSLETTERSUBSCRIBE;
					case Opensearch g -> OPENSEARCH;
					case Options g -> OPTIONS;
					case Pagetriageaction g -> PAGETRIAGEACTION;
					case Pagetriagelist g -> PAGETRIAGELIST;
					case Pagetriagestats g -> PAGETRIAGESTATS;
					case Pagetriagetagcopyvio g -> PAGETRIAGETAGCOPYVIO;
					case Pagetriagetagging g -> PAGETRIAGETAGGING;
					case Paraminfo g -> PARAMINFO;
					case Parse g -> PARSE;
					case Patrol g -> PATROL;
					case Protect g -> PROTECT;
					case Purge g -> PURGE;
					case Query g -> QUERY;
					case Removeauthenticationdata g -> REMOVEAUTHENTICATIONDATA;
					case Resetpassword g -> RESETPASSWORD;
					case Review g -> REVIEW;
					case Revisiondelete g -> REVISIONDELETE;
					case Rollback g -> ROLLBACK;
					case Rsd g -> RSD;
					case Searchtranslations g -> SEARCHTRANSLATIONS;
					case Setglobalaccountstatus g -> SETGLOBALACCOUNTSTATUS;
					case Setnotificationtimestamp g -> SETNOTIFICATIONTIMESTAMP;
					case Setpagelanguage g -> SETPAGELANGUAGE;
					case Shortenurl g -> SHORTENURL;
					case Sitematrix g -> SITEMATRIX;
					case Spamblacklist g -> SPAMBLACKLIST;
					case Stabilize g -> STABILIZE;
					case Streamconfigs g -> STREAMCONFIGS;
					case Strikevote g -> STRIKEVOTE;
					case Sxdelete g -> SXDELETE;
					case Tag g -> TAG;
					case Templatedata g -> TEMPLATEDATA;
					case Thank g -> THANK;
					case Threadaction g -> THREADACTION;
					case Titleblacklist g -> TITLEBLACKLIST;
					case Torblock g -> TORBLOCK;
					case Transcodereset g -> TRANSCODERESET;
					case Translationaids g -> TRANSLATIONAIDS;
					case Translationreview g -> TRANSLATIONREVIEW;
					case Translationstats g -> TRANSLATIONSTATS;
					case Ttmserver g -> TTMSERVER;
					case Unblock g -> UNBLOCK;
					case Undelete g -> UNDELETE;
					case Unlinkaccount g -> UNLINKACCOUNT;
					case Upload g -> UPLOAD;
					case Userrights g -> USERRIGHTS;
					case Validatepassword g -> VALIDATEPASSWORD;
					case Watch g -> WATCH;
					case Wbavailablebadges g -> WBAVAILABLEBADGES;
					case Wbcheckconstraintparameters g -> WBCHECKCONSTRAINTPARAMETERS;
					case Wbcheckconstraints g -> WBCHECKCONSTRAINTS;
					case Wbcreateclaim g -> WBCREATECLAIM;
					case Wbcreateredirect g -> WBCREATEREDIRECT;
					case Wbeditentity g -> WBEDITENTITY;
					case Wbformatentities g -> WBFORMATENTITIES;
					case Wbformatvalue g -> WBFORMATVALUE;
					case Wbgetclaims g -> WBGETCLAIMS;
					case Wbgetentities g -> WBGETENTITIES;
					case Wbgraphql g -> WBGRAPHQL;
					case Wblinktitles g -> WBLINKTITLES;
					case Wblmergelexemes g -> WBLMERGELEXEMES;
					case Wbmergeitems g -> WBMERGEITEMS;
					case Wbparsevalue g -> WBPARSEVALUE;
					case Wbremoveclaims g -> WBREMOVECLAIMS;
					case Wbremovequalifiers g -> WBREMOVEQUALIFIERS;
					case Wbremovereferences g -> WBREMOVEREFERENCES;
					case Wbsearchentities g -> WBSEARCHENTITIES;
					case Wbsetaliases g -> WBSETALIASES;
					case Wbsetclaim g -> WBSETCLAIM;
					case Wbsetclaimvalue g -> WBSETCLAIMVALUE;
					case Wbsetdescription g -> WBSETDESCRIPTION;
					case Wbsetlabel g -> WBSETLABEL;
					case Wbsetqualifier g -> WBSETQUALIFIER;
					case Wbsetreference g -> WBSETREFERENCE;
					case Wbsetsitelink g -> WBSETSITELINK;
					case Wbsgetsuggestions g -> WBSGETSUGGESTIONS;
					case WebappManifest g -> WEBAPP_MANIFEST;
					case Webauthn g -> WEBAUTHN;
					case Wikilove g -> WIKILOVE;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<MainActionSubmodule> createSubmodule(MainActionModule... modules) {
		var result = new ArrayList<MainActionSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}
}

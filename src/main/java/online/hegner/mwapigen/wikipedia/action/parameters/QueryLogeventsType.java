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

/** Filter log entries to only this type. */
@Getter
@RequiredArgsConstructor
public enum QueryLogeventsType {
	EMPTY("", Site.SET_ALL),
	ABUSEFILTER("abusefilter", Site.SET_ALL),
	ABUSEFILTER_PROTECTED_VARS("abusefilter-protected-vars", Site.SET_ALL),
	ABUSEFILTERBLOCKEDDOMAINHIT("abusefilterblockeddomainhit", Site.SET_ALL),
	ABUSEFILTERPRIVATEDETAILS("abusefilterprivatedetails", Site.SET_ALL),
	BLOCK("block", Site.SET_ALL),
	CHECKUSER_TEMPORARY_ACCOUNT("checkuser-temporary-account", Site.SET_ALL),
	/** supported by: META, MWORG */
	COMMUNITYREQUESTS("communityrequests", java.util.EnumSet.of(Site.META, Site.MWORG)),
	CONTENTMODEL("contentmodel", Site.SET_ALL),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, META, MWORG */
	CREATE(
			"create",
			java.util.EnumSet.of(
					Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.META, Site.MWORG)),
	DEFERREDBLOCK("deferredblock", Site.SET_ALL),
	DELETE("delete", Site.SET_ALL),
	GBLBLOCK("gblblock", Site.SET_ALL),
	GBLRENAME("gblrename", Site.SET_ALL),
	GBLRIGHTS("gblrights", Site.SET_ALL),
	GLOBALAUTH("globalauth", Site.SET_ALL),
	/** supported by: EN, DE, FR, WIKIDATA */
	GROWTHEXPERIMENTS(
			"growthexperiments", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	IMPORT("import", Site.SET_ALL),
	INTERWIKI("interwiki", Site.SET_ALL),
	IPINFO("ipinfo", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, MWORG */
	LIQUIDTHREADS("liquidthreads", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	MANAGETAGS("managetags", Site.SET_ALL),
	MASSMESSAGE("massmessage", Site.SET_ALL),
	MERGE("merge", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	MESSAGEBUNDLE(
			"messagebundle",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	MOVE("move", Site.SET_ALL),
	/** supported by: META */
	MWOAUTHCONSUMER("mwoauthconsumer", java.util.EnumSet.of(Site.META)),
	/** supported by: MWORG */
	NEWSLETTER("newsletter", java.util.EnumSet.of(Site.MWORG)),
	NEWUSERS("newusers", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	NOTIFYTRANSLATORS(
			"notifytranslators",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	OATH("oath", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGELANG("pagelang", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	PAGETRANSLATION(
			"pagetranslation",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: EN */
	PAGETRIAGE_COPYVIO("pagetriage-copyvio", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	PAGETRIAGE_CURATION("pagetriage-curation", java.util.EnumSet.of(Site.EN)),
	PATROL("patrol", Site.SET_ALL),
	PROTECT("protect", Site.SET_ALL),
	RENAMEUSER("renameuser", Site.SET_ALL),
	/** supported by: EN, DE */
	REVIEW("review", java.util.EnumSet.of(Site.EN, Site.DE)),
	RIGHTS("rights", Site.SET_ALL),
	SPAMBLACKLIST("spamblacklist", Site.SET_ALL),
	/** supported by: EN, DE */
	STABLE("stable", java.util.EnumSet.of(Site.EN, Site.DE)),
	SUPPRESS("suppress", Site.SET_ALL),
	TAG("tag", Site.SET_ALL),
	THANKS("thanks", Site.SET_ALL),
	TIMEDMEDIAHANDLER("timedmediahandler", Site.SET_ALL),
	TITLEBLACKLIST("titleblacklist", Site.SET_ALL),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATIONREVIEW(
			"translationreview",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	UPLOAD("upload", Site.SET_ALL),
	URLSHORTENER("urlshortener", Site.SET_ALL),
	USERMERGE("usermerge", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

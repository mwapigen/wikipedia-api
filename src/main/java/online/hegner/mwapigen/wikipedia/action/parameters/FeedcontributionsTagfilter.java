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

/** Only show contributions that have these tags. */
@Getter
@RequiredArgsConstructor
public enum FeedcontributionsTagfilter {
	/** supported by: EN_WIKTIONARY */
	_SH("-sh", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	_TH("-th", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	_VIJA("-vija", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	V_0XBLOCKMESSAGE("0xBlockMessage", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	ACDC("ACDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	AFCH("AFCH", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	AI_GENERATED_SOURCE("AI-generated source", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	AJSBULKRENAME("AJSBulkRename", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	ANV("ANV?", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN, FR, COMMONS, META, MWORG */
	AWB("AWB", java.util.EnumSet.of(Site.EN, Site.FR, Site.COMMONS, Site.META, Site.MWORG)),
	/** supported by: COMMONS */
	ABUSEFILTER_SMILEY("Abusefilter: Smiley", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE(
			"Addition of protection template to non-protected page", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR, COMMONS */
	ADIUTOR("Adiutor", java.util.EnumSet.of(Site.FR, Site.COMMONS)),
	/** supported by: FR */
	AJOUT_D_UN_SITE_WEB_AVEC_UNE_EXTENSION_GRATUITE(
			"Ajout d'un site web avec une extension gratuite", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	ANTIVANDAL_SCRIPT("AntiVandal script", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	ARABIC_PRESENTATION_FORMS(
			"Arabic Presentation Forms", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI(
			"Automatic update from connected wiki", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	BADASL("BadASL", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BADUKJA("BadUKJa", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	BANDEAUXCATEGORIES("BandeauxCategories", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	BANDEAUXEBAUCHES("BandeauxEbauches", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	BANDEAUXPORTAILS("BandeauxPortails", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS, WIKIDATA, MWORG */
	BLOCKED_USER_EDITING_OWN_TALK_PAGE(
			"Blocked user editing own talk page",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: COMMONS */
	BOTSDC("BotSDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	C_HELPER("C-helper", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	CVPI("CVPI", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	CW_ENGLISH_CONVERTER("CW-English-Converter", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	CARACT_RES_UNICODE_DANS_LE_TITRE_D_ARTICLE_OU_DANS_LE_NOM_DE_COMPTE(
			"Caractères unicode dans le titre d'article ou dans le nom de compte",
			java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	CAT_A_LOT("Cat-a-lot", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	CATEGORYBATCHMANAGER("CategoryBatchManager", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	CITING_PREDATORY_OPEN_ACCESS_JOURNAL(
			"Citing predatory open access journal", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	CONNECTING_SENSES("Connecting-Senses", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	CONTEST_OR_EDITATHON("Contest or editathon", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	COPYVIOIP("CopyvioIP", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	CZECH_AUTHORITIES_SYNC("Czech-Authorities-Sync", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	DEPICTASSIST("DepictAssist", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	DEPUTY("Deputy", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	END_OF_PAGE_TEXT("End of page text", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	ENHANCEDSTASH("EnhancedStash", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	EXTERNAL_LINK_ADDED_TO_DISAMBIGUATION_PAGE(
			"External Link added to disambiguation page", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	EXTRANEOUS_FORMATTING("Extraneous formatting", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	FILEIMPORTER("FileImporter", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	FILEREMOVAL("FileRemoval", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	FILTRE_340("Filtre 340", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	GROS_AJOUT("Gros ajout", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN, COMMONS */
	HOTCAT("HotCat", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: FR */
	HOTCATS("HotCats", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	IA("IA", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	INFOBOXEXPORT_GADGET("InfoboxExport gadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	ISA("Isa", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, META */
	JWB("JWB", java.util.EnumSet.of(Site.EN, Site.META)),
	/** supported by: COMMONS */
	LTA("LTA", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	LADIN("Ladin", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	LARGE_UPLOAD_BY_A_NEW_USER("Large upload by a new user", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	LICENSE_REVIEW_BY_NON_IMAGE_REVIEWERS(
			"License review by non-Image-reviewers", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	LIVERC("LiveRC", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	LOGO_WITH_QUESTIONABLE_LICENSE(
			"Logo with questionable license", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	MASSUNDOV("MassUndoV", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: META */
	NEW_ARTICLE_WITHOUT_CATEGORIES_OR_TEMPLATES(
			"New article without categories or templates", java.util.EnumSet.of(Site.META)),
	/** supported by: EN */
	NEW_USER_ADDING_PROTECTION_TEMPLATE(
			"New user adding protection template", java.util.EnumSet.of(Site.EN)),
	/** supported by: MWORG */
	NEW_USER_EDITING_PROJECT_PAGE(
			"New user editing project page", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: COMMONS */
	NEW_USER_RAPIDLY_UPLOADING_FILES(
			"New user rapidly uploading files", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	NEWNUM("NewNum", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	NEWCOMER_TASK("Newcomer task", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	NMCATNOEN("NmCatNoEn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	NTSAMR("Ntsamr", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_1003("OAuth CID: 1003", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_1013("OAuth CID: 1013", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, FR, WIKIDATA */
	OAUTH_CID_1015("OAuth CID: 1015", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, FR */
	OAUTH_CID_1024("OAuth CID: 1024", java.util.EnumSet.of(Site.EN, Site.FR)),
	/** supported by: WIKIDATA */
	OAUTH_CID_10279("OAuth CID: 10279", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_10287("OAuth CID: 10287", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1029("OAuth CID: 1029", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1059("OAuth CID: 1059", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1062("OAuth CID: 1062", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, FR, COMMONS */
	OAUTH_CID_10649("OAuth CID: 10649", java.util.EnumSet.of(Site.EN, Site.FR, Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_10695("OAuth CID: 10695", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1077("OAuth CID: 1077", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1086("OAuth CID: 1086", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_10974("OAuth CID: 10974", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1099("OAuth CID: 1099", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1109("OAuth CID: 1109", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1114("OAuth CID: 1114", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_11183("OAuth CID: 11183", java.util.EnumSet.of(Site.META)),
	/** supported by: META */
	OAUTH_CID_1133("OAuth CID: 1133", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1137("OAuth CID: 1137", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1140("OAuth CID: 1140", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_115("OAuth CID: 115", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1155("OAuth CID: 1155", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_116("OAuth CID: 116", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1164("OAuth CID: 1164", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1165("OAuth CID: 1165", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1181("OAuth CID: 1181", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS, META, MWORG */
	OAUTH_CID_1188(
			"OAuth CID: 1188", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.META, Site.MWORG)),
	/** supported by: COMMONS */
	OAUTH_CID_1190("OAuth CID: 1190", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1192("OAuth CID: 1192", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1193("OAuth CID: 1193", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_12070("OAuth CID: 12070", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1217("OAuth CID: 1217", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1219("OAuth CID: 1219", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1220("OAuth CID: 1220", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1221("OAuth CID: 1221", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_1224("OAuth CID: 1224", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1228("OAuth CID: 1228", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1229("OAuth CID: 1229", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1231("OAuth CID: 1231", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1232("OAuth CID: 1232", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_1234("OAuth CID: 1234", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1241("OAuth CID: 1241", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA, META */
	OAUTH_CID_12415("OAuth CID: 12415", java.util.EnumSet.of(Site.WIKIDATA, Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1245("OAuth CID: 1245", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1253("OAuth CID: 1253", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_12543("OAuth CID: 12543", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	OAUTH_CID_1261(
			"OAuth CID: 1261",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS */
	OAUTH_CID_1268("OAuth CID: 1268", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META */
	OAUTH_CID_1277(
			"OAuth CID: 1277",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_128("OAuth CID: 128", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1281("OAuth CID: 1281", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1285("OAuth CID: 1285", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_12939("OAuth CID: 12939", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1303("OAuth CID: 1303", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_13063("OAuth CID: 13063", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1311("OAuth CID: 1311", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_13118("OAuth CID: 13118", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1313("OAuth CID: 1313", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_13138("OAuth CID: 13138", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1314("OAuth CID: 1314", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_13141("OAuth CID: 13141", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_13149("OAuth CID: 13149", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1317("OAuth CID: 1317", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_13185("OAuth CID: 13185", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_1321("OAuth CID: 1321", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1322("OAuth CID: 1322", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1327("OAuth CID: 1327", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_13275("OAuth CID: 13275", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1329("OAuth CID: 1329", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_13291("OAuth CID: 13291", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1337("OAuth CID: 1337", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1348("OAuth CID: 1348", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1349("OAuth CID: 1349", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_13506("OAuth CID: 13506", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_1351("OAuth CID: 1351", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OAUTH_CID_1352("OAuth CID: 1352", Site.SET_ALL),
	/** supported by: WIKIDATA */
	OAUTH_CID_1358("OAuth CID: 1358", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_1359("OAuth CID: 1359", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_13623("OAuth CID: 13623", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1365("OAuth CID: 1365", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_1366("OAuth CID: 1366", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_13699("OAuth CID: 13699", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1372("OAuth CID: 1372", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1378("OAuth CID: 1378", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1389("OAuth CID: 1389", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_1393("OAuth CID: 1393", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_13933("OAuth CID: 13933", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1404("OAuth CID: 1404", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_14129("OAuth CID: 14129", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_1413("OAuth CID: 1413", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1417("OAuth CID: 1417", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_142("OAuth CID: 142", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_1424("OAuth CID: 1424", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1425("OAuth CID: 1425", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1427("OAuth CID: 1427", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_14283("OAuth CID: 14283", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_14358("OAuth CID: 14358", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, META */
	OAUTH_CID_1436("OAuth CID: 1436", java.util.EnumSet.of(Site.EN, Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1439("OAuth CID: 1439", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_144("OAuth CID: 144", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1441("OAuth CID: 1441", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1445("OAuth CID: 1445", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_14478("OAuth CID: 14478", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_14507("OAuth CID: 14507", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1452("OAuth CID: 1452", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_1453("OAuth CID: 1453", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_14580("OAuth CID: 14580", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_14614("OAuth CID: 14614", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1469("OAuth CID: 1469", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_14740("OAuth CID: 14740", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_14751("OAuth CID: 14751", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_14768("OAuth CID: 14768", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, COMMONS, WIKIDATA */
	OAUTH_CID_14811(
			"OAuth CID: 14811",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_14826("OAuth CID: 14826", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_14996("OAuth CID: 14996", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_150("OAuth CID: 150", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_15010("OAuth CID: 15010", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_15019("OAuth CID: 15019", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_15026("OAuth CID: 15026", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1503("OAuth CID: 1503", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_151("OAuth CID: 151", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_1510("OAuth CID: 1510", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_15303("OAuth CID: 15303", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_154("OAuth CID: 154", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_15506("OAuth CID: 15506", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_15516("OAuth CID: 15516", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_15546("OAuth CID: 15546", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_15575("OAuth CID: 15575", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1558("OAuth CID: 1558", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1561("OAuth CID: 1561", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1566("OAuth CID: 1566", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_157("OAuth CID: 157", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_15707("OAuth CID: 15707", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_15708("OAuth CID: 15708", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	OAUTH_CID_1571("OAuth CID: 1571", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	OAUTH_CID_159("OAuth CID: 159", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1594("OAuth CID: 1594", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1614("OAuth CID: 1614", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1626("OAuth CID: 1626", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_16266("OAuth CID: 16266", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1629("OAuth CID: 1629", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_163("OAuth CID: 163", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_16301("OAuth CID: 16301", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_16332("OAuth CID: 16332", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_16470("OAuth CID: 16470", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_16483("OAuth CID: 16483", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_16507("OAuth CID: 16507", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_16534("OAuth CID: 16534", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_16567("OAuth CID: 16567", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1666("OAuth CID: 1666", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_16734("OAuth CID: 16734", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1676("OAuth CID: 1676", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1677("OAuth CID: 1677", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1678("OAuth CID: 1678", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, COMMONS, META */
	OAUTH_CID_16794("OAuth CID: 16794", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_168("OAuth CID: 168", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_16857("OAuth CID: 16857", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1689("OAuth CID: 1689", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1692("OAuth CID: 1692", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1695("OAuth CID: 1695", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1696("OAuth CID: 1696", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1700("OAuth CID: 1700", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_1702("OAuth CID: 1702", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, COMMONS, META */
	OAUTH_CID_1703(
			"OAuth CID: 1703",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.META)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META */
	OAUTH_CID_17034(
			"OAuth CID: 17034",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1704("OAuth CID: 1704", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17086("OAuth CID: 17086", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
	OAUTH_CID_17091(
			"OAuth CID: 17091",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17099("OAuth CID: 17099", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR */
	OAUTH_CID_17154("OAuth CID: 17154", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: COMMONS */
	OAUTH_CID_17231("OAuth CID: 17231", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_17252("OAuth CID: 17252", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_17291("OAuth CID: 17291", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1732("OAuth CID: 1732", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_17336("OAuth CID: 17336", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17337("OAuth CID: 17337", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17344("OAuth CID: 17344", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1735("OAuth CID: 1735", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, META */
	OAUTH_CID_17361("OAuth CID: 17361", java.util.EnumSet.of(Site.EN, Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_17362("OAuth CID: 17362", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17378("OAuth CID: 17378", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1738("OAuth CID: 1738", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1739("OAuth CID: 1739", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1740("OAuth CID: 1740", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17401("OAuth CID: 17401", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_17435("OAuth CID: 17435", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17436("OAuth CID: 17436", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1744("OAuth CID: 1744", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_1745("OAuth CID: 1745", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17473("OAuth CID: 17473", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17506("OAuth CID: 17506", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_17532("OAuth CID: 17532", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_17546("OAuth CID: 17546", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1757("OAuth CID: 1757", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1762("OAuth CID: 1762", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17646("OAuth CID: 17646", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17647("OAuth CID: 17647", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_17648("OAuth CID: 17648", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1767("OAuth CID: 1767", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1768("OAuth CID: 1768", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_1770("OAuth CID: 1770", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1771("OAuth CID: 1771", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_17716("OAuth CID: 17716", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17721("OAuth CID: 17721", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, META */
	OAUTH_CID_17725("OAuth CID: 17725", java.util.EnumSet.of(Site.EN, Site.META)),
	/** supported by: EN, FR, COMMONS */
	OAUTH_CID_17726("OAuth CID: 17726", java.util.EnumSet.of(Site.EN, Site.FR, Site.COMMONS)),
	/** supported by: EN, META */
	OAUTH_CID_17755("OAuth CID: 17755", java.util.EnumSet.of(Site.EN, Site.META)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_1776("OAuth CID: 1776", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_17775("OAuth CID: 17775", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17782("OAuth CID: 17782", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_1779("OAuth CID: 1779", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1780("OAuth CID: 1780", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17809("OAuth CID: 17809", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_17814("OAuth CID: 17814", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17839("OAuth CID: 17839", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META */
	OAUTH_CID_1784(
			"OAuth CID: 1784",
			java.util.EnumSet.of(
					Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1786("OAuth CID: 1786", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17871("OAuth CID: 17871", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_17886("OAuth CID: 17886", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1789("OAuth CID: 1789", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17919("OAuth CID: 17919", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_17941("OAuth CID: 17941", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_17950("OAuth CID: 17950", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1798("OAuth CID: 1798", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_17980("OAuth CID: 17980", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_17981("OAuth CID: 17981", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_17991("OAuth CID: 17991", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18("OAuth CID: 18", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18008("OAuth CID: 18008", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18015("OAuth CID: 18015", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18016("OAuth CID: 18016", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18019("OAuth CID: 18019", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META */
	OAUTH_CID_1804(
			"OAuth CID: 1804",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META)),
	OAUTH_CID_1805("OAuth CID: 1805", Site.SET_ALL),
	/** supported by: EN, DE, MWORG */
	OAUTH_CID_1809("OAuth CID: 1809", java.util.EnumSet.of(Site.EN, Site.DE, Site.MWORG)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18153("OAuth CID: 18153", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18261("OAuth CID: 18261", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18267("OAuth CID: 18267", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18268("OAuth CID: 18268", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_1828("OAuth CID: 1828", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1830("OAuth CID: 1830", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1831("OAuth CID: 1831", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18314("OAuth CID: 18314", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1832("OAuth CID: 1832", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1833("OAuth CID: 1833", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1835("OAuth CID: 1835", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1838("OAuth CID: 1838", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1839("OAuth CID: 1839", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: META */
	OAUTH_CID_18392("OAuth CID: 18392", java.util.EnumSet.of(Site.META)),
	/** supported by: META */
	OAUTH_CID_18397("OAuth CID: 18397", java.util.EnumSet.of(Site.META)),
	OAUTH_CID_1841("OAuth CID: 1841", Site.SET_ALL),
	/** supported by: COMMONS */
	OAUTH_CID_1842("OAuth CID: 1842", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_18424("OAuth CID: 18424", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18445("OAuth CID: 18445", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18465("OAuth CID: 18465", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18487("OAuth CID: 18487", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18506("OAuth CID: 18506", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18517("OAuth CID: 18517", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1852("OAuth CID: 1852", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1853("OAuth CID: 1853", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_18533("OAuth CID: 18533", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18536("OAuth CID: 18536", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1855("OAuth CID: 1855", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1857("OAuth CID: 1857", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_18597("OAuth CID: 18597", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_18605("OAuth CID: 18605", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18617("OAuth CID: 18617", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18620("OAuth CID: 18620", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18625("OAuth CID: 18625", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18656("OAuth CID: 18656", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18657("OAuth CID: 18657", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_18670("OAuth CID: 18670", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_18671("OAuth CID: 18671", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18689("OAuth CID: 18689", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18696("OAuth CID: 18696", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1872("OAuth CID: 1872", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18721("OAuth CID: 18721", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, EN_WIKTIONARY, COMMONS */
	OAUTH_CID_18742(
			"OAuth CID: 18742", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18764("OAuth CID: 18764", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18772("OAuth CID: 18772", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_18773("OAuth CID: 18773", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_18794("OAuth CID: 18794", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18796("OAuth CID: 18796", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_18807("OAuth CID: 18807", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18821("OAuth CID: 18821", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18829("OAuth CID: 18829", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18832("OAuth CID: 18832", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: META */
	OAUTH_CID_18840("OAuth CID: 18840", java.util.EnumSet.of(Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_18843("OAuth CID: 18843", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, FR, WIKIDATA */
	OAUTH_CID_1887("OAuth CID: 1887", java.util.EnumSet.of(Site.EN, Site.FR, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18873("OAuth CID: 18873", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18889("OAuth CID: 18889", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18896("OAuth CID: 18896", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: DE */
	OAUTH_CID_18898("OAuth CID: 18898", java.util.EnumSet.of(Site.DE)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18932("OAuth CID: 18932", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18948("OAuth CID: 18948", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_18952("OAuth CID: 18952", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_18973("OAuth CID: 18973", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_18976("OAuth CID: 18976", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_19("OAuth CID: 19", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_1901("OAuth CID: 1901", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
	OAUTH_CID_1904(
			"OAuth CID: 1904",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19042("OAuth CID: 19042", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19061("OAuth CID: 19061", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_19084("OAuth CID: 19084", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19090("OAuth CID: 19090", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1910("OAuth CID: 1910", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19113("OAuth CID: 19113", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19133("OAuth CID: 19133", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19157("OAuth CID: 19157", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_1919("OAuth CID: 1919", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19215("OAuth CID: 19215", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1932("OAuth CID: 1932", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_19324("OAuth CID: 19324", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_19327("OAuth CID: 19327", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_19330("OAuth CID: 19330", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_19358("OAuth CID: 19358", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_19366("OAuth CID: 19366", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_19385("OAuth CID: 19385", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19397("OAuth CID: 19397", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_194("OAuth CID: 194", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_19426("OAuth CID: 19426", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_19438("OAuth CID: 19438", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_19452("OAuth CID: 19452", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_19480("OAuth CID: 19480", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19482("OAuth CID: 19482", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_19535("OAuth CID: 19535", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19583("OAuth CID: 19583", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_19591("OAuth CID: 19591", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19612("OAuth CID: 19612", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19632("OAuth CID: 19632", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_19707("OAuth CID: 19707", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_19722("OAuth CID: 19722", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_1973("OAuth CID: 1973", java.util.EnumSet.of(Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_1975("OAuth CID: 1975", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	OAUTH_CID_1976("OAuth CID: 1976", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19784("OAuth CID: 19784", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_19792("OAuth CID: 19792", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_19811("OAuth CID: 19811", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19849("OAuth CID: 19849", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19887("OAuth CID: 19887", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_19918("OAuth CID: 19918", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19920("OAuth CID: 19920", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_19921("OAuth CID: 19921", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_19923("OAuth CID: 19923", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_1993("OAuth CID: 1993", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_19936("OAuth CID: 19936", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_19971("OAuth CID: 19971", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20014("OAuth CID: 20014", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20016("OAuth CID: 20016", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20046("OAuth CID: 20046", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_20051("OAuth CID: 20051", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20057("OAuth CID: 20057", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_2008("OAuth CID: 2008", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, FR, COMMONS */
	OAUTH_CID_20097("OAuth CID: 20097", java.util.EnumSet.of(Site.EN, Site.FR, Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_20109("OAuth CID: 20109", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_20140("OAuth CID: 20140", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_20149("OAuth CID: 20149", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20153("OAuth CID: 20153", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_20183("OAuth CID: 20183", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_20195("OAuth CID: 20195", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20199("OAuth CID: 20199", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: META */
	OAUTH_CID_2021("OAuth CID: 2021", java.util.EnumSet.of(Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_20219("OAuth CID: 20219", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: META */
	OAUTH_CID_20231("OAuth CID: 20231", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2024("OAuth CID: 2024", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_20240("OAuth CID: 20240", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2027("OAuth CID: 2027", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20285("OAuth CID: 20285", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20298("OAuth CID: 20298", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_20323("OAuth CID: 20323", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_20328("OAuth CID: 20328", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_20384("OAuth CID: 20384", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2039("OAuth CID: 2039", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_20407("OAuth CID: 20407", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2045("OAuth CID: 2045", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2046("OAuth CID: 2046", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20480("OAuth CID: 20480", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_20500("OAuth CID: 20500", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_20501("OAuth CID: 20501", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: META */
	OAUTH_CID_20540("OAuth CID: 20540", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2055("OAuth CID: 2055", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_20554("OAuth CID: 20554", java.util.EnumSet.of(Site.EN)),
	/** supported by: META */
	OAUTH_CID_20559("OAuth CID: 20559", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20577("OAuth CID: 20577", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_206("OAuth CID: 206", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20621("OAuth CID: 20621", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20689("OAuth CID: 20689", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: MWORG */
	OAUTH_CID_2071("OAuth CID: 2071", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: COMMONS */
	OAUTH_CID_20729("OAuth CID: 20729", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20737("OAuth CID: 20737", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20820("OAuth CID: 20820", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_20868("OAuth CID: 20868", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20912("OAuth CID: 20912", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20916("OAuth CID: 20916", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_20923("OAuth CID: 20923", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_20949("OAuth CID: 20949", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_20960("OAuth CID: 20960", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, MWORG */
	OAUTH_CID_21("OAuth CID: 21", java.util.EnumSet.of(Site.EN, Site.MWORG)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2103("OAuth CID: 2103", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_21079("OAuth CID: 21079", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_21092("OAuth CID: 21092", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_21094("OAuth CID: 21094", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_211("OAuth CID: 211", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2116("OAuth CID: 2116", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_212("OAuth CID: 212", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2123("OAuth CID: 2123", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_2126("OAuth CID: 2126", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2138("OAuth CID: 2138", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2144("OAuth CID: 2144", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_2179("OAuth CID: 2179", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_218("OAuth CID: 218", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2186("OAuth CID: 2186", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2189("OAuth CID: 2189", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2195("OAuth CID: 2195", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2203("OAuth CID: 2203", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2221("OAuth CID: 2221", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2228("OAuth CID: 2228", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2231("OAuth CID: 2231", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2243("OAuth CID: 2243", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2271("OAuth CID: 2271", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2322("OAuth CID: 2322", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2343("OAuth CID: 2343", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2348("OAuth CID: 2348", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_236("OAuth CID: 236", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2361("OAuth CID: 2361", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2386("OAuth CID: 2386", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2389("OAuth CID: 2389", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_239("OAuth CID: 239", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_2394("OAuth CID: 2394", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_2395("OAuth CID: 2395", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2397("OAuth CID: 2397", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2398("OAuth CID: 2398", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2399("OAuth CID: 2399", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2400("OAuth CID: 2400", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2403("OAuth CID: 2403", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2404("OAuth CID: 2404", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2405("OAuth CID: 2405", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2406("OAuth CID: 2406", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2413("OAuth CID: 2413", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2440("OAuth CID: 2440", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2450("OAuth CID: 2450", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2459("OAuth CID: 2459", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2499("OAuth CID: 2499", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_25("OAuth CID: 25", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_251("OAuth CID: 251", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_252("OAuth CID: 252", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2527("OAuth CID: 2527", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2551("OAuth CID: 2551", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2573("OAuth CID: 2573", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2576("OAuth CID: 2576", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_259("OAuth CID: 259", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_261("OAuth CID: 261", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_263("OAuth CID: 263", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_2641("OAuth CID: 2641", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_2642("OAuth CID: 2642", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2659("OAuth CID: 2659", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_27("OAuth CID: 27", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2718("OAuth CID: 2718", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_274("OAuth CID: 274", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2740("OAuth CID: 2740", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_278("OAuth CID: 278", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_2786("OAuth CID: 2786", java.util.EnumSet.of(Site.EN)),
	/** supported by: META */
	OAUTH_CID_2843("OAuth CID: 2843", java.util.EnumSet.of(Site.META)),
	/** supported by: EN */
	OAUTH_CID_285("OAuth CID: 285", java.util.EnumSet.of(Site.EN)),
	/** supported by: META */
	OAUTH_CID_2865("OAuth CID: 2865", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	OAUTH_CID_29("OAuth CID: 29", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_2922("OAuth CID: 2922", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_2928("OAuth CID: 2928", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_2932("OAuth CID: 2932", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_2937("OAuth CID: 2937", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_2938("OAuth CID: 2938", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_2951("OAuth CID: 2951", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_297("OAuth CID: 297", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_3006("OAuth CID: 3006", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_306("OAuth CID: 306", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_3060("OAuth CID: 3060", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_3067("OAuth CID: 3067", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_308("OAuth CID: 308", java.util.EnumSet.of(Site.META)),
	/** supported by: MWORG */
	OAUTH_CID_31("OAuth CID: 31", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: EN */
	OAUTH_CID_3113("OAuth CID: 3113", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_314("OAuth CID: 314", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_3154("OAuth CID: 3154", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_317("OAuth CID: 317", java.util.EnumSet.of(Site.META)),
	/** supported by: EN */
	OAUTH_CID_320("OAuth CID: 320", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_3201("OAuth CID: 3201", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_323("OAuth CID: 323", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	OAUTH_CID_3251("OAuth CID: 3251", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: WIKIDATA */
	OAUTH_CID_336("OAuth CID: 336", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_3404("OAuth CID: 3404", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_3415("OAuth CID: 3415", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_346("OAuth CID: 346", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_350("OAuth CID: 350", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR, WIKIDATA */
	OAUTH_CID_351("OAuth CID: 351", java.util.EnumSet.of(Site.FR, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_357("OAuth CID: 357", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_359("OAuth CID: 359", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_3599("OAuth CID: 3599", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_3651("OAuth CID: 3651", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_3695("OAuth CID: 3695", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META */
	OAUTH_CID_3711(
			"OAuth CID: 3711",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META)),
	/** supported by: EN */
	OAUTH_CID_376("OAuth CID: 376", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_378("OAuth CID: 378", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_3795("OAuth CID: 3795", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_392("OAuth CID: 392", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_394("OAuth CID: 394", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_40("OAuth CID: 40", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_408("OAuth CID: 408", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, FR, COMMONS */
	OAUTH_CID_410("OAuth CID: 410", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_4182("OAuth CID: 4182", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_4185("OAuth CID: 4185", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, META */
	OAUTH_CID_42("OAuth CID: 42", java.util.EnumSet.of(Site.COMMONS, Site.META)),
	OAUTH_CID_429("OAuth CID: 429", Site.SET_ALL),
	/** supported by: META, MWORG */
	OAUTH_CID_4458("OAuth CID: 4458", java.util.EnumSet.of(Site.META, Site.MWORG)),
	/** supported by: EN */
	OAUTH_CID_4476("OAuth CID: 4476", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_454("OAuth CID: 454", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_462("OAuth CID: 462", java.util.EnumSet.of(Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_4651("OAuth CID: 4651", java.util.EnumSet.of(Site.COMMONS)),
	OAUTH_CID_4664("OAuth CID: 4664", Site.SET_ALL),
	/** supported by: EN */
	OAUTH_CID_473("OAuth CID: 473", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_484("OAuth CID: 484", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_496("OAuth CID: 496", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_4978("OAuth CID: 4978", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_4986("OAuth CID: 4986", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_5125("OAuth CID: 5125", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_5210("OAuth CID: 5210", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_5228("OAuth CID: 5228", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_5282("OAuth CID: 5282", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_5309("OAuth CID: 5309", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_5315("OAuth CID: 5315", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_538("OAuth CID: 538", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_5385("OAuth CID: 5385", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_540("OAuth CID: 540", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_5416("OAuth CID: 5416", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_542("OAuth CID: 542", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_543("OAuth CID: 543", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_544("OAuth CID: 544", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
	OAUTH_CID_5481(
			"OAuth CID: 5481",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: WIKIDATA */
	OAUTH_CID_5553("OAuth CID: 5553", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_563("OAuth CID: 563", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_5710("OAuth CID: 5710", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_5731("OAuth CID: 5731", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_5738("OAuth CID: 5738", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_5765("OAuth CID: 5765", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_579("OAuth CID: 579", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
	OAUTH_CID_593(
			"OAuth CID: 593",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_5966("OAuth CID: 5966", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_5971("OAuth CID: 5971", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS, META */
	OAUTH_CID_60("OAuth CID: 60", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_6093("OAuth CID: 6093", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_612("OAuth CID: 612", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_6125("OAuth CID: 6125", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_619("OAuth CID: 619", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_628("OAuth CID: 628", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_6361("OAuth CID: 6361", java.util.EnumSet.of(Site.COMMONS)),
	OAUTH_CID_6365("OAuth CID: 6365", Site.SET_ALL),
	/** supported by: WIKIDATA */
	OAUTH_CID_639("OAuth CID: 639", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, COMMONS */
	OAUTH_CID_64("OAuth CID: 64", java.util.EnumSet.of(Site.EN, Site.DE, Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_6442("OAuth CID: 6442", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	OAUTH_CID_651("OAuth CID: 651", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: WIKIDATA */
	OAUTH_CID_653("OAuth CID: 653", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_6544("OAuth CID: 6544", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_657("OAuth CID: 657", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_6609("OAuth CID: 6609", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_6640("OAuth CID: 6640", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, COMMONS, WIKIDATA */
	OAUTH_CID_67("OAuth CID: 67", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_670("OAuth CID: 670", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, DE, FR, WIKIDATA */
	OAUTH_CID_678("OAuth CID: 678", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_679("OAuth CID: 679", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_68("OAuth CID: 68", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_6904("OAuth CID: 6904", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_6969("OAuth CID: 6969", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_6972("OAuth CID: 6972", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_699("OAuth CID: 699", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_7093("OAuth CID: 7093", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_72("OAuth CID: 72", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_722("OAuth CID: 722", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_737("OAuth CID: 737", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, EN_WIKTIONARY, COMMONS, META */
	OAUTH_CID_76(
			"OAuth CID: 76",
			java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.COMMONS, Site.META)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_7626("OAuth CID: 7626", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_7644("OAuth CID: 7644", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_7699("OAuth CID: 7699", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_772("OAuth CID: 772", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	OAUTH_CID_774("OAuth CID: 774", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	OAUTH_CID_775("OAuth CID: 775", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	OAUTH_CID_804("OAuth CID: 804", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_809("OAuth CID: 809", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_81("OAuth CID: 81", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_812("OAuth CID: 812", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_815("OAuth CID: 815", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_8161("OAuth CID: 8161", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_817("OAuth CID: 817", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_8182("OAuth CID: 8182", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_8209("OAuth CID: 8209", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_821("OAuth CID: 821", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_8214("OAuth CID: 8214", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_8283("OAuth CID: 8283", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_834("OAuth CID: 834", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_8356("OAuth CID: 8356", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_837("OAuth CID: 837", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_839("OAuth CID: 839", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_8393("OAuth CID: 8393", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_843("OAuth CID: 843", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_8472("OAuth CID: 8472", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_849("OAuth CID: 849", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_85("OAuth CID: 85", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_859("OAuth CID: 859", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	OAUTH_CID_860("OAuth CID: 860", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OAUTH_CID_861("OAuth CID: 861", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	OAUTH_CID_8631("OAuth CID: 8631", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_864("OAuth CID: 864", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_8655("OAuth CID: 8655", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_8698("OAuth CID: 8698", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_874("OAuth CID: 874", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OAUTH_CID_8754("OAuth CID: 8754", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_8887("OAuth CID: 8887", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_8930("OAuth CID: 8930", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	OAUTH_CID_8945("OAuth CID: 8945", java.util.EnumSet.of(Site.META)),
	/** supported by: COMMONS */
	OAUTH_CID_8989("OAuth CID: 8989", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_913("OAuth CID: 913", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_9180("OAuth CID: 9180", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_924("OAuth CID: 924", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_926("OAuth CID: 926", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_927("OAuth CID: 927", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_93("OAuth CID: 93", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OAUTH_CID_931("OAuth CID: 931", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_933("OAuth CID: 933", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_9364("OAuth CID: 9364", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_9374("OAuth CID: 9374", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, DE, FR, WIKIDATA */
	OAUTH_CID_9394(
			"OAuth CID: 9394", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OAUTH_CID_94("OAuth CID: 94", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	OAUTH_CID_9443("OAuth CID: 9443", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_9444("OAuth CID: 9444", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS */
	OAUTH_CID_951("OAuth CID: 951", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: COMMONS */
	OAUTH_CID_968("OAuth CID: 968", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	OAUTH_CID_9792("OAuth CID: 9792", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, DE, FR, COMMONS */
	OAUTH_CID_99("OAuth CID: 99", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.COMMONS)),
	/** supported by: WIKIDATA */
	OAUTH_CID_998("OAuth CID: 998", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	OTRS_PERMISSION_ADDED_BY_NON_OTRS_MEMBER(
			"OTRS permission added by non-OTRS member", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	OUPLOADFORM("OUploadForm", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	ONECLICKARCHIVER("OneClickArchiver", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OVERWRITING_ARTWORK("Overwriting artwork", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	PD_ALGORITHM_UPLOAD("PD-algorithm upload", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	PAM("PaM", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	PASTEC("PaStec", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	PALETTEDELUXE("PaletteDeluxe", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	PERMISSIONOTRS("PermissionOTRS", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	POSSIBLE_DISRUPTION("Possible disruption", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_SELF_PROMOTION_IN_USER_OR_DRAFTSPACE(
			"Possible self promotion in user or draftspace", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_SELF_PROMOTION_IN_USERSPACE(
			"Possible self promotion in userspace", java.util.EnumSet.of(Site.EN)),
	/** supported by: MWORG */
	POTENTIALLY_PROBLEMATIC_TRANSLATION(
			"Potentially problematic translation", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: FR */
	PROVEIT("ProveIt", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	PROVEIT_EDIT("ProveIt edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	PUBLIERBROUILLON("PublierBrouillon", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	QID("Qid", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	QUICKEXIF("QuickEXIF", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	QUICKITEM("QuickItem", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	R3R("R3R", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	RU("RU", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN, MWORG */
	RAPID_REVERTS("Rapid reverts", java.util.EnumSet.of(Site.EN, Site.MWORG)),
	/** supported by: EN */
	REDWARN("RedWarn", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	REMOVAL_OF_TICKET_PERMISSION(
			"Removal of ticket permission", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	REMOVEREDUNDANTLABELS("RemoveRedundantLabels", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	REMOVED_DESCENDANTS_HEADER(
			"Removed Descendants header", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	RENAMELINK("RenameLink", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	RENOMMAGECATEGORIE("RenommageCategorie", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	RESCALED("Rescaled", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	RFC("RfC", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	ROTATELINK("RotateLink", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: META */
	SBHANDLER("SBHandler", java.util.EnumSet.of(Site.META)),
	/** supported by: META */
	SBHANDLER_PLUS("SBHandler+", java.util.EnumSet.of(Site.META)),
	/** supported by: FR */
	SANS_SOURCE("Sans Source", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	SECTION_BLANKING("Section blanking", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	SPELL4WIKI("Spell4Wiki", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	SPOILER("Spoiler", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	T144167(
			"T144167",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: FR */
	TEST_BALISE("Test balise", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	TICKET_PERMISSION_ADDED_BY_NON_VRT_MEMBER(
			"Ticket permission added by non-VRT member", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	TOOLSDC("ToolSDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	URL_IN_ITEM("URL in item", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	ULTRAVIOLET("Ultraviolet", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	UNBALANCED_TEMPLATE_TAGGING_FILTER(
			"Unbalanced template tagging filter.", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	UNEXPECTED_VALUE_FOR_IMDB_IDENTIFIER(
			"Unexpected value for IMDb identifier", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	UNEXPECTED_VALUE_FOR_IUCN_CONSERVATION_STATUS(
			"Unexpected value for IUCN conservation status", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	UNEXPECTED_VALUE_FOR_GENDER("Unexpected value for gender", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	USELESS_EDIT_REQUEST("Useless edit request", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	VISUALFILECHANGE("VisualFileChange", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	WE_FRAMEWORK_GADGET("WE-Framework gadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, FR, META */
	WPCLEANER("WPCleaner", java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	/** supported by: EN_WIKTIONARY */
	WT_NORM("WT:NORM", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	WTF_DANS_UN_ARTICLE("WTF dans un article", java.util.EnumSet.of(Site.FR)),
	/** supported by: META */
	WHYNOTRESOLVE("WhyNotResolve", java.util.EnumSet.of(Site.META)),
	/** supported by: EN */
	WIKILEAKS("WikiLeaks", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	WIKILOOP_BATTLEFIELD("WikiLoop Battlefield", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	WIKIPORTRAITS_WEB_UPLOADER("WikiPortraits Web Uploader", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	WIKISHIELD_SCRIPT("WikiShield script", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	WIKIBASEJS_CLI("WikibaseJS-cli", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASEJS_EDIT("WikibaseJS-edit", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	XFDCLOSER("XFDcloser", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	ABBR_HEADERS("abbr-headers", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	ABUSEFILTER_CONDITION_LIMIT("abusefilter-condition-limit", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY */
	ADDED_LINK("added link", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	ADDED_CONTENT_LIAR("added-content-liar", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	ADDING_LATIN_SCRIPT_LANGUAGE_DESCRIPTION_IN_NON_LATIN_SCRIPT(
			"adding latin script language description in non-latin script",
			java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	ADDING_NON_LATIN_SCRIPT_LANGUAGE_DESCRIPTION_IN_LATIN_SCRIPT(
			"adding non-latin script language description in latin script",
			java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	ADDING_POTENTIALLY_MISTAKEN_LABEL_DESCRIPTION_ALIAS(
			"adding potentially mistaken label/description/alias",
			java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	ADMISSIBILIT_V_RIFIER("admissibilité à vérifier", java.util.EnumSet.of(Site.FR)),
	ADVANCED_MOBILE_EDIT("advanced mobile edit", Site.SET_ALL),
	/** supported by: FR */
	AJOUT_D_ADRESSE_MAIL("ajout d'adresse mail", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	ALSO_KNOWN_AS("also-known-as", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	ANDROID_APP_EDIT("android app edit", Site.SET_ALL),
	/** supported by: FR */
	ANNONCE_DE_D_C_S("annonce de décès", java.util.EnumSet.of(Site.FR)),
	APP_WEB_EDIT_ANDROID("app web edit android", Site.SET_ALL),
	APP_WEB_EDIT_IOS("app web edit ios", Site.SET_ALL),
	APP_WEB_EDIT_OTHER("app web edit other", Site.SET_ALL),
	APP_AI_ASSIST("app-ai-assist", Site.SET_ALL),
	APP_DESCRIPTION_ADD("app-description-add", Site.SET_ALL),
	APP_DESCRIPTION_CHANGE("app-description-change", Site.SET_ALL),
	APP_DESCRIPTION_TRANSLATE("app-description-translate", Site.SET_ALL),
	APP_FULL_SOURCE("app-full-source", Site.SET_ALL),
	APP_IMAGE_ADD_INFOBOX("app-image-add-infobox", Site.SET_ALL),
	APP_IMAGE_ADD_TOP("app-image-add-top", Site.SET_ALL),
	APP_IMAGE_CAPTION_ADD("app-image-caption-add", Site.SET_ALL),
	APP_IMAGE_CAPTION_TRANSLATE("app-image-caption-translate", Site.SET_ALL),
	APP_IMAGE_TAG_ADD("app-image-tag-add", Site.SET_ALL),
	APP_ROLLBACK("app-rollback", Site.SET_ALL),
	APP_SECTION_SOURCE("app-section-source", Site.SET_ALL),
	APP_SELECT_SOURCE("app-select-source", Site.SET_ALL),
	APP_SUGGESTEDEDIT("app-suggestededit", Site.SET_ALL),
	APP_TALK_REPLY("app-talk-reply", Site.SET_ALL),
	APP_TALK_SOURCE("app-talk-source", Site.SET_ALL),
	APP_TALK_TOPIC("app-talk-topic", Site.SET_ALL),
	APP_UNDO("app-undo", Site.SET_ALL),
	/** supported by: FR */
	ARTICLE_COURT("article court", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	ARTICLE_DE_GRANDE_TAILLE_ET_NON_WIKIFI(
			"article de grande taille et non wikifié", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	ARTICLE_SIGN("article signé", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN, DE, FR */
	ARTICLEGUIDANCE("articleguidance", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: FR */
	AUTOBIOGRAPHIE("autobiographie", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	AUTOBIOGRAPHY("autobiography", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	AUTOCREATE_BOT("autocreate bot", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	AUTOSUGGEST_SITELINK("autosuggest-sitelink", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	BAC_SABLE("bac à sable", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	BAD_ENGLISH_TITLE("bad English title", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BAD_CHARACTER_IN_HEADER("bad character in header", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	BAD_EXTERNAL("bad external", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	BAD_IW("bad-iw", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BAD_LEDE("bad-lede", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BAD_WGPING("bad-wgping", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BAD_WORD("bad-word", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	BALISE_HTML_INTERDITE("balise HTML interdite", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	BLANCHIMENT("blanchiment", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	BLANK_LINE_AFTER_HEADING("blank-line-after-heading", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BLANK_LINE_BEFORE_FIRST_L2(
			"blank-line-before-first-L2", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN, META */
	BLANKING("blanking", java.util.EnumSet.of(Site.EN, Site.META)),
	/** supported by: EN_WIKTIONARY */
	BOGUS_REDIR("bogus redir", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	BOT_TRIAL("bot trial", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	BUG_VISUALEDITOR("bug-visualeditor", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	BULK_ITEM_CREATION_BY_NEW_USER(
			"bulk-item-creation-by-new-user", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	CAMPAIGN_EXTERNAL_MACHINE_TRANSLATION(
			"campaign-external-machine-translation",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN */
	CANNED_EDIT_SUMMARY("canned edit summary", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	CATEGORIES_REMOVED("categories removed", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	CAVIARDAGE_R_CURRENT("caviardage récurrent", java.util.EnumSet.of(Site.FR)),
	CENTRALNOTICE("centralnotice", Site.SET_ALL),
	CENTRALNOTICE_TRANSLATION("centralnotice translation", Site.SET_ALL),
	/** supported by: EN */
	CHANGING_HEIGHT_OR_WEIGHT("changing height or weight", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	CHANGING_TIME_OR_DURATION("changing time or duration", java.util.EnumSet.of(Site.EN)),
	CHART_WIZARD("chart-wizard", Site.SET_ALL),
	/** supported by: WIKIDATA */
	CLIENT_AUTOMATIC_UPDATE("client-automatic-update", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	CLIENT_LINKITEM_CHANGE("client-linkitem-change", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	COI_SPAM("coi-spam", java.util.EnumSet.of(Site.EN)),
	COMMUNITY_CONFIGURATION("community configuration", Site.SET_ALL),
	/** supported by: META */
	COMMUNITY_WISHLIST("community-wishlist", java.util.EnumSet.of(Site.META)),
	/** supported by: FR */
	CONFLIT_D_INT_R_TS_POTENTIEL("conflit d'intérêts potentiel", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	CONGRESSEDITS("congressedits", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, DE, FR, WIKIDATA */
	CONTENTTRANSLATION(
			"contenttranslation", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR */
	CONTENTTRANSLATION_HIGH_UNMODIFIED_MT_TEXT(
			"contenttranslation-high-unmodified-mt-text",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN */
	CONTENTTRANSLATION_NEEDCHECK("contenttranslation-needcheck", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, DE, FR, WIKIDATA */
	CONTENTTRANSLATION_V2(
			"contenttranslation-v2",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, COMMONS, META, MWORG */
	CONVENIENT_DISCUSSIONS(
			"convenient-discussions",
			java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.META, Site.MWORG)),
	/** supported by: FR */
	COPIER_COLLER("copier-coller", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	CREATIVE("creative", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	CROSS_WIKI_UPLOAD("cross-wiki-upload", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	CR_ATION_DE_REDIRECTION_PAR_UN_NOUVEAU(
			"création de redirection par un nouveau", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	DATA_BRIDGE("data-bridge", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	DATADRAINER("dataDrainer", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: MWORG */
	DELETION_TEMPLATE_REMOVED("deletion template removed", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: WIKIDATA */
	DEPRECATED_PROPERTY("deprecated property", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	DEPRECATED_SOURCE("deprecated source", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	DESCRIPTION_ENDING_WITH_PUNCTUATION(
			"description ending with punctuation", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	DESCRIPTION_PHONE_NUMBER("description-phone-number", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	DIED("died", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	DISAMBIGUATION_TEMPLATE_REMOVED(
			"disambiguation template removed", java.util.EnumSet.of(Site.EN)),
	DISAMBIGUATOR_LINK_ADDED("disambiguator-link-added", Site.SET_ALL),
	DISCUSSIONTOOLS("discussiontools", Site.SET_ALL),
	DISCUSSIONTOOLS_ADDED_COMMENT("discussiontools-added-comment", Site.SET_ALL),
	DISCUSSIONTOOLS_EDIT("discussiontools-edit", Site.SET_ALL),
	DISCUSSIONTOOLS_NEWTOPIC("discussiontools-newtopic", Site.SET_ALL),
	DISCUSSIONTOOLS_REPLY("discussiontools-reply", Site.SET_ALL),
	DISCUSSIONTOOLS_SOURCE("discussiontools-source", Site.SET_ALL),
	DISCUSSIONTOOLS_SOURCE_ENHANCED("discussiontools-source-enhanced", Site.SET_ALL),
	DISCUSSIONTOOLS_VISUAL("discussiontools-visual", Site.SET_ALL),
	/** supported by: WIKIDATA */
	DISTRIBUTED_GAME("distributed-game", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	DRAFT_USERPAGE_LINK("draft-userpage-link", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	D_PLACEMENT_DE_PU("déplacement de PU", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	EDITPROTECTEDHELPER("editProtectedHelper", java.util.EnumSet.of(Site.EN)),
	EDITCHECK_LLM_PASTE("editcheck-llm-paste", Site.SET_ALL),
	EDITCHECK_LLM_PASTE_SHOWN("editcheck-llm-paste-shown", Site.SET_ALL),
	EDITCHECK_NEWCONTENT("editcheck-newcontent", Site.SET_ALL),
	EDITCHECK_NEWREFERENCE("editcheck-newreference", Site.SET_ALL),
	EDITCHECK_PASTE_SHOWN("editcheck-paste-shown", Site.SET_ALL),
	EDITCHECK_REFERENCE_DECLINE_COMMON_KNOWLEDGE(
			"editcheck-reference-decline-common-knowledge", Site.SET_ALL),
	EDITCHECK_REFERENCE_DECLINE_IRRELEVANT("editcheck-reference-decline-irrelevant", Site.SET_ALL),
	EDITCHECK_REFERENCE_DECLINE_OTHER("editcheck-reference-decline-other", Site.SET_ALL),
	EDITCHECK_REFERENCE_DECLINE_UNCERTAIN("editcheck-reference-decline-uncertain", Site.SET_ALL),
	EDITCHECK_REFERENCES("editcheck-references", Site.SET_ALL),
	EDITCHECK_REFERENCES_ACTIVATED("editcheck-references-activated", Site.SET_ALL),
	EDITCHECK_REFERENCES_SHOWN("editcheck-references-shown", Site.SET_ALL),
	EDITCHECK_TONE("editcheck-tone", Site.SET_ALL),
	EDITCHECK_TONE_SHOWN("editcheck-tone-shown", Site.SET_ALL),
	/** supported by: COMMONS */
	EDITING_POTD_OR_MOTD_DESCRIPTION(
			"editing POTD or MOTD description", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	EDITING_POLICY_PAGE("editing policy page", java.util.EnumSet.of(Site.COMMONS)),
	EDITSUGGESTION_SEEN("editsuggestion-seen", Site.SET_ALL),
	EDITSUGGESTION_USED("editsuggestion-used", Site.SET_ALL),
	/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	EMOJI(
			"emoji",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: EN_WIKTIONARY */
	EMPTY_SECTION("empty-section", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	ENGLISH_WITH_ARABIC_HEADWORD(
			"english-with-arabic-headword", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	EVEN_MORE_FIRENOT("even more fire!", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	EXCESSIVE_WHITESPACE("excessive whitespace", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	EXIF_CAMERA("exif_camera", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	EXIF_LOCATION("exif_location", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	EXTRANEOUS_MARKUP("extraneous markup", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	FA_GA_CHANGE("fa-ga-change", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	FEWER_L2S("fewer-L2s", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	FILEIMPORTER_ALT("fileimporter", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	FILEIMPORTER_IMPORTED("fileimporter-imported", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
	FILEIMPORTER_REMOTE(
			"fileimporter-remote",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: FR */
	FILTRE_229("filtre 229", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	FIWIKI_DESCRIPTIONGADGET("fiwiki-DescriptionGadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	FIXED_LINT_ERRORS("fixed lint errors", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	FIXED_TYPO_LIAR("fixed-typo-liar", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	FLICKR2COMMONS("flickr2commons", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	GADGET_ADDSENSEIMAGE("gadget-addsenseimage", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	GADGET_DRAGGABLESITELINKS("gadget-draggablesitelinks", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	GADGET_DRAGNDROP("gadget-dragndrop", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	GADGET_MERGE("gadget-merge", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	GADGET_MOVE("gadget-move", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	GADGET_MOVECLAIM("gadget-moveclaim", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	GADGET_REARRANGEVALUES("gadget-rearrangevalues", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	HARD_CODED_SENSE_NUMBER("hard-coded-sense-number", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	HARV_ERROR("harv-error", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, DE, FR, WIKIDATA */
	HELP_MODULE_QUESTION(
			"help module question", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	HELP_PANEL_QUESTION(
			"help panel question", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	HIDDEN_TAB_CHARACTERS("hidden-tab-characters", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN, FR */
	HUGGLE("huggle", java.util.EnumSet.of(Site.EN, Site.FR)),
	/** supported by: FR */
	IA_ALT("ia", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	IMAGE_NOTES_BY_NEW_USERS("image notes by new users", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	IMAGE_TEMPLATE_REMOVAL("image template removal", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	IMAGES_EXTERNES("images externes", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	INAPPROPRIATE_REFERENCE_ADDED(
			"inappropriate-reference-added", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	INCORRECTLY_SINGULAR_HEADING(
			"incorrectly-singular-heading", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	INVALID_TIMEDTEXT_EDIT("invalid-timedtext-edit", java.util.EnumSet.of(Site.EN)),
	IOS_APP_EDIT("ios app edit", Site.SET_ALL),
	/** supported by: EN */
	LARGE_NON_FREE_FILE("large non-free file", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	LARGE_PLOT_ADDITION("large plot addition", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	LARGE_UNWIKIFIED_NEW_ARTICLE("large unwikified new article", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	LIEN_VERS_IMAGES_EXTERNES("lien vers images externes", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	LIEN_VERS_R_SEAU_SOCIAL("lien vers réseau social", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	LOL_DANS_UN_ARTICLE("lol dans un article", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	LONGUE_CHA_NE_DE_CARACT_RES_SANS_ESPACE(
			"longue chaîne de caractères sans espace", java.util.EnumSet.of(Site.FR)),
	/** supported by: COMMONS */
	MANUAL_DELETION_REQUEST_BY_NEW_USER(
			"manual deletion request by new user", java.util.EnumSet.of(Site.COMMONS)),
	MASSMESSAGE_DELIVERY("massmessage-delivery", Site.SET_ALL),
	/** supported by: EN */
	MASSMOVE("massmove", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, DE, FR, WIKIDATA */
	MENTOR_LIST_CHANGE(
			"mentor list change", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	MENTORSHIP_MODULE_QUESTION(
			"mentorship module question",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN, DE, FR, WIKIDATA */
	MENTORSHIP_PANEL_QUESTION(
			"mentorship panel question",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	MERGED_ITEM("merged item", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	META_SPAM_ID(
			"meta spam id",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: EN */
	MISSING_FILE_ADDED("missing file added", java.util.EnumSet.of(Site.EN)),
	MOBILE_APP_EDIT("mobile app edit", Site.SET_ALL),
	MOBILE_EDIT("mobile edit", Site.SET_ALL),
	MOBILE_WEB_EDIT("mobile web edit", Site.SET_ALL),
	/** supported by: FR */
	MODIFICATION_DE_PU_TIERCE("modification de PU tierce", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	MOVETODRAFT("moveToDraft", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	MULTIPLE_BLANK_LINES("multiple-blank-lines", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	MW_BLANK("mw-blank", Site.SET_ALL),
	MW_CHANGED_REDIRECT_TARGET("mw-changed-redirect-target", Site.SET_ALL),
	MW_CONTENTMODELCHANGE("mw-contentmodelchange", Site.SET_ALL),
	MW_EDITED_OTHER_USERS_CSS("mw-edited-other-users-css", Site.SET_ALL),
	MW_EDITED_OTHER_USERS_JS("mw-edited-other-users-js", Site.SET_ALL),
	MW_IPBLOCK_APPEAL("mw-ipblock-appeal", Site.SET_ALL),
	MW_MANUAL_REVERT("mw-manual-revert", Site.SET_ALL),
	MW_NEW_REDIRECT("mw-new-redirect", Site.SET_ALL),
	/** supported by: EN, FR, META */
	MW_PRIVATE_LINK_SPAM("mw-private-link-spam", java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	/** supported by: EN, FR, META */
	MW_PRIVATE_LINK_SPAM_FALSE_POSITIVE(
			"mw-private-link-spam-false-positive",
			java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	/** supported by: EN, FR, META */
	MW_PRIVATE_LINK_SPAM_NO_FURTHER_ACTION(
			"mw-private-link-spam-no-further-action",
			java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	/** supported by: EN, DE, FR, META */
	MW_PRIVATE_PERSONAL_INFO(
			"mw-private-personal-info", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.META)),
	/** supported by: EN, DE, FR, META */
	MW_PRIVATE_PERSONAL_INFO_FALSE_POSITIVE(
			"mw-private-personal-info-false-positive",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.META)),
	/** supported by: EN, DE, FR, META */
	MW_PRIVATE_PERSONAL_INFO_NO_FURTHER_ACTION(
			"mw-private-personal-info-no-further-action",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.META)),
	/** supported by: EN, FR, META */
	MW_PRIVATE_VANDALISM("mw-private-vandalism", java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	/** supported by: EN, FR, META */
	MW_PRIVATE_VANDALISM_FALSE_POSITIVE(
			"mw-private-vandalism-false-positive",
			java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	/** supported by: EN, FR, META */
	MW_PRIVATE_VANDALISM_NO_FURTHER_ACTION(
			"mw-private-vandalism-no-further-action",
			java.util.EnumSet.of(Site.EN, Site.FR, Site.META)),
	MW_RECREATED("mw-recreated", Site.SET_ALL),
	MW_REMOVED_REDIRECT("mw-removed-redirect", Site.SET_ALL),
	MW_REPLACE("mw-replace", Site.SET_ALL),
	MW_REVERTED("mw-reverted", Site.SET_ALL),
	MW_ROLLBACK("mw-rollback", Site.SET_ALL),
	MW_SERVER_SIDE_UPLOAD("mw-server-side-upload", Site.SET_ALL),
	MW_UNDO("mw-undo", Site.SET_ALL),
	/** supported by: WIKIDATA */
	NEW_EDITOR_CHANGING_STATEMENT(
			"new editor changing statement", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	NEW_EDITOR_REMOVING_SITELINK(
			"new editor removing sitelink", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	NEW_EDITOR_REMOVING_STATEMENT(
			"new editor removing statement", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	NEW_USER_MODIFYING_ARCHIVES("new user modifying archives", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	NEW_USER_MOVE_INTO_MAINSPACE("new user move into mainspace", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE(
			"new user moving page out of userspace", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	NEW_USER_MOVING_PAGES("new user moving pages", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NEW_IW("new-IW", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NEW_L2("new-L2", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NEW_USER_PAGE("new-user-page", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	NEW_USER_PHONE_NUMBER("new-user-phone-number", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: META */
	NEW_USER_SRG("new-user-srg", java.util.EnumSet.of(Site.META)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_ALT("newcomer task", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_ADD_LINK(
			"newcomer task add link", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_COPYEDIT(
			"newcomer task copyedit", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_EXPAND("newcomer task expand", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_IMAGE_SUGGESTION(
			"newcomer task image suggestion", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_LINKS("newcomer task links", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_REFERENCES(
			"newcomer task references", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_REVISE_TONE(
			"newcomer task revise tone", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_SECTION_IMAGE_SUGGESTION(
			"newcomer task section image suggestion",
			java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN, DE, FR */
	NEWCOMER_TASK_UPDATE("newcomer task update", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	NO_HEAD_TEMP("no head temp", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NO_L2_L3("no-L2-L3", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NO_BLANK_LINE_BEFORE_SUBSEQUENT_HEADING(
			"no-blank-line-before-subsequent-heading", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NO_DOCUMENTATION("no-documentation", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	NOMMAGE_V_RIFIER("nommage à vérifier", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	NON_ENGLISH_CONTENT("non-English content", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	NOUVEL_ARTICLE_SANS_MENTION_DU_TITRE(
			"nouvel article sans mention du titre", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	NOWIKI("nowiki", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	NOWIKI_ADDED("nowiki added", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	NOXX("noxx", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	NUKE("nuke", Site.SET_ALL),
	/** supported by: EN */
	OOZE("ooze", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OPENAI_CODEX("openai-codex", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, WIKIDATA */
	OPENREFINE("openrefine", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_0("openrefine-3.0", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_1("openrefine-3.1", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_2("openrefine-3.2", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_3("openrefine-3.3", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_4("openrefine-3.4", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_5("openrefine-3.5", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OPENREFINE_3_6("openrefine-3.6", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OPENREFINE_3_7("openrefine-3.7", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	OPENREFINE_3_8("openrefine-3.8", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_4_0("openrefine-4.0", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OSM_ID_SYNC("osm-id-sync", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	PAGESWAP("pageswap", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	PAGETITLE_IS_CONTENT("pagetitle-is-content", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	PAGETITLE_IS_USERNAME("pagetitle-is-username", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	PAGETRIAGE("pagetriage", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	PAIDEDITS("paidedits", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	PARLIAMENTEDIT("parliamentedit", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
	PARSERMIGRATION_VISUAL_BUG(
			"parsermigration-visual-bug",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: EN_WIKTIONARY */
	PHOBIA("phobia", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	POSSIBLE_AI_GENERATED_CITATIONS(
			"possible AI-generated citations", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_BLPCRIME_ISSUE("possible BLPCRIME issue", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_MOS_ETHNICITY_VIOLATION(
			"possible MOS:ETHNICITY violation", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE(
			"possible birth or death date change", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_CUT_AND_PASTE_MOVE("possible cut and paste move", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_FORMATTING_ISSUES("possible formatting issues", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_GEOGRAPHIC_NAME_CHANGE(
			"possible geographic name change", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_LIBEL_OR_VANDALISM("possible libel or vandalism", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_LINK_SPAM("possible link spam", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	POSSIBLE_NON_CONSTRUCTIVE_DESCRIPTION(
			"possible non-constructive description", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	POSSIBLE_PROSE_ISSUES("possible prose issues", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	POSSIBLE_SPAM("possible spam", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	POSSIBLE_TEST_EDIT("possible test edit", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	POSSIBLE_UNEXPLAINED_CONTENT_REMOVAL(
			"possible unexplained content removal", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_UNREFERENCED_ADDITION_TO_BLP(
			"possible unreferenced addition to BLP", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, COMMONS, WIKIDATA */
	POSSIBLE_VANDALISM(
			"possible vandalism", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.WIKIDATA)),
	/** supported by: EN */
	POSSIBLY_INACCURATE_EDIT_SUMMARY(
			"possibly inaccurate edit summary", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	POSSIBLY_OUT_OF_SCOPE("possibly out of scope", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	POTY_SCRIPT("poty-script", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	PRONOUN_CHANGE("pronoun-change", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	PROPERTY_CONSTRAINT_CHANGED("property constraint changed", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	RAPID_DATE_FORMAT_CHANGES("rapid date format changes", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	REDIRECT("redirect", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	REDIRECTION_R_CURSIVE("redirection récursive", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	REF_NO_REFERENCES("ref-no-references", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	REFERENCE_LIST_REMOVAL("reference list removal", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	REFERENCE_GAME("reference-game", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	REFERENCES_REMOVED("references removed", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	REMOVAL_OF_COI_TEMPLATE("removal of COI template", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	REMOVAL_OF_CATEGORY_LIVING_PEOPLE(
			"removal of Category:Living People", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	REMOVAL_OF_COPYVIO_TEMPLATES("removal of copyvio templates", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	REMOVAL_OF_DUPLICATES("removal of duplicates", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	REMOVAL_OF_GENDER_PROPERTY("removal of gender property", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	REMOVAL_OF_SPEEDY_DELETION_TEMPLATES(
			"removal of speedy deletion templates", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	REMOVAL_OF_CHECKPARAMS("removal-of-checkparams", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	REMOVAL_OF_DELETION_OR_RFV_TEMPLATE(
			"removal-of-deletion-or-rfv-template", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	REMOVED_SOURCE_INFORMATION("removed source information", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	REMOVING_DECLINED_UNBLOCK_REQUEST(
			"removing declined unblock request", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	REMOVING_DEPRECATED_STATEMENT(
			"removing deprecated statement", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	REMOVING_INFORMATION_TEMPLATE(
			"removing information template", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	REMPLACEMENT_CONTRAIRE_AU_PRINCIPE_DE_MOINDRE_SURPRISE(
			"remplacement contraire au principe de moindre surprise",
			java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
	REPEATED_XWIKI_COI_ABUSE(
			"repeated xwiki CoI abuse",
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.WIKIDATA,
					Site.META,
					Site.MWORG)),
	/** supported by: WIKIDATA */
	REQUESTED_FOR_DELETION("requested for deletion", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	RETRAIT_BANDEAU_MAINTENANCE("retrait bandeau maintenance", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	REVERTING_ANTI_VANDAL_BOT("reverting anti-vandal bot", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	RFDEF("rfdef", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	RILLKE_MW_JS_BOT("rillke-mw-js-bot", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	R_P_TITION_DE_CARACT_RES("répétition de caractères", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN, DE, FR, WIKIDATA */
	SECTIONTRANSLATION(
			"sectiontranslation", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN */
	SELF_PUBLISHED_SOURCE("self-published source", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	SELF_PUBLISHED_BLOG("self-published-blog", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	SELF_REFERENCING("self-referencing", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	SELF_RENAMING_AND_BAD_USER_TALK_MOVES(
			"self-renaming and bad user talk moves", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	SHORTDESC("shortdesc", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	SHORTDESC_HELPER("shortdesc helper", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	SHOUTING("shouting", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	SKIPPED_HEADING_LEVEL("skipped-heading-level", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	SMALL_IMAGE_NOTE("small image note", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	SPAM("spam", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	SPAMBLOCK("spamblock", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	STRANGE_CHARACTERS("strange-characters", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	SUNFLOWER("sunflower", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: FR */
	SUPPRESSION_DE_CAT_GORIES("suppression de catégories", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	SUPPRESSION_DE_CONTENU("suppression de contenu", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	SUPPRESSION_DE_PORTAILS("suppression de portails", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	SUPPRESSION_DE_R_F_RENCES("suppression de références", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	SUPPRESSION_DE_SECTION("suppression de section", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	SVWIKI_DESCRIPTIONGADGET("svwiki-DescriptionGadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	TALK_BANNER_SHELL_CONVERSION("talk banner shell conversion", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	TALK_PAGE_BLANKING("talk page blanking", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	TEMPLATE_REMOVED("template removed", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	TERMBOX("termbox", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	TEXTE_EN_MAJUSCULES("texte en majuscules", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	TOUR_ITEM("tour-item", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA, META, MWORG */
	TRANSLATE_TRANSLATION_PAGES(
			"translate-translation-pages",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG)),
	/** supported by: COMMONS, WIKIDATA, META */
	TRANSLATION_WITH_ONLY_DEFINITION(
			"translation with only definition",
			java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META)),
	/** supported by: EN_WIKTIONARY */
	TRANSLATION_ADDER_CUSTOM_NESTING(
			"translation-adder-custom-nesting", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	TRIPLE_BRACES("triple-braces", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	TWA_AUTO_EDIT("twa-auto-edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	TWA_GUIDED_EDIT("twa-guided-edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, COMMONS */
	TWINKLE("twinkle", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: WIKIDATA */
	UNEXPECTED_VALUE_FOR_PHONE_NUMBER(
			"unexpected value for phone number", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	UNFILLED_TEMPLATE("unfilled-template", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN */
	UNICODE_TAGS("unicode tags", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	UNSOURCED_AFC_SUBMISSION("unsourced AFC submission", java.util.EnumSet.of(Site.EN)),
	/** supported by: WIKIDATA */
	UNSOURCED_ETHNICITY_ADDITION_BY_IP(
			"unsourced ethnicity addition by IP", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN */
	UNUSUAL_REDIRECT("unusual redirect", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	UPLOADWIZARD("uploadwizard", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	UPLOADWIZARD_FLICKR("uploadwizard-flickr", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	USERSPACE_SPAM("userspace spam", java.util.EnumSet.of(Site.EN)),
	/** supported by: FR */
	VANDALISME_JV("vandalisme JV", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	VERY_SHORT_NEW_ARTICLE("very short new article", java.util.EnumSet.of(Site.EN)),
	/** supported by: META */
	VERY_SHORT_NEW_PAGE("very short new page", java.util.EnumSet.of(Site.META)),
	/** supported by: WIKIDATA */
	VIEW_IT("view-it", java.util.EnumSet.of(Site.WIKIDATA)),
	VISUALEDITOR("visualeditor", Site.SET_ALL),
	VISUALEDITOR_NEEDCHECK("visualeditor-needcheck", Site.SET_ALL),
	VISUALEDITOR_SWITCHED("visualeditor-switched", Site.SET_ALL),
	VISUALEDITOR_WIKITEXT("visualeditor-wikitext", Site.SET_ALL),
	/** supported by: FR */
	VOCABULAIRE_POTENTIELLEMENT_NON_NEUTRE(
			"vocabulaire potentiellement non neutre", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN */
	WAWB("wAwB", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	WHITESPACE_BETWEEN_HEADING_LEVEL_AND_TITLE(
			"whitespace-between-heading-level-and-title", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	WIKIBASE_PATCHER_V1("wikibase-patcher-v1", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIDATA_FOR_FIREFOX("wikidata-for-firefox", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: COMMONS, WIKIDATA */
	WIKIDATA_FOR_WEB("wikidata-for-web", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIDATA_UI("wikidata-ui", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIEDITOR("wikieditor", Site.SET_ALL),
	/** supported by: EN */
	WIKILINKS_REMOVED("wikilinks removed", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, COMMONS, MWORG */
	WIKILOVE("wikilove", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.MWORG)),
	/** supported by: WIKIDATA */
	WIKIMEDIA_COMMONS_APP("wikimedia-commons-app", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	WIKIMOOC2017("wikimooc2017", java.util.EnumSet.of(Site.FR)),
	/** supported by: WIKIDATA */
	WIKISYNTAX("wikisyntax", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: FR */
	WMRC("wmrc", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	WOTD("wotd", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	WRONG_GREEK_LETTER("wrong Greek letter", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: WIKIDATA */
	WWWYZZERDD("wwwyzzerdd", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	X3("x3", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	_MOTIC_NE("Émoticône", java.util.EnumSet.of(Site.FR)),
	/** supported by: FR */
	_VALUATION("Évaluation", java.util.EnumSet.of(Site.FR));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<FeedcontributionsTagfilter> set =
				EnumSet.noneOf(FeedcontributionsTagfilter.class);

		public FeedcontributionsTagfilter[] build() {
			return set.toArray(FeedcontributionsTagfilter[]::new);
		}

		/** supported by: EN_WIKTIONARY */
		public Builder _SH() {
			set.add(_SH);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder _TH() {
			set.add(_TH);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder _VIJA() {
			set.add(_VIJA);
			return this;
		}

		/** supported by: FR */
		public Builder V_0XBLOCKMESSAGE() {
			set.add(V_0XBLOCKMESSAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ACDC() {
			set.add(ACDC);
			return this;
		}

		/** supported by: EN */
		public Builder AFCH() {
			set.add(AFCH);
			return this;
		}

		/** supported by: EN */
		public Builder AI_GENERATED_SOURCE() {
			set.add(AI_GENERATED_SOURCE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder AJSBULKRENAME() {
			set.add(AJSBULKRENAME);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ANV() {
			set.add(ANV);
			return this;
		}

		/** supported by: EN, FR, COMMONS, META, MWORG */
		public Builder AWB() {
			set.add(AWB);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ABUSEFILTER_SMILEY() {
			set.add(ABUSEFILTER_SMILEY);
			return this;
		}

		/** supported by: EN */
		public Builder ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE() {
			set.add(ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE);
			return this;
		}

		/** supported by: FR, COMMONS */
		public Builder ADIUTOR() {
			set.add(ADIUTOR);
			return this;
		}

		/** supported by: FR */
		public Builder AJOUT_D_UN_SITE_WEB_AVEC_UNE_EXTENSION_GRATUITE() {
			set.add(AJOUT_D_UN_SITE_WEB_AVEC_UNE_EXTENSION_GRATUITE);
			return this;
		}

		/** supported by: EN */
		public Builder ANTIVANDAL_SCRIPT() {
			set.add(ANTIVANDAL_SCRIPT);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ARABIC_PRESENTATION_FORMS() {
			set.add(ARABIC_PRESENTATION_FORMS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI() {
			set.add(AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BADASL() {
			set.add(BADASL);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BADUKJA() {
			set.add(BADUKJA);
			return this;
		}

		/** supported by: FR */
		public Builder BANDEAUXCATEGORIES() {
			set.add(BANDEAUXCATEGORIES);
			return this;
		}

		/** supported by: FR */
		public Builder BANDEAUXEBAUCHES() {
			set.add(BANDEAUXEBAUCHES);
			return this;
		}

		/** supported by: FR */
		public Builder BANDEAUXPORTAILS() {
			set.add(BANDEAUXPORTAILS);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, MWORG */
		public Builder BLOCKED_USER_EDITING_OWN_TALK_PAGE() {
			set.add(BLOCKED_USER_EDITING_OWN_TALK_PAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder BOTSDC() {
			set.add(BOTSDC);
			return this;
		}

		/** supported by: FR */
		public Builder C_HELPER() {
			set.add(C_HELPER);
			return this;
		}

		/** supported by: EN */
		public Builder CVPI() {
			set.add(CVPI);
			return this;
		}

		/** supported by: EN */
		public Builder CW_ENGLISH_CONVERTER() {
			set.add(CW_ENGLISH_CONVERTER);
			return this;
		}

		/** supported by: FR */
		public Builder CARACT_RES_UNICODE_DANS_LE_TITRE_D_ARTICLE_OU_DANS_LE_NOM_DE_COMPTE() {
			set.add(CARACT_RES_UNICODE_DANS_LE_TITRE_D_ARTICLE_OU_DANS_LE_NOM_DE_COMPTE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder CAT_A_LOT() {
			set.add(CAT_A_LOT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder CATEGORYBATCHMANAGER() {
			set.add(CATEGORYBATCHMANAGER);
			return this;
		}

		/** supported by: EN */
		public Builder CITING_PREDATORY_OPEN_ACCESS_JOURNAL() {
			set.add(CITING_PREDATORY_OPEN_ACCESS_JOURNAL);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder CONNECTING_SENSES() {
			set.add(CONNECTING_SENSES);
			return this;
		}

		/** supported by: EN */
		public Builder CONTEST_OR_EDITATHON() {
			set.add(CONTEST_OR_EDITATHON);
			return this;
		}

		/** supported by: FR */
		public Builder COPYVIOIP() {
			set.add(COPYVIOIP);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder CZECH_AUTHORITIES_SYNC() {
			set.add(CZECH_AUTHORITIES_SYNC);
			return this;
		}

		/** supported by: COMMONS */
		public Builder DEPICTASSIST() {
			set.add(DEPICTASSIST);
			return this;
		}

		/** supported by: EN */
		public Builder DEPUTY() {
			set.add(DEPUTY);
			return this;
		}

		/** supported by: EN */
		public Builder END_OF_PAGE_TEXT() {
			set.add(END_OF_PAGE_TEXT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ENHANCEDSTASH() {
			set.add(ENHANCEDSTASH);
			return this;
		}

		/** supported by: EN */
		public Builder EXTERNAL_LINK_ADDED_TO_DISAMBIGUATION_PAGE() {
			set.add(EXTERNAL_LINK_ADDED_TO_DISAMBIGUATION_PAGE);
			return this;
		}

		/** supported by: EN */
		public Builder EXTRANEOUS_FORMATTING() {
			set.add(EXTRANEOUS_FORMATTING);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FILEIMPORTER() {
			set.add(FILEIMPORTER);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder FILEREMOVAL() {
			set.add(FILEREMOVAL);
			return this;
		}

		/** supported by: FR */
		public Builder FILTRE_340() {
			set.add(FILTRE_340);
			return this;
		}

		/** supported by: FR */
		public Builder GROS_AJOUT() {
			set.add(GROS_AJOUT);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder HOTCAT() {
			set.add(HOTCAT);
			return this;
		}

		/** supported by: FR */
		public Builder HOTCATS() {
			set.add(HOTCATS);
			return this;
		}

		/** supported by: FR */
		public Builder IA() {
			set.add(IA);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder INFOBOXEXPORT_GADGET() {
			set.add(INFOBOXEXPORT_GADGET);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ISA() {
			set.add(ISA);
			return this;
		}

		/** supported by: EN, META */
		public Builder JWB() {
			set.add(JWB);
			return this;
		}

		/** supported by: COMMONS */
		public Builder LTA() {
			set.add(LTA);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder LADIN() {
			set.add(LADIN);
			return this;
		}

		/** supported by: COMMONS */
		public Builder LARGE_UPLOAD_BY_A_NEW_USER() {
			set.add(LARGE_UPLOAD_BY_A_NEW_USER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder LICENSE_REVIEW_BY_NON_IMAGE_REVIEWERS() {
			set.add(LICENSE_REVIEW_BY_NON_IMAGE_REVIEWERS);
			return this;
		}

		/** supported by: FR */
		public Builder LIVERC() {
			set.add(LIVERC);
			return this;
		}

		/** supported by: COMMONS */
		public Builder LOGO_WITH_QUESTIONABLE_LICENSE() {
			set.add(LOGO_WITH_QUESTIONABLE_LICENSE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder MASSUNDOV() {
			set.add(MASSUNDOV);
			return this;
		}

		/** supported by: META */
		public Builder NEW_ARTICLE_WITHOUT_CATEGORIES_OR_TEMPLATES() {
			set.add(NEW_ARTICLE_WITHOUT_CATEGORIES_OR_TEMPLATES);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_ADDING_PROTECTION_TEMPLATE() {
			set.add(NEW_USER_ADDING_PROTECTION_TEMPLATE);
			return this;
		}

		/** supported by: MWORG */
		public Builder NEW_USER_EDITING_PROJECT_PAGE() {
			set.add(NEW_USER_EDITING_PROJECT_PAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder NEW_USER_RAPIDLY_UPLOADING_FILES() {
			set.add(NEW_USER_RAPIDLY_UPLOADING_FILES);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NEWNUM() {
			set.add(NEWNUM);
			return this;
		}

		/** supported by: EN */
		public Builder NEWCOMER_TASK() {
			set.add(NEWCOMER_TASK);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NMCATNOEN() {
			set.add(NMCATNOEN);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder NTSAMR() {
			set.add(NTSAMR);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1003() {
			set.add(OAUTH_CID_1003);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1013() {
			set.add(OAUTH_CID_1013);
			return this;
		}

		/** supported by: EN, FR, WIKIDATA */
		public Builder OAUTH_CID_1015() {
			set.add(OAUTH_CID_1015);
			return this;
		}

		/** supported by: EN, FR */
		public Builder OAUTH_CID_1024() {
			set.add(OAUTH_CID_1024);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_10279() {
			set.add(OAUTH_CID_10279);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_10287() {
			set.add(OAUTH_CID_10287);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1029() {
			set.add(OAUTH_CID_1029);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1059() {
			set.add(OAUTH_CID_1059);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1062() {
			set.add(OAUTH_CID_1062);
			return this;
		}

		/** supported by: EN, FR, COMMONS */
		public Builder OAUTH_CID_10649() {
			set.add(OAUTH_CID_10649);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_10695() {
			set.add(OAUTH_CID_10695);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1077() {
			set.add(OAUTH_CID_1077);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1086() {
			set.add(OAUTH_CID_1086);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_10974() {
			set.add(OAUTH_CID_10974);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1099() {
			set.add(OAUTH_CID_1099);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1109() {
			set.add(OAUTH_CID_1109);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1114() {
			set.add(OAUTH_CID_1114);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_11183() {
			set.add(OAUTH_CID_11183);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_1133() {
			set.add(OAUTH_CID_1133);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1137() {
			set.add(OAUTH_CID_1137);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1140() {
			set.add(OAUTH_CID_1140);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_115() {
			set.add(OAUTH_CID_115);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1155() {
			set.add(OAUTH_CID_1155);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_116() {
			set.add(OAUTH_CID_116);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1164() {
			set.add(OAUTH_CID_1164);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1165() {
			set.add(OAUTH_CID_1165);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1181() {
			set.add(OAUTH_CID_1181);
			return this;
		}

		/** supported by: EN, COMMONS, META, MWORG */
		public Builder OAUTH_CID_1188() {
			set.add(OAUTH_CID_1188);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1190() {
			set.add(OAUTH_CID_1190);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1192() {
			set.add(OAUTH_CID_1192);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1193() {
			set.add(OAUTH_CID_1193);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_12070() {
			set.add(OAUTH_CID_12070);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1217() {
			set.add(OAUTH_CID_1217);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1219() {
			set.add(OAUTH_CID_1219);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1220() {
			set.add(OAUTH_CID_1220);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1221() {
			set.add(OAUTH_CID_1221);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1224() {
			set.add(OAUTH_CID_1224);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1228() {
			set.add(OAUTH_CID_1228);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1229() {
			set.add(OAUTH_CID_1229);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1231() {
			set.add(OAUTH_CID_1231);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1232() {
			set.add(OAUTH_CID_1232);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1234() {
			set.add(OAUTH_CID_1234);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1241() {
			set.add(OAUTH_CID_1241);
			return this;
		}

		/** supported by: WIKIDATA, META */
		public Builder OAUTH_CID_12415() {
			set.add(OAUTH_CID_12415);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1245() {
			set.add(OAUTH_CID_1245);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1253() {
			set.add(OAUTH_CID_1253);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_12543() {
			set.add(OAUTH_CID_12543);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder OAUTH_CID_1261() {
			set.add(OAUTH_CID_1261);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1268() {
			set.add(OAUTH_CID_1268);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META */
		public Builder OAUTH_CID_1277() {
			set.add(OAUTH_CID_1277);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_128() {
			set.add(OAUTH_CID_128);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1281() {
			set.add(OAUTH_CID_1281);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1285() {
			set.add(OAUTH_CID_1285);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_12939() {
			set.add(OAUTH_CID_12939);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1303() {
			set.add(OAUTH_CID_1303);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_13063() {
			set.add(OAUTH_CID_13063);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1311() {
			set.add(OAUTH_CID_1311);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_13118() {
			set.add(OAUTH_CID_13118);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1313() {
			set.add(OAUTH_CID_1313);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_13138() {
			set.add(OAUTH_CID_13138);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1314() {
			set.add(OAUTH_CID_1314);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_13141() {
			set.add(OAUTH_CID_13141);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_13149() {
			set.add(OAUTH_CID_13149);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1317() {
			set.add(OAUTH_CID_1317);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_13185() {
			set.add(OAUTH_CID_13185);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1321() {
			set.add(OAUTH_CID_1321);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1322() {
			set.add(OAUTH_CID_1322);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1327() {
			set.add(OAUTH_CID_1327);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_13275() {
			set.add(OAUTH_CID_13275);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1329() {
			set.add(OAUTH_CID_1329);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_13291() {
			set.add(OAUTH_CID_13291);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1337() {
			set.add(OAUTH_CID_1337);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1348() {
			set.add(OAUTH_CID_1348);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1349() {
			set.add(OAUTH_CID_1349);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_13506() {
			set.add(OAUTH_CID_13506);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1351() {
			set.add(OAUTH_CID_1351);
			return this;
		}

		public Builder OAUTH_CID_1352() {
			set.add(OAUTH_CID_1352);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1358() {
			set.add(OAUTH_CID_1358);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1359() {
			set.add(OAUTH_CID_1359);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_13623() {
			set.add(OAUTH_CID_13623);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1365() {
			set.add(OAUTH_CID_1365);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1366() {
			set.add(OAUTH_CID_1366);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_13699() {
			set.add(OAUTH_CID_13699);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1372() {
			set.add(OAUTH_CID_1372);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1378() {
			set.add(OAUTH_CID_1378);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1389() {
			set.add(OAUTH_CID_1389);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1393() {
			set.add(OAUTH_CID_1393);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_13933() {
			set.add(OAUTH_CID_13933);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1404() {
			set.add(OAUTH_CID_1404);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_14129() {
			set.add(OAUTH_CID_14129);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1413() {
			set.add(OAUTH_CID_1413);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1417() {
			set.add(OAUTH_CID_1417);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_142() {
			set.add(OAUTH_CID_142);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1424() {
			set.add(OAUTH_CID_1424);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1425() {
			set.add(OAUTH_CID_1425);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1427() {
			set.add(OAUTH_CID_1427);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_14283() {
			set.add(OAUTH_CID_14283);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_14358() {
			set.add(OAUTH_CID_14358);
			return this;
		}

		/** supported by: EN, META */
		public Builder OAUTH_CID_1436() {
			set.add(OAUTH_CID_1436);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1439() {
			set.add(OAUTH_CID_1439);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_144() {
			set.add(OAUTH_CID_144);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1441() {
			set.add(OAUTH_CID_1441);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1445() {
			set.add(OAUTH_CID_1445);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_14478() {
			set.add(OAUTH_CID_14478);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_14507() {
			set.add(OAUTH_CID_14507);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1452() {
			set.add(OAUTH_CID_1452);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1453() {
			set.add(OAUTH_CID_1453);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_14580() {
			set.add(OAUTH_CID_14580);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_14614() {
			set.add(OAUTH_CID_14614);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1469() {
			set.add(OAUTH_CID_1469);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_14740() {
			set.add(OAUTH_CID_14740);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_14751() {
			set.add(OAUTH_CID_14751);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_14768() {
			set.add(OAUTH_CID_14768);
			return this;
		}

		/** supported by: EN, DE, COMMONS, WIKIDATA */
		public Builder OAUTH_CID_14811() {
			set.add(OAUTH_CID_14811);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_14826() {
			set.add(OAUTH_CID_14826);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_14996() {
			set.add(OAUTH_CID_14996);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_150() {
			set.add(OAUTH_CID_150);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_15010() {
			set.add(OAUTH_CID_15010);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_15019() {
			set.add(OAUTH_CID_15019);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_15026() {
			set.add(OAUTH_CID_15026);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1503() {
			set.add(OAUTH_CID_1503);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_151() {
			set.add(OAUTH_CID_151);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1510() {
			set.add(OAUTH_CID_1510);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_15303() {
			set.add(OAUTH_CID_15303);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_154() {
			set.add(OAUTH_CID_154);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_15506() {
			set.add(OAUTH_CID_15506);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_15516() {
			set.add(OAUTH_CID_15516);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_15546() {
			set.add(OAUTH_CID_15546);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_15575() {
			set.add(OAUTH_CID_15575);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1558() {
			set.add(OAUTH_CID_1558);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1561() {
			set.add(OAUTH_CID_1561);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1566() {
			set.add(OAUTH_CID_1566);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_157() {
			set.add(OAUTH_CID_157);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_15707() {
			set.add(OAUTH_CID_15707);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_15708() {
			set.add(OAUTH_CID_15708);
			return this;
		}

		/** supported by: FR */
		public Builder OAUTH_CID_1571() {
			set.add(OAUTH_CID_1571);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_159() {
			set.add(OAUTH_CID_159);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1594() {
			set.add(OAUTH_CID_1594);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1614() {
			set.add(OAUTH_CID_1614);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1626() {
			set.add(OAUTH_CID_1626);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_16266() {
			set.add(OAUTH_CID_16266);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1629() {
			set.add(OAUTH_CID_1629);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_163() {
			set.add(OAUTH_CID_163);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_16301() {
			set.add(OAUTH_CID_16301);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_16332() {
			set.add(OAUTH_CID_16332);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_16470() {
			set.add(OAUTH_CID_16470);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_16483() {
			set.add(OAUTH_CID_16483);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_16507() {
			set.add(OAUTH_CID_16507);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_16534() {
			set.add(OAUTH_CID_16534);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_16567() {
			set.add(OAUTH_CID_16567);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1666() {
			set.add(OAUTH_CID_1666);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_16734() {
			set.add(OAUTH_CID_16734);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1676() {
			set.add(OAUTH_CID_1676);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1677() {
			set.add(OAUTH_CID_1677);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1678() {
			set.add(OAUTH_CID_1678);
			return this;
		}

		/** supported by: EN, COMMONS, META */
		public Builder OAUTH_CID_16794() {
			set.add(OAUTH_CID_16794);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_168() {
			set.add(OAUTH_CID_168);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_16857() {
			set.add(OAUTH_CID_16857);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1689() {
			set.add(OAUTH_CID_1689);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1692() {
			set.add(OAUTH_CID_1692);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1695() {
			set.add(OAUTH_CID_1695);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1696() {
			set.add(OAUTH_CID_1696);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1700() {
			set.add(OAUTH_CID_1700);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1702() {
			set.add(OAUTH_CID_1702);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, META */
		public Builder OAUTH_CID_1703() {
			set.add(OAUTH_CID_1703);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META */
		public Builder OAUTH_CID_17034() {
			set.add(OAUTH_CID_17034);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1704() {
			set.add(OAUTH_CID_1704);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17086() {
			set.add(OAUTH_CID_17086);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
		public Builder OAUTH_CID_17091() {
			set.add(OAUTH_CID_17091);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17099() {
			set.add(OAUTH_CID_17099);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder OAUTH_CID_17154() {
			set.add(OAUTH_CID_17154);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17231() {
			set.add(OAUTH_CID_17231);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17252() {
			set.add(OAUTH_CID_17252);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17291() {
			set.add(OAUTH_CID_17291);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1732() {
			set.add(OAUTH_CID_1732);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17336() {
			set.add(OAUTH_CID_17336);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17337() {
			set.add(OAUTH_CID_17337);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17344() {
			set.add(OAUTH_CID_17344);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1735() {
			set.add(OAUTH_CID_1735);
			return this;
		}

		/** supported by: EN, META */
		public Builder OAUTH_CID_17361() {
			set.add(OAUTH_CID_17361);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17362() {
			set.add(OAUTH_CID_17362);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17378() {
			set.add(OAUTH_CID_17378);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1738() {
			set.add(OAUTH_CID_1738);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1739() {
			set.add(OAUTH_CID_1739);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1740() {
			set.add(OAUTH_CID_1740);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17401() {
			set.add(OAUTH_CID_17401);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_17435() {
			set.add(OAUTH_CID_17435);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17436() {
			set.add(OAUTH_CID_17436);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1744() {
			set.add(OAUTH_CID_1744);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_1745() {
			set.add(OAUTH_CID_1745);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17473() {
			set.add(OAUTH_CID_17473);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17506() {
			set.add(OAUTH_CID_17506);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_17532() {
			set.add(OAUTH_CID_17532);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_17546() {
			set.add(OAUTH_CID_17546);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1757() {
			set.add(OAUTH_CID_1757);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1762() {
			set.add(OAUTH_CID_1762);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17646() {
			set.add(OAUTH_CID_17646);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17647() {
			set.add(OAUTH_CID_17647);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17648() {
			set.add(OAUTH_CID_17648);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1767() {
			set.add(OAUTH_CID_1767);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1768() {
			set.add(OAUTH_CID_1768);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1770() {
			set.add(OAUTH_CID_1770);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1771() {
			set.add(OAUTH_CID_1771);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_17716() {
			set.add(OAUTH_CID_17716);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17721() {
			set.add(OAUTH_CID_17721);
			return this;
		}

		/** supported by: EN, META */
		public Builder OAUTH_CID_17725() {
			set.add(OAUTH_CID_17725);
			return this;
		}

		/** supported by: EN, FR, COMMONS */
		public Builder OAUTH_CID_17726() {
			set.add(OAUTH_CID_17726);
			return this;
		}

		/** supported by: EN, META */
		public Builder OAUTH_CID_17755() {
			set.add(OAUTH_CID_17755);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1776() {
			set.add(OAUTH_CID_1776);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_17775() {
			set.add(OAUTH_CID_17775);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17782() {
			set.add(OAUTH_CID_17782);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_1779() {
			set.add(OAUTH_CID_1779);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1780() {
			set.add(OAUTH_CID_1780);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17809() {
			set.add(OAUTH_CID_17809);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_17814() {
			set.add(OAUTH_CID_17814);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17839() {
			set.add(OAUTH_CID_17839);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA, META */
		public Builder OAUTH_CID_1784() {
			set.add(OAUTH_CID_1784);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1786() {
			set.add(OAUTH_CID_1786);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17871() {
			set.add(OAUTH_CID_17871);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17886() {
			set.add(OAUTH_CID_17886);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1789() {
			set.add(OAUTH_CID_1789);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17919() {
			set.add(OAUTH_CID_17919);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_17941() {
			set.add(OAUTH_CID_17941);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_17950() {
			set.add(OAUTH_CID_17950);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1798() {
			set.add(OAUTH_CID_1798);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_17980() {
			set.add(OAUTH_CID_17980);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17981() {
			set.add(OAUTH_CID_17981);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_17991() {
			set.add(OAUTH_CID_17991);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18() {
			set.add(OAUTH_CID_18);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18008() {
			set.add(OAUTH_CID_18008);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18015() {
			set.add(OAUTH_CID_18015);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18016() {
			set.add(OAUTH_CID_18016);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18019() {
			set.add(OAUTH_CID_18019);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META */
		public Builder OAUTH_CID_1804() {
			set.add(OAUTH_CID_1804);
			return this;
		}

		public Builder OAUTH_CID_1805() {
			set.add(OAUTH_CID_1805);
			return this;
		}

		/** supported by: EN, DE, MWORG */
		public Builder OAUTH_CID_1809() {
			set.add(OAUTH_CID_1809);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18153() {
			set.add(OAUTH_CID_18153);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18261() {
			set.add(OAUTH_CID_18261);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18267() {
			set.add(OAUTH_CID_18267);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18268() {
			set.add(OAUTH_CID_18268);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1828() {
			set.add(OAUTH_CID_1828);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1830() {
			set.add(OAUTH_CID_1830);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1831() {
			set.add(OAUTH_CID_1831);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18314() {
			set.add(OAUTH_CID_18314);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1832() {
			set.add(OAUTH_CID_1832);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1833() {
			set.add(OAUTH_CID_1833);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1835() {
			set.add(OAUTH_CID_1835);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1838() {
			set.add(OAUTH_CID_1838);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1839() {
			set.add(OAUTH_CID_1839);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_18392() {
			set.add(OAUTH_CID_18392);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_18397() {
			set.add(OAUTH_CID_18397);
			return this;
		}

		public Builder OAUTH_CID_1841() {
			set.add(OAUTH_CID_1841);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1842() {
			set.add(OAUTH_CID_1842);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_18424() {
			set.add(OAUTH_CID_18424);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18445() {
			set.add(OAUTH_CID_18445);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18465() {
			set.add(OAUTH_CID_18465);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18487() {
			set.add(OAUTH_CID_18487);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18506() {
			set.add(OAUTH_CID_18506);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18517() {
			set.add(OAUTH_CID_18517);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1852() {
			set.add(OAUTH_CID_1852);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1853() {
			set.add(OAUTH_CID_1853);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_18533() {
			set.add(OAUTH_CID_18533);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18536() {
			set.add(OAUTH_CID_18536);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1855() {
			set.add(OAUTH_CID_1855);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1857() {
			set.add(OAUTH_CID_1857);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_18597() {
			set.add(OAUTH_CID_18597);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_18605() {
			set.add(OAUTH_CID_18605);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18617() {
			set.add(OAUTH_CID_18617);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18620() {
			set.add(OAUTH_CID_18620);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18625() {
			set.add(OAUTH_CID_18625);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18656() {
			set.add(OAUTH_CID_18656);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18657() {
			set.add(OAUTH_CID_18657);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_18670() {
			set.add(OAUTH_CID_18670);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18671() {
			set.add(OAUTH_CID_18671);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18689() {
			set.add(OAUTH_CID_18689);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18696() {
			set.add(OAUTH_CID_18696);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1872() {
			set.add(OAUTH_CID_1872);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18721() {
			set.add(OAUTH_CID_18721);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, COMMONS */
		public Builder OAUTH_CID_18742() {
			set.add(OAUTH_CID_18742);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18764() {
			set.add(OAUTH_CID_18764);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18772() {
			set.add(OAUTH_CID_18772);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_18773() {
			set.add(OAUTH_CID_18773);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18794() {
			set.add(OAUTH_CID_18794);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18796() {
			set.add(OAUTH_CID_18796);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18807() {
			set.add(OAUTH_CID_18807);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18821() {
			set.add(OAUTH_CID_18821);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18829() {
			set.add(OAUTH_CID_18829);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18832() {
			set.add(OAUTH_CID_18832);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_18840() {
			set.add(OAUTH_CID_18840);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18843() {
			set.add(OAUTH_CID_18843);
			return this;
		}

		/** supported by: EN, FR, WIKIDATA */
		public Builder OAUTH_CID_1887() {
			set.add(OAUTH_CID_1887);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18873() {
			set.add(OAUTH_CID_18873);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18889() {
			set.add(OAUTH_CID_18889);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18896() {
			set.add(OAUTH_CID_18896);
			return this;
		}

		/** supported by: DE */
		public Builder OAUTH_CID_18898() {
			set.add(OAUTH_CID_18898);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18932() {
			set.add(OAUTH_CID_18932);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18948() {
			set.add(OAUTH_CID_18948);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_18952() {
			set.add(OAUTH_CID_18952);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_18973() {
			set.add(OAUTH_CID_18973);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_18976() {
			set.add(OAUTH_CID_18976);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19() {
			set.add(OAUTH_CID_19);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1901() {
			set.add(OAUTH_CID_1901);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
		public Builder OAUTH_CID_1904() {
			set.add(OAUTH_CID_1904);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19042() {
			set.add(OAUTH_CID_19042);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19061() {
			set.add(OAUTH_CID_19061);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19084() {
			set.add(OAUTH_CID_19084);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19090() {
			set.add(OAUTH_CID_19090);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1910() {
			set.add(OAUTH_CID_1910);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19113() {
			set.add(OAUTH_CID_19113);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19133() {
			set.add(OAUTH_CID_19133);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19157() {
			set.add(OAUTH_CID_19157);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_1919() {
			set.add(OAUTH_CID_1919);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19215() {
			set.add(OAUTH_CID_19215);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1932() {
			set.add(OAUTH_CID_1932);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19324() {
			set.add(OAUTH_CID_19324);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_19327() {
			set.add(OAUTH_CID_19327);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_19330() {
			set.add(OAUTH_CID_19330);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19358() {
			set.add(OAUTH_CID_19358);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19366() {
			set.add(OAUTH_CID_19366);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19385() {
			set.add(OAUTH_CID_19385);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19397() {
			set.add(OAUTH_CID_19397);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_194() {
			set.add(OAUTH_CID_194);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19426() {
			set.add(OAUTH_CID_19426);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_19438() {
			set.add(OAUTH_CID_19438);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_19452() {
			set.add(OAUTH_CID_19452);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19480() {
			set.add(OAUTH_CID_19480);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19482() {
			set.add(OAUTH_CID_19482);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19535() {
			set.add(OAUTH_CID_19535);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19583() {
			set.add(OAUTH_CID_19583);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19591() {
			set.add(OAUTH_CID_19591);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19612() {
			set.add(OAUTH_CID_19612);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19632() {
			set.add(OAUTH_CID_19632);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_19707() {
			set.add(OAUTH_CID_19707);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_19722() {
			set.add(OAUTH_CID_19722);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_1973() {
			set.add(OAUTH_CID_1973);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1975() {
			set.add(OAUTH_CID_1975);
			return this;
		}

		/** supported by: FR */
		public Builder OAUTH_CID_1976() {
			set.add(OAUTH_CID_1976);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19784() {
			set.add(OAUTH_CID_19784);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_19792() {
			set.add(OAUTH_CID_19792);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_19811() {
			set.add(OAUTH_CID_19811);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19849() {
			set.add(OAUTH_CID_19849);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19887() {
			set.add(OAUTH_CID_19887);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_19918() {
			set.add(OAUTH_CID_19918);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19920() {
			set.add(OAUTH_CID_19920);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19921() {
			set.add(OAUTH_CID_19921);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_19923() {
			set.add(OAUTH_CID_19923);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_1993() {
			set.add(OAUTH_CID_1993);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_19936() {
			set.add(OAUTH_CID_19936);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_19971() {
			set.add(OAUTH_CID_19971);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20014() {
			set.add(OAUTH_CID_20014);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20016() {
			set.add(OAUTH_CID_20016);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20046() {
			set.add(OAUTH_CID_20046);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_20051() {
			set.add(OAUTH_CID_20051);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20057() {
			set.add(OAUTH_CID_20057);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_2008() {
			set.add(OAUTH_CID_2008);
			return this;
		}

		/** supported by: EN, FR, COMMONS */
		public Builder OAUTH_CID_20097() {
			set.add(OAUTH_CID_20097);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20109() {
			set.add(OAUTH_CID_20109);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_20140() {
			set.add(OAUTH_CID_20140);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_20149() {
			set.add(OAUTH_CID_20149);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20153() {
			set.add(OAUTH_CID_20153);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_20183() {
			set.add(OAUTH_CID_20183);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_20195() {
			set.add(OAUTH_CID_20195);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20199() {
			set.add(OAUTH_CID_20199);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_2021() {
			set.add(OAUTH_CID_2021);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20219() {
			set.add(OAUTH_CID_20219);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_20231() {
			set.add(OAUTH_CID_20231);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2024() {
			set.add(OAUTH_CID_2024);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_20240() {
			set.add(OAUTH_CID_20240);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2027() {
			set.add(OAUTH_CID_2027);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20285() {
			set.add(OAUTH_CID_20285);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20298() {
			set.add(OAUTH_CID_20298);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20323() {
			set.add(OAUTH_CID_20323);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_20328() {
			set.add(OAUTH_CID_20328);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20384() {
			set.add(OAUTH_CID_20384);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2039() {
			set.add(OAUTH_CID_2039);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20407() {
			set.add(OAUTH_CID_20407);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2045() {
			set.add(OAUTH_CID_2045);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2046() {
			set.add(OAUTH_CID_2046);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20480() {
			set.add(OAUTH_CID_20480);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20500() {
			set.add(OAUTH_CID_20500);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20501() {
			set.add(OAUTH_CID_20501);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_20540() {
			set.add(OAUTH_CID_20540);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2055() {
			set.add(OAUTH_CID_2055);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_20554() {
			set.add(OAUTH_CID_20554);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_20559() {
			set.add(OAUTH_CID_20559);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20577() {
			set.add(OAUTH_CID_20577);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_206() {
			set.add(OAUTH_CID_206);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20621() {
			set.add(OAUTH_CID_20621);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20689() {
			set.add(OAUTH_CID_20689);
			return this;
		}

		/** supported by: MWORG */
		public Builder OAUTH_CID_2071() {
			set.add(OAUTH_CID_2071);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20729() {
			set.add(OAUTH_CID_20729);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20737() {
			set.add(OAUTH_CID_20737);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20820() {
			set.add(OAUTH_CID_20820);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_20868() {
			set.add(OAUTH_CID_20868);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20912() {
			set.add(OAUTH_CID_20912);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20916() {
			set.add(OAUTH_CID_20916);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20923() {
			set.add(OAUTH_CID_20923);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_20949() {
			set.add(OAUTH_CID_20949);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_20960() {
			set.add(OAUTH_CID_20960);
			return this;
		}

		/** supported by: EN, MWORG */
		public Builder OAUTH_CID_21() {
			set.add(OAUTH_CID_21);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2103() {
			set.add(OAUTH_CID_2103);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_21079() {
			set.add(OAUTH_CID_21079);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_21092() {
			set.add(OAUTH_CID_21092);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_21094() {
			set.add(OAUTH_CID_21094);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_211() {
			set.add(OAUTH_CID_211);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2116() {
			set.add(OAUTH_CID_2116);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_212() {
			set.add(OAUTH_CID_212);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2123() {
			set.add(OAUTH_CID_2123);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_2126() {
			set.add(OAUTH_CID_2126);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2138() {
			set.add(OAUTH_CID_2138);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2144() {
			set.add(OAUTH_CID_2144);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_2179() {
			set.add(OAUTH_CID_2179);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_218() {
			set.add(OAUTH_CID_218);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2186() {
			set.add(OAUTH_CID_2186);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2189() {
			set.add(OAUTH_CID_2189);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2195() {
			set.add(OAUTH_CID_2195);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2203() {
			set.add(OAUTH_CID_2203);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2221() {
			set.add(OAUTH_CID_2221);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2228() {
			set.add(OAUTH_CID_2228);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2231() {
			set.add(OAUTH_CID_2231);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2243() {
			set.add(OAUTH_CID_2243);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2271() {
			set.add(OAUTH_CID_2271);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2322() {
			set.add(OAUTH_CID_2322);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2343() {
			set.add(OAUTH_CID_2343);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2348() {
			set.add(OAUTH_CID_2348);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_236() {
			set.add(OAUTH_CID_236);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2361() {
			set.add(OAUTH_CID_2361);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2386() {
			set.add(OAUTH_CID_2386);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2389() {
			set.add(OAUTH_CID_2389);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_239() {
			set.add(OAUTH_CID_239);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2394() {
			set.add(OAUTH_CID_2394);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_2395() {
			set.add(OAUTH_CID_2395);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2397() {
			set.add(OAUTH_CID_2397);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2398() {
			set.add(OAUTH_CID_2398);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2399() {
			set.add(OAUTH_CID_2399);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2400() {
			set.add(OAUTH_CID_2400);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2403() {
			set.add(OAUTH_CID_2403);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2404() {
			set.add(OAUTH_CID_2404);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2405() {
			set.add(OAUTH_CID_2405);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2406() {
			set.add(OAUTH_CID_2406);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2413() {
			set.add(OAUTH_CID_2413);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2440() {
			set.add(OAUTH_CID_2440);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2450() {
			set.add(OAUTH_CID_2450);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2459() {
			set.add(OAUTH_CID_2459);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2499() {
			set.add(OAUTH_CID_2499);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_25() {
			set.add(OAUTH_CID_25);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_251() {
			set.add(OAUTH_CID_251);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_252() {
			set.add(OAUTH_CID_252);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2527() {
			set.add(OAUTH_CID_2527);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2551() {
			set.add(OAUTH_CID_2551);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2573() {
			set.add(OAUTH_CID_2573);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2576() {
			set.add(OAUTH_CID_2576);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_259() {
			set.add(OAUTH_CID_259);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_261() {
			set.add(OAUTH_CID_261);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_263() {
			set.add(OAUTH_CID_263);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_2641() {
			set.add(OAUTH_CID_2641);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_2642() {
			set.add(OAUTH_CID_2642);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2659() {
			set.add(OAUTH_CID_2659);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_27() {
			set.add(OAUTH_CID_27);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2718() {
			set.add(OAUTH_CID_2718);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_274() {
			set.add(OAUTH_CID_274);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2740() {
			set.add(OAUTH_CID_2740);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_278() {
			set.add(OAUTH_CID_278);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_2786() {
			set.add(OAUTH_CID_2786);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_2843() {
			set.add(OAUTH_CID_2843);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_285() {
			set.add(OAUTH_CID_285);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_2865() {
			set.add(OAUTH_CID_2865);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_29() {
			set.add(OAUTH_CID_29);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_2922() {
			set.add(OAUTH_CID_2922);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_2928() {
			set.add(OAUTH_CID_2928);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_2932() {
			set.add(OAUTH_CID_2932);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2937() {
			set.add(OAUTH_CID_2937);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_2938() {
			set.add(OAUTH_CID_2938);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_2951() {
			set.add(OAUTH_CID_2951);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_297() {
			set.add(OAUTH_CID_297);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_3006() {
			set.add(OAUTH_CID_3006);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_306() {
			set.add(OAUTH_CID_306);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_3060() {
			set.add(OAUTH_CID_3060);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_3067() {
			set.add(OAUTH_CID_3067);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_308() {
			set.add(OAUTH_CID_308);
			return this;
		}

		/** supported by: MWORG */
		public Builder OAUTH_CID_31() {
			set.add(OAUTH_CID_31);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_3113() {
			set.add(OAUTH_CID_3113);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_314() {
			set.add(OAUTH_CID_314);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_3154() {
			set.add(OAUTH_CID_3154);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_317() {
			set.add(OAUTH_CID_317);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_320() {
			set.add(OAUTH_CID_320);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_3201() {
			set.add(OAUTH_CID_3201);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_323() {
			set.add(OAUTH_CID_323);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder OAUTH_CID_3251() {
			set.add(OAUTH_CID_3251);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_336() {
			set.add(OAUTH_CID_336);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_3404() {
			set.add(OAUTH_CID_3404);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_3415() {
			set.add(OAUTH_CID_3415);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_346() {
			set.add(OAUTH_CID_346);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_350() {
			set.add(OAUTH_CID_350);
			return this;
		}

		/** supported by: FR, WIKIDATA */
		public Builder OAUTH_CID_351() {
			set.add(OAUTH_CID_351);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_357() {
			set.add(OAUTH_CID_357);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_359() {
			set.add(OAUTH_CID_359);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_3599() {
			set.add(OAUTH_CID_3599);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_3651() {
			set.add(OAUTH_CID_3651);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_3695() {
			set.add(OAUTH_CID_3695);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META */
		public Builder OAUTH_CID_3711() {
			set.add(OAUTH_CID_3711);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_376() {
			set.add(OAUTH_CID_376);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_378() {
			set.add(OAUTH_CID_378);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_3795() {
			set.add(OAUTH_CID_3795);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_392() {
			set.add(OAUTH_CID_392);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_394() {
			set.add(OAUTH_CID_394);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_40() {
			set.add(OAUTH_CID_40);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_408() {
			set.add(OAUTH_CID_408);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS */
		public Builder OAUTH_CID_410() {
			set.add(OAUTH_CID_410);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_4182() {
			set.add(OAUTH_CID_4182);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_4185() {
			set.add(OAUTH_CID_4185);
			return this;
		}

		/** supported by: COMMONS, META */
		public Builder OAUTH_CID_42() {
			set.add(OAUTH_CID_42);
			return this;
		}

		public Builder OAUTH_CID_429() {
			set.add(OAUTH_CID_429);
			return this;
		}

		/** supported by: META, MWORG */
		public Builder OAUTH_CID_4458() {
			set.add(OAUTH_CID_4458);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_4476() {
			set.add(OAUTH_CID_4476);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_454() {
			set.add(OAUTH_CID_454);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_462() {
			set.add(OAUTH_CID_462);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_4651() {
			set.add(OAUTH_CID_4651);
			return this;
		}

		public Builder OAUTH_CID_4664() {
			set.add(OAUTH_CID_4664);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_473() {
			set.add(OAUTH_CID_473);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_484() {
			set.add(OAUTH_CID_484);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_496() {
			set.add(OAUTH_CID_496);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_4978() {
			set.add(OAUTH_CID_4978);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_4986() {
			set.add(OAUTH_CID_4986);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5125() {
			set.add(OAUTH_CID_5125);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5210() {
			set.add(OAUTH_CID_5210);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5228() {
			set.add(OAUTH_CID_5228);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_5282() {
			set.add(OAUTH_CID_5282);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5309() {
			set.add(OAUTH_CID_5309);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_5315() {
			set.add(OAUTH_CID_5315);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_538() {
			set.add(OAUTH_CID_538);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5385() {
			set.add(OAUTH_CID_5385);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_540() {
			set.add(OAUTH_CID_540);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_5416() {
			set.add(OAUTH_CID_5416);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_542() {
			set.add(OAUTH_CID_542);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_543() {
			set.add(OAUTH_CID_543);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_544() {
			set.add(OAUTH_CID_544);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
		public Builder OAUTH_CID_5481() {
			set.add(OAUTH_CID_5481);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_5553() {
			set.add(OAUTH_CID_5553);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_563() {
			set.add(OAUTH_CID_563);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5710() {
			set.add(OAUTH_CID_5710);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5731() {
			set.add(OAUTH_CID_5731);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5738() {
			set.add(OAUTH_CID_5738);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_5765() {
			set.add(OAUTH_CID_5765);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_579() {
			set.add(OAUTH_CID_579);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS, WIKIDATA */
		public Builder OAUTH_CID_593() {
			set.add(OAUTH_CID_593);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_5966() {
			set.add(OAUTH_CID_5966);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_5971() {
			set.add(OAUTH_CID_5971);
			return this;
		}

		/** supported by: EN, COMMONS, META */
		public Builder OAUTH_CID_60() {
			set.add(OAUTH_CID_60);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_6093() {
			set.add(OAUTH_CID_6093);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_612() {
			set.add(OAUTH_CID_612);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_6125() {
			set.add(OAUTH_CID_6125);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_619() {
			set.add(OAUTH_CID_619);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_628() {
			set.add(OAUTH_CID_628);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_6361() {
			set.add(OAUTH_CID_6361);
			return this;
		}

		public Builder OAUTH_CID_6365() {
			set.add(OAUTH_CID_6365);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_639() {
			set.add(OAUTH_CID_639);
			return this;
		}

		/** supported by: EN, DE, COMMONS */
		public Builder OAUTH_CID_64() {
			set.add(OAUTH_CID_64);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_6442() {
			set.add(OAUTH_CID_6442);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder OAUTH_CID_651() {
			set.add(OAUTH_CID_651);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_653() {
			set.add(OAUTH_CID_653);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_6544() {
			set.add(OAUTH_CID_6544);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_657() {
			set.add(OAUTH_CID_657);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_6609() {
			set.add(OAUTH_CID_6609);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_6640() {
			set.add(OAUTH_CID_6640);
			return this;
		}

		/** supported by: EN, COMMONS, WIKIDATA */
		public Builder OAUTH_CID_67() {
			set.add(OAUTH_CID_67);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_670() {
			set.add(OAUTH_CID_670);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder OAUTH_CID_678() {
			set.add(OAUTH_CID_678);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_679() {
			set.add(OAUTH_CID_679);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_68() {
			set.add(OAUTH_CID_68);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_6904() {
			set.add(OAUTH_CID_6904);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_6969() {
			set.add(OAUTH_CID_6969);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_6972() {
			set.add(OAUTH_CID_6972);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_699() {
			set.add(OAUTH_CID_699);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_7093() {
			set.add(OAUTH_CID_7093);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_72() {
			set.add(OAUTH_CID_72);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_722() {
			set.add(OAUTH_CID_722);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_737() {
			set.add(OAUTH_CID_737);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, COMMONS, META */
		public Builder OAUTH_CID_76() {
			set.add(OAUTH_CID_76);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_7626() {
			set.add(OAUTH_CID_7626);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_7644() {
			set.add(OAUTH_CID_7644);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_7699() {
			set.add(OAUTH_CID_7699);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_772() {
			set.add(OAUTH_CID_772);
			return this;
		}

		/** supported by: FR */
		public Builder OAUTH_CID_774() {
			set.add(OAUTH_CID_774);
			return this;
		}

		/** supported by: FR */
		public Builder OAUTH_CID_775() {
			set.add(OAUTH_CID_775);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_804() {
			set.add(OAUTH_CID_804);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_809() {
			set.add(OAUTH_CID_809);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_81() {
			set.add(OAUTH_CID_81);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_812() {
			set.add(OAUTH_CID_812);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_815() {
			set.add(OAUTH_CID_815);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_8161() {
			set.add(OAUTH_CID_8161);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_817() {
			set.add(OAUTH_CID_817);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_8182() {
			set.add(OAUTH_CID_8182);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_8209() {
			set.add(OAUTH_CID_8209);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_821() {
			set.add(OAUTH_CID_821);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_8214() {
			set.add(OAUTH_CID_8214);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8283() {
			set.add(OAUTH_CID_8283);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_834() {
			set.add(OAUTH_CID_834);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8356() {
			set.add(OAUTH_CID_8356);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_837() {
			set.add(OAUTH_CID_837);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_839() {
			set.add(OAUTH_CID_839);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_8393() {
			set.add(OAUTH_CID_8393);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_843() {
			set.add(OAUTH_CID_843);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8472() {
			set.add(OAUTH_CID_8472);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_849() {
			set.add(OAUTH_CID_849);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_85() {
			set.add(OAUTH_CID_85);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_859() {
			set.add(OAUTH_CID_859);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_860() {
			set.add(OAUTH_CID_860);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_861() {
			set.add(OAUTH_CID_861);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_8631() {
			set.add(OAUTH_CID_8631);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_864() {
			set.add(OAUTH_CID_864);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_8655() {
			set.add(OAUTH_CID_8655);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8698() {
			set.add(OAUTH_CID_8698);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_874() {
			set.add(OAUTH_CID_874);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8754() {
			set.add(OAUTH_CID_8754);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8887() {
			set.add(OAUTH_CID_8887);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_8930() {
			set.add(OAUTH_CID_8930);
			return this;
		}

		/** supported by: META */
		public Builder OAUTH_CID_8945() {
			set.add(OAUTH_CID_8945);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_8989() {
			set.add(OAUTH_CID_8989);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_913() {
			set.add(OAUTH_CID_913);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_9180() {
			set.add(OAUTH_CID_9180);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_924() {
			set.add(OAUTH_CID_924);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_926() {
			set.add(OAUTH_CID_926);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_927() {
			set.add(OAUTH_CID_927);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_93() {
			set.add(OAUTH_CID_93);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OAUTH_CID_931() {
			set.add(OAUTH_CID_931);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_933() {
			set.add(OAUTH_CID_933);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_9364() {
			set.add(OAUTH_CID_9364);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_9374() {
			set.add(OAUTH_CID_9374);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder OAUTH_CID_9394() {
			set.add(OAUTH_CID_9394);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_94() {
			set.add(OAUTH_CID_94);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_9443() {
			set.add(OAUTH_CID_9443);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_9444() {
			set.add(OAUTH_CID_9444);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder OAUTH_CID_951() {
			set.add(OAUTH_CID_951);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OAUTH_CID_968() {
			set.add(OAUTH_CID_968);
			return this;
		}

		/** supported by: EN */
		public Builder OAUTH_CID_9792() {
			set.add(OAUTH_CID_9792);
			return this;
		}

		/** supported by: EN, DE, FR, COMMONS */
		public Builder OAUTH_CID_99() {
			set.add(OAUTH_CID_99);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OAUTH_CID_998() {
			set.add(OAUTH_CID_998);
			return this;
		}

		/** supported by: FR */
		public Builder OTRS_PERMISSION_ADDED_BY_NON_OTRS_MEMBER() {
			set.add(OTRS_PERMISSION_ADDED_BY_NON_OTRS_MEMBER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OUPLOADFORM() {
			set.add(OUPLOADFORM);
			return this;
		}

		/** supported by: EN */
		public Builder ONECLICKARCHIVER() {
			set.add(ONECLICKARCHIVER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OVERWRITING_ARTWORK() {
			set.add(OVERWRITING_ARTWORK);
			return this;
		}

		/** supported by: COMMONS */
		public Builder PD_ALGORITHM_UPLOAD() {
			set.add(PD_ALGORITHM_UPLOAD);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder PAM() {
			set.add(PAM);
			return this;
		}

		/** supported by: FR */
		public Builder PASTEC() {
			set.add(PASTEC);
			return this;
		}

		/** supported by: FR */
		public Builder PALETTEDELUXE() {
			set.add(PALETTEDELUXE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder PERMISSIONOTRS() {
			set.add(PERMISSIONOTRS);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_DISRUPTION() {
			set.add(POSSIBLE_DISRUPTION);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_SELF_PROMOTION_IN_USER_OR_DRAFTSPACE() {
			set.add(POSSIBLE_SELF_PROMOTION_IN_USER_OR_DRAFTSPACE);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_SELF_PROMOTION_IN_USERSPACE() {
			set.add(POSSIBLE_SELF_PROMOTION_IN_USERSPACE);
			return this;
		}

		/** supported by: MWORG */
		public Builder POTENTIALLY_PROBLEMATIC_TRANSLATION() {
			set.add(POTENTIALLY_PROBLEMATIC_TRANSLATION);
			return this;
		}

		/** supported by: FR */
		public Builder PROVEIT() {
			set.add(PROVEIT);
			return this;
		}

		/** supported by: EN */
		public Builder PROVEIT_EDIT() {
			set.add(PROVEIT_EDIT);
			return this;
		}

		/** supported by: FR */
		public Builder PUBLIERBROUILLON() {
			set.add(PUBLIERBROUILLON);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder QID() {
			set.add(QID);
			return this;
		}

		/** supported by: COMMONS */
		public Builder QUICKEXIF() {
			set.add(QUICKEXIF);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder QUICKITEM() {
			set.add(QUICKITEM);
			return this;
		}

		/** supported by: FR */
		public Builder R3R() {
			set.add(R3R);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder RU() {
			set.add(RU);
			return this;
		}

		/** supported by: EN, MWORG */
		public Builder RAPID_REVERTS() {
			set.add(RAPID_REVERTS);
			return this;
		}

		/** supported by: EN */
		public Builder REDWARN() {
			set.add(REDWARN);
			return this;
		}

		/** supported by: COMMONS */
		public Builder REMOVAL_OF_TICKET_PERMISSION() {
			set.add(REMOVAL_OF_TICKET_PERMISSION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder REMOVEREDUNDANTLABELS() {
			set.add(REMOVEREDUNDANTLABELS);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder REMOVED_DESCENDANTS_HEADER() {
			set.add(REMOVED_DESCENDANTS_HEADER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RENAMELINK() {
			set.add(RENAMELINK);
			return this;
		}

		/** supported by: FR */
		public Builder RENOMMAGECATEGORIE() {
			set.add(RENOMMAGECATEGORIE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RESCALED() {
			set.add(RESCALED);
			return this;
		}

		/** supported by: EN */
		public Builder RFC() {
			set.add(RFC);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ROTATELINK() {
			set.add(ROTATELINK);
			return this;
		}

		/** supported by: META */
		public Builder SBHANDLER() {
			set.add(SBHANDLER);
			return this;
		}

		/** supported by: META */
		public Builder SBHANDLER_PLUS() {
			set.add(SBHANDLER_PLUS);
			return this;
		}

		/** supported by: FR */
		public Builder SANS_SOURCE() {
			set.add(SANS_SOURCE);
			return this;
		}

		/** supported by: EN */
		public Builder SECTION_BLANKING() {
			set.add(SECTION_BLANKING);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SPELL4WIKI() {
			set.add(SPELL4WIKI);
			return this;
		}

		/** supported by: FR */
		public Builder SPOILER() {
			set.add(SPOILER);
			return this;
		}

		/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder T144167() {
			set.add(T144167);
			return this;
		}

		/** supported by: FR */
		public Builder TEST_BALISE() {
			set.add(TEST_BALISE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder TICKET_PERMISSION_ADDED_BY_NON_VRT_MEMBER() {
			set.add(TICKET_PERMISSION_ADDED_BY_NON_VRT_MEMBER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder TOOLSDC() {
			set.add(TOOLSDC);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder URL_IN_ITEM() {
			set.add(URL_IN_ITEM);
			return this;
		}

		/** supported by: EN */
		public Builder ULTRAVIOLET() {
			set.add(ULTRAVIOLET);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder UNBALANCED_TEMPLATE_TAGGING_FILTER() {
			set.add(UNBALANCED_TEMPLATE_TAGGING_FILTER);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder UNEXPECTED_VALUE_FOR_IMDB_IDENTIFIER() {
			set.add(UNEXPECTED_VALUE_FOR_IMDB_IDENTIFIER);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder UNEXPECTED_VALUE_FOR_IUCN_CONSERVATION_STATUS() {
			set.add(UNEXPECTED_VALUE_FOR_IUCN_CONSERVATION_STATUS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder UNEXPECTED_VALUE_FOR_GENDER() {
			set.add(UNEXPECTED_VALUE_FOR_GENDER);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder USELESS_EDIT_REQUEST() {
			set.add(USELESS_EDIT_REQUEST);
			return this;
		}

		/** supported by: COMMONS */
		public Builder VISUALFILECHANGE() {
			set.add(VISUALFILECHANGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WE_FRAMEWORK_GADGET() {
			set.add(WE_FRAMEWORK_GADGET);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder WPCLEANER() {
			set.add(WPCLEANER);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder WT_NORM() {
			set.add(WT_NORM);
			return this;
		}

		/** supported by: FR */
		public Builder WTF_DANS_UN_ARTICLE() {
			set.add(WTF_DANS_UN_ARTICLE);
			return this;
		}

		/** supported by: META */
		public Builder WHYNOTRESOLVE() {
			set.add(WHYNOTRESOLVE);
			return this;
		}

		/** supported by: EN */
		public Builder WIKILEAKS() {
			set.add(WIKILEAKS);
			return this;
		}

		/** supported by: EN */
		public Builder WIKILOOP_BATTLEFIELD() {
			set.add(WIKILOOP_BATTLEFIELD);
			return this;
		}

		/** supported by: COMMONS */
		public Builder WIKIPORTRAITS_WEB_UPLOADER() {
			set.add(WIKIPORTRAITS_WEB_UPLOADER);
			return this;
		}

		/** supported by: EN */
		public Builder WIKISHIELD_SCRIPT() {
			set.add(WIKISHIELD_SCRIPT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIBASEJS_CLI() {
			set.add(WIKIBASEJS_CLI);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIBASEJS_EDIT() {
			set.add(WIKIBASEJS_EDIT);
			return this;
		}

		/** supported by: EN */
		public Builder XFDCLOSER() {
			set.add(XFDCLOSER);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ABBR_HEADERS() {
			set.add(ABBR_HEADERS);
			return this;
		}

		public Builder ABUSEFILTER_CONDITION_LIMIT() {
			set.add(ABUSEFILTER_CONDITION_LIMIT);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ADDED_LINK() {
			set.add(ADDED_LINK);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ADDED_CONTENT_LIAR() {
			set.add(ADDED_CONTENT_LIAR);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder ADDING_LATIN_SCRIPT_LANGUAGE_DESCRIPTION_IN_NON_LATIN_SCRIPT() {
			set.add(ADDING_LATIN_SCRIPT_LANGUAGE_DESCRIPTION_IN_NON_LATIN_SCRIPT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder ADDING_NON_LATIN_SCRIPT_LANGUAGE_DESCRIPTION_IN_LATIN_SCRIPT() {
			set.add(ADDING_NON_LATIN_SCRIPT_LANGUAGE_DESCRIPTION_IN_LATIN_SCRIPT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder ADDING_POTENTIALLY_MISTAKEN_LABEL_DESCRIPTION_ALIAS() {
			set.add(ADDING_POTENTIALLY_MISTAKEN_LABEL_DESCRIPTION_ALIAS);
			return this;
		}

		/** supported by: FR */
		public Builder ADMISSIBILIT_V_RIFIER() {
			set.add(ADMISSIBILIT_V_RIFIER);
			return this;
		}

		public Builder ADVANCED_MOBILE_EDIT() {
			set.add(ADVANCED_MOBILE_EDIT);
			return this;
		}

		/** supported by: FR */
		public Builder AJOUT_D_ADRESSE_MAIL() {
			set.add(AJOUT_D_ADRESSE_MAIL);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ALSO_KNOWN_AS() {
			set.add(ALSO_KNOWN_AS);
			return this;
		}

		public Builder ANDROID_APP_EDIT() {
			set.add(ANDROID_APP_EDIT);
			return this;
		}

		/** supported by: FR */
		public Builder ANNONCE_DE_D_C_S() {
			set.add(ANNONCE_DE_D_C_S);
			return this;
		}

		public Builder APP_WEB_EDIT_ANDROID() {
			set.add(APP_WEB_EDIT_ANDROID);
			return this;
		}

		public Builder APP_WEB_EDIT_IOS() {
			set.add(APP_WEB_EDIT_IOS);
			return this;
		}

		public Builder APP_WEB_EDIT_OTHER() {
			set.add(APP_WEB_EDIT_OTHER);
			return this;
		}

		public Builder APP_AI_ASSIST() {
			set.add(APP_AI_ASSIST);
			return this;
		}

		public Builder APP_DESCRIPTION_ADD() {
			set.add(APP_DESCRIPTION_ADD);
			return this;
		}

		public Builder APP_DESCRIPTION_CHANGE() {
			set.add(APP_DESCRIPTION_CHANGE);
			return this;
		}

		public Builder APP_DESCRIPTION_TRANSLATE() {
			set.add(APP_DESCRIPTION_TRANSLATE);
			return this;
		}

		public Builder APP_FULL_SOURCE() {
			set.add(APP_FULL_SOURCE);
			return this;
		}

		public Builder APP_IMAGE_ADD_INFOBOX() {
			set.add(APP_IMAGE_ADD_INFOBOX);
			return this;
		}

		public Builder APP_IMAGE_ADD_TOP() {
			set.add(APP_IMAGE_ADD_TOP);
			return this;
		}

		public Builder APP_IMAGE_CAPTION_ADD() {
			set.add(APP_IMAGE_CAPTION_ADD);
			return this;
		}

		public Builder APP_IMAGE_CAPTION_TRANSLATE() {
			set.add(APP_IMAGE_CAPTION_TRANSLATE);
			return this;
		}

		public Builder APP_IMAGE_TAG_ADD() {
			set.add(APP_IMAGE_TAG_ADD);
			return this;
		}

		public Builder APP_ROLLBACK() {
			set.add(APP_ROLLBACK);
			return this;
		}

		public Builder APP_SECTION_SOURCE() {
			set.add(APP_SECTION_SOURCE);
			return this;
		}

		public Builder APP_SELECT_SOURCE() {
			set.add(APP_SELECT_SOURCE);
			return this;
		}

		public Builder APP_SUGGESTEDEDIT() {
			set.add(APP_SUGGESTEDEDIT);
			return this;
		}

		public Builder APP_TALK_REPLY() {
			set.add(APP_TALK_REPLY);
			return this;
		}

		public Builder APP_TALK_SOURCE() {
			set.add(APP_TALK_SOURCE);
			return this;
		}

		public Builder APP_TALK_TOPIC() {
			set.add(APP_TALK_TOPIC);
			return this;
		}

		public Builder APP_UNDO() {
			set.add(APP_UNDO);
			return this;
		}

		/** supported by: FR */
		public Builder ARTICLE_COURT() {
			set.add(ARTICLE_COURT);
			return this;
		}

		/** supported by: FR */
		public Builder ARTICLE_DE_GRANDE_TAILLE_ET_NON_WIKIFI() {
			set.add(ARTICLE_DE_GRANDE_TAILLE_ET_NON_WIKIFI);
			return this;
		}

		/** supported by: FR */
		public Builder ARTICLE_SIGN() {
			set.add(ARTICLE_SIGN);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder ARTICLEGUIDANCE() {
			set.add(ARTICLEGUIDANCE);
			return this;
		}

		/** supported by: FR */
		public Builder AUTOBIOGRAPHIE() {
			set.add(AUTOBIOGRAPHIE);
			return this;
		}

		/** supported by: EN */
		public Builder AUTOBIOGRAPHY() {
			set.add(AUTOBIOGRAPHY);
			return this;
		}

		/** supported by: FR */
		public Builder AUTOCREATE_BOT() {
			set.add(AUTOCREATE_BOT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder AUTOSUGGEST_SITELINK() {
			set.add(AUTOSUGGEST_SITELINK);
			return this;
		}

		/** supported by: FR */
		public Builder BAC_SABLE() {
			set.add(BAC_SABLE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BAD_ENGLISH_TITLE() {
			set.add(BAD_ENGLISH_TITLE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BAD_CHARACTER_IN_HEADER() {
			set.add(BAD_CHARACTER_IN_HEADER);
			return this;
		}

		/** supported by: EN */
		public Builder BAD_EXTERNAL() {
			set.add(BAD_EXTERNAL);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BAD_IW() {
			set.add(BAD_IW);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BAD_LEDE() {
			set.add(BAD_LEDE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BAD_WGPING() {
			set.add(BAD_WGPING);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BAD_WORD() {
			set.add(BAD_WORD);
			return this;
		}

		/** supported by: FR */
		public Builder BALISE_HTML_INTERDITE() {
			set.add(BALISE_HTML_INTERDITE);
			return this;
		}

		/** supported by: FR */
		public Builder BLANCHIMENT() {
			set.add(BLANCHIMENT);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BLANK_LINE_AFTER_HEADING() {
			set.add(BLANK_LINE_AFTER_HEADING);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BLANK_LINE_BEFORE_FIRST_L2() {
			set.add(BLANK_LINE_BEFORE_FIRST_L2);
			return this;
		}

		/** supported by: EN, META */
		public Builder BLANKING() {
			set.add(BLANKING);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder BOGUS_REDIR() {
			set.add(BOGUS_REDIR);
			return this;
		}

		/** supported by: EN */
		public Builder BOT_TRIAL() {
			set.add(BOT_TRIAL);
			return this;
		}

		/** supported by: FR */
		public Builder BUG_VISUALEDITOR() {
			set.add(BUG_VISUALEDITOR);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder BULK_ITEM_CREATION_BY_NEW_USER() {
			set.add(BULK_ITEM_CREATION_BY_NEW_USER);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CAMPAIGN_EXTERNAL_MACHINE_TRANSLATION() {
			set.add(CAMPAIGN_EXTERNAL_MACHINE_TRANSLATION);
			return this;
		}

		/** supported by: EN */
		public Builder CANNED_EDIT_SUMMARY() {
			set.add(CANNED_EDIT_SUMMARY);
			return this;
		}

		/** supported by: EN */
		public Builder CATEGORIES_REMOVED() {
			set.add(CATEGORIES_REMOVED);
			return this;
		}

		/** supported by: FR */
		public Builder CAVIARDAGE_R_CURRENT() {
			set.add(CAVIARDAGE_R_CURRENT);
			return this;
		}

		public Builder CENTRALNOTICE() {
			set.add(CENTRALNOTICE);
			return this;
		}

		public Builder CENTRALNOTICE_TRANSLATION() {
			set.add(CENTRALNOTICE_TRANSLATION);
			return this;
		}

		/** supported by: EN */
		public Builder CHANGING_HEIGHT_OR_WEIGHT() {
			set.add(CHANGING_HEIGHT_OR_WEIGHT);
			return this;
		}

		/** supported by: EN */
		public Builder CHANGING_TIME_OR_DURATION() {
			set.add(CHANGING_TIME_OR_DURATION);
			return this;
		}

		public Builder CHART_WIZARD() {
			set.add(CHART_WIZARD);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder CLIENT_AUTOMATIC_UPDATE() {
			set.add(CLIENT_AUTOMATIC_UPDATE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder CLIENT_LINKITEM_CHANGE() {
			set.add(CLIENT_LINKITEM_CHANGE);
			return this;
		}

		/** supported by: EN */
		public Builder COI_SPAM() {
			set.add(COI_SPAM);
			return this;
		}

		public Builder COMMUNITY_CONFIGURATION() {
			set.add(COMMUNITY_CONFIGURATION);
			return this;
		}

		/** supported by: META */
		public Builder COMMUNITY_WISHLIST() {
			set.add(COMMUNITY_WISHLIST);
			return this;
		}

		/** supported by: FR */
		public Builder CONFLIT_D_INT_R_TS_POTENTIEL() {
			set.add(CONFLIT_D_INT_R_TS_POTENTIEL);
			return this;
		}

		/** supported by: EN */
		public Builder CONGRESSEDITS() {
			set.add(CONGRESSEDITS);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder CONTENTTRANSLATION() {
			set.add(CONTENTTRANSLATION);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder CONTENTTRANSLATION_HIGH_UNMODIFIED_MT_TEXT() {
			set.add(CONTENTTRANSLATION_HIGH_UNMODIFIED_MT_TEXT);
			return this;
		}

		/** supported by: EN */
		public Builder CONTENTTRANSLATION_NEEDCHECK() {
			set.add(CONTENTTRANSLATION_NEEDCHECK);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder CONTENTTRANSLATION_V2() {
			set.add(CONTENTTRANSLATION_V2);
			return this;
		}

		/** supported by: EN, COMMONS, META, MWORG */
		public Builder CONVENIENT_DISCUSSIONS() {
			set.add(CONVENIENT_DISCUSSIONS);
			return this;
		}

		/** supported by: FR */
		public Builder COPIER_COLLER() {
			set.add(COPIER_COLLER);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder CREATIVE() {
			set.add(CREATIVE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder CROSS_WIKI_UPLOAD() {
			set.add(CROSS_WIKI_UPLOAD);
			return this;
		}

		/** supported by: FR */
		public Builder CR_ATION_DE_REDIRECTION_PAR_UN_NOUVEAU() {
			set.add(CR_ATION_DE_REDIRECTION_PAR_UN_NOUVEAU);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DATA_BRIDGE() {
			set.add(DATA_BRIDGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DATADRAINER() {
			set.add(DATADRAINER);
			return this;
		}

		/** supported by: MWORG */
		public Builder DELETION_TEMPLATE_REMOVED() {
			set.add(DELETION_TEMPLATE_REMOVED);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DEPRECATED_PROPERTY() {
			set.add(DEPRECATED_PROPERTY);
			return this;
		}

		/** supported by: EN */
		public Builder DEPRECATED_SOURCE() {
			set.add(DEPRECATED_SOURCE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DESCRIPTION_ENDING_WITH_PUNCTUATION() {
			set.add(DESCRIPTION_ENDING_WITH_PUNCTUATION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DESCRIPTION_PHONE_NUMBER() {
			set.add(DESCRIPTION_PHONE_NUMBER);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DIED() {
			set.add(DIED);
			return this;
		}

		/** supported by: EN */
		public Builder DISAMBIGUATION_TEMPLATE_REMOVED() {
			set.add(DISAMBIGUATION_TEMPLATE_REMOVED);
			return this;
		}

		public Builder DISAMBIGUATOR_LINK_ADDED() {
			set.add(DISAMBIGUATOR_LINK_ADDED);
			return this;
		}

		public Builder DISCUSSIONTOOLS() {
			set.add(DISCUSSIONTOOLS);
			return this;
		}

		public Builder DISCUSSIONTOOLS_ADDED_COMMENT() {
			set.add(DISCUSSIONTOOLS_ADDED_COMMENT);
			return this;
		}

		public Builder DISCUSSIONTOOLS_EDIT() {
			set.add(DISCUSSIONTOOLS_EDIT);
			return this;
		}

		public Builder DISCUSSIONTOOLS_NEWTOPIC() {
			set.add(DISCUSSIONTOOLS_NEWTOPIC);
			return this;
		}

		public Builder DISCUSSIONTOOLS_REPLY() {
			set.add(DISCUSSIONTOOLS_REPLY);
			return this;
		}

		public Builder DISCUSSIONTOOLS_SOURCE() {
			set.add(DISCUSSIONTOOLS_SOURCE);
			return this;
		}

		public Builder DISCUSSIONTOOLS_SOURCE_ENHANCED() {
			set.add(DISCUSSIONTOOLS_SOURCE_ENHANCED);
			return this;
		}

		public Builder DISCUSSIONTOOLS_VISUAL() {
			set.add(DISCUSSIONTOOLS_VISUAL);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder DISTRIBUTED_GAME() {
			set.add(DISTRIBUTED_GAME);
			return this;
		}

		/** supported by: EN */
		public Builder DRAFT_USERPAGE_LINK() {
			set.add(DRAFT_USERPAGE_LINK);
			return this;
		}

		/** supported by: FR */
		public Builder D_PLACEMENT_DE_PU() {
			set.add(D_PLACEMENT_DE_PU);
			return this;
		}

		/** supported by: EN */
		public Builder EDITPROTECTEDHELPER() {
			set.add(EDITPROTECTEDHELPER);
			return this;
		}

		public Builder EDITCHECK_LLM_PASTE() {
			set.add(EDITCHECK_LLM_PASTE);
			return this;
		}

		public Builder EDITCHECK_LLM_PASTE_SHOWN() {
			set.add(EDITCHECK_LLM_PASTE_SHOWN);
			return this;
		}

		public Builder EDITCHECK_NEWCONTENT() {
			set.add(EDITCHECK_NEWCONTENT);
			return this;
		}

		public Builder EDITCHECK_NEWREFERENCE() {
			set.add(EDITCHECK_NEWREFERENCE);
			return this;
		}

		public Builder EDITCHECK_PASTE_SHOWN() {
			set.add(EDITCHECK_PASTE_SHOWN);
			return this;
		}

		public Builder EDITCHECK_REFERENCE_DECLINE_COMMON_KNOWLEDGE() {
			set.add(EDITCHECK_REFERENCE_DECLINE_COMMON_KNOWLEDGE);
			return this;
		}

		public Builder EDITCHECK_REFERENCE_DECLINE_IRRELEVANT() {
			set.add(EDITCHECK_REFERENCE_DECLINE_IRRELEVANT);
			return this;
		}

		public Builder EDITCHECK_REFERENCE_DECLINE_OTHER() {
			set.add(EDITCHECK_REFERENCE_DECLINE_OTHER);
			return this;
		}

		public Builder EDITCHECK_REFERENCE_DECLINE_UNCERTAIN() {
			set.add(EDITCHECK_REFERENCE_DECLINE_UNCERTAIN);
			return this;
		}

		public Builder EDITCHECK_REFERENCES() {
			set.add(EDITCHECK_REFERENCES);
			return this;
		}

		public Builder EDITCHECK_REFERENCES_ACTIVATED() {
			set.add(EDITCHECK_REFERENCES_ACTIVATED);
			return this;
		}

		public Builder EDITCHECK_REFERENCES_SHOWN() {
			set.add(EDITCHECK_REFERENCES_SHOWN);
			return this;
		}

		public Builder EDITCHECK_TONE() {
			set.add(EDITCHECK_TONE);
			return this;
		}

		public Builder EDITCHECK_TONE_SHOWN() {
			set.add(EDITCHECK_TONE_SHOWN);
			return this;
		}

		/** supported by: COMMONS */
		public Builder EDITING_POTD_OR_MOTD_DESCRIPTION() {
			set.add(EDITING_POTD_OR_MOTD_DESCRIPTION);
			return this;
		}

		/** supported by: COMMONS */
		public Builder EDITING_POLICY_PAGE() {
			set.add(EDITING_POLICY_PAGE);
			return this;
		}

		public Builder EDITSUGGESTION_SEEN() {
			set.add(EDITSUGGESTION_SEEN);
			return this;
		}

		public Builder EDITSUGGESTION_USED() {
			set.add(EDITSUGGESTION_USED);
			return this;
		}

		/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder EMOJI() {
			set.add(EMOJI);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder EMPTY_SECTION() {
			set.add(EMPTY_SECTION);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder ENGLISH_WITH_ARABIC_HEADWORD() {
			set.add(ENGLISH_WITH_ARABIC_HEADWORD);
			return this;
		}

		/** supported by: EN */
		public Builder EVEN_MORE_FIRENOT() {
			set.add(EVEN_MORE_FIRENOT);
			return this;
		}

		/** supported by: EN */
		public Builder EXCESSIVE_WHITESPACE() {
			set.add(EXCESSIVE_WHITESPACE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder EXIF_CAMERA() {
			set.add(EXIF_CAMERA);
			return this;
		}

		/** supported by: COMMONS */
		public Builder EXIF_LOCATION() {
			set.add(EXIF_LOCATION);
			return this;
		}

		/** supported by: EN */
		public Builder EXTRANEOUS_MARKUP() {
			set.add(EXTRANEOUS_MARKUP);
			return this;
		}

		/** supported by: EN */
		public Builder FA_GA_CHANGE() {
			set.add(FA_GA_CHANGE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder FEWER_L2S() {
			set.add(FEWER_L2S);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FILEIMPORTER_ALT() {
			set.add(FILEIMPORTER_ALT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FILEIMPORTER_IMPORTED() {
			set.add(FILEIMPORTER_IMPORTED);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
		public Builder FILEIMPORTER_REMOTE() {
			set.add(FILEIMPORTER_REMOTE);
			return this;
		}

		/** supported by: FR */
		public Builder FILTRE_229() {
			set.add(FILTRE_229);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder FIWIKI_DESCRIPTIONGADGET() {
			set.add(FIWIKI_DESCRIPTIONGADGET);
			return this;
		}

		/** supported by: EN */
		public Builder FIXED_LINT_ERRORS() {
			set.add(FIXED_LINT_ERRORS);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder FIXED_TYPO_LIAR() {
			set.add(FIXED_TYPO_LIAR);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FLICKR2COMMONS() {
			set.add(FLICKR2COMMONS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_ADDSENSEIMAGE() {
			set.add(GADGET_ADDSENSEIMAGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_DRAGGABLESITELINKS() {
			set.add(GADGET_DRAGGABLESITELINKS);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_DRAGNDROP() {
			set.add(GADGET_DRAGNDROP);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_MERGE() {
			set.add(GADGET_MERGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_MOVE() {
			set.add(GADGET_MOVE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_MOVECLAIM() {
			set.add(GADGET_MOVECLAIM);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder GADGET_REARRANGEVALUES() {
			set.add(GADGET_REARRANGEVALUES);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder HARD_CODED_SENSE_NUMBER() {
			set.add(HARD_CODED_SENSE_NUMBER);
			return this;
		}

		/** supported by: EN */
		public Builder HARV_ERROR() {
			set.add(HARV_ERROR);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder HELP_MODULE_QUESTION() {
			set.add(HELP_MODULE_QUESTION);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder HELP_PANEL_QUESTION() {
			set.add(HELP_PANEL_QUESTION);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder HIDDEN_TAB_CHARACTERS() {
			set.add(HIDDEN_TAB_CHARACTERS);
			return this;
		}

		/** supported by: EN, FR */
		public Builder HUGGLE() {
			set.add(HUGGLE);
			return this;
		}

		/** supported by: FR */
		public Builder IA_ALT() {
			set.add(IA_ALT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder IMAGE_NOTES_BY_NEW_USERS() {
			set.add(IMAGE_NOTES_BY_NEW_USERS);
			return this;
		}

		/** supported by: EN */
		public Builder IMAGE_TEMPLATE_REMOVAL() {
			set.add(IMAGE_TEMPLATE_REMOVAL);
			return this;
		}

		/** supported by: FR */
		public Builder IMAGES_EXTERNES() {
			set.add(IMAGES_EXTERNES);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder INAPPROPRIATE_REFERENCE_ADDED() {
			set.add(INAPPROPRIATE_REFERENCE_ADDED);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder INCORRECTLY_SINGULAR_HEADING() {
			set.add(INCORRECTLY_SINGULAR_HEADING);
			return this;
		}

		/** supported by: EN */
		public Builder INVALID_TIMEDTEXT_EDIT() {
			set.add(INVALID_TIMEDTEXT_EDIT);
			return this;
		}

		public Builder IOS_APP_EDIT() {
			set.add(IOS_APP_EDIT);
			return this;
		}

		/** supported by: EN */
		public Builder LARGE_NON_FREE_FILE() {
			set.add(LARGE_NON_FREE_FILE);
			return this;
		}

		/** supported by: EN */
		public Builder LARGE_PLOT_ADDITION() {
			set.add(LARGE_PLOT_ADDITION);
			return this;
		}

		/** supported by: EN */
		public Builder LARGE_UNWIKIFIED_NEW_ARTICLE() {
			set.add(LARGE_UNWIKIFIED_NEW_ARTICLE);
			return this;
		}

		/** supported by: FR */
		public Builder LIEN_VERS_IMAGES_EXTERNES() {
			set.add(LIEN_VERS_IMAGES_EXTERNES);
			return this;
		}

		/** supported by: FR */
		public Builder LIEN_VERS_R_SEAU_SOCIAL() {
			set.add(LIEN_VERS_R_SEAU_SOCIAL);
			return this;
		}

		/** supported by: FR */
		public Builder LOL_DANS_UN_ARTICLE() {
			set.add(LOL_DANS_UN_ARTICLE);
			return this;
		}

		/** supported by: FR */
		public Builder LONGUE_CHA_NE_DE_CARACT_RES_SANS_ESPACE() {
			set.add(LONGUE_CHA_NE_DE_CARACT_RES_SANS_ESPACE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder MANUAL_DELETION_REQUEST_BY_NEW_USER() {
			set.add(MANUAL_DELETION_REQUEST_BY_NEW_USER);
			return this;
		}

		public Builder MASSMESSAGE_DELIVERY() {
			set.add(MASSMESSAGE_DELIVERY);
			return this;
		}

		/** supported by: EN */
		public Builder MASSMOVE() {
			set.add(MASSMOVE);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder MENTOR_LIST_CHANGE() {
			set.add(MENTOR_LIST_CHANGE);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder MENTORSHIP_MODULE_QUESTION() {
			set.add(MENTORSHIP_MODULE_QUESTION);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder MENTORSHIP_PANEL_QUESTION() {
			set.add(MENTORSHIP_PANEL_QUESTION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder MERGED_ITEM() {
			set.add(MERGED_ITEM);
			return this;
		}

		/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder META_SPAM_ID() {
			set.add(META_SPAM_ID);
			return this;
		}

		/** supported by: EN */
		public Builder MISSING_FILE_ADDED() {
			set.add(MISSING_FILE_ADDED);
			return this;
		}

		public Builder MOBILE_APP_EDIT() {
			set.add(MOBILE_APP_EDIT);
			return this;
		}

		public Builder MOBILE_EDIT() {
			set.add(MOBILE_EDIT);
			return this;
		}

		public Builder MOBILE_WEB_EDIT() {
			set.add(MOBILE_WEB_EDIT);
			return this;
		}

		/** supported by: FR */
		public Builder MODIFICATION_DE_PU_TIERCE() {
			set.add(MODIFICATION_DE_PU_TIERCE);
			return this;
		}

		/** supported by: EN */
		public Builder MOVETODRAFT() {
			set.add(MOVETODRAFT);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder MULTIPLE_BLANK_LINES() {
			set.add(MULTIPLE_BLANK_LINES);
			return this;
		}

		public Builder MW_BLANK() {
			set.add(MW_BLANK);
			return this;
		}

		public Builder MW_CHANGED_REDIRECT_TARGET() {
			set.add(MW_CHANGED_REDIRECT_TARGET);
			return this;
		}

		public Builder MW_CONTENTMODELCHANGE() {
			set.add(MW_CONTENTMODELCHANGE);
			return this;
		}

		public Builder MW_EDITED_OTHER_USERS_CSS() {
			set.add(MW_EDITED_OTHER_USERS_CSS);
			return this;
		}

		public Builder MW_EDITED_OTHER_USERS_JS() {
			set.add(MW_EDITED_OTHER_USERS_JS);
			return this;
		}

		public Builder MW_IPBLOCK_APPEAL() {
			set.add(MW_IPBLOCK_APPEAL);
			return this;
		}

		public Builder MW_MANUAL_REVERT() {
			set.add(MW_MANUAL_REVERT);
			return this;
		}

		public Builder MW_NEW_REDIRECT() {
			set.add(MW_NEW_REDIRECT);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder MW_PRIVATE_LINK_SPAM() {
			set.add(MW_PRIVATE_LINK_SPAM);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder MW_PRIVATE_LINK_SPAM_FALSE_POSITIVE() {
			set.add(MW_PRIVATE_LINK_SPAM_FALSE_POSITIVE);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder MW_PRIVATE_LINK_SPAM_NO_FURTHER_ACTION() {
			set.add(MW_PRIVATE_LINK_SPAM_NO_FURTHER_ACTION);
			return this;
		}

		/** supported by: EN, DE, FR, META */
		public Builder MW_PRIVATE_PERSONAL_INFO() {
			set.add(MW_PRIVATE_PERSONAL_INFO);
			return this;
		}

		/** supported by: EN, DE, FR, META */
		public Builder MW_PRIVATE_PERSONAL_INFO_FALSE_POSITIVE() {
			set.add(MW_PRIVATE_PERSONAL_INFO_FALSE_POSITIVE);
			return this;
		}

		/** supported by: EN, DE, FR, META */
		public Builder MW_PRIVATE_PERSONAL_INFO_NO_FURTHER_ACTION() {
			set.add(MW_PRIVATE_PERSONAL_INFO_NO_FURTHER_ACTION);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder MW_PRIVATE_VANDALISM() {
			set.add(MW_PRIVATE_VANDALISM);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder MW_PRIVATE_VANDALISM_FALSE_POSITIVE() {
			set.add(MW_PRIVATE_VANDALISM_FALSE_POSITIVE);
			return this;
		}

		/** supported by: EN, FR, META */
		public Builder MW_PRIVATE_VANDALISM_NO_FURTHER_ACTION() {
			set.add(MW_PRIVATE_VANDALISM_NO_FURTHER_ACTION);
			return this;
		}

		public Builder MW_RECREATED() {
			set.add(MW_RECREATED);
			return this;
		}

		public Builder MW_REMOVED_REDIRECT() {
			set.add(MW_REMOVED_REDIRECT);
			return this;
		}

		public Builder MW_REPLACE() {
			set.add(MW_REPLACE);
			return this;
		}

		public Builder MW_REVERTED() {
			set.add(MW_REVERTED);
			return this;
		}

		public Builder MW_ROLLBACK() {
			set.add(MW_ROLLBACK);
			return this;
		}

		public Builder MW_SERVER_SIDE_UPLOAD() {
			set.add(MW_SERVER_SIDE_UPLOAD);
			return this;
		}

		public Builder MW_UNDO() {
			set.add(MW_UNDO);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder NEW_EDITOR_CHANGING_STATEMENT() {
			set.add(NEW_EDITOR_CHANGING_STATEMENT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder NEW_EDITOR_REMOVING_SITELINK() {
			set.add(NEW_EDITOR_REMOVING_SITELINK);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder NEW_EDITOR_REMOVING_STATEMENT() {
			set.add(NEW_EDITOR_REMOVING_STATEMENT);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_MODIFYING_ARCHIVES() {
			set.add(NEW_USER_MODIFYING_ARCHIVES);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_MOVE_INTO_MAINSPACE() {
			set.add(NEW_USER_MOVE_INTO_MAINSPACE);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE() {
			set.add(NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NEW_USER_MOVING_PAGES() {
			set.add(NEW_USER_MOVING_PAGES);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NEW_IW() {
			set.add(NEW_IW);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NEW_L2() {
			set.add(NEW_L2);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NEW_USER_PAGE() {
			set.add(NEW_USER_PAGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder NEW_USER_PHONE_NUMBER() {
			set.add(NEW_USER_PHONE_NUMBER);
			return this;
		}

		/** supported by: META */
		public Builder NEW_USER_SRG() {
			set.add(NEW_USER_SRG);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_ALT() {
			set.add(NEWCOMER_TASK_ALT);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_ADD_LINK() {
			set.add(NEWCOMER_TASK_ADD_LINK);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_COPYEDIT() {
			set.add(NEWCOMER_TASK_COPYEDIT);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_EXPAND() {
			set.add(NEWCOMER_TASK_EXPAND);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_IMAGE_SUGGESTION() {
			set.add(NEWCOMER_TASK_IMAGE_SUGGESTION);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_LINKS() {
			set.add(NEWCOMER_TASK_LINKS);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_REFERENCES() {
			set.add(NEWCOMER_TASK_REFERENCES);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_REVISE_TONE() {
			set.add(NEWCOMER_TASK_REVISE_TONE);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_SECTION_IMAGE_SUGGESTION() {
			set.add(NEWCOMER_TASK_SECTION_IMAGE_SUGGESTION);
			return this;
		}

		/** supported by: EN, DE, FR */
		public Builder NEWCOMER_TASK_UPDATE() {
			set.add(NEWCOMER_TASK_UPDATE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NO_HEAD_TEMP() {
			set.add(NO_HEAD_TEMP);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NO_L2_L3() {
			set.add(NO_L2_L3);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NO_BLANK_LINE_BEFORE_SUBSEQUENT_HEADING() {
			set.add(NO_BLANK_LINE_BEFORE_SUBSEQUENT_HEADING);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NO_DOCUMENTATION() {
			set.add(NO_DOCUMENTATION);
			return this;
		}

		/** supported by: FR */
		public Builder NOMMAGE_V_RIFIER() {
			set.add(NOMMAGE_V_RIFIER);
			return this;
		}

		/** supported by: EN */
		public Builder NON_ENGLISH_CONTENT() {
			set.add(NON_ENGLISH_CONTENT);
			return this;
		}

		/** supported by: FR */
		public Builder NOUVEL_ARTICLE_SANS_MENTION_DU_TITRE() {
			set.add(NOUVEL_ARTICLE_SANS_MENTION_DU_TITRE);
			return this;
		}

		/** supported by: FR */
		public Builder NOWIKI() {
			set.add(NOWIKI);
			return this;
		}

		/** supported by: EN */
		public Builder NOWIKI_ADDED() {
			set.add(NOWIKI_ADDED);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder NOXX() {
			set.add(NOXX);
			return this;
		}

		public Builder NUKE() {
			set.add(NUKE);
			return this;
		}

		/** supported by: EN */
		public Builder OOZE() {
			set.add(OOZE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OPENAI_CODEX() {
			set.add(OPENAI_CODEX);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OPENREFINE() {
			set.add(OPENREFINE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_3_0() {
			set.add(OPENREFINE_3_0);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_3_1() {
			set.add(OPENREFINE_3_1);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_3_2() {
			set.add(OPENREFINE_3_2);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_3_3() {
			set.add(OPENREFINE_3_3);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_3_4() {
			set.add(OPENREFINE_3_4);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_3_5() {
			set.add(OPENREFINE_3_5);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OPENREFINE_3_6() {
			set.add(OPENREFINE_3_6);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OPENREFINE_3_7() {
			set.add(OPENREFINE_3_7);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder OPENREFINE_3_8() {
			set.add(OPENREFINE_3_8);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OPENREFINE_4_0() {
			set.add(OPENREFINE_4_0);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder OSM_ID_SYNC() {
			set.add(OSM_ID_SYNC);
			return this;
		}

		/** supported by: EN */
		public Builder PAGESWAP() {
			set.add(PAGESWAP);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder PAGETITLE_IS_CONTENT() {
			set.add(PAGETITLE_IS_CONTENT);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder PAGETITLE_IS_USERNAME() {
			set.add(PAGETITLE_IS_USERNAME);
			return this;
		}

		/** supported by: EN */
		public Builder PAGETRIAGE() {
			set.add(PAGETRIAGE);
			return this;
		}

		/** supported by: FR */
		public Builder PAIDEDITS() {
			set.add(PAIDEDITS);
			return this;
		}

		/** supported by: EN */
		public Builder PARLIAMENTEDIT() {
			set.add(PARLIAMENTEDIT);
			return this;
		}

		/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA, META, MWORG */
		public Builder PARSERMIGRATION_VISUAL_BUG() {
			set.add(PARSERMIGRATION_VISUAL_BUG);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder PHOBIA() {
			set.add(PHOBIA);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_AI_GENERATED_CITATIONS() {
			set.add(POSSIBLE_AI_GENERATED_CITATIONS);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_BLPCRIME_ISSUE() {
			set.add(POSSIBLE_BLPCRIME_ISSUE);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_MOS_ETHNICITY_VIOLATION() {
			set.add(POSSIBLE_MOS_ETHNICITY_VIOLATION);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE() {
			set.add(POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_CUT_AND_PASTE_MOVE() {
			set.add(POSSIBLE_CUT_AND_PASTE_MOVE);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_FORMATTING_ISSUES() {
			set.add(POSSIBLE_FORMATTING_ISSUES);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_GEOGRAPHIC_NAME_CHANGE() {
			set.add(POSSIBLE_GEOGRAPHIC_NAME_CHANGE);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_LIBEL_OR_VANDALISM() {
			set.add(POSSIBLE_LIBEL_OR_VANDALISM);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_LINK_SPAM() {
			set.add(POSSIBLE_LINK_SPAM);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder POSSIBLE_NON_CONSTRUCTIVE_DESCRIPTION() {
			set.add(POSSIBLE_NON_CONSTRUCTIVE_DESCRIPTION);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_PROSE_ISSUES() {
			set.add(POSSIBLE_PROSE_ISSUES);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder POSSIBLE_SPAM() {
			set.add(POSSIBLE_SPAM);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder POSSIBLE_TEST_EDIT() {
			set.add(POSSIBLE_TEST_EDIT);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_UNEXPLAINED_CONTENT_REMOVAL() {
			set.add(POSSIBLE_UNEXPLAINED_CONTENT_REMOVAL);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_UNREFERENCED_ADDITION_TO_BLP() {
			set.add(POSSIBLE_UNREFERENCED_ADDITION_TO_BLP);
			return this;
		}

		/** supported by: EN, COMMONS, WIKIDATA */
		public Builder POSSIBLE_VANDALISM() {
			set.add(POSSIBLE_VANDALISM);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLY_INACCURATE_EDIT_SUMMARY() {
			set.add(POSSIBLY_INACCURATE_EDIT_SUMMARY);
			return this;
		}

		/** supported by: COMMONS */
		public Builder POSSIBLY_OUT_OF_SCOPE() {
			set.add(POSSIBLY_OUT_OF_SCOPE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder POTY_SCRIPT() {
			set.add(POTY_SCRIPT);
			return this;
		}

		/** supported by: EN */
		public Builder PRONOUN_CHANGE() {
			set.add(PRONOUN_CHANGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder PROPERTY_CONSTRAINT_CHANGED() {
			set.add(PROPERTY_CONSTRAINT_CHANGED);
			return this;
		}

		/** supported by: EN */
		public Builder RAPID_DATE_FORMAT_CHANGES() {
			set.add(RAPID_DATE_FORMAT_CHANGES);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder REDIRECT() {
			set.add(REDIRECT);
			return this;
		}

		/** supported by: FR */
		public Builder REDIRECTION_R_CURSIVE() {
			set.add(REDIRECTION_R_CURSIVE);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder REF_NO_REFERENCES() {
			set.add(REF_NO_REFERENCES);
			return this;
		}

		/** supported by: EN */
		public Builder REFERENCE_LIST_REMOVAL() {
			set.add(REFERENCE_LIST_REMOVAL);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder REFERENCE_GAME() {
			set.add(REFERENCE_GAME);
			return this;
		}

		/** supported by: EN */
		public Builder REFERENCES_REMOVED() {
			set.add(REFERENCES_REMOVED);
			return this;
		}

		/** supported by: EN */
		public Builder REMOVAL_OF_COI_TEMPLATE() {
			set.add(REMOVAL_OF_COI_TEMPLATE);
			return this;
		}

		/** supported by: EN */
		public Builder REMOVAL_OF_CATEGORY_LIVING_PEOPLE() {
			set.add(REMOVAL_OF_CATEGORY_LIVING_PEOPLE);
			return this;
		}

		/** supported by: EN */
		public Builder REMOVAL_OF_COPYVIO_TEMPLATES() {
			set.add(REMOVAL_OF_COPYVIO_TEMPLATES);
			return this;
		}

		/** supported by: COMMONS */
		public Builder REMOVAL_OF_DUPLICATES() {
			set.add(REMOVAL_OF_DUPLICATES);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder REMOVAL_OF_GENDER_PROPERTY() {
			set.add(REMOVAL_OF_GENDER_PROPERTY);
			return this;
		}

		/** supported by: EN */
		public Builder REMOVAL_OF_SPEEDY_DELETION_TEMPLATES() {
			set.add(REMOVAL_OF_SPEEDY_DELETION_TEMPLATES);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder REMOVAL_OF_CHECKPARAMS() {
			set.add(REMOVAL_OF_CHECKPARAMS);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder REMOVAL_OF_DELETION_OR_RFV_TEMPLATE() {
			set.add(REMOVAL_OF_DELETION_OR_RFV_TEMPLATE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder REMOVED_SOURCE_INFORMATION() {
			set.add(REMOVED_SOURCE_INFORMATION);
			return this;
		}

		/** supported by: EN */
		public Builder REMOVING_DECLINED_UNBLOCK_REQUEST() {
			set.add(REMOVING_DECLINED_UNBLOCK_REQUEST);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder REMOVING_DEPRECATED_STATEMENT() {
			set.add(REMOVING_DEPRECATED_STATEMENT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder REMOVING_INFORMATION_TEMPLATE() {
			set.add(REMOVING_INFORMATION_TEMPLATE);
			return this;
		}

		/** supported by: FR */
		public Builder REMPLACEMENT_CONTRAIRE_AU_PRINCIPE_DE_MOINDRE_SURPRISE() {
			set.add(REMPLACEMENT_CONTRAIRE_AU_PRINCIPE_DE_MOINDRE_SURPRISE);
			return this;
		}

		/** supported by: EN_WIKTIONARY, DE, FR, COMMONS, WIKIDATA, META, MWORG */
		public Builder REPEATED_XWIKI_COI_ABUSE() {
			set.add(REPEATED_XWIKI_COI_ABUSE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder REQUESTED_FOR_DELETION() {
			set.add(REQUESTED_FOR_DELETION);
			return this;
		}

		/** supported by: FR */
		public Builder RETRAIT_BANDEAU_MAINTENANCE() {
			set.add(RETRAIT_BANDEAU_MAINTENANCE);
			return this;
		}

		/** supported by: EN */
		public Builder REVERTING_ANTI_VANDAL_BOT() {
			set.add(REVERTING_ANTI_VANDAL_BOT);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder RFDEF() {
			set.add(RFDEF);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RILLKE_MW_JS_BOT() {
			set.add(RILLKE_MW_JS_BOT);
			return this;
		}

		/** supported by: FR */
		public Builder R_P_TITION_DE_CARACT_RES() {
			set.add(R_P_TITION_DE_CARACT_RES);
			return this;
		}

		/** supported by: EN, DE, FR, WIKIDATA */
		public Builder SECTIONTRANSLATION() {
			set.add(SECTIONTRANSLATION);
			return this;
		}

		/** supported by: EN */
		public Builder SELF_PUBLISHED_SOURCE() {
			set.add(SELF_PUBLISHED_SOURCE);
			return this;
		}

		/** supported by: EN */
		public Builder SELF_PUBLISHED_BLOG() {
			set.add(SELF_PUBLISHED_BLOG);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder SELF_REFERENCING() {
			set.add(SELF_REFERENCING);
			return this;
		}

		/** supported by: EN */
		public Builder SELF_RENAMING_AND_BAD_USER_TALK_MOVES() {
			set.add(SELF_RENAMING_AND_BAD_USER_TALK_MOVES);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder SHORTDESC() {
			set.add(SHORTDESC);
			return this;
		}

		/** supported by: EN */
		public Builder SHORTDESC_HELPER() {
			set.add(SHORTDESC_HELPER);
			return this;
		}

		/** supported by: EN */
		public Builder SHOUTING() {
			set.add(SHOUTING);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder SKIPPED_HEADING_LEVEL() {
			set.add(SKIPPED_HEADING_LEVEL);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SMALL_IMAGE_NOTE() {
			set.add(SMALL_IMAGE_NOTE);
			return this;
		}

		/** supported by: FR */
		public Builder SPAM() {
			set.add(SPAM);
			return this;
		}

		/** supported by: FR */
		public Builder SPAMBLOCK() {
			set.add(SPAMBLOCK);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder STRANGE_CHARACTERS() {
			set.add(STRANGE_CHARACTERS);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SUNFLOWER() {
			set.add(SUNFLOWER);
			return this;
		}

		/** supported by: FR */
		public Builder SUPPRESSION_DE_CAT_GORIES() {
			set.add(SUPPRESSION_DE_CAT_GORIES);
			return this;
		}

		/** supported by: FR */
		public Builder SUPPRESSION_DE_CONTENU() {
			set.add(SUPPRESSION_DE_CONTENU);
			return this;
		}

		/** supported by: FR */
		public Builder SUPPRESSION_DE_PORTAILS() {
			set.add(SUPPRESSION_DE_PORTAILS);
			return this;
		}

		/** supported by: FR */
		public Builder SUPPRESSION_DE_R_F_RENCES() {
			set.add(SUPPRESSION_DE_R_F_RENCES);
			return this;
		}

		/** supported by: FR */
		public Builder SUPPRESSION_DE_SECTION() {
			set.add(SUPPRESSION_DE_SECTION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder SVWIKI_DESCRIPTIONGADGET() {
			set.add(SVWIKI_DESCRIPTIONGADGET);
			return this;
		}

		/** supported by: EN */
		public Builder TALK_BANNER_SHELL_CONVERSION() {
			set.add(TALK_BANNER_SHELL_CONVERSION);
			return this;
		}

		/** supported by: EN */
		public Builder TALK_PAGE_BLANKING() {
			set.add(TALK_PAGE_BLANKING);
			return this;
		}

		/** supported by: COMMONS */
		public Builder TEMPLATE_REMOVED() {
			set.add(TEMPLATE_REMOVED);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder TERMBOX() {
			set.add(TERMBOX);
			return this;
		}

		/** supported by: FR */
		public Builder TEXTE_EN_MAJUSCULES() {
			set.add(TEXTE_EN_MAJUSCULES);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder TOUR_ITEM() {
			set.add(TOUR_ITEM);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META, MWORG */
		public Builder TRANSLATE_TRANSLATION_PAGES() {
			set.add(TRANSLATE_TRANSLATION_PAGES);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA, META */
		public Builder TRANSLATION_WITH_ONLY_DEFINITION() {
			set.add(TRANSLATION_WITH_ONLY_DEFINITION);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder TRANSLATION_ADDER_CUSTOM_NESTING() {
			set.add(TRANSLATION_ADDER_CUSTOM_NESTING);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder TRIPLE_BRACES() {
			set.add(TRIPLE_BRACES);
			return this;
		}

		/** supported by: EN */
		public Builder TWA_AUTO_EDIT() {
			set.add(TWA_AUTO_EDIT);
			return this;
		}

		/** supported by: EN */
		public Builder TWA_GUIDED_EDIT() {
			set.add(TWA_GUIDED_EDIT);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder TWINKLE() {
			set.add(TWINKLE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder UNEXPECTED_VALUE_FOR_PHONE_NUMBER() {
			set.add(UNEXPECTED_VALUE_FOR_PHONE_NUMBER);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder UNFILLED_TEMPLATE() {
			set.add(UNFILLED_TEMPLATE);
			return this;
		}

		/** supported by: EN */
		public Builder UNICODE_TAGS() {
			set.add(UNICODE_TAGS);
			return this;
		}

		/** supported by: EN */
		public Builder UNSOURCED_AFC_SUBMISSION() {
			set.add(UNSOURCED_AFC_SUBMISSION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder UNSOURCED_ETHNICITY_ADDITION_BY_IP() {
			set.add(UNSOURCED_ETHNICITY_ADDITION_BY_IP);
			return this;
		}

		/** supported by: EN */
		public Builder UNUSUAL_REDIRECT() {
			set.add(UNUSUAL_REDIRECT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder UPLOADWIZARD() {
			set.add(UPLOADWIZARD);
			return this;
		}

		/** supported by: COMMONS */
		public Builder UPLOADWIZARD_FLICKR() {
			set.add(UPLOADWIZARD_FLICKR);
			return this;
		}

		/** supported by: EN */
		public Builder USERSPACE_SPAM() {
			set.add(USERSPACE_SPAM);
			return this;
		}

		/** supported by: FR */
		public Builder VANDALISME_JV() {
			set.add(VANDALISME_JV);
			return this;
		}

		/** supported by: EN */
		public Builder VERY_SHORT_NEW_ARTICLE() {
			set.add(VERY_SHORT_NEW_ARTICLE);
			return this;
		}

		/** supported by: META */
		public Builder VERY_SHORT_NEW_PAGE() {
			set.add(VERY_SHORT_NEW_PAGE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder VIEW_IT() {
			set.add(VIEW_IT);
			return this;
		}

		public Builder VISUALEDITOR() {
			set.add(VISUALEDITOR);
			return this;
		}

		public Builder VISUALEDITOR_NEEDCHECK() {
			set.add(VISUALEDITOR_NEEDCHECK);
			return this;
		}

		public Builder VISUALEDITOR_SWITCHED() {
			set.add(VISUALEDITOR_SWITCHED);
			return this;
		}

		public Builder VISUALEDITOR_WIKITEXT() {
			set.add(VISUALEDITOR_WIKITEXT);
			return this;
		}

		/** supported by: FR */
		public Builder VOCABULAIRE_POTENTIELLEMENT_NON_NEUTRE() {
			set.add(VOCABULAIRE_POTENTIELLEMENT_NON_NEUTRE);
			return this;
		}

		/** supported by: EN */
		public Builder WAWB() {
			set.add(WAWB);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder WHITESPACE_BETWEEN_HEADING_LEVEL_AND_TITLE() {
			set.add(WHITESPACE_BETWEEN_HEADING_LEVEL_AND_TITLE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIBASE_PATCHER_V1() {
			set.add(WIKIBASE_PATCHER_V1);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WIKIDATA_FOR_FIREFOX() {
			set.add(WIKIDATA_FOR_FIREFOX);
			return this;
		}

		/** supported by: COMMONS, WIKIDATA */
		public Builder WIKIDATA_FOR_WEB() {
			set.add(WIKIDATA_FOR_WEB);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIDATA_UI() {
			set.add(WIKIDATA_UI);
			return this;
		}

		public Builder WIKIEDITOR() {
			set.add(WIKIEDITOR);
			return this;
		}

		/** supported by: EN */
		public Builder WIKILINKS_REMOVED() {
			set.add(WIKILINKS_REMOVED);
			return this;
		}

		/** supported by: EN, COMMONS, MWORG */
		public Builder WIKILOVE() {
			set.add(WIKILOVE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIMEDIA_COMMONS_APP() {
			set.add(WIKIMEDIA_COMMONS_APP);
			return this;
		}

		/** supported by: FR */
		public Builder WIKIMOOC2017() {
			set.add(WIKIMOOC2017);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKISYNTAX() {
			set.add(WIKISYNTAX);
			return this;
		}

		/** supported by: FR */
		public Builder WMRC() {
			set.add(WMRC);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder WOTD() {
			set.add(WOTD);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder WRONG_GREEK_LETTER() {
			set.add(WRONG_GREEK_LETTER);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WWWYZZERDD() {
			set.add(WWWYZZERDD);
			return this;
		}

		/** supported by: EN_WIKTIONARY */
		public Builder X3() {
			set.add(X3);
			return this;
		}

		/** supported by: FR */
		public Builder _MOTIC_NE() {
			set.add(_MOTIC_NE);
			return this;
		}

		/** supported by: FR */
		public Builder _VALUATION() {
			set.add(_VALUATION);
			return this;
		}
	}
}

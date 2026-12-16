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

/** Names of icons */
@Getter
@RequiredArgsConstructor
public enum QueryCodexiconsNames {
	CDXICONADD("cdxIconAdd", Site.SET_ALL),
	CDXICONALERT("cdxIconAlert", Site.SET_ALL),
	CDXICONALIGNCENTER("cdxIconAlignCenter", Site.SET_ALL),
	CDXICONALIGNLEFT("cdxIconAlignLeft", Site.SET_ALL),
	CDXICONALIGNRIGHT("cdxIconAlignRight", Site.SET_ALL),
	CDXICONAPPEARANCE("cdxIconAppearance", Site.SET_ALL),
	CDXICONARROWDOWN("cdxIconArrowDown", Site.SET_ALL),
	CDXICONARROWNEXT("cdxIconArrowNext", Site.SET_ALL),
	CDXICONARROWPREVIOUS("cdxIconArrowPrevious", Site.SET_ALL),
	CDXICONARROWUP("cdxIconArrowUp", Site.SET_ALL),
	CDXICONARTICLE("cdxIconArticle", Site.SET_ALL),
	CDXICONARTICLEADD("cdxIconArticleAdd", Site.SET_ALL),
	CDXICONARTICLECHECK("cdxIconArticleCheck", Site.SET_ALL),
	CDXICONARTICLEDISAMBIGUATION("cdxIconArticleDisambiguation", Site.SET_ALL),
	CDXICONARTICLENOTFOUND("cdxIconArticleNotFound", Site.SET_ALL),
	CDXICONARTICLEREDIRECT("cdxIconArticleRedirect", Site.SET_ALL),
	CDXICONARTICLESEARCH("cdxIconArticleSearch", Site.SET_ALL),
	CDXICONARTICLES("cdxIconArticles", Site.SET_ALL),
	CDXICONARTICLESSEARCH("cdxIconArticlesSearch", Site.SET_ALL),
	CDXICONASTERISK("cdxIconAsterisk", Site.SET_ALL),
	CDXICONATTACHMENT("cdxIconAttachment", Site.SET_ALL),
	CDXICONBELL("cdxIconBell", Site.SET_ALL),
	CDXICONBELLOUTLINE("cdxIconBellOutline", Site.SET_ALL),
	CDXICONBIGGER("cdxIconBigger", Site.SET_ALL),
	CDXICONBLOCK("cdxIconBlock", Site.SET_ALL),
	CDXICONBLOCKOUTLINE("cdxIconBlockOutline", Site.SET_ALL),
	CDXICONBOLD("cdxIconBold", Site.SET_ALL),
	CDXICONBOOK("cdxIconBook", Site.SET_ALL),
	CDXICONBOOKMARK("cdxIconBookmark", Site.SET_ALL),
	CDXICONBOOKMARKLIST("cdxIconBookmarkList", Site.SET_ALL),
	CDXICONBOOKMARKOUTLINE("cdxIconBookmarkOutline", Site.SET_ALL),
	CDXICONBRIGHT("cdxIconBright", Site.SET_ALL),
	CDXICONBROWSER("cdxIconBrowser", Site.SET_ALL),
	CDXICONCALENDAR("cdxIconCalendar", Site.SET_ALL),
	CDXICONCAMERA("cdxIconCamera", Site.SET_ALL),
	CDXICONCANCEL("cdxIconCancel", Site.SET_ALL),
	CDXICONCHART("cdxIconChart", Site.SET_ALL),
	CDXICONCHARTBAR("cdxIconChartBar", Site.SET_ALL),
	CDXICONCHARTLINE("cdxIconChartLine", Site.SET_ALL),
	CDXICONCHARTPIE("cdxIconChartPie", Site.SET_ALL),
	CDXICONCHARTSCATTER("cdxIconChartScatter", Site.SET_ALL),
	CDXICONCHECK("cdxIconCheck", Site.SET_ALL),
	CDXICONCHECKALL("cdxIconCheckAll", Site.SET_ALL),
	CDXICONCLEAR("cdxIconClear", Site.SET_ALL),
	CDXICONCLOCK("cdxIconClock", Site.SET_ALL),
	CDXICONCLOSE("cdxIconClose", Site.SET_ALL),
	CDXICONCODE("cdxIconCode", Site.SET_ALL),
	CDXICONCOLLAPSE("cdxIconCollapse", Site.SET_ALL),
	CDXICONCONFIGURE("cdxIconConfigure", Site.SET_ALL),
	CDXICONCOPY("cdxIconCopy", Site.SET_ALL),
	CDXICONCUT("cdxIconCut", Site.SET_ALL),
	CDXICONDATABASE("cdxIconDatabase", Site.SET_ALL),
	CDXICONDIE("cdxIconDie", Site.SET_ALL),
	CDXICONDIFFS("cdxIconDiffs", Site.SET_ALL),
	CDXICONDOUBLECHEVRONEND("cdxIconDoubleChevronEnd", Site.SET_ALL),
	CDXICONDOUBLECHEVRONSTART("cdxIconDoubleChevronStart", Site.SET_ALL),
	CDXICONDOWNTRIANGLE("cdxIconDownTriangle", Site.SET_ALL),
	CDXICONDOWNLOAD("cdxIconDownload", Site.SET_ALL),
	CDXICONDRAGGABLE("cdxIconDraggable", Site.SET_ALL),
	CDXICONDRAGGABLEHORIZONTAL("cdxIconDraggableHorizontal", Site.SET_ALL),
	CDXICONDRAGGABLEVERTICAL("cdxIconDraggableVertical", Site.SET_ALL),
	CDXICONDRAGGABLEXY("cdxIconDraggableXY", Site.SET_ALL),
	CDXICONEDIT("cdxIconEdit", Site.SET_ALL),
	CDXICONEDITLOCK("cdxIconEditLock", Site.SET_ALL),
	CDXICONEDITUNDO("cdxIconEditUndo", Site.SET_ALL),
	CDXICONELLIPSIS("cdxIconEllipsis", Site.SET_ALL),
	CDXICONERROR("cdxIconError", Site.SET_ALL),
	CDXICONEXITFULLSCREEN("cdxIconExitFullscreen", Site.SET_ALL),
	CDXICONEXPAND("cdxIconExpand", Site.SET_ALL),
	CDXICONEYE("cdxIconEye", Site.SET_ALL),
	CDXICONEYECLOSED("cdxIconEyeClosed", Site.SET_ALL),
	CDXICONFEEDBACK("cdxIconFeedback", Site.SET_ALL),
	CDXICONFILTER("cdxIconFilter", Site.SET_ALL),
	CDXICONFLAG("cdxIconFlag", Site.SET_ALL),
	CDXICONFOLDERPLACEHOLDER("cdxIconFolderPlaceholder", Site.SET_ALL),
	CDXICONFULLSCREEN("cdxIconFullscreen", Site.SET_ALL),
	CDXICONFUNCTION("cdxIconFunction", Site.SET_ALL),
	CDXICONFUNCTIONARGUMENT("cdxIconFunctionArgument", Site.SET_ALL),
	CDXICONFUNNEL("cdxIconFunnel", Site.SET_ALL),
	CDXICONFUNNELMATCH("cdxIconFunnelMatch", Site.SET_ALL),
	CDXICONGLOBE("cdxIconGlobe", Site.SET_ALL),
	CDXICONHALFBRIGHT("cdxIconHalfBright", Site.SET_ALL),
	CDXICONHALFSTAR("cdxIconHalfStar", Site.SET_ALL),
	CDXICONHAND("cdxIconHand", Site.SET_ALL),
	CDXICONHEART("cdxIconHeart", Site.SET_ALL),
	CDXICONHEARTOUTLINE("cdxIconHeartOutline", Site.SET_ALL),
	CDXICONHELP("cdxIconHelp", Site.SET_ALL),
	CDXICONHELPNOTICE("cdxIconHelpNotice", Site.SET_ALL),
	CDXICONHELPNOTICEFILLED("cdxIconHelpNoticeFilled", Site.SET_ALL),
	CDXICONHIEROGLYPH("cdxIconHieroglyph", Site.SET_ALL),
	CDXICONHIGHLIGHT("cdxIconHighlight", Site.SET_ALL),
	CDXICONHISTORY("cdxIconHistory", Site.SET_ALL),
	CDXICONHOME("cdxIconHome", Site.SET_ALL),
	CDXICONIMAGE("cdxIconImage", Site.SET_ALL),
	CDXICONIMAGEADD("cdxIconImageAdd", Site.SET_ALL),
	CDXICONIMAGEBROKEN("cdxIconImageBroken", Site.SET_ALL),
	CDXICONIMAGEGALLERY("cdxIconImageGallery", Site.SET_ALL),
	CDXICONIMAGELAYOUTBASIC("cdxIconImageLayoutBasic", Site.SET_ALL),
	CDXICONIMAGELAYOUTFRAME("cdxIconImageLayoutFrame", Site.SET_ALL),
	CDXICONIMAGELAYOUTFRAMELESS("cdxIconImageLayoutFrameless", Site.SET_ALL),
	CDXICONIMAGELAYOUTTHUMBNAIL("cdxIconImageLayoutThumbnail", Site.SET_ALL),
	CDXICONIMAGELOCK("cdxIconImageLock", Site.SET_ALL),
	CDXICONINDENT("cdxIconIndent", Site.SET_ALL),
	CDXICONINFO("cdxIconInfo", Site.SET_ALL),
	CDXICONINFOFILLED("cdxIconInfoFilled", Site.SET_ALL),
	CDXICONINSTANCE("cdxIconInstance", Site.SET_ALL),
	CDXICONITALIC("cdxIconItalic", Site.SET_ALL),
	CDXICONJOURNAL("cdxIconJournal", Site.SET_ALL),
	CDXICONKEY("cdxIconKey", Site.SET_ALL),
	CDXICONKEYBOARD("cdxIconKeyboard", Site.SET_ALL),
	CDXICONLABFLASK("cdxIconLabFlask", Site.SET_ALL),
	CDXICONLANGUAGE("cdxIconLanguage", Site.SET_ALL),
	CDXICONLARGERTEXT("cdxIconLargerText", Site.SET_ALL),
	CDXICONLAYOUT("cdxIconLayout", Site.SET_ALL),
	CDXICONLEVELNONE("cdxIconLevelNone", Site.SET_ALL),
	CDXICONLEVELONE("cdxIconLevelOne", Site.SET_ALL),
	CDXICONLEVELTHREE("cdxIconLevelThree", Site.SET_ALL),
	CDXICONLEVELTWO("cdxIconLevelTwo", Site.SET_ALL),
	CDXICONLIGHTBULB("cdxIconLightbulb", Site.SET_ALL),
	CDXICONLIGHTBULBDASHED("cdxIconLightbulbDashed", Site.SET_ALL),
	CDXICONLIGHTBULBOUTLINE("cdxIconLightbulbOutline", Site.SET_ALL),
	CDXICONLINK("cdxIconLink", Site.SET_ALL),
	CDXICONLINKEXTERNAL("cdxIconLinkExternal", Site.SET_ALL),
	CDXICONLINKSECURE("cdxIconLinkSecure", Site.SET_ALL),
	CDXICONLISTBULLET("cdxIconListBullet", Site.SET_ALL),
	CDXICONLISTNUMBERED("cdxIconListNumbered", Site.SET_ALL),
	CDXICONLITERAL("cdxIconLiteral", Site.SET_ALL),
	CDXICONLIVE("cdxIconLive", Site.SET_ALL),
	CDXICONLOCK("cdxIconLock", Site.SET_ALL),
	CDXICONLOGIN("cdxIconLogIn", Site.SET_ALL),
	CDXICONLOGOUT("cdxIconLogOut", Site.SET_ALL),
	CDXICONLOGOCC("cdxIconLogoCC", Site.SET_ALL),
	CDXICONLOGOCODEX("cdxIconLogoCodex", Site.SET_ALL),
	CDXICONLOGOMEDIAWIKI("cdxIconLogoMediaWiki", Site.SET_ALL),
	CDXICONLOGOMETAWIKI("cdxIconLogoMetaWiki", Site.SET_ALL),
	CDXICONLOGOWIKIBOOKS("cdxIconLogoWikibooks", Site.SET_ALL),
	CDXICONLOGOWIKIDATA("cdxIconLogoWikidata", Site.SET_ALL),
	CDXICONLOGOWIKIFUNCTIONS("cdxIconLogoWikifunctions", Site.SET_ALL),
	CDXICONLOGOWIKIMEDIA("cdxIconLogoWikimedia", Site.SET_ALL),
	CDXICONLOGOWIKIMEDIACOMMONS("cdxIconLogoWikimediaCommons", Site.SET_ALL),
	CDXICONLOGOWIKIMEDIADISCOVERY("cdxIconLogoWikimediaDiscovery", Site.SET_ALL),
	CDXICONLOGOWIKINEWS("cdxIconLogoWikinews", Site.SET_ALL),
	CDXICONLOGOWIKIPEDIA("cdxIconLogoWikipedia", Site.SET_ALL),
	CDXICONLOGOWIKIQUOTE("cdxIconLogoWikiquote", Site.SET_ALL),
	CDXICONLOGOWIKISOURCE("cdxIconLogoWikisource", Site.SET_ALL),
	CDXICONLOGOWIKISPECIES("cdxIconLogoWikispecies", Site.SET_ALL),
	CDXICONLOGOWIKIVERSITY("cdxIconLogoWikiversity", Site.SET_ALL),
	CDXICONLOGOWIKIVOYAGE("cdxIconLogoWikivoyage", Site.SET_ALL),
	CDXICONLOGOWIKTIONARY("cdxIconLogoWiktionary", Site.SET_ALL),
	CDXICONMAGICWAND("cdxIconMagicWand", Site.SET_ALL),
	CDXICONMAP("cdxIconMap", Site.SET_ALL),
	CDXICONMAPPIN("cdxIconMapPin", Site.SET_ALL),
	CDXICONMAPPINADD("cdxIconMapPinAdd", Site.SET_ALL),
	CDXICONMAPTRAIL("cdxIconMapTrail", Site.SET_ALL),
	CDXICONMARKUP("cdxIconMarkup", Site.SET_ALL),
	CDXICONMATHEMATICS("cdxIconMathematics", Site.SET_ALL),
	CDXICONMATHEMATICSDISPLAYBLOCK("cdxIconMathematicsDisplayBlock", Site.SET_ALL),
	CDXICONMATHEMATICSDISPLAYDEFAULT("cdxIconMathematicsDisplayDefault", Site.SET_ALL),
	CDXICONMATHEMATICSDISPLAYINLINE("cdxIconMathematicsDisplayInline", Site.SET_ALL),
	CDXICONMENU("cdxIconMenu", Site.SET_ALL),
	CDXICONMERGE("cdxIconMerge", Site.SET_ALL),
	CDXICONMESSAGE("cdxIconMessage", Site.SET_ALL),
	CDXICONMICROPHONE("cdxIconMicrophone", Site.SET_ALL),
	CDXICONMOON("cdxIconMoon", Site.SET_ALL),
	CDXICONMOVE("cdxIconMove", Site.SET_ALL),
	CDXICONMOVEFIRST("cdxIconMoveFirst", Site.SET_ALL),
	CDXICONMOVELAST("cdxIconMoveLast", Site.SET_ALL),
	CDXICONMUSICALSCORE("cdxIconMusicalScore", Site.SET_ALL),
	CDXICONNETWORK("cdxIconNetwork", Site.SET_ALL),
	CDXICONNETWORKOFF("cdxIconNetworkOff", Site.SET_ALL),
	CDXICONNEWWINDOW("cdxIconNewWindow", Site.SET_ALL),
	CDXICONNEWLINE("cdxIconNewline", Site.SET_ALL),
	CDXICONNEWSPAPER("cdxIconNewspaper", Site.SET_ALL),
	CDXICONNEXT("cdxIconNext", Site.SET_ALL),
	CDXICONNOWIKITEXT("cdxIconNoWikitext", Site.SET_ALL),
	CDXICONNOTBRIGHT("cdxIconNotBright", Site.SET_ALL),
	CDXICONNOTICE("cdxIconNotice", Site.SET_ALL),
	CDXICONOCR("cdxIconOcr", Site.SET_ALL),
	CDXICONONGOINGCONVERSATION("cdxIconOngoingConversation", Site.SET_ALL),
	CDXICONOUTDENT("cdxIconOutdent", Site.SET_ALL),
	CDXICONOUTLINE("cdxIconOutline", Site.SET_ALL),
	CDXICONPAGESETTINGS("cdxIconPageSettings", Site.SET_ALL),
	CDXICONPALETTE("cdxIconPalette", Site.SET_ALL),
	CDXICONPASTE("cdxIconPaste", Site.SET_ALL),
	CDXICONPAUSE("cdxIconPause", Site.SET_ALL),
	CDXICONPICTUREINPICTURE("cdxIconPictureInPicture", Site.SET_ALL),
	CDXICONPLAY("cdxIconPlay", Site.SET_ALL),
	CDXICONPOWER("cdxIconPower", Site.SET_ALL),
	CDXICONPREVIOUS("cdxIconPrevious", Site.SET_ALL),
	CDXICONPRINTER("cdxIconPrinter", Site.SET_ALL),
	CDXICONPUSHPIN("cdxIconPushPin", Site.SET_ALL),
	CDXICONPUZZLE("cdxIconPuzzle", Site.SET_ALL),
	CDXICONQRCODE("cdxIconQrCode", Site.SET_ALL),
	CDXICONQUOTES("cdxIconQuotes", Site.SET_ALL),
	CDXICONRECENTCHANGES("cdxIconRecentChanges", Site.SET_ALL),
	CDXICONREDO("cdxIconRedo", Site.SET_ALL),
	CDXICONREFERENCE("cdxIconReference", Site.SET_ALL),
	CDXICONREFERENCEEXISTING("cdxIconReferenceExisting", Site.SET_ALL),
	CDXICONREFERENCES("cdxIconReferences", Site.SET_ALL),
	CDXICONRELOAD("cdxIconReload", Site.SET_ALL),
	CDXICONRESTART("cdxIconRestart", Site.SET_ALL),
	CDXICONRESTORE("cdxIconRestore", Site.SET_ALL),
	CDXICONROBOT("cdxIconRobot", Site.SET_ALL),
	CDXICONROTATE("cdxIconRotate", Site.SET_ALL),
	CDXICONSANDBOX("cdxIconSandbox", Site.SET_ALL),
	CDXICONSEARCH("cdxIconSearch", Site.SET_ALL),
	CDXICONSEARCHCASESENSITIVE("cdxIconSearchCaseSensitive", Site.SET_ALL),
	CDXICONSEARCHDIACRITICS("cdxIconSearchDiacritics", Site.SET_ALL),
	CDXICONSEARCHREGULAREXPRESSION("cdxIconSearchRegularExpression", Site.SET_ALL),
	CDXICONSETTINGS("cdxIconSettings", Site.SET_ALL),
	CDXICONSHARE("cdxIconShare", Site.SET_ALL),
	CDXICONSHAREANDROID("cdxIconShareAndroid", Site.SET_ALL),
	CDXICONSHAREIOS("cdxIconShareIOS", Site.SET_ALL),
	CDXICONSIGNATURE("cdxIconSignature", Site.SET_ALL),
	CDXICONSMALLER("cdxIconSmaller", Site.SET_ALL),
	CDXICONSMALLERTEXT("cdxIconSmallerText", Site.SET_ALL),
	CDXICONSORTVERTICAL("cdxIconSortVertical", Site.SET_ALL),
	CDXICONSPECIALCHARACTER("cdxIconSpecialCharacter", Site.SET_ALL),
	CDXICONSPECIALPAGES("cdxIconSpecialPages", Site.SET_ALL),
	CDXICONSPEECHBUBBLE("cdxIconSpeechBubble", Site.SET_ALL),
	CDXICONSPEECHBUBBLEADD("cdxIconSpeechBubbleAdd", Site.SET_ALL),
	CDXICONSPEECHBUBBLEALERT("cdxIconSpeechBubbleAlert", Site.SET_ALL),
	CDXICONSPEECHBUBBLES("cdxIconSpeechBubbles", Site.SET_ALL),
	CDXICONSTAR("cdxIconStar", Site.SET_ALL),
	CDXICONSTICKER("cdxIconSticker", Site.SET_ALL),
	CDXICONSTOP("cdxIconStop", Site.SET_ALL),
	CDXICONSTRIKETHROUGH("cdxIconStrikethrough", Site.SET_ALL),
	CDXICONSUBSCRIPT("cdxIconSubscript", Site.SET_ALL),
	CDXICONSUBTITLE("cdxIconSubtitle", Site.SET_ALL),
	CDXICONSUBTRACT("cdxIconSubtract", Site.SET_ALL),
	CDXICONSUCCESS("cdxIconSuccess", Site.SET_ALL),
	CDXICONSUGGESTEDINVESTIGATIONS("cdxIconSuggestedInvestigations", Site.SET_ALL),
	CDXICONSUPERSCRIPT("cdxIconSuperscript", Site.SET_ALL),
	CDXICONTABLE("cdxIconTable", Site.SET_ALL),
	CDXICONTABLEADDCOLUMNAFTER("cdxIconTableAddColumnAfter", Site.SET_ALL),
	CDXICONTABLEADDCOLUMNBEFORE("cdxIconTableAddColumnBefore", Site.SET_ALL),
	CDXICONTABLEADDROWAFTER("cdxIconTableAddRowAfter", Site.SET_ALL),
	CDXICONTABLEADDROWBEFORE("cdxIconTableAddRowBefore", Site.SET_ALL),
	CDXICONTABLECAPTION("cdxIconTableCaption", Site.SET_ALL),
	CDXICONTABLEMERGECELLS("cdxIconTableMergeCells", Site.SET_ALL),
	CDXICONTABLEMOVECOLUMNAFTER("cdxIconTableMoveColumnAfter", Site.SET_ALL),
	CDXICONTABLEMOVECOLUMNBEFORE("cdxIconTableMoveColumnBefore", Site.SET_ALL),
	CDXICONTABLEMOVEROWAFTER("cdxIconTableMoveRowAfter", Site.SET_ALL),
	CDXICONTABLEMOVEROWBEFORE("cdxIconTableMoveRowBefore", Site.SET_ALL),
	CDXICONTABS("cdxIconTabs", Site.SET_ALL),
	CDXICONTAG("cdxIconTag", Site.SET_ALL),
	CDXICONTEMPLATEADD("cdxIconTemplateAdd", Site.SET_ALL),
	CDXICONTEXTDIRLTR("cdxIconTextDirLTR", Site.SET_ALL),
	CDXICONTEXTDIRRTL("cdxIconTextDirRTL", Site.SET_ALL),
	CDXICONTEXTFLOW("cdxIconTextFlow", Site.SET_ALL),
	CDXICONTEXTSTYLE("cdxIconTextStyle", Site.SET_ALL),
	CDXICONTEXTSUMMARY("cdxIconTextSummary", Site.SET_ALL),
	CDXICONTHREEDIMENSIONAL("cdxIconThreeDimensional", Site.SET_ALL),
	CDXICONTRASH("cdxIconTrash", Site.SET_ALL),
	CDXICONTRAY("cdxIconTray", Site.SET_ALL),
	CDXICONUNBLOCK("cdxIconUnBlock", Site.SET_ALL),
	CDXICONUNFLAG("cdxIconUnFlag", Site.SET_ALL),
	CDXICONUNLINK("cdxIconUnLink", Site.SET_ALL),
	CDXICONUNLOCK("cdxIconUnLock", Site.SET_ALL),
	CDXICONUNSTAR("cdxIconUnStar", Site.SET_ALL),
	CDXICONUNDERLINE("cdxIconUnderline", Site.SET_ALL),
	CDXICONUNDO("cdxIconUndo", Site.SET_ALL),
	CDXICONUNIVERSALDESIGN("cdxIconUniversalDesign", Site.SET_ALL),
	CDXICONUPTRIANGLE("cdxIconUpTriangle", Site.SET_ALL),
	CDXICONUPDATE("cdxIconUpdate", Site.SET_ALL),
	CDXICONUPLOAD("cdxIconUpload", Site.SET_ALL),
	CDXICONUSERACTIVE("cdxIconUserActive", Site.SET_ALL),
	CDXICONUSERADD("cdxIconUserAdd", Site.SET_ALL),
	CDXICONUSERANONYMOUS("cdxIconUserAnonymous", Site.SET_ALL),
	CDXICONUSERAVATAR("cdxIconUserAvatar", Site.SET_ALL),
	CDXICONUSERAVATAROUTLINE("cdxIconUserAvatarOutline", Site.SET_ALL),
	CDXICONUSERBLOCKED("cdxIconUserBlocked", Site.SET_ALL),
	CDXICONUSERCHAT("cdxIconUserChat", Site.SET_ALL),
	CDXICONUSERCONTRIBUTIONS("cdxIconUserContributions", Site.SET_ALL),
	CDXICONUSERGROUP("cdxIconUserGroup", Site.SET_ALL),
	CDXICONUSERMENTOR("cdxIconUserMentor", Site.SET_ALL),
	CDXICONUSERPAGES("cdxIconUserPages", Site.SET_ALL),
	CDXICONUSERRIGHTS("cdxIconUserRights", Site.SET_ALL),
	CDXICONUSERTALK("cdxIconUserTalk", Site.SET_ALL),
	CDXICONUSERTEMPORARY("cdxIconUserTemporary", Site.SET_ALL),
	CDXICONUSERTEMPORARYLOCATION("cdxIconUserTemporaryLocation", Site.SET_ALL),
	CDXICONVERTICALELLIPSIS("cdxIconVerticalEllipsis", Site.SET_ALL),
	CDXICONVIEWCOMPACT("cdxIconViewCompact", Site.SET_ALL),
	CDXICONVIEWDETAILS("cdxIconViewDetails", Site.SET_ALL),
	CDXICONVISIONSIMULATOR("cdxIconVisionSimulator", Site.SET_ALL),
	CDXICONVOLUMEDOWN("cdxIconVolumeDown", Site.SET_ALL),
	CDXICONVOLUMEOFF("cdxIconVolumeOff", Site.SET_ALL),
	CDXICONVOLUMEUP("cdxIconVolumeUp", Site.SET_ALL),
	CDXICONWATCHLIST("cdxIconWatchlist", Site.SET_ALL),
	CDXICONWIKITEXT("cdxIconWikitext", Site.SET_ALL),
	CDXICONWINDOW("cdxIconWindow", Site.SET_ALL),
	CDXICONZOOMIN("cdxIconZoomIn", Site.SET_ALL),
	CDXICONZOOMOUT("cdxIconZoomOut", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCodexiconsNames> set = EnumSet.noneOf(QueryCodexiconsNames.class);

		public QueryCodexiconsNames[] build() {
			return set.toArray(QueryCodexiconsNames[]::new);
		}

		public Builder CDXICONADD() {
			set.add(CDXICONADD);
			return this;
		}

		public Builder CDXICONALERT() {
			set.add(CDXICONALERT);
			return this;
		}

		public Builder CDXICONALIGNCENTER() {
			set.add(CDXICONALIGNCENTER);
			return this;
		}

		public Builder CDXICONALIGNLEFT() {
			set.add(CDXICONALIGNLEFT);
			return this;
		}

		public Builder CDXICONALIGNRIGHT() {
			set.add(CDXICONALIGNRIGHT);
			return this;
		}

		public Builder CDXICONAPPEARANCE() {
			set.add(CDXICONAPPEARANCE);
			return this;
		}

		public Builder CDXICONARROWDOWN() {
			set.add(CDXICONARROWDOWN);
			return this;
		}

		public Builder CDXICONARROWNEXT() {
			set.add(CDXICONARROWNEXT);
			return this;
		}

		public Builder CDXICONARROWPREVIOUS() {
			set.add(CDXICONARROWPREVIOUS);
			return this;
		}

		public Builder CDXICONARROWUP() {
			set.add(CDXICONARROWUP);
			return this;
		}

		public Builder CDXICONARTICLE() {
			set.add(CDXICONARTICLE);
			return this;
		}

		public Builder CDXICONARTICLEADD() {
			set.add(CDXICONARTICLEADD);
			return this;
		}

		public Builder CDXICONARTICLECHECK() {
			set.add(CDXICONARTICLECHECK);
			return this;
		}

		public Builder CDXICONARTICLEDISAMBIGUATION() {
			set.add(CDXICONARTICLEDISAMBIGUATION);
			return this;
		}

		public Builder CDXICONARTICLENOTFOUND() {
			set.add(CDXICONARTICLENOTFOUND);
			return this;
		}

		public Builder CDXICONARTICLEREDIRECT() {
			set.add(CDXICONARTICLEREDIRECT);
			return this;
		}

		public Builder CDXICONARTICLESEARCH() {
			set.add(CDXICONARTICLESEARCH);
			return this;
		}

		public Builder CDXICONARTICLES() {
			set.add(CDXICONARTICLES);
			return this;
		}

		public Builder CDXICONARTICLESSEARCH() {
			set.add(CDXICONARTICLESSEARCH);
			return this;
		}

		public Builder CDXICONASTERISK() {
			set.add(CDXICONASTERISK);
			return this;
		}

		public Builder CDXICONATTACHMENT() {
			set.add(CDXICONATTACHMENT);
			return this;
		}

		public Builder CDXICONBELL() {
			set.add(CDXICONBELL);
			return this;
		}

		public Builder CDXICONBELLOUTLINE() {
			set.add(CDXICONBELLOUTLINE);
			return this;
		}

		public Builder CDXICONBIGGER() {
			set.add(CDXICONBIGGER);
			return this;
		}

		public Builder CDXICONBLOCK() {
			set.add(CDXICONBLOCK);
			return this;
		}

		public Builder CDXICONBLOCKOUTLINE() {
			set.add(CDXICONBLOCKOUTLINE);
			return this;
		}

		public Builder CDXICONBOLD() {
			set.add(CDXICONBOLD);
			return this;
		}

		public Builder CDXICONBOOK() {
			set.add(CDXICONBOOK);
			return this;
		}

		public Builder CDXICONBOOKMARK() {
			set.add(CDXICONBOOKMARK);
			return this;
		}

		public Builder CDXICONBOOKMARKLIST() {
			set.add(CDXICONBOOKMARKLIST);
			return this;
		}

		public Builder CDXICONBOOKMARKOUTLINE() {
			set.add(CDXICONBOOKMARKOUTLINE);
			return this;
		}

		public Builder CDXICONBRIGHT() {
			set.add(CDXICONBRIGHT);
			return this;
		}

		public Builder CDXICONBROWSER() {
			set.add(CDXICONBROWSER);
			return this;
		}

		public Builder CDXICONCALENDAR() {
			set.add(CDXICONCALENDAR);
			return this;
		}

		public Builder CDXICONCAMERA() {
			set.add(CDXICONCAMERA);
			return this;
		}

		public Builder CDXICONCANCEL() {
			set.add(CDXICONCANCEL);
			return this;
		}

		public Builder CDXICONCHART() {
			set.add(CDXICONCHART);
			return this;
		}

		public Builder CDXICONCHARTBAR() {
			set.add(CDXICONCHARTBAR);
			return this;
		}

		public Builder CDXICONCHARTLINE() {
			set.add(CDXICONCHARTLINE);
			return this;
		}

		public Builder CDXICONCHARTPIE() {
			set.add(CDXICONCHARTPIE);
			return this;
		}

		public Builder CDXICONCHARTSCATTER() {
			set.add(CDXICONCHARTSCATTER);
			return this;
		}

		public Builder CDXICONCHECK() {
			set.add(CDXICONCHECK);
			return this;
		}

		public Builder CDXICONCHECKALL() {
			set.add(CDXICONCHECKALL);
			return this;
		}

		public Builder CDXICONCLEAR() {
			set.add(CDXICONCLEAR);
			return this;
		}

		public Builder CDXICONCLOCK() {
			set.add(CDXICONCLOCK);
			return this;
		}

		public Builder CDXICONCLOSE() {
			set.add(CDXICONCLOSE);
			return this;
		}

		public Builder CDXICONCODE() {
			set.add(CDXICONCODE);
			return this;
		}

		public Builder CDXICONCOLLAPSE() {
			set.add(CDXICONCOLLAPSE);
			return this;
		}

		public Builder CDXICONCONFIGURE() {
			set.add(CDXICONCONFIGURE);
			return this;
		}

		public Builder CDXICONCOPY() {
			set.add(CDXICONCOPY);
			return this;
		}

		public Builder CDXICONCUT() {
			set.add(CDXICONCUT);
			return this;
		}

		public Builder CDXICONDATABASE() {
			set.add(CDXICONDATABASE);
			return this;
		}

		public Builder CDXICONDIE() {
			set.add(CDXICONDIE);
			return this;
		}

		public Builder CDXICONDIFFS() {
			set.add(CDXICONDIFFS);
			return this;
		}

		public Builder CDXICONDOUBLECHEVRONEND() {
			set.add(CDXICONDOUBLECHEVRONEND);
			return this;
		}

		public Builder CDXICONDOUBLECHEVRONSTART() {
			set.add(CDXICONDOUBLECHEVRONSTART);
			return this;
		}

		public Builder CDXICONDOWNTRIANGLE() {
			set.add(CDXICONDOWNTRIANGLE);
			return this;
		}

		public Builder CDXICONDOWNLOAD() {
			set.add(CDXICONDOWNLOAD);
			return this;
		}

		public Builder CDXICONDRAGGABLE() {
			set.add(CDXICONDRAGGABLE);
			return this;
		}

		public Builder CDXICONDRAGGABLEHORIZONTAL() {
			set.add(CDXICONDRAGGABLEHORIZONTAL);
			return this;
		}

		public Builder CDXICONDRAGGABLEVERTICAL() {
			set.add(CDXICONDRAGGABLEVERTICAL);
			return this;
		}

		public Builder CDXICONDRAGGABLEXY() {
			set.add(CDXICONDRAGGABLEXY);
			return this;
		}

		public Builder CDXICONEDIT() {
			set.add(CDXICONEDIT);
			return this;
		}

		public Builder CDXICONEDITLOCK() {
			set.add(CDXICONEDITLOCK);
			return this;
		}

		public Builder CDXICONEDITUNDO() {
			set.add(CDXICONEDITUNDO);
			return this;
		}

		public Builder CDXICONELLIPSIS() {
			set.add(CDXICONELLIPSIS);
			return this;
		}

		public Builder CDXICONERROR() {
			set.add(CDXICONERROR);
			return this;
		}

		public Builder CDXICONEXITFULLSCREEN() {
			set.add(CDXICONEXITFULLSCREEN);
			return this;
		}

		public Builder CDXICONEXPAND() {
			set.add(CDXICONEXPAND);
			return this;
		}

		public Builder CDXICONEYE() {
			set.add(CDXICONEYE);
			return this;
		}

		public Builder CDXICONEYECLOSED() {
			set.add(CDXICONEYECLOSED);
			return this;
		}

		public Builder CDXICONFEEDBACK() {
			set.add(CDXICONFEEDBACK);
			return this;
		}

		public Builder CDXICONFILTER() {
			set.add(CDXICONFILTER);
			return this;
		}

		public Builder CDXICONFLAG() {
			set.add(CDXICONFLAG);
			return this;
		}

		public Builder CDXICONFOLDERPLACEHOLDER() {
			set.add(CDXICONFOLDERPLACEHOLDER);
			return this;
		}

		public Builder CDXICONFULLSCREEN() {
			set.add(CDXICONFULLSCREEN);
			return this;
		}

		public Builder CDXICONFUNCTION() {
			set.add(CDXICONFUNCTION);
			return this;
		}

		public Builder CDXICONFUNCTIONARGUMENT() {
			set.add(CDXICONFUNCTIONARGUMENT);
			return this;
		}

		public Builder CDXICONFUNNEL() {
			set.add(CDXICONFUNNEL);
			return this;
		}

		public Builder CDXICONFUNNELMATCH() {
			set.add(CDXICONFUNNELMATCH);
			return this;
		}

		public Builder CDXICONGLOBE() {
			set.add(CDXICONGLOBE);
			return this;
		}

		public Builder CDXICONHALFBRIGHT() {
			set.add(CDXICONHALFBRIGHT);
			return this;
		}

		public Builder CDXICONHALFSTAR() {
			set.add(CDXICONHALFSTAR);
			return this;
		}

		public Builder CDXICONHAND() {
			set.add(CDXICONHAND);
			return this;
		}

		public Builder CDXICONHEART() {
			set.add(CDXICONHEART);
			return this;
		}

		public Builder CDXICONHEARTOUTLINE() {
			set.add(CDXICONHEARTOUTLINE);
			return this;
		}

		public Builder CDXICONHELP() {
			set.add(CDXICONHELP);
			return this;
		}

		public Builder CDXICONHELPNOTICE() {
			set.add(CDXICONHELPNOTICE);
			return this;
		}

		public Builder CDXICONHELPNOTICEFILLED() {
			set.add(CDXICONHELPNOTICEFILLED);
			return this;
		}

		public Builder CDXICONHIEROGLYPH() {
			set.add(CDXICONHIEROGLYPH);
			return this;
		}

		public Builder CDXICONHIGHLIGHT() {
			set.add(CDXICONHIGHLIGHT);
			return this;
		}

		public Builder CDXICONHISTORY() {
			set.add(CDXICONHISTORY);
			return this;
		}

		public Builder CDXICONHOME() {
			set.add(CDXICONHOME);
			return this;
		}

		public Builder CDXICONIMAGE() {
			set.add(CDXICONIMAGE);
			return this;
		}

		public Builder CDXICONIMAGEADD() {
			set.add(CDXICONIMAGEADD);
			return this;
		}

		public Builder CDXICONIMAGEBROKEN() {
			set.add(CDXICONIMAGEBROKEN);
			return this;
		}

		public Builder CDXICONIMAGEGALLERY() {
			set.add(CDXICONIMAGEGALLERY);
			return this;
		}

		public Builder CDXICONIMAGELAYOUTBASIC() {
			set.add(CDXICONIMAGELAYOUTBASIC);
			return this;
		}

		public Builder CDXICONIMAGELAYOUTFRAME() {
			set.add(CDXICONIMAGELAYOUTFRAME);
			return this;
		}

		public Builder CDXICONIMAGELAYOUTFRAMELESS() {
			set.add(CDXICONIMAGELAYOUTFRAMELESS);
			return this;
		}

		public Builder CDXICONIMAGELAYOUTTHUMBNAIL() {
			set.add(CDXICONIMAGELAYOUTTHUMBNAIL);
			return this;
		}

		public Builder CDXICONIMAGELOCK() {
			set.add(CDXICONIMAGELOCK);
			return this;
		}

		public Builder CDXICONINDENT() {
			set.add(CDXICONINDENT);
			return this;
		}

		public Builder CDXICONINFO() {
			set.add(CDXICONINFO);
			return this;
		}

		public Builder CDXICONINFOFILLED() {
			set.add(CDXICONINFOFILLED);
			return this;
		}

		public Builder CDXICONINSTANCE() {
			set.add(CDXICONINSTANCE);
			return this;
		}

		public Builder CDXICONITALIC() {
			set.add(CDXICONITALIC);
			return this;
		}

		public Builder CDXICONJOURNAL() {
			set.add(CDXICONJOURNAL);
			return this;
		}

		public Builder CDXICONKEY() {
			set.add(CDXICONKEY);
			return this;
		}

		public Builder CDXICONKEYBOARD() {
			set.add(CDXICONKEYBOARD);
			return this;
		}

		public Builder CDXICONLABFLASK() {
			set.add(CDXICONLABFLASK);
			return this;
		}

		public Builder CDXICONLANGUAGE() {
			set.add(CDXICONLANGUAGE);
			return this;
		}

		public Builder CDXICONLARGERTEXT() {
			set.add(CDXICONLARGERTEXT);
			return this;
		}

		public Builder CDXICONLAYOUT() {
			set.add(CDXICONLAYOUT);
			return this;
		}

		public Builder CDXICONLEVELNONE() {
			set.add(CDXICONLEVELNONE);
			return this;
		}

		public Builder CDXICONLEVELONE() {
			set.add(CDXICONLEVELONE);
			return this;
		}

		public Builder CDXICONLEVELTHREE() {
			set.add(CDXICONLEVELTHREE);
			return this;
		}

		public Builder CDXICONLEVELTWO() {
			set.add(CDXICONLEVELTWO);
			return this;
		}

		public Builder CDXICONLIGHTBULB() {
			set.add(CDXICONLIGHTBULB);
			return this;
		}

		public Builder CDXICONLIGHTBULBDASHED() {
			set.add(CDXICONLIGHTBULBDASHED);
			return this;
		}

		public Builder CDXICONLIGHTBULBOUTLINE() {
			set.add(CDXICONLIGHTBULBOUTLINE);
			return this;
		}

		public Builder CDXICONLINK() {
			set.add(CDXICONLINK);
			return this;
		}

		public Builder CDXICONLINKEXTERNAL() {
			set.add(CDXICONLINKEXTERNAL);
			return this;
		}

		public Builder CDXICONLINKSECURE() {
			set.add(CDXICONLINKSECURE);
			return this;
		}

		public Builder CDXICONLISTBULLET() {
			set.add(CDXICONLISTBULLET);
			return this;
		}

		public Builder CDXICONLISTNUMBERED() {
			set.add(CDXICONLISTNUMBERED);
			return this;
		}

		public Builder CDXICONLITERAL() {
			set.add(CDXICONLITERAL);
			return this;
		}

		public Builder CDXICONLIVE() {
			set.add(CDXICONLIVE);
			return this;
		}

		public Builder CDXICONLOCK() {
			set.add(CDXICONLOCK);
			return this;
		}

		public Builder CDXICONLOGIN() {
			set.add(CDXICONLOGIN);
			return this;
		}

		public Builder CDXICONLOGOUT() {
			set.add(CDXICONLOGOUT);
			return this;
		}

		public Builder CDXICONLOGOCC() {
			set.add(CDXICONLOGOCC);
			return this;
		}

		public Builder CDXICONLOGOCODEX() {
			set.add(CDXICONLOGOCODEX);
			return this;
		}

		public Builder CDXICONLOGOMEDIAWIKI() {
			set.add(CDXICONLOGOMEDIAWIKI);
			return this;
		}

		public Builder CDXICONLOGOMETAWIKI() {
			set.add(CDXICONLOGOMETAWIKI);
			return this;
		}

		public Builder CDXICONLOGOWIKIBOOKS() {
			set.add(CDXICONLOGOWIKIBOOKS);
			return this;
		}

		public Builder CDXICONLOGOWIKIDATA() {
			set.add(CDXICONLOGOWIKIDATA);
			return this;
		}

		public Builder CDXICONLOGOWIKIFUNCTIONS() {
			set.add(CDXICONLOGOWIKIFUNCTIONS);
			return this;
		}

		public Builder CDXICONLOGOWIKIMEDIA() {
			set.add(CDXICONLOGOWIKIMEDIA);
			return this;
		}

		public Builder CDXICONLOGOWIKIMEDIACOMMONS() {
			set.add(CDXICONLOGOWIKIMEDIACOMMONS);
			return this;
		}

		public Builder CDXICONLOGOWIKIMEDIADISCOVERY() {
			set.add(CDXICONLOGOWIKIMEDIADISCOVERY);
			return this;
		}

		public Builder CDXICONLOGOWIKINEWS() {
			set.add(CDXICONLOGOWIKINEWS);
			return this;
		}

		public Builder CDXICONLOGOWIKIPEDIA() {
			set.add(CDXICONLOGOWIKIPEDIA);
			return this;
		}

		public Builder CDXICONLOGOWIKIQUOTE() {
			set.add(CDXICONLOGOWIKIQUOTE);
			return this;
		}

		public Builder CDXICONLOGOWIKISOURCE() {
			set.add(CDXICONLOGOWIKISOURCE);
			return this;
		}

		public Builder CDXICONLOGOWIKISPECIES() {
			set.add(CDXICONLOGOWIKISPECIES);
			return this;
		}

		public Builder CDXICONLOGOWIKIVERSITY() {
			set.add(CDXICONLOGOWIKIVERSITY);
			return this;
		}

		public Builder CDXICONLOGOWIKIVOYAGE() {
			set.add(CDXICONLOGOWIKIVOYAGE);
			return this;
		}

		public Builder CDXICONLOGOWIKTIONARY() {
			set.add(CDXICONLOGOWIKTIONARY);
			return this;
		}

		public Builder CDXICONMAGICWAND() {
			set.add(CDXICONMAGICWAND);
			return this;
		}

		public Builder CDXICONMAP() {
			set.add(CDXICONMAP);
			return this;
		}

		public Builder CDXICONMAPPIN() {
			set.add(CDXICONMAPPIN);
			return this;
		}

		public Builder CDXICONMAPPINADD() {
			set.add(CDXICONMAPPINADD);
			return this;
		}

		public Builder CDXICONMAPTRAIL() {
			set.add(CDXICONMAPTRAIL);
			return this;
		}

		public Builder CDXICONMARKUP() {
			set.add(CDXICONMARKUP);
			return this;
		}

		public Builder CDXICONMATHEMATICS() {
			set.add(CDXICONMATHEMATICS);
			return this;
		}

		public Builder CDXICONMATHEMATICSDISPLAYBLOCK() {
			set.add(CDXICONMATHEMATICSDISPLAYBLOCK);
			return this;
		}

		public Builder CDXICONMATHEMATICSDISPLAYDEFAULT() {
			set.add(CDXICONMATHEMATICSDISPLAYDEFAULT);
			return this;
		}

		public Builder CDXICONMATHEMATICSDISPLAYINLINE() {
			set.add(CDXICONMATHEMATICSDISPLAYINLINE);
			return this;
		}

		public Builder CDXICONMENU() {
			set.add(CDXICONMENU);
			return this;
		}

		public Builder CDXICONMERGE() {
			set.add(CDXICONMERGE);
			return this;
		}

		public Builder CDXICONMESSAGE() {
			set.add(CDXICONMESSAGE);
			return this;
		}

		public Builder CDXICONMICROPHONE() {
			set.add(CDXICONMICROPHONE);
			return this;
		}

		public Builder CDXICONMOON() {
			set.add(CDXICONMOON);
			return this;
		}

		public Builder CDXICONMOVE() {
			set.add(CDXICONMOVE);
			return this;
		}

		public Builder CDXICONMOVEFIRST() {
			set.add(CDXICONMOVEFIRST);
			return this;
		}

		public Builder CDXICONMOVELAST() {
			set.add(CDXICONMOVELAST);
			return this;
		}

		public Builder CDXICONMUSICALSCORE() {
			set.add(CDXICONMUSICALSCORE);
			return this;
		}

		public Builder CDXICONNETWORK() {
			set.add(CDXICONNETWORK);
			return this;
		}

		public Builder CDXICONNETWORKOFF() {
			set.add(CDXICONNETWORKOFF);
			return this;
		}

		public Builder CDXICONNEWWINDOW() {
			set.add(CDXICONNEWWINDOW);
			return this;
		}

		public Builder CDXICONNEWLINE() {
			set.add(CDXICONNEWLINE);
			return this;
		}

		public Builder CDXICONNEWSPAPER() {
			set.add(CDXICONNEWSPAPER);
			return this;
		}

		public Builder CDXICONNEXT() {
			set.add(CDXICONNEXT);
			return this;
		}

		public Builder CDXICONNOWIKITEXT() {
			set.add(CDXICONNOWIKITEXT);
			return this;
		}

		public Builder CDXICONNOTBRIGHT() {
			set.add(CDXICONNOTBRIGHT);
			return this;
		}

		public Builder CDXICONNOTICE() {
			set.add(CDXICONNOTICE);
			return this;
		}

		public Builder CDXICONOCR() {
			set.add(CDXICONOCR);
			return this;
		}

		public Builder CDXICONONGOINGCONVERSATION() {
			set.add(CDXICONONGOINGCONVERSATION);
			return this;
		}

		public Builder CDXICONOUTDENT() {
			set.add(CDXICONOUTDENT);
			return this;
		}

		public Builder CDXICONOUTLINE() {
			set.add(CDXICONOUTLINE);
			return this;
		}

		public Builder CDXICONPAGESETTINGS() {
			set.add(CDXICONPAGESETTINGS);
			return this;
		}

		public Builder CDXICONPALETTE() {
			set.add(CDXICONPALETTE);
			return this;
		}

		public Builder CDXICONPASTE() {
			set.add(CDXICONPASTE);
			return this;
		}

		public Builder CDXICONPAUSE() {
			set.add(CDXICONPAUSE);
			return this;
		}

		public Builder CDXICONPICTUREINPICTURE() {
			set.add(CDXICONPICTUREINPICTURE);
			return this;
		}

		public Builder CDXICONPLAY() {
			set.add(CDXICONPLAY);
			return this;
		}

		public Builder CDXICONPOWER() {
			set.add(CDXICONPOWER);
			return this;
		}

		public Builder CDXICONPREVIOUS() {
			set.add(CDXICONPREVIOUS);
			return this;
		}

		public Builder CDXICONPRINTER() {
			set.add(CDXICONPRINTER);
			return this;
		}

		public Builder CDXICONPUSHPIN() {
			set.add(CDXICONPUSHPIN);
			return this;
		}

		public Builder CDXICONPUZZLE() {
			set.add(CDXICONPUZZLE);
			return this;
		}

		public Builder CDXICONQRCODE() {
			set.add(CDXICONQRCODE);
			return this;
		}

		public Builder CDXICONQUOTES() {
			set.add(CDXICONQUOTES);
			return this;
		}

		public Builder CDXICONRECENTCHANGES() {
			set.add(CDXICONRECENTCHANGES);
			return this;
		}

		public Builder CDXICONREDO() {
			set.add(CDXICONREDO);
			return this;
		}

		public Builder CDXICONREFERENCE() {
			set.add(CDXICONREFERENCE);
			return this;
		}

		public Builder CDXICONREFERENCEEXISTING() {
			set.add(CDXICONREFERENCEEXISTING);
			return this;
		}

		public Builder CDXICONREFERENCES() {
			set.add(CDXICONREFERENCES);
			return this;
		}

		public Builder CDXICONRELOAD() {
			set.add(CDXICONRELOAD);
			return this;
		}

		public Builder CDXICONRESTART() {
			set.add(CDXICONRESTART);
			return this;
		}

		public Builder CDXICONRESTORE() {
			set.add(CDXICONRESTORE);
			return this;
		}

		public Builder CDXICONROBOT() {
			set.add(CDXICONROBOT);
			return this;
		}

		public Builder CDXICONROTATE() {
			set.add(CDXICONROTATE);
			return this;
		}

		public Builder CDXICONSANDBOX() {
			set.add(CDXICONSANDBOX);
			return this;
		}

		public Builder CDXICONSEARCH() {
			set.add(CDXICONSEARCH);
			return this;
		}

		public Builder CDXICONSEARCHCASESENSITIVE() {
			set.add(CDXICONSEARCHCASESENSITIVE);
			return this;
		}

		public Builder CDXICONSEARCHDIACRITICS() {
			set.add(CDXICONSEARCHDIACRITICS);
			return this;
		}

		public Builder CDXICONSEARCHREGULAREXPRESSION() {
			set.add(CDXICONSEARCHREGULAREXPRESSION);
			return this;
		}

		public Builder CDXICONSETTINGS() {
			set.add(CDXICONSETTINGS);
			return this;
		}

		public Builder CDXICONSHARE() {
			set.add(CDXICONSHARE);
			return this;
		}

		public Builder CDXICONSHAREANDROID() {
			set.add(CDXICONSHAREANDROID);
			return this;
		}

		public Builder CDXICONSHAREIOS() {
			set.add(CDXICONSHAREIOS);
			return this;
		}

		public Builder CDXICONSIGNATURE() {
			set.add(CDXICONSIGNATURE);
			return this;
		}

		public Builder CDXICONSMALLER() {
			set.add(CDXICONSMALLER);
			return this;
		}

		public Builder CDXICONSMALLERTEXT() {
			set.add(CDXICONSMALLERTEXT);
			return this;
		}

		public Builder CDXICONSORTVERTICAL() {
			set.add(CDXICONSORTVERTICAL);
			return this;
		}

		public Builder CDXICONSPECIALCHARACTER() {
			set.add(CDXICONSPECIALCHARACTER);
			return this;
		}

		public Builder CDXICONSPECIALPAGES() {
			set.add(CDXICONSPECIALPAGES);
			return this;
		}

		public Builder CDXICONSPEECHBUBBLE() {
			set.add(CDXICONSPEECHBUBBLE);
			return this;
		}

		public Builder CDXICONSPEECHBUBBLEADD() {
			set.add(CDXICONSPEECHBUBBLEADD);
			return this;
		}

		public Builder CDXICONSPEECHBUBBLEALERT() {
			set.add(CDXICONSPEECHBUBBLEALERT);
			return this;
		}

		public Builder CDXICONSPEECHBUBBLES() {
			set.add(CDXICONSPEECHBUBBLES);
			return this;
		}

		public Builder CDXICONSTAR() {
			set.add(CDXICONSTAR);
			return this;
		}

		public Builder CDXICONSTICKER() {
			set.add(CDXICONSTICKER);
			return this;
		}

		public Builder CDXICONSTOP() {
			set.add(CDXICONSTOP);
			return this;
		}

		public Builder CDXICONSTRIKETHROUGH() {
			set.add(CDXICONSTRIKETHROUGH);
			return this;
		}

		public Builder CDXICONSUBSCRIPT() {
			set.add(CDXICONSUBSCRIPT);
			return this;
		}

		public Builder CDXICONSUBTITLE() {
			set.add(CDXICONSUBTITLE);
			return this;
		}

		public Builder CDXICONSUBTRACT() {
			set.add(CDXICONSUBTRACT);
			return this;
		}

		public Builder CDXICONSUCCESS() {
			set.add(CDXICONSUCCESS);
			return this;
		}

		public Builder CDXICONSUGGESTEDINVESTIGATIONS() {
			set.add(CDXICONSUGGESTEDINVESTIGATIONS);
			return this;
		}

		public Builder CDXICONSUPERSCRIPT() {
			set.add(CDXICONSUPERSCRIPT);
			return this;
		}

		public Builder CDXICONTABLE() {
			set.add(CDXICONTABLE);
			return this;
		}

		public Builder CDXICONTABLEADDCOLUMNAFTER() {
			set.add(CDXICONTABLEADDCOLUMNAFTER);
			return this;
		}

		public Builder CDXICONTABLEADDCOLUMNBEFORE() {
			set.add(CDXICONTABLEADDCOLUMNBEFORE);
			return this;
		}

		public Builder CDXICONTABLEADDROWAFTER() {
			set.add(CDXICONTABLEADDROWAFTER);
			return this;
		}

		public Builder CDXICONTABLEADDROWBEFORE() {
			set.add(CDXICONTABLEADDROWBEFORE);
			return this;
		}

		public Builder CDXICONTABLECAPTION() {
			set.add(CDXICONTABLECAPTION);
			return this;
		}

		public Builder CDXICONTABLEMERGECELLS() {
			set.add(CDXICONTABLEMERGECELLS);
			return this;
		}

		public Builder CDXICONTABLEMOVECOLUMNAFTER() {
			set.add(CDXICONTABLEMOVECOLUMNAFTER);
			return this;
		}

		public Builder CDXICONTABLEMOVECOLUMNBEFORE() {
			set.add(CDXICONTABLEMOVECOLUMNBEFORE);
			return this;
		}

		public Builder CDXICONTABLEMOVEROWAFTER() {
			set.add(CDXICONTABLEMOVEROWAFTER);
			return this;
		}

		public Builder CDXICONTABLEMOVEROWBEFORE() {
			set.add(CDXICONTABLEMOVEROWBEFORE);
			return this;
		}

		public Builder CDXICONTABS() {
			set.add(CDXICONTABS);
			return this;
		}

		public Builder CDXICONTAG() {
			set.add(CDXICONTAG);
			return this;
		}

		public Builder CDXICONTEMPLATEADD() {
			set.add(CDXICONTEMPLATEADD);
			return this;
		}

		public Builder CDXICONTEXTDIRLTR() {
			set.add(CDXICONTEXTDIRLTR);
			return this;
		}

		public Builder CDXICONTEXTDIRRTL() {
			set.add(CDXICONTEXTDIRRTL);
			return this;
		}

		public Builder CDXICONTEXTFLOW() {
			set.add(CDXICONTEXTFLOW);
			return this;
		}

		public Builder CDXICONTEXTSTYLE() {
			set.add(CDXICONTEXTSTYLE);
			return this;
		}

		public Builder CDXICONTEXTSUMMARY() {
			set.add(CDXICONTEXTSUMMARY);
			return this;
		}

		public Builder CDXICONTHREEDIMENSIONAL() {
			set.add(CDXICONTHREEDIMENSIONAL);
			return this;
		}

		public Builder CDXICONTRASH() {
			set.add(CDXICONTRASH);
			return this;
		}

		public Builder CDXICONTRAY() {
			set.add(CDXICONTRAY);
			return this;
		}

		public Builder CDXICONUNBLOCK() {
			set.add(CDXICONUNBLOCK);
			return this;
		}

		public Builder CDXICONUNFLAG() {
			set.add(CDXICONUNFLAG);
			return this;
		}

		public Builder CDXICONUNLINK() {
			set.add(CDXICONUNLINK);
			return this;
		}

		public Builder CDXICONUNLOCK() {
			set.add(CDXICONUNLOCK);
			return this;
		}

		public Builder CDXICONUNSTAR() {
			set.add(CDXICONUNSTAR);
			return this;
		}

		public Builder CDXICONUNDERLINE() {
			set.add(CDXICONUNDERLINE);
			return this;
		}

		public Builder CDXICONUNDO() {
			set.add(CDXICONUNDO);
			return this;
		}

		public Builder CDXICONUNIVERSALDESIGN() {
			set.add(CDXICONUNIVERSALDESIGN);
			return this;
		}

		public Builder CDXICONUPTRIANGLE() {
			set.add(CDXICONUPTRIANGLE);
			return this;
		}

		public Builder CDXICONUPDATE() {
			set.add(CDXICONUPDATE);
			return this;
		}

		public Builder CDXICONUPLOAD() {
			set.add(CDXICONUPLOAD);
			return this;
		}

		public Builder CDXICONUSERACTIVE() {
			set.add(CDXICONUSERACTIVE);
			return this;
		}

		public Builder CDXICONUSERADD() {
			set.add(CDXICONUSERADD);
			return this;
		}

		public Builder CDXICONUSERANONYMOUS() {
			set.add(CDXICONUSERANONYMOUS);
			return this;
		}

		public Builder CDXICONUSERAVATAR() {
			set.add(CDXICONUSERAVATAR);
			return this;
		}

		public Builder CDXICONUSERAVATAROUTLINE() {
			set.add(CDXICONUSERAVATAROUTLINE);
			return this;
		}

		public Builder CDXICONUSERBLOCKED() {
			set.add(CDXICONUSERBLOCKED);
			return this;
		}

		public Builder CDXICONUSERCHAT() {
			set.add(CDXICONUSERCHAT);
			return this;
		}

		public Builder CDXICONUSERCONTRIBUTIONS() {
			set.add(CDXICONUSERCONTRIBUTIONS);
			return this;
		}

		public Builder CDXICONUSERGROUP() {
			set.add(CDXICONUSERGROUP);
			return this;
		}

		public Builder CDXICONUSERMENTOR() {
			set.add(CDXICONUSERMENTOR);
			return this;
		}

		public Builder CDXICONUSERPAGES() {
			set.add(CDXICONUSERPAGES);
			return this;
		}

		public Builder CDXICONUSERRIGHTS() {
			set.add(CDXICONUSERRIGHTS);
			return this;
		}

		public Builder CDXICONUSERTALK() {
			set.add(CDXICONUSERTALK);
			return this;
		}

		public Builder CDXICONUSERTEMPORARY() {
			set.add(CDXICONUSERTEMPORARY);
			return this;
		}

		public Builder CDXICONUSERTEMPORARYLOCATION() {
			set.add(CDXICONUSERTEMPORARYLOCATION);
			return this;
		}

		public Builder CDXICONVERTICALELLIPSIS() {
			set.add(CDXICONVERTICALELLIPSIS);
			return this;
		}

		public Builder CDXICONVIEWCOMPACT() {
			set.add(CDXICONVIEWCOMPACT);
			return this;
		}

		public Builder CDXICONVIEWDETAILS() {
			set.add(CDXICONVIEWDETAILS);
			return this;
		}

		public Builder CDXICONVISIONSIMULATOR() {
			set.add(CDXICONVISIONSIMULATOR);
			return this;
		}

		public Builder CDXICONVOLUMEDOWN() {
			set.add(CDXICONVOLUMEDOWN);
			return this;
		}

		public Builder CDXICONVOLUMEOFF() {
			set.add(CDXICONVOLUMEOFF);
			return this;
		}

		public Builder CDXICONVOLUMEUP() {
			set.add(CDXICONVOLUMEUP);
			return this;
		}

		public Builder CDXICONWATCHLIST() {
			set.add(CDXICONWATCHLIST);
			return this;
		}

		public Builder CDXICONWIKITEXT() {
			set.add(CDXICONWIKITEXT);
			return this;
		}

		public Builder CDXICONWINDOW() {
			set.add(CDXICONWINDOW);
			return this;
		}

		public Builder CDXICONZOOMIN() {
			set.add(CDXICONZOOMIN);
			return this;
		}

		public Builder CDXICONZOOMOUT() {
			set.add(CDXICONZOOMOUT);
			return this;
		}
	}
}

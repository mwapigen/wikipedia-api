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

/** Change tags to apply to the revision. */
@Getter
@RequiredArgsConstructor
public enum WbremovequalifiersTags {
	/** supported by: COMMONS */
	ACDC("ACDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	AJSBULKRENAME("AJSBulkRename", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	AWB("AWB", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	ADIUTOR("Adiutor", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI(
			"Automatic update from connected wiki", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	BLOCKED_USER_EDITING_OWN_TALK_PAGE(
			"Blocked user editing own talk page", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	BOTSDC("BotSDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	CAT_A_LOT("Cat-a-lot", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	CATEGORYBATCHMANAGER("CategoryBatchManager", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	CONNECTING_SENSES("Connecting-Senses", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	CZECH_AUTHORITIES_SYNC("Czech-Authorities-Sync", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	DEPICTASSIST("DepictAssist", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	ENHANCEDSTASH("EnhancedStash", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	FILEIMPORTER("FileImporter", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	HOTCAT("HotCat", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	INFOBOXEXPORT_GADGET("InfoboxExport gadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	ISA("Isa", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	LARGE_UPLOAD_BY_A_NEW_USER("Large upload by a new user", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OUPLOADFORM("OUploadForm", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	PERMISSIONOTRS("PermissionOTRS", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	QUICKEXIF("QuickEXIF", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	QUICKITEM("QuickItem", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	REMOVEREDUNDANTLABELS("RemoveRedundantLabels", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	RENAMELINK("RenameLink", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	RESCALED("Rescaled", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	ROTATELINK("RotateLink", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	SPELL4WIKI("Spell4Wiki", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	TOOLSDC("ToolSDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	VISUALFILECHANGE("VisualFileChange", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	WE_FRAMEWORK_GADGET("WE-Framework gadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	WIKIPORTRAITS_WEB_UPLOADER("WikiPortraits Web Uploader", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	WIKIBASEJS_CLI("WikibaseJS-cli", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASEJS_EDIT("WikibaseJS-edit", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	AUTOSUGGEST_SITELINK("autosuggest-sitelink", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	CLIENT_AUTOMATIC_UPDATE("client-automatic-update", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	CLIENT_LINKITEM_CHANGE("client-linkitem-change", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	CONTENTTRANSLATION("contenttranslation", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	CONTENTTRANSLATION_V2("contenttranslation-v2", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	CONVENIENT_DISCUSSIONS("convenient-discussions", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	DATA_BRIDGE("data-bridge", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	DATADRAINER("dataDrainer", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	DISTRIBUTED_GAME("distributed-game", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	EXIF_CAMERA("exif_camera", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	EXIF_LOCATION("exif_location", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	FIWIKI_DESCRIPTIONGADGET("fiwiki-DescriptionGadget", java.util.EnumSet.of(Site.WIKIDATA)),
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
	/** supported by: COMMONS */
	OPENAI_CODEX("openai-codex", java.util.EnumSet.of(Site.COMMONS)),
	OPENREFINE("openrefine", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_4("openrefine-3.4", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_3_5("openrefine-3.5", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_3_6("openrefine-3.6", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OPENREFINE_3_7("openrefine-3.7", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OPENREFINE_3_8("openrefine-3.8", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OPENREFINE_4_0("openrefine-4.0", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	OSM_ID_SYNC("osm-id-sync", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	POSSIBLY_OUT_OF_SCOPE("possibly out of scope", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	POTY_SCRIPT("poty-script", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	REFERENCE_GAME("reference-game", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	RILLKE_MW_JS_BOT("rillke-mw-js-bot", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	SECTIONTRANSLATION("sectiontranslation", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	SHORTDESC("shortdesc", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	SUNFLOWER("sunflower", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	SVWIKI_DESCRIPTIONGADGET("svwiki-DescriptionGadget", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	TEMPLATE_REMOVED("template removed", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	TERMBOX("termbox", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: COMMONS */
	TWINKLE("twinkle", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: WIKIDATA */
	VIEW_IT("view-it", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIBASE_PATCHER_V1("wikibase-patcher-v1", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIDATA_FOR_FIREFOX("wikidata-for-firefox", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKIDATA_FOR_WEB("wikidata-for-web", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIDATA_UI("wikidata-ui", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WIKIMEDIA_COMMONS_APP("wikimedia-commons-app", java.util.EnumSet.of(Site.WIKIDATA)),
	/** supported by: WIKIDATA */
	WWWYZZERDD("wwwyzzerdd", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbremovequalifiersTags> set = EnumSet.noneOf(WbremovequalifiersTags.class);

		public WbremovequalifiersTags[] build() {
			return set.toArray(WbremovequalifiersTags[]::new);
		}

		/** supported by: COMMONS */
		public Builder ACDC() {
			set.add(ACDC);
			return this;
		}

		/** supported by: COMMONS */
		public Builder AJSBULKRENAME() {
			set.add(AJSBULKRENAME);
			return this;
		}

		/** supported by: COMMONS */
		public Builder AWB() {
			set.add(AWB);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ADIUTOR() {
			set.add(ADIUTOR);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI() {
			set.add(AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI);
			return this;
		}

		/** supported by: COMMONS */
		public Builder BLOCKED_USER_EDITING_OWN_TALK_PAGE() {
			set.add(BLOCKED_USER_EDITING_OWN_TALK_PAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder BOTSDC() {
			set.add(BOTSDC);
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

		/** supported by: WIKIDATA */
		public Builder CONNECTING_SENSES() {
			set.add(CONNECTING_SENSES);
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

		/** supported by: COMMONS */
		public Builder ENHANCEDSTASH() {
			set.add(ENHANCEDSTASH);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FILEIMPORTER() {
			set.add(FILEIMPORTER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder HOTCAT() {
			set.add(HOTCAT);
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

		/** supported by: COMMONS */
		public Builder LARGE_UPLOAD_BY_A_NEW_USER() {
			set.add(LARGE_UPLOAD_BY_A_NEW_USER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OUPLOADFORM() {
			set.add(OUPLOADFORM);
			return this;
		}

		/** supported by: COMMONS */
		public Builder PERMISSIONOTRS() {
			set.add(PERMISSIONOTRS);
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

		/** supported by: WIKIDATA */
		public Builder REMOVEREDUNDANTLABELS() {
			set.add(REMOVEREDUNDANTLABELS);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RENAMELINK() {
			set.add(RENAMELINK);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RESCALED() {
			set.add(RESCALED);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ROTATELINK() {
			set.add(ROTATELINK);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SPELL4WIKI() {
			set.add(SPELL4WIKI);
			return this;
		}

		/** supported by: COMMONS */
		public Builder TOOLSDC() {
			set.add(TOOLSDC);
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

		/** supported by: COMMONS */
		public Builder WIKIPORTRAITS_WEB_UPLOADER() {
			set.add(WIKIPORTRAITS_WEB_UPLOADER);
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

		/** supported by: WIKIDATA */
		public Builder AUTOSUGGEST_SITELINK() {
			set.add(AUTOSUGGEST_SITELINK);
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

		/** supported by: WIKIDATA */
		public Builder CONTENTTRANSLATION() {
			set.add(CONTENTTRANSLATION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder CONTENTTRANSLATION_V2() {
			set.add(CONTENTTRANSLATION_V2);
			return this;
		}

		/** supported by: COMMONS */
		public Builder CONVENIENT_DISCUSSIONS() {
			set.add(CONVENIENT_DISCUSSIONS);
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

		/** supported by: WIKIDATA */
		public Builder DISTRIBUTED_GAME() {
			set.add(DISTRIBUTED_GAME);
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

		/** supported by: WIKIDATA */
		public Builder FIWIKI_DESCRIPTIONGADGET() {
			set.add(FIWIKI_DESCRIPTIONGADGET);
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

		/** supported by: COMMONS */
		public Builder OPENAI_CODEX() {
			set.add(OPENAI_CODEX);
			return this;
		}

		public Builder OPENREFINE() {
			set.add(OPENREFINE);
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

		public Builder OPENREFINE_3_6() {
			set.add(OPENREFINE_3_6);
			return this;
		}

		public Builder OPENREFINE_3_7() {
			set.add(OPENREFINE_3_7);
			return this;
		}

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

		/** supported by: WIKIDATA */
		public Builder REFERENCE_GAME() {
			set.add(REFERENCE_GAME);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RILLKE_MW_JS_BOT() {
			set.add(RILLKE_MW_JS_BOT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder SECTIONTRANSLATION() {
			set.add(SECTIONTRANSLATION);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder SHORTDESC() {
			set.add(SHORTDESC);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SUNFLOWER() {
			set.add(SUNFLOWER);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder SVWIKI_DESCRIPTIONGADGET() {
			set.add(SVWIKI_DESCRIPTIONGADGET);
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

		/** supported by: COMMONS */
		public Builder TWINKLE() {
			set.add(TWINKLE);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder VIEW_IT() {
			set.add(VIEW_IT);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIBASE_PATCHER_V1() {
			set.add(WIKIBASE_PATCHER_V1);
			return this;
		}

		public Builder WIKIDATA_FOR_FIREFOX() {
			set.add(WIKIDATA_FOR_FIREFOX);
			return this;
		}

		public Builder WIKIDATA_FOR_WEB() {
			set.add(WIKIDATA_FOR_WEB);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIDATA_UI() {
			set.add(WIKIDATA_UI);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WIKIMEDIA_COMMONS_APP() {
			set.add(WIKIMEDIA_COMMONS_APP);
			return this;
		}

		/** supported by: WIKIDATA */
		public Builder WWWYZZERDD() {
			set.add(WWWYZZERDD);
			return this;
		}
	}
}

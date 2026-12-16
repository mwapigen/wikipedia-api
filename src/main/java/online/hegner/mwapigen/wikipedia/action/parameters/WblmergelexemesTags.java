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
public enum WblmergelexemesTags {
	AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI(
			"Automatic update from connected wiki", java.util.EnumSet.of(Site.WIKIDATA)),
	CONNECTING_SENSES("Connecting-Senses", java.util.EnumSet.of(Site.WIKIDATA)),
	CZECH_AUTHORITIES_SYNC("Czech-Authorities-Sync", java.util.EnumSet.of(Site.WIKIDATA)),
	INFOBOXEXPORT_GADGET("InfoboxExport gadget", java.util.EnumSet.of(Site.WIKIDATA)),
	QUICKITEM("QuickItem", java.util.EnumSet.of(Site.WIKIDATA)),
	REMOVEREDUNDANTLABELS("RemoveRedundantLabels", java.util.EnumSet.of(Site.WIKIDATA)),
	WE_FRAMEWORK_GADGET("WE-Framework gadget", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIBASEJS_CLI("WikibaseJS-cli", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIBASEJS_EDIT("WikibaseJS-edit", java.util.EnumSet.of(Site.WIKIDATA)),
	AUTOSUGGEST_SITELINK("autosuggest-sitelink", java.util.EnumSet.of(Site.WIKIDATA)),
	CLIENT_AUTOMATIC_UPDATE("client-automatic-update", java.util.EnumSet.of(Site.WIKIDATA)),
	CLIENT_LINKITEM_CHANGE("client-linkitem-change", java.util.EnumSet.of(Site.WIKIDATA)),
	CONTENTTRANSLATION("contenttranslation", java.util.EnumSet.of(Site.WIKIDATA)),
	CONTENTTRANSLATION_V2("contenttranslation-v2", java.util.EnumSet.of(Site.WIKIDATA)),
	DATA_BRIDGE("data-bridge", java.util.EnumSet.of(Site.WIKIDATA)),
	DATADRAINER("dataDrainer", java.util.EnumSet.of(Site.WIKIDATA)),
	DISTRIBUTED_GAME("distributed-game", java.util.EnumSet.of(Site.WIKIDATA)),
	FIWIKI_DESCRIPTIONGADGET("fiwiki-DescriptionGadget", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_ADDSENSEIMAGE("gadget-addsenseimage", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_DRAGGABLESITELINKS("gadget-draggablesitelinks", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_DRAGNDROP("gadget-dragndrop", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_MERGE("gadget-merge", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_MOVE("gadget-move", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_MOVECLAIM("gadget-moveclaim", java.util.EnumSet.of(Site.WIKIDATA)),
	GADGET_REARRANGEVALUES("gadget-rearrangevalues", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE("openrefine", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_3_4("openrefine-3.4", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_3_5("openrefine-3.5", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_3_6("openrefine-3.6", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_3_7("openrefine-3.7", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_3_8("openrefine-3.8", java.util.EnumSet.of(Site.WIKIDATA)),
	OPENREFINE_4_0("openrefine-4.0", java.util.EnumSet.of(Site.WIKIDATA)),
	OSM_ID_SYNC("osm-id-sync", java.util.EnumSet.of(Site.WIKIDATA)),
	REFERENCE_GAME("reference-game", java.util.EnumSet.of(Site.WIKIDATA)),
	SECTIONTRANSLATION("sectiontranslation", java.util.EnumSet.of(Site.WIKIDATA)),
	SHORTDESC("shortdesc", java.util.EnumSet.of(Site.WIKIDATA)),
	SVWIKI_DESCRIPTIONGADGET("svwiki-DescriptionGadget", java.util.EnumSet.of(Site.WIKIDATA)),
	TERMBOX("termbox", java.util.EnumSet.of(Site.WIKIDATA)),
	VIEW_IT("view-it", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIBASE_PATCHER_V1("wikibase-patcher-v1", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIDATA_FOR_FIREFOX("wikidata-for-firefox", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIDATA_FOR_WEB("wikidata-for-web", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIDATA_UI("wikidata-ui", java.util.EnumSet.of(Site.WIKIDATA)),
	WIKIMEDIA_COMMONS_APP("wikimedia-commons-app", java.util.EnumSet.of(Site.WIKIDATA)),
	WWWYZZERDD("wwwyzzerdd", java.util.EnumSet.of(Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WblmergelexemesTags> set = EnumSet.noneOf(WblmergelexemesTags.class);

		public WblmergelexemesTags[] build() {
			return set.toArray(WblmergelexemesTags[]::new);
		}

		public Builder AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI() {
			set.add(AUTOMATIC_UPDATE_FROM_CONNECTED_WIKI);
			return this;
		}

		public Builder CONNECTING_SENSES() {
			set.add(CONNECTING_SENSES);
			return this;
		}

		public Builder CZECH_AUTHORITIES_SYNC() {
			set.add(CZECH_AUTHORITIES_SYNC);
			return this;
		}

		public Builder INFOBOXEXPORT_GADGET() {
			set.add(INFOBOXEXPORT_GADGET);
			return this;
		}

		public Builder QUICKITEM() {
			set.add(QUICKITEM);
			return this;
		}

		public Builder REMOVEREDUNDANTLABELS() {
			set.add(REMOVEREDUNDANTLABELS);
			return this;
		}

		public Builder WE_FRAMEWORK_GADGET() {
			set.add(WE_FRAMEWORK_GADGET);
			return this;
		}

		public Builder WIKIBASEJS_CLI() {
			set.add(WIKIBASEJS_CLI);
			return this;
		}

		public Builder WIKIBASEJS_EDIT() {
			set.add(WIKIBASEJS_EDIT);
			return this;
		}

		public Builder AUTOSUGGEST_SITELINK() {
			set.add(AUTOSUGGEST_SITELINK);
			return this;
		}

		public Builder CLIENT_AUTOMATIC_UPDATE() {
			set.add(CLIENT_AUTOMATIC_UPDATE);
			return this;
		}

		public Builder CLIENT_LINKITEM_CHANGE() {
			set.add(CLIENT_LINKITEM_CHANGE);
			return this;
		}

		public Builder CONTENTTRANSLATION() {
			set.add(CONTENTTRANSLATION);
			return this;
		}

		public Builder CONTENTTRANSLATION_V2() {
			set.add(CONTENTTRANSLATION_V2);
			return this;
		}

		public Builder DATA_BRIDGE() {
			set.add(DATA_BRIDGE);
			return this;
		}

		public Builder DATADRAINER() {
			set.add(DATADRAINER);
			return this;
		}

		public Builder DISTRIBUTED_GAME() {
			set.add(DISTRIBUTED_GAME);
			return this;
		}

		public Builder FIWIKI_DESCRIPTIONGADGET() {
			set.add(FIWIKI_DESCRIPTIONGADGET);
			return this;
		}

		public Builder GADGET_ADDSENSEIMAGE() {
			set.add(GADGET_ADDSENSEIMAGE);
			return this;
		}

		public Builder GADGET_DRAGGABLESITELINKS() {
			set.add(GADGET_DRAGGABLESITELINKS);
			return this;
		}

		public Builder GADGET_DRAGNDROP() {
			set.add(GADGET_DRAGNDROP);
			return this;
		}

		public Builder GADGET_MERGE() {
			set.add(GADGET_MERGE);
			return this;
		}

		public Builder GADGET_MOVE() {
			set.add(GADGET_MOVE);
			return this;
		}

		public Builder GADGET_MOVECLAIM() {
			set.add(GADGET_MOVECLAIM);
			return this;
		}

		public Builder GADGET_REARRANGEVALUES() {
			set.add(GADGET_REARRANGEVALUES);
			return this;
		}

		public Builder OPENREFINE() {
			set.add(OPENREFINE);
			return this;
		}

		public Builder OPENREFINE_3_4() {
			set.add(OPENREFINE_3_4);
			return this;
		}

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

		public Builder OPENREFINE_4_0() {
			set.add(OPENREFINE_4_0);
			return this;
		}

		public Builder OSM_ID_SYNC() {
			set.add(OSM_ID_SYNC);
			return this;
		}

		public Builder REFERENCE_GAME() {
			set.add(REFERENCE_GAME);
			return this;
		}

		public Builder SECTIONTRANSLATION() {
			set.add(SECTIONTRANSLATION);
			return this;
		}

		public Builder SHORTDESC() {
			set.add(SHORTDESC);
			return this;
		}

		public Builder SVWIKI_DESCRIPTIONGADGET() {
			set.add(SVWIKI_DESCRIPTIONGADGET);
			return this;
		}

		public Builder TERMBOX() {
			set.add(TERMBOX);
			return this;
		}

		public Builder VIEW_IT() {
			set.add(VIEW_IT);
			return this;
		}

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

		public Builder WIKIDATA_UI() {
			set.add(WIKIDATA_UI);
			return this;
		}

		public Builder WIKIMEDIA_COMMONS_APP() {
			set.add(WIKIMEDIA_COMMONS_APP);
			return this;
		}

		public Builder WWWYZZERDD() {
			set.add(WWWYZZERDD);
			return this;
		}
	}
}

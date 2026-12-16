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

/** The action to take. */
@Getter
@RequiredArgsConstructor
public enum ThreadactionThreadaction {
	EDIT("edit", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	INLINEEDITFORM("inlineeditform", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	MARKREAD("markread", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	MARKUNREAD("markunread", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	MERGE("merge", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	NEWTHREAD("newthread", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	REPLY("reply", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	SETSORTKEY("setsortkey", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	SETSUBJECT("setsubject", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG)),
	SPLIT("split", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

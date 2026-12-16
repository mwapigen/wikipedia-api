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

/** The name of the special page. Note, this is case-sensitive. */
@Getter
@RequiredArgsConstructor
public enum QueryQuerypagePage {
	ANCIENTPAGES("Ancientpages", Site.SET_ALL),
	BROKENREDIRECTS("BrokenRedirects", Site.SET_ALL),
	DEADENDPAGES("Deadendpages", Site.SET_ALL),
	DISAMBIGUATIONPAGELINKS("DisambiguationPageLinks", Site.SET_ALL),
	DISAMBIGUATIONPAGES("DisambiguationPages", Site.SET_ALL),
	DOUBLEREDIRECTS("DoubleRedirects", Site.SET_ALL),
	FEWESTREVISIONS("Fewestrevisions", Site.SET_ALL),
	GADGETUSAGE("GadgetUsage", Site.SET_ALL),
	GLOBALLYWANTEDFILES("GloballyWantedFiles", Site.SET_ALL),
	LINTTEMPLATEERRORS("LintTemplateErrors", Site.SET_ALL),
	LISTDUPLICATEDFILES("ListDuplicatedFiles", Site.SET_ALL),
	LISTREDIRECTS("Listredirects", Site.SET_ALL),
	LONELYPAGES("Lonelypages", Site.SET_ALL),
	LONGPAGES("Longpages", Site.SET_ALL),
	MEDIASTATISTICS("MediaStatistics", Site.SET_ALL),
	MOSTGLOBALLYLINKEDFILES("MostGloballyLinkedFiles", Site.SET_ALL),
	MOSTCATEGORIES("Mostcategories", Site.SET_ALL),
	MOSTIMAGES("Mostimages", Site.SET_ALL),
	MOSTINTERWIKIS("Mostinterwikis", Site.SET_ALL),
	MOSTLINKED("Mostlinked", Site.SET_ALL),
	MOSTLINKEDCATEGORIES("Mostlinkedcategories", Site.SET_ALL),
	MOSTLINKEDTEMPLATES("Mostlinkedtemplates", Site.SET_ALL),
	MOSTREVISIONS("Mostrevisions", Site.SET_ALL),
	ORPHANEDTIMEDTEXT("OrphanedTimedText", Site.SET_ALL),
	SHORTPAGES("Shortpages", Site.SET_ALL),
	UNCATEGORIZEDCATEGORIES("Uncategorizedcategories", Site.SET_ALL),
	UNCATEGORIZEDIMAGES("Uncategorizedimages", Site.SET_ALL),
	UNCATEGORIZEDPAGES("Uncategorizedpages", Site.SET_ALL),
	UNCATEGORIZEDTEMPLATES("Uncategorizedtemplates", Site.SET_ALL),
	UNCONNECTEDPAGES("UnconnectedPages", Site.SET_ALL),
	UNUSEDCATEGORIES("Unusedcategories", Site.SET_ALL),
	UNUSEDIMAGES("Unusedimages", Site.SET_ALL),
	UNUSEDTEMPLATES("Unusedtemplates", Site.SET_ALL),
	UNWATCHEDPAGES("Unwatchedpages", Site.SET_ALL),
	WANTEDCATEGORIES("Wantedcategories", Site.SET_ALL),
	WANTEDFILES("Wantedfiles", Site.SET_ALL),
	WANTEDPAGES("Wantedpages", Site.SET_ALL),
	WANTEDTEMPLATES("Wantedtemplates", Site.SET_ALL),
	WITHOUTINTERWIKI("Withoutinterwiki", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

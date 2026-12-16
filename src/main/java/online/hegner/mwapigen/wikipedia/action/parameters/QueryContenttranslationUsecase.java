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

/** The usecase for which the translations are being fetched (optional). */
@Getter
@RequiredArgsConstructor
public enum QueryContenttranslationUsecase {
	DESKTOP_EDITOR_DRAFT("desktop-editor-draft", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	TRANSLATION_CORPORA_UNITS(
			"translation-corpora-units", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR)),
	UNIFIED_DASHBOARD("unified-dashboard", java.util.EnumSet.of(Site.EN, Site.DE, Site.FR));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

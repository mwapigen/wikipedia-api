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

/** Search profile to use. */
@Getter
@RequiredArgsConstructor
public enum QueryPrefixsearchProfile {
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, META, MWORG */
	CLASSIC(
			"classic",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.META,
					Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, META, MWORG */
	ENGINE_AUTOSELECT(
			"engine_autoselect",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.META,
					Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, META, MWORG */
	FAST_FUZZY(
			"fast-fuzzy",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.META,
					Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, META, MWORG */
	FUZZY(
			"fuzzy",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.META,
					Site.MWORG)),
	/** supported by: MWORG */
	FUZZY_SUBPHRASES("fuzzy-subphrases", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, META, MWORG */
	NORMAL(
			"normal",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.META,
					Site.MWORG)),
	/** supported by: MWORG */
	NORMAL_SUBPHRASES("normal-subphrases", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, COMMONS, META, MWORG */
	STRICT(
			"strict",
			java.util.EnumSet.of(
					Site.EN,
					Site.EN_WIKTIONARY,
					Site.DE,
					Site.FR,
					Site.COMMONS,
					Site.META,
					Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

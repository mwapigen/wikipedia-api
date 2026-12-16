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

/** For interwiki imports: wiki to import from. */
@Getter
@RequiredArgsConstructor
public enum ImportInterwikisource {
	/** supported by: EN_WIKTIONARY */
	AA("aa", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	AB("ab", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	AF("af", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE */
	ALS("als", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE)),
	/** supported by: EN_WIKTIONARY */
	AM("am", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	AN("an", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	ANG("ang", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	AR("ar", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	AS("as", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	AST("ast", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	AV("av", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	AY("ay", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	AZ("az", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	B("b", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BA("ba", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: DE */
	BAR("bar", java.util.EnumSet.of(Site.DE)),
	/** supported by: EN_WIKTIONARY */
	BE("be", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	BG("bg", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	BH("bh", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BI("bi", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BM("bm", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BN("bn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	BO("bo", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	BR("br", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	BS("bs", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	CA("ca", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	CH("ch", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	CHR("chr", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	CO("co", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN, EN_WIKTIONARY, FR, WIKIDATA, META */
	COMMONS(
			"commons",
			java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.FR, Site.WIKIDATA, Site.META)),
	/** supported by: EN_WIKTIONARY */
	CR("cr", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR, META */
	CS("cs", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.META)),
	/** supported by: EN_WIKTIONARY, FR */
	CSB("csb", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	CY("cy", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	DA("da", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN, EN_WIKTIONARY, FR, WIKIDATA */
	DE("de", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.FR, Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY */
	DV("dv", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	DZ("dz", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	EL("el", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: DE, FR, WIKIDATA */
	EN("en", java.util.EnumSet.of(Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY, FR */
	EO("eo", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR, WIKIDATA */
	ES("es", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.WIKIDATA)),
	/** supported by: EN_WIKTIONARY, FR */
	ET("et", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	EU("eu", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	FA("fa", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	FI("fi", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	FJ("fj", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	FO("fo", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS, META */
	FOUNDATION("foundation", java.util.EnumSet.of(Site.COMMONS, Site.META)),
	/** supported by: EN, EN_WIKTIONARY, DE, WIKIDATA, META */
	FR("fr", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.WIKIDATA, Site.META)),
	/** supported by: EN_WIKTIONARY, FR */
	FY("fy", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	GA("ga", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	GD("gd", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	GL("gl", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	GN("gn", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	GU("gu", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	GV("gv", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	HA("ha", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	HE("he", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	HI("hi", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	HR("hr", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	HSB("hsb", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	HU("hu", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	HY("hy", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	IA("ia", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	ID("id", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	IE("ie", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	IK("ik", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	IO("io", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	IS("is", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR */
	IT("it", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	IU("iu", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	JA("ja", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	JBO("jbo", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	JV("jv", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	KA("ka", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	KK("kk", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	KL("kl", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	KM("km", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	KN("kn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	KO("ko", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	KS("ks", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	KU("ku", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	KW("kw", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	KY("ky", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	LA("la", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE */
	LB("lb", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE)),
	/** supported by: EN_WIKTIONARY, FR */
	LI("li", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	LN("ln", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	LO("lo", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	LT("lt", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	LV("lv", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	MEDIAWIKIWIKI("mediawikiwiki", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, FR, COMMONS, WIKIDATA, MWORG */
	META("meta", java.util.EnumSet.of(Site.EN, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	/** supported by: EN_WIKTIONARY */
	MG("mg", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MH("mh", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MI("mi", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MK("mk", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	ML("ml", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	MN("mn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MO("mo", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MR("mr", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MS("ms", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MT("mt", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	MY("my", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	N("n", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	NA("na", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	NAH("nah", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	NDS("nds", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	NE("ne", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	NL("nl", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	NN("nn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	NO("no", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN */
	NOST("nost", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY, FR */
	OC("oc", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	OM("om", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	OR("or", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: META */
	OUTREACH("outreach", java.util.EnumSet.of(Site.META)),
	/** supported by: EN */
	OUTREACHWIKI("outreachwiki", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	PA("pa", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	PI("pi", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN, EN_WIKTIONARY, DE, FR */
	PL("pl", java.util.EnumSet.of(Site.EN, Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	PS("ps", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	PT("pt", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	Q("q", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	QU("qu", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	RM("rm", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	RN("rn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	RO("ro", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	ROA_RUP("roa-rup", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	RU("ru", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	RW("rw", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	S("s", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	SA("sa", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	SC("sc", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	SCN("scn", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	SD("sd", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	SG("sg", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	SH("sh", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	SI("si", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	SIMPLE("simple", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	SK("sk", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	SL("sl", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	SM("sm", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	SN("sn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	SO("so", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	SPECIES("species", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	SQ("sq", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	SR("sr", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	SS("ss", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	ST("st", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: META */
	STRATEGY("strategy", java.util.EnumSet.of(Site.META)),
	/** supported by: EN_WIKTIONARY */
	SU("su", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	SV("sv", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	SW("sw", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	TA("ta", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	TE("te", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN */
	TEST2WIKI("test2wiki", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN_WIKTIONARY */
	TG("tg", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	TH("th", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	TI("ti", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	TK("tk", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	TL("tl", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	TN("tn", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	TO("to", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	TPI("tpi", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	TR("tr", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	TS("ts", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, FR */
	TT("tt", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	TW("tw", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	UG("ug", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	UK("uk", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	UR("ur", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: MWORG */
	USABILITY("usability", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: EN_WIKTIONARY */
	UZ("uz", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR */
	V("v", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	VI("vi", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, FR */
	VO("vo", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.FR)),
	/** supported by: EN_WIKTIONARY, DE, FR, META */
	W("w", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.META)),
	/** supported by: COMMONS */
	W_DE("w:de", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS, MWORG */
	W_EN("w:en", java.util.EnumSet.of(Site.COMMONS, Site.MWORG)),
	/** supported by: COMMONS */
	W_ES("w:es", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_FR("w:fr", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_HE("w:he", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_IT("w:it", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_JA("w:ja", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_NL("w:nl", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_PL("w:pl", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_PT("w:pt", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_RU("w:ru", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_SV("w:sv", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	W_ZH("w:zh", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN_WIKTIONARY */
	WA("wa", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: COMMONS */
	WIKIBOOKS_EN("wikibooks:en", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	WIKIDATA("wikidata", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: MWORG */
	WIKITECH("wikitech", java.util.EnumSet.of(Site.MWORG)),
	/** supported by: DE, FR */
	WIKT("wikt", java.util.EnumSet.of(Site.DE, Site.FR)),
	/** supported by: EN_WIKTIONARY */
	WO("wo", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	XH("xh", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	YI("yi", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	YO("yo", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY */
	ZA("za", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: EN_WIKTIONARY, DE, FR, META */
	ZH("zh", java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.DE, Site.FR, Site.META)),
	/** supported by: EN_WIKTIONARY */
	ZH_MIN_NAN("zh-min-nan", java.util.EnumSet.of(Site.EN_WIKTIONARY)),
	/** supported by: FR */
	ZHMINNAN("zhminnan", java.util.EnumSet.of(Site.FR)),
	/** supported by: EN_WIKTIONARY */
	ZU("zu", java.util.EnumSet.of(Site.EN_WIKTIONARY));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

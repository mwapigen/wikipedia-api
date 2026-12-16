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

/**
 * By default the internationalized values are returned in all available languages. This parameter
 * allows filtering these down to one or more languages by providing one or more language codes.
 */
@Getter
@RequiredArgsConstructor
public enum WbgetentitiesLanguages {
	AA("aa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AAE("aae", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AB("ab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ABR("abr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ABS("abs", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ACE("ace", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ACF("acf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ACM("acm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ADY("ady", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ADY_CYRL("ady-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AEB("aeb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AEB_ARAB("aeb-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AEB_LATN("aeb-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AF("af", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AGQ("agq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AIG("aig", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AK("ak", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ALN("aln", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ALS("als", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ALT("alt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AM("am", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AMI("ami", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AN("an", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANG("ang", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANN("ann", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANP("anp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	APC("apc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AR("ar", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARC("arc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARN("arn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARQ("arq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARY("ary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARZ("arz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AS("as", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASE("ase", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AST("ast", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ATJ("atj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AV("av", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AVK("avk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AWA("awa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AY("ay", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZ("az", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZB("azb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BA("ba", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAG("bag", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAN("ban", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAN_BALI("ban-bali", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAR("bar", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAS("bas", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAT_SMG("bat-smg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAX("bax", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BBC("bbc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BBC_LATN("bbc-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BBJ("bbj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCC("bcc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCI("bci", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCL("bcl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BDR("bdr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BE("be", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BE_TARASK("be-tarask", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BE_X_OLD("be-x-old", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEW("bew", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BFD("bfd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BFW("bfw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BG("bg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGC("bgc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGN("bgn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BH("bh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BHO("bho", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BI("bi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BJN("bjn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BKC("bkc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BKH("bkh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BKM("bkm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BLK("blk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BM("bm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BN("bn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BO("bo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BOL("bol", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BPY("bpy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BQI("bqi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BQZ("bqz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BR("br", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BRH("brh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BS("bs", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BTM("btm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BTO("bto", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BUG("bug", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BUG_BUGI("bug-bugi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BXR("bxr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BYV("byv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CA("ca", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAK("cak", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAL("cal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CBK_ZAM("cbk-zam", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CCP("ccp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CDO("cdo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CDO_HANT("cdo-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CDO_LATN("cdo-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CE("ce", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CEB("ceb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CH("ch", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHN("chn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHO("cho", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHR("chr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHY("chy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CKB("ckb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CNH("cnh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CO("co", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COP("cop", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CPS("cps", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CPX("cpx", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CPX_HANS("cpx-hans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CPX_HANT("cpx-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CPX_LATN("cpx-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CR("cr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRH("crh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRH_CYRL("crh-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRH_LATN("crh-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRH_RO("crh-ro", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CS("cs", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSB("csb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CU("cu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CV("cv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CY("cy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DA("da", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAG("dag", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DE("de", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DE_AT("de-at", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DE_CH("de-ch", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DE_FORMAL("de-formal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DGA("dga", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DIN("din", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DIQ("diq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DLG("dlg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DSB("dsb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DSO("dso", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DTP("dtp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DTY("dty", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DUA("dua", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DV("dv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DZ("dz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EE("ee", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EFI("efi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EGL("egl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EL("el", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EML("eml", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EN("en", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EN_CA("en-ca", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EN_GB("en-gb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EN_US("en-us", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EO("eo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ES("es", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ES_419("es-419", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ES_FORMAL("es-formal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ET("et", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETO("eto", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETU("etu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EU("eu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EWO("ewo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EXT("ext", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FA("fa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAT("fat", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FF("ff", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FI("fi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIT("fit", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIU_VRO("fiu-vro", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FJ("fj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FKV("fkv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FMP("fmp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FO("fo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FON("fon", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FR("fr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRC("frc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRP("frp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRR("frr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRS("frs", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FUR("fur", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FVR("fvr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FY("fy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GA("ga", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAA("gaa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAG("gag", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAN("gan", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAN_HANS("gan-hans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAN_HANT("gan-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GCF("gcf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GCR("gcr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GD("gd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GJU_ARAB("gju-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GJU_DEVA("gju-deva", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GL("gl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLD("gld", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLK("glk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GN("gn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOM("gom", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOM_DEVA("gom-deva", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOM_LATN("gom-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOR("gor", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOT("got", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GPE("gpe", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GRC("grc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GSW("gsw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GU("gu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUC("guc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUR("gur", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUW("guw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GV("gv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GYA("gya", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HA("ha", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAK("hak", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAK_HANS("hak-hans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAK_HANT("hak-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAK_LATN("hak-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAW("haw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HE("he", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HI("hi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIF("hif", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIF_LATN("hif-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIL("hil", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HKE("hke", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HNO("hno", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HO("ho", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HOC("hoc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HOC_LATN("hoc-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HR("hr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HRX("hrx", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HSB("hsb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HSN("hsn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HT("ht", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HU("hu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HU_FORMAL("hu-formal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HY("hy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYW("hyw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HZ("hz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IA("ia", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IBA("iba", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IBB("ibb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ID("id", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IE("ie", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IG("ig", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IGL("igl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	II("ii", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IK("ik", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IKE_CANS("ike-cans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IKE_LATN("ike-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ILO("ilo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	INH("inh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IO("io", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IS("is", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISU("isu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISV("isv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISV_CYRL("isv-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISV_LATN("isv-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IT("it", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IU("iu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JA("ja", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAM("jam", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JBO("jbo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JUT("jut", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JV("jv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JV_JAVA("jv-java", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KA("ka", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAA("kaa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAB("kab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAI("kai", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAJ("kaj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KBD("kbd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KBD_CYRL("kbd-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KBP("kbp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KCG("kcg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KEA("kea", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KER("ker", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KG("kg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KGE("kge", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KGG("kgg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KHA("kha", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KHW("khw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KI("ki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KIU("kiu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KJ("kj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KJH("kjh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KJP("kjp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK("kk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK_ARAB("kk-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK_CN("kk-cn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK_CYRL("kk-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK_KZ("kk-kz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK_LATN("kk-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KK_TR("kk-tr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KL("kl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KM("km", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KN("kn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNC("knc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KO("ko", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KO_KP("ko-kp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOI("koi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KR("kr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRC("krc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRI("kri", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRJ("krj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRL("krl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KS("ks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KS_ARAB("ks-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KS_DEVA("ks-deva", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSF("ksf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSH("ksh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSW("ksw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KU("ku", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KU_ARAB("ku-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KU_LATN("ku-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUM("kum", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUS("kus", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KV("kv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KW("kw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KY("ky", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LA("la", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LAD("lad", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LB("lb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LBE("lbe", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LEM("lem", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LEZ("lez", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LFN("lfn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LG("lg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LI("li", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIJ("lij", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIV("liv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LJP("ljp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LKI("lki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LKT("lkt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LLD("lld", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LMO("lmo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LN("ln", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LNS("lns", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LO("lo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LOZ("loz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LRC("lrc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LT("lt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTG("ltg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LUA("lua", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LUS("lus", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LUZ("luz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LV("lv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LZH("lzh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LZZ("lzz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAD("mad", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAG("mag", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAI("mai", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAP_BMS("map-bms", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MCN("mcn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MCP("mcp", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MDF("mdf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MG("mg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MH("mh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MHR("mhr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MI("mi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MIN("min", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MK("mk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ML("ml", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MN("mn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNC("mnc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNC_LATN("mnc-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNC_MONG("mnc-mong", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNI("mni", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNW("mnw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MO("mo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MOS("mos", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MR("mr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRH("mrh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRJ("mrj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MS("ms", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MS_ARAB("ms-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MT("mt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MUA("mua", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MUI("mui", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MUL("mul", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MUS("mus", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MWL("mwl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MY("my", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MYV("myv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MZN("mzn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NA("na", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAH("nah", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAN("nan", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAN_HANI("nan-hani", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAN_HANT("nan-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAN_LATN_PEHOEJI("nan-latn-pehoeji", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAN_LATN_TAILO("nan-latn-tailo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAP("nap", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NB("nb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDS("nds", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDS_NL("nds-nl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NE("ne", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NEW("new", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NG("ng", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NGE("nge", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NIA("nia", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NIT("nit", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NIU("niu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NL("nl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NL_INFORMAL("nl-informal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLA("nla", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NMG("nmg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NMZ("nmz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NN("nn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NNH("nnh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NNZ("nnz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NO("no", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOD("nod", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOG("nog", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOV("nov", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NQO("nqo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NR("nr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NRM("nrm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NSO("nso", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NUP("nup", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NV("nv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NY("ny", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NYN("nyn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NYO("nyo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NYS("nys", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OC("oc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OJB("ojb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OLO("olo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OM("om", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OR("or", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OS("os", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OSA_LATN("osa-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OTA("ota", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PA("pa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAG("pag", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAM("pam", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAP("pap", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAP_AW("pap-aw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PCD("pcd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PCM("pcm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PDC("pdc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PDT("pdt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PFL("pfl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PI("pi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PIH("pih", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PL("pl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PMS("pms", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PNB("pnb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PNT("pnt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PPL("ppl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PRG("prg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PS("ps", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PT("pt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PT_BR("pt-br", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PWN("pwn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QU("qu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUC("quc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUG("qug", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RGN("rgn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RIF("rif", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RKI("rki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RM("rm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMC("rmc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMF("rmf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMY("rmy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RN("rn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RO("ro", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROA_RUP("roa-rup", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROA_TARA("roa-tara", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RSK("rsk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RU("ru", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUE("rue", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUP("rup", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUQ("ruq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUQ_CYRL("ruq-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUQ_LATN("ruq-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUT("rut", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RW("rw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RWR("rwr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RYU("ryu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SA("sa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAH("sah", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAS("sas", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAT("sat", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SC("sc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCN("scn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCO("sco", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SD("sd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SDC("sdc", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SDH("sdh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SE("se", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SE_FI("se-fi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SE_NO("se-no", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SE_SE("se-se", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SEI("sei", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SES("ses", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SG("sg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SGS("sgs", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SH("sh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SH_CYRL("sh-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SH_LATN("sh-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHI("shi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHI_LATN("shi-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHI_TFNG("shi-tfng", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHN("shn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHY("shy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHY_LATN("shy-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SI("si", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIMPLE("simple", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SJD("sjd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SJE("sje", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SJU("sju", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SK("sk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKR("skr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKR_ARAB("skr-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SL("sl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLI("sli", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SM("sm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMA("sma", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMJ("smj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMN("smn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMS("sms", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SN("sn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SO("so", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SQ("sq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SR("sr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SR_EC("sr-ec", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SR_EL("sr-el", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRN("srn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRO("sro", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRQ("srq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SS("ss", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ST("st", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STQ("stq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STY("sty", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SU("su", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SV("sv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVA("sva", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SW("sw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SYL("syl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SZL("szl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SZY("szy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TA("ta", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAY("tay", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TCY("tcy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TDD("tdd", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TE("te", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TET("tet", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TG("tg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TG_CYRL("tg-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TG_LATN("tg-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TH("th", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THQ("thq", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TI("ti", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TIG("tig", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TK("tk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TL("tl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLY("tly", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLY_CYRL("tly-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TN("tn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TO("to", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TOK("tok", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TPI("tpi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TPV("tpv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TR("tr", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRU("tru", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRV("trv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TS("ts", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TT("tt", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TT_CYRL("tt-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TT_LATN("tt-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TTJ("ttj", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TUM("tum", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TVU("tvu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TW("tw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TY("ty", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TYV("tyv", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TZM("tzm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UDM("udm", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UG("ug", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UG_ARAB("ug-arab", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UG_LATN("ug-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UK("uk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UR("ur", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZ("uz", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZ_CYRL("uz-cyrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZ_LATN("uz-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VE("ve", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VEC("vec", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VEP("vep", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VI("vi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VLS("vls", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VMF("vmf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VMW("vmw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VO("vo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VOT("vot", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VRO("vro", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VUT("vut", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WA("wa", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WAL("wal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WAR("war", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WES("wes", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WLS("wls", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WLX("wlx", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WO("wo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WUU("wuu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WUU_HANS("wuu-hans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WUU_HANT("wuu-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WYA("wya", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XAL("xal", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XH("xh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XMF("xmf", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XSY("xsy", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YAS("yas", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YAT("yat", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YAV("yav", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YBB("ybb", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YI("yi", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YO("yo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YRL("yrl", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YUA("yua", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YUE("yue", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YUE_HANS("yue-hans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YUE_HANT("yue-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZA("za", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZEA("zea", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZGH("zgh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZGH_LATN("zgh-latn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH("zh", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_CLASSICAL("zh-classical", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_CN("zh-cn", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_HANS("zh-hans", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_HANT("zh-hant", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_HK("zh-hk", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MIN_NAN("zh-min-nan", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MO("zh-mo", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MY("zh-my", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_SG("zh-sg", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_TW("zh-tw", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_YUE("zh-yue", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZU("zu", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbgetentitiesLanguages> set = EnumSet.noneOf(WbgetentitiesLanguages.class);

		public WbgetentitiesLanguages[] build() {
			return set.toArray(WbgetentitiesLanguages[]::new);
		}

		public Builder AA() {
			set.add(AA);
			return this;
		}

		public Builder AAE() {
			set.add(AAE);
			return this;
		}

		public Builder AB() {
			set.add(AB);
			return this;
		}

		public Builder ABR() {
			set.add(ABR);
			return this;
		}

		public Builder ABS() {
			set.add(ABS);
			return this;
		}

		public Builder ACE() {
			set.add(ACE);
			return this;
		}

		public Builder ACF() {
			set.add(ACF);
			return this;
		}

		public Builder ACM() {
			set.add(ACM);
			return this;
		}

		public Builder ADY() {
			set.add(ADY);
			return this;
		}

		public Builder ADY_CYRL() {
			set.add(ADY_CYRL);
			return this;
		}

		public Builder AEB() {
			set.add(AEB);
			return this;
		}

		public Builder AEB_ARAB() {
			set.add(AEB_ARAB);
			return this;
		}

		public Builder AEB_LATN() {
			set.add(AEB_LATN);
			return this;
		}

		public Builder AF() {
			set.add(AF);
			return this;
		}

		public Builder AGQ() {
			set.add(AGQ);
			return this;
		}

		public Builder AIG() {
			set.add(AIG);
			return this;
		}

		public Builder AK() {
			set.add(AK);
			return this;
		}

		public Builder ALN() {
			set.add(ALN);
			return this;
		}

		public Builder ALS() {
			set.add(ALS);
			return this;
		}

		public Builder ALT() {
			set.add(ALT);
			return this;
		}

		public Builder AM() {
			set.add(AM);
			return this;
		}

		public Builder AMI() {
			set.add(AMI);
			return this;
		}

		public Builder AN() {
			set.add(AN);
			return this;
		}

		public Builder ANG() {
			set.add(ANG);
			return this;
		}

		public Builder ANN() {
			set.add(ANN);
			return this;
		}

		public Builder ANP() {
			set.add(ANP);
			return this;
		}

		public Builder APC() {
			set.add(APC);
			return this;
		}

		public Builder AR() {
			set.add(AR);
			return this;
		}

		public Builder ARC() {
			set.add(ARC);
			return this;
		}

		public Builder ARN() {
			set.add(ARN);
			return this;
		}

		public Builder ARQ() {
			set.add(ARQ);
			return this;
		}

		public Builder ARY() {
			set.add(ARY);
			return this;
		}

		public Builder ARZ() {
			set.add(ARZ);
			return this;
		}

		public Builder AS() {
			set.add(AS);
			return this;
		}

		public Builder ASE() {
			set.add(ASE);
			return this;
		}

		public Builder AST() {
			set.add(AST);
			return this;
		}

		public Builder ATJ() {
			set.add(ATJ);
			return this;
		}

		public Builder AV() {
			set.add(AV);
			return this;
		}

		public Builder AVK() {
			set.add(AVK);
			return this;
		}

		public Builder AWA() {
			set.add(AWA);
			return this;
		}

		public Builder AY() {
			set.add(AY);
			return this;
		}

		public Builder AZ() {
			set.add(AZ);
			return this;
		}

		public Builder AZB() {
			set.add(AZB);
			return this;
		}

		public Builder BA() {
			set.add(BA);
			return this;
		}

		public Builder BAG() {
			set.add(BAG);
			return this;
		}

		public Builder BAN() {
			set.add(BAN);
			return this;
		}

		public Builder BAN_BALI() {
			set.add(BAN_BALI);
			return this;
		}

		public Builder BAR() {
			set.add(BAR);
			return this;
		}

		public Builder BAS() {
			set.add(BAS);
			return this;
		}

		public Builder BAT_SMG() {
			set.add(BAT_SMG);
			return this;
		}

		public Builder BAX() {
			set.add(BAX);
			return this;
		}

		public Builder BBC() {
			set.add(BBC);
			return this;
		}

		public Builder BBC_LATN() {
			set.add(BBC_LATN);
			return this;
		}

		public Builder BBJ() {
			set.add(BBJ);
			return this;
		}

		public Builder BCC() {
			set.add(BCC);
			return this;
		}

		public Builder BCI() {
			set.add(BCI);
			return this;
		}

		public Builder BCL() {
			set.add(BCL);
			return this;
		}

		public Builder BDR() {
			set.add(BDR);
			return this;
		}

		public Builder BE() {
			set.add(BE);
			return this;
		}

		public Builder BE_TARASK() {
			set.add(BE_TARASK);
			return this;
		}

		public Builder BE_X_OLD() {
			set.add(BE_X_OLD);
			return this;
		}

		public Builder BEW() {
			set.add(BEW);
			return this;
		}

		public Builder BFD() {
			set.add(BFD);
			return this;
		}

		public Builder BFW() {
			set.add(BFW);
			return this;
		}

		public Builder BG() {
			set.add(BG);
			return this;
		}

		public Builder BGC() {
			set.add(BGC);
			return this;
		}

		public Builder BGN() {
			set.add(BGN);
			return this;
		}

		public Builder BH() {
			set.add(BH);
			return this;
		}

		public Builder BHO() {
			set.add(BHO);
			return this;
		}

		public Builder BI() {
			set.add(BI);
			return this;
		}

		public Builder BJN() {
			set.add(BJN);
			return this;
		}

		public Builder BKC() {
			set.add(BKC);
			return this;
		}

		public Builder BKH() {
			set.add(BKH);
			return this;
		}

		public Builder BKM() {
			set.add(BKM);
			return this;
		}

		public Builder BLK() {
			set.add(BLK);
			return this;
		}

		public Builder BM() {
			set.add(BM);
			return this;
		}

		public Builder BN() {
			set.add(BN);
			return this;
		}

		public Builder BO() {
			set.add(BO);
			return this;
		}

		public Builder BOL() {
			set.add(BOL);
			return this;
		}

		public Builder BPY() {
			set.add(BPY);
			return this;
		}

		public Builder BQI() {
			set.add(BQI);
			return this;
		}

		public Builder BQZ() {
			set.add(BQZ);
			return this;
		}

		public Builder BR() {
			set.add(BR);
			return this;
		}

		public Builder BRH() {
			set.add(BRH);
			return this;
		}

		public Builder BS() {
			set.add(BS);
			return this;
		}

		public Builder BTM() {
			set.add(BTM);
			return this;
		}

		public Builder BTO() {
			set.add(BTO);
			return this;
		}

		public Builder BUG() {
			set.add(BUG);
			return this;
		}

		public Builder BUG_BUGI() {
			set.add(BUG_BUGI);
			return this;
		}

		public Builder BXR() {
			set.add(BXR);
			return this;
		}

		public Builder BYV() {
			set.add(BYV);
			return this;
		}

		public Builder CA() {
			set.add(CA);
			return this;
		}

		public Builder CAK() {
			set.add(CAK);
			return this;
		}

		public Builder CAL() {
			set.add(CAL);
			return this;
		}

		public Builder CBK_ZAM() {
			set.add(CBK_ZAM);
			return this;
		}

		public Builder CCP() {
			set.add(CCP);
			return this;
		}

		public Builder CDO() {
			set.add(CDO);
			return this;
		}

		public Builder CDO_HANT() {
			set.add(CDO_HANT);
			return this;
		}

		public Builder CDO_LATN() {
			set.add(CDO_LATN);
			return this;
		}

		public Builder CE() {
			set.add(CE);
			return this;
		}

		public Builder CEB() {
			set.add(CEB);
			return this;
		}

		public Builder CH() {
			set.add(CH);
			return this;
		}

		public Builder CHN() {
			set.add(CHN);
			return this;
		}

		public Builder CHO() {
			set.add(CHO);
			return this;
		}

		public Builder CHR() {
			set.add(CHR);
			return this;
		}

		public Builder CHY() {
			set.add(CHY);
			return this;
		}

		public Builder CKB() {
			set.add(CKB);
			return this;
		}

		public Builder CNH() {
			set.add(CNH);
			return this;
		}

		public Builder CO() {
			set.add(CO);
			return this;
		}

		public Builder COP() {
			set.add(COP);
			return this;
		}

		public Builder CPS() {
			set.add(CPS);
			return this;
		}

		public Builder CPX() {
			set.add(CPX);
			return this;
		}

		public Builder CPX_HANS() {
			set.add(CPX_HANS);
			return this;
		}

		public Builder CPX_HANT() {
			set.add(CPX_HANT);
			return this;
		}

		public Builder CPX_LATN() {
			set.add(CPX_LATN);
			return this;
		}

		public Builder CR() {
			set.add(CR);
			return this;
		}

		public Builder CRH() {
			set.add(CRH);
			return this;
		}

		public Builder CRH_CYRL() {
			set.add(CRH_CYRL);
			return this;
		}

		public Builder CRH_LATN() {
			set.add(CRH_LATN);
			return this;
		}

		public Builder CRH_RO() {
			set.add(CRH_RO);
			return this;
		}

		public Builder CS() {
			set.add(CS);
			return this;
		}

		public Builder CSB() {
			set.add(CSB);
			return this;
		}

		public Builder CU() {
			set.add(CU);
			return this;
		}

		public Builder CV() {
			set.add(CV);
			return this;
		}

		public Builder CY() {
			set.add(CY);
			return this;
		}

		public Builder DA() {
			set.add(DA);
			return this;
		}

		public Builder DAG() {
			set.add(DAG);
			return this;
		}

		public Builder DE() {
			set.add(DE);
			return this;
		}

		public Builder DE_AT() {
			set.add(DE_AT);
			return this;
		}

		public Builder DE_CH() {
			set.add(DE_CH);
			return this;
		}

		public Builder DE_FORMAL() {
			set.add(DE_FORMAL);
			return this;
		}

		public Builder DGA() {
			set.add(DGA);
			return this;
		}

		public Builder DIN() {
			set.add(DIN);
			return this;
		}

		public Builder DIQ() {
			set.add(DIQ);
			return this;
		}

		public Builder DLG() {
			set.add(DLG);
			return this;
		}

		public Builder DSB() {
			set.add(DSB);
			return this;
		}

		public Builder DSO() {
			set.add(DSO);
			return this;
		}

		public Builder DTP() {
			set.add(DTP);
			return this;
		}

		public Builder DTY() {
			set.add(DTY);
			return this;
		}

		public Builder DUA() {
			set.add(DUA);
			return this;
		}

		public Builder DV() {
			set.add(DV);
			return this;
		}

		public Builder DZ() {
			set.add(DZ);
			return this;
		}

		public Builder EE() {
			set.add(EE);
			return this;
		}

		public Builder EFI() {
			set.add(EFI);
			return this;
		}

		public Builder EGL() {
			set.add(EGL);
			return this;
		}

		public Builder EL() {
			set.add(EL);
			return this;
		}

		public Builder EML() {
			set.add(EML);
			return this;
		}

		public Builder EN() {
			set.add(EN);
			return this;
		}

		public Builder EN_CA() {
			set.add(EN_CA);
			return this;
		}

		public Builder EN_GB() {
			set.add(EN_GB);
			return this;
		}

		public Builder EN_US() {
			set.add(EN_US);
			return this;
		}

		public Builder EO() {
			set.add(EO);
			return this;
		}

		public Builder ES() {
			set.add(ES);
			return this;
		}

		public Builder ES_419() {
			set.add(ES_419);
			return this;
		}

		public Builder ES_FORMAL() {
			set.add(ES_FORMAL);
			return this;
		}

		public Builder ET() {
			set.add(ET);
			return this;
		}

		public Builder ETO() {
			set.add(ETO);
			return this;
		}

		public Builder ETU() {
			set.add(ETU);
			return this;
		}

		public Builder EU() {
			set.add(EU);
			return this;
		}

		public Builder EWO() {
			set.add(EWO);
			return this;
		}

		public Builder EXT() {
			set.add(EXT);
			return this;
		}

		public Builder FA() {
			set.add(FA);
			return this;
		}

		public Builder FAT() {
			set.add(FAT);
			return this;
		}

		public Builder FF() {
			set.add(FF);
			return this;
		}

		public Builder FI() {
			set.add(FI);
			return this;
		}

		public Builder FIT() {
			set.add(FIT);
			return this;
		}

		public Builder FIU_VRO() {
			set.add(FIU_VRO);
			return this;
		}

		public Builder FJ() {
			set.add(FJ);
			return this;
		}

		public Builder FKV() {
			set.add(FKV);
			return this;
		}

		public Builder FMP() {
			set.add(FMP);
			return this;
		}

		public Builder FO() {
			set.add(FO);
			return this;
		}

		public Builder FON() {
			set.add(FON);
			return this;
		}

		public Builder FR() {
			set.add(FR);
			return this;
		}

		public Builder FRC() {
			set.add(FRC);
			return this;
		}

		public Builder FRP() {
			set.add(FRP);
			return this;
		}

		public Builder FRR() {
			set.add(FRR);
			return this;
		}

		public Builder FRS() {
			set.add(FRS);
			return this;
		}

		public Builder FUR() {
			set.add(FUR);
			return this;
		}

		public Builder FVR() {
			set.add(FVR);
			return this;
		}

		public Builder FY() {
			set.add(FY);
			return this;
		}

		public Builder GA() {
			set.add(GA);
			return this;
		}

		public Builder GAA() {
			set.add(GAA);
			return this;
		}

		public Builder GAG() {
			set.add(GAG);
			return this;
		}

		public Builder GAN() {
			set.add(GAN);
			return this;
		}

		public Builder GAN_HANS() {
			set.add(GAN_HANS);
			return this;
		}

		public Builder GAN_HANT() {
			set.add(GAN_HANT);
			return this;
		}

		public Builder GCF() {
			set.add(GCF);
			return this;
		}

		public Builder GCR() {
			set.add(GCR);
			return this;
		}

		public Builder GD() {
			set.add(GD);
			return this;
		}

		public Builder GJU_ARAB() {
			set.add(GJU_ARAB);
			return this;
		}

		public Builder GJU_DEVA() {
			set.add(GJU_DEVA);
			return this;
		}

		public Builder GL() {
			set.add(GL);
			return this;
		}

		public Builder GLD() {
			set.add(GLD);
			return this;
		}

		public Builder GLK() {
			set.add(GLK);
			return this;
		}

		public Builder GN() {
			set.add(GN);
			return this;
		}

		public Builder GOM() {
			set.add(GOM);
			return this;
		}

		public Builder GOM_DEVA() {
			set.add(GOM_DEVA);
			return this;
		}

		public Builder GOM_LATN() {
			set.add(GOM_LATN);
			return this;
		}

		public Builder GOR() {
			set.add(GOR);
			return this;
		}

		public Builder GOT() {
			set.add(GOT);
			return this;
		}

		public Builder GPE() {
			set.add(GPE);
			return this;
		}

		public Builder GRC() {
			set.add(GRC);
			return this;
		}

		public Builder GSW() {
			set.add(GSW);
			return this;
		}

		public Builder GU() {
			set.add(GU);
			return this;
		}

		public Builder GUC() {
			set.add(GUC);
			return this;
		}

		public Builder GUR() {
			set.add(GUR);
			return this;
		}

		public Builder GUW() {
			set.add(GUW);
			return this;
		}

		public Builder GV() {
			set.add(GV);
			return this;
		}

		public Builder GYA() {
			set.add(GYA);
			return this;
		}

		public Builder HA() {
			set.add(HA);
			return this;
		}

		public Builder HAK() {
			set.add(HAK);
			return this;
		}

		public Builder HAK_HANS() {
			set.add(HAK_HANS);
			return this;
		}

		public Builder HAK_HANT() {
			set.add(HAK_HANT);
			return this;
		}

		public Builder HAK_LATN() {
			set.add(HAK_LATN);
			return this;
		}

		public Builder HAW() {
			set.add(HAW);
			return this;
		}

		public Builder HE() {
			set.add(HE);
			return this;
		}

		public Builder HI() {
			set.add(HI);
			return this;
		}

		public Builder HIF() {
			set.add(HIF);
			return this;
		}

		public Builder HIF_LATN() {
			set.add(HIF_LATN);
			return this;
		}

		public Builder HIL() {
			set.add(HIL);
			return this;
		}

		public Builder HKE() {
			set.add(HKE);
			return this;
		}

		public Builder HNO() {
			set.add(HNO);
			return this;
		}

		public Builder HO() {
			set.add(HO);
			return this;
		}

		public Builder HOC() {
			set.add(HOC);
			return this;
		}

		public Builder HOC_LATN() {
			set.add(HOC_LATN);
			return this;
		}

		public Builder HR() {
			set.add(HR);
			return this;
		}

		public Builder HRX() {
			set.add(HRX);
			return this;
		}

		public Builder HSB() {
			set.add(HSB);
			return this;
		}

		public Builder HSN() {
			set.add(HSN);
			return this;
		}

		public Builder HT() {
			set.add(HT);
			return this;
		}

		public Builder HU() {
			set.add(HU);
			return this;
		}

		public Builder HU_FORMAL() {
			set.add(HU_FORMAL);
			return this;
		}

		public Builder HY() {
			set.add(HY);
			return this;
		}

		public Builder HYW() {
			set.add(HYW);
			return this;
		}

		public Builder HZ() {
			set.add(HZ);
			return this;
		}

		public Builder IA() {
			set.add(IA);
			return this;
		}

		public Builder IBA() {
			set.add(IBA);
			return this;
		}

		public Builder IBB() {
			set.add(IBB);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder IE() {
			set.add(IE);
			return this;
		}

		public Builder IG() {
			set.add(IG);
			return this;
		}

		public Builder IGL() {
			set.add(IGL);
			return this;
		}

		public Builder II() {
			set.add(II);
			return this;
		}

		public Builder IK() {
			set.add(IK);
			return this;
		}

		public Builder IKE_CANS() {
			set.add(IKE_CANS);
			return this;
		}

		public Builder IKE_LATN() {
			set.add(IKE_LATN);
			return this;
		}

		public Builder ILO() {
			set.add(ILO);
			return this;
		}

		public Builder INH() {
			set.add(INH);
			return this;
		}

		public Builder IO() {
			set.add(IO);
			return this;
		}

		public Builder IS() {
			set.add(IS);
			return this;
		}

		public Builder ISU() {
			set.add(ISU);
			return this;
		}

		public Builder ISV() {
			set.add(ISV);
			return this;
		}

		public Builder ISV_CYRL() {
			set.add(ISV_CYRL);
			return this;
		}

		public Builder ISV_LATN() {
			set.add(ISV_LATN);
			return this;
		}

		public Builder IT() {
			set.add(IT);
			return this;
		}

		public Builder IU() {
			set.add(IU);
			return this;
		}

		public Builder JA() {
			set.add(JA);
			return this;
		}

		public Builder JAM() {
			set.add(JAM);
			return this;
		}

		public Builder JBO() {
			set.add(JBO);
			return this;
		}

		public Builder JUT() {
			set.add(JUT);
			return this;
		}

		public Builder JV() {
			set.add(JV);
			return this;
		}

		public Builder JV_JAVA() {
			set.add(JV_JAVA);
			return this;
		}

		public Builder KA() {
			set.add(KA);
			return this;
		}

		public Builder KAA() {
			set.add(KAA);
			return this;
		}

		public Builder KAB() {
			set.add(KAB);
			return this;
		}

		public Builder KAI() {
			set.add(KAI);
			return this;
		}

		public Builder KAJ() {
			set.add(KAJ);
			return this;
		}

		public Builder KBD() {
			set.add(KBD);
			return this;
		}

		public Builder KBD_CYRL() {
			set.add(KBD_CYRL);
			return this;
		}

		public Builder KBP() {
			set.add(KBP);
			return this;
		}

		public Builder KCG() {
			set.add(KCG);
			return this;
		}

		public Builder KEA() {
			set.add(KEA);
			return this;
		}

		public Builder KER() {
			set.add(KER);
			return this;
		}

		public Builder KG() {
			set.add(KG);
			return this;
		}

		public Builder KGE() {
			set.add(KGE);
			return this;
		}

		public Builder KGG() {
			set.add(KGG);
			return this;
		}

		public Builder KHA() {
			set.add(KHA);
			return this;
		}

		public Builder KHW() {
			set.add(KHW);
			return this;
		}

		public Builder KI() {
			set.add(KI);
			return this;
		}

		public Builder KIU() {
			set.add(KIU);
			return this;
		}

		public Builder KJ() {
			set.add(KJ);
			return this;
		}

		public Builder KJH() {
			set.add(KJH);
			return this;
		}

		public Builder KJP() {
			set.add(KJP);
			return this;
		}

		public Builder KK() {
			set.add(KK);
			return this;
		}

		public Builder KK_ARAB() {
			set.add(KK_ARAB);
			return this;
		}

		public Builder KK_CN() {
			set.add(KK_CN);
			return this;
		}

		public Builder KK_CYRL() {
			set.add(KK_CYRL);
			return this;
		}

		public Builder KK_KZ() {
			set.add(KK_KZ);
			return this;
		}

		public Builder KK_LATN() {
			set.add(KK_LATN);
			return this;
		}

		public Builder KK_TR() {
			set.add(KK_TR);
			return this;
		}

		public Builder KL() {
			set.add(KL);
			return this;
		}

		public Builder KM() {
			set.add(KM);
			return this;
		}

		public Builder KN() {
			set.add(KN);
			return this;
		}

		public Builder KNC() {
			set.add(KNC);
			return this;
		}

		public Builder KO() {
			set.add(KO);
			return this;
		}

		public Builder KO_KP() {
			set.add(KO_KP);
			return this;
		}

		public Builder KOI() {
			set.add(KOI);
			return this;
		}

		public Builder KR() {
			set.add(KR);
			return this;
		}

		public Builder KRC() {
			set.add(KRC);
			return this;
		}

		public Builder KRI() {
			set.add(KRI);
			return this;
		}

		public Builder KRJ() {
			set.add(KRJ);
			return this;
		}

		public Builder KRL() {
			set.add(KRL);
			return this;
		}

		public Builder KS() {
			set.add(KS);
			return this;
		}

		public Builder KS_ARAB() {
			set.add(KS_ARAB);
			return this;
		}

		public Builder KS_DEVA() {
			set.add(KS_DEVA);
			return this;
		}

		public Builder KSF() {
			set.add(KSF);
			return this;
		}

		public Builder KSH() {
			set.add(KSH);
			return this;
		}

		public Builder KSW() {
			set.add(KSW);
			return this;
		}

		public Builder KU() {
			set.add(KU);
			return this;
		}

		public Builder KU_ARAB() {
			set.add(KU_ARAB);
			return this;
		}

		public Builder KU_LATN() {
			set.add(KU_LATN);
			return this;
		}

		public Builder KUM() {
			set.add(KUM);
			return this;
		}

		public Builder KUS() {
			set.add(KUS);
			return this;
		}

		public Builder KV() {
			set.add(KV);
			return this;
		}

		public Builder KW() {
			set.add(KW);
			return this;
		}

		public Builder KY() {
			set.add(KY);
			return this;
		}

		public Builder LA() {
			set.add(LA);
			return this;
		}

		public Builder LAD() {
			set.add(LAD);
			return this;
		}

		public Builder LB() {
			set.add(LB);
			return this;
		}

		public Builder LBE() {
			set.add(LBE);
			return this;
		}

		public Builder LEM() {
			set.add(LEM);
			return this;
		}

		public Builder LEZ() {
			set.add(LEZ);
			return this;
		}

		public Builder LFN() {
			set.add(LFN);
			return this;
		}

		public Builder LG() {
			set.add(LG);
			return this;
		}

		public Builder LI() {
			set.add(LI);
			return this;
		}

		public Builder LIJ() {
			set.add(LIJ);
			return this;
		}

		public Builder LIV() {
			set.add(LIV);
			return this;
		}

		public Builder LJP() {
			set.add(LJP);
			return this;
		}

		public Builder LKI() {
			set.add(LKI);
			return this;
		}

		public Builder LKT() {
			set.add(LKT);
			return this;
		}

		public Builder LLD() {
			set.add(LLD);
			return this;
		}

		public Builder LMO() {
			set.add(LMO);
			return this;
		}

		public Builder LN() {
			set.add(LN);
			return this;
		}

		public Builder LNS() {
			set.add(LNS);
			return this;
		}

		public Builder LO() {
			set.add(LO);
			return this;
		}

		public Builder LOZ() {
			set.add(LOZ);
			return this;
		}

		public Builder LRC() {
			set.add(LRC);
			return this;
		}

		public Builder LT() {
			set.add(LT);
			return this;
		}

		public Builder LTG() {
			set.add(LTG);
			return this;
		}

		public Builder LUA() {
			set.add(LUA);
			return this;
		}

		public Builder LUS() {
			set.add(LUS);
			return this;
		}

		public Builder LUZ() {
			set.add(LUZ);
			return this;
		}

		public Builder LV() {
			set.add(LV);
			return this;
		}

		public Builder LZH() {
			set.add(LZH);
			return this;
		}

		public Builder LZZ() {
			set.add(LZZ);
			return this;
		}

		public Builder MAD() {
			set.add(MAD);
			return this;
		}

		public Builder MAG() {
			set.add(MAG);
			return this;
		}

		public Builder MAI() {
			set.add(MAI);
			return this;
		}

		public Builder MAP_BMS() {
			set.add(MAP_BMS);
			return this;
		}

		public Builder MCN() {
			set.add(MCN);
			return this;
		}

		public Builder MCP() {
			set.add(MCP);
			return this;
		}

		public Builder MDF() {
			set.add(MDF);
			return this;
		}

		public Builder MG() {
			set.add(MG);
			return this;
		}

		public Builder MH() {
			set.add(MH);
			return this;
		}

		public Builder MHR() {
			set.add(MHR);
			return this;
		}

		public Builder MI() {
			set.add(MI);
			return this;
		}

		public Builder MIN() {
			set.add(MIN);
			return this;
		}

		public Builder MK() {
			set.add(MK);
			return this;
		}

		public Builder ML() {
			set.add(ML);
			return this;
		}

		public Builder MN() {
			set.add(MN);
			return this;
		}

		public Builder MNC() {
			set.add(MNC);
			return this;
		}

		public Builder MNC_LATN() {
			set.add(MNC_LATN);
			return this;
		}

		public Builder MNC_MONG() {
			set.add(MNC_MONG);
			return this;
		}

		public Builder MNI() {
			set.add(MNI);
			return this;
		}

		public Builder MNW() {
			set.add(MNW);
			return this;
		}

		public Builder MO() {
			set.add(MO);
			return this;
		}

		public Builder MOS() {
			set.add(MOS);
			return this;
		}

		public Builder MR() {
			set.add(MR);
			return this;
		}

		public Builder MRH() {
			set.add(MRH);
			return this;
		}

		public Builder MRJ() {
			set.add(MRJ);
			return this;
		}

		public Builder MS() {
			set.add(MS);
			return this;
		}

		public Builder MS_ARAB() {
			set.add(MS_ARAB);
			return this;
		}

		public Builder MT() {
			set.add(MT);
			return this;
		}

		public Builder MUA() {
			set.add(MUA);
			return this;
		}

		public Builder MUI() {
			set.add(MUI);
			return this;
		}

		public Builder MUL() {
			set.add(MUL);
			return this;
		}

		public Builder MUS() {
			set.add(MUS);
			return this;
		}

		public Builder MWL() {
			set.add(MWL);
			return this;
		}

		public Builder MY() {
			set.add(MY);
			return this;
		}

		public Builder MYV() {
			set.add(MYV);
			return this;
		}

		public Builder MZN() {
			set.add(MZN);
			return this;
		}

		public Builder NA() {
			set.add(NA);
			return this;
		}

		public Builder NAH() {
			set.add(NAH);
			return this;
		}

		public Builder NAN() {
			set.add(NAN);
			return this;
		}

		public Builder NAN_HANI() {
			set.add(NAN_HANI);
			return this;
		}

		public Builder NAN_HANT() {
			set.add(NAN_HANT);
			return this;
		}

		public Builder NAN_LATN_PEHOEJI() {
			set.add(NAN_LATN_PEHOEJI);
			return this;
		}

		public Builder NAN_LATN_TAILO() {
			set.add(NAN_LATN_TAILO);
			return this;
		}

		public Builder NAP() {
			set.add(NAP);
			return this;
		}

		public Builder NB() {
			set.add(NB);
			return this;
		}

		public Builder NDS() {
			set.add(NDS);
			return this;
		}

		public Builder NDS_NL() {
			set.add(NDS_NL);
			return this;
		}

		public Builder NE() {
			set.add(NE);
			return this;
		}

		public Builder NEW() {
			set.add(NEW);
			return this;
		}

		public Builder NG() {
			set.add(NG);
			return this;
		}

		public Builder NGE() {
			set.add(NGE);
			return this;
		}

		public Builder NIA() {
			set.add(NIA);
			return this;
		}

		public Builder NIT() {
			set.add(NIT);
			return this;
		}

		public Builder NIU() {
			set.add(NIU);
			return this;
		}

		public Builder NL() {
			set.add(NL);
			return this;
		}

		public Builder NL_INFORMAL() {
			set.add(NL_INFORMAL);
			return this;
		}

		public Builder NLA() {
			set.add(NLA);
			return this;
		}

		public Builder NMG() {
			set.add(NMG);
			return this;
		}

		public Builder NMZ() {
			set.add(NMZ);
			return this;
		}

		public Builder NN() {
			set.add(NN);
			return this;
		}

		public Builder NNH() {
			set.add(NNH);
			return this;
		}

		public Builder NNZ() {
			set.add(NNZ);
			return this;
		}

		public Builder NO() {
			set.add(NO);
			return this;
		}

		public Builder NOD() {
			set.add(NOD);
			return this;
		}

		public Builder NOG() {
			set.add(NOG);
			return this;
		}

		public Builder NOV() {
			set.add(NOV);
			return this;
		}

		public Builder NQO() {
			set.add(NQO);
			return this;
		}

		public Builder NR() {
			set.add(NR);
			return this;
		}

		public Builder NRM() {
			set.add(NRM);
			return this;
		}

		public Builder NSO() {
			set.add(NSO);
			return this;
		}

		public Builder NUP() {
			set.add(NUP);
			return this;
		}

		public Builder NV() {
			set.add(NV);
			return this;
		}

		public Builder NY() {
			set.add(NY);
			return this;
		}

		public Builder NYN() {
			set.add(NYN);
			return this;
		}

		public Builder NYO() {
			set.add(NYO);
			return this;
		}

		public Builder NYS() {
			set.add(NYS);
			return this;
		}

		public Builder OC() {
			set.add(OC);
			return this;
		}

		public Builder OJB() {
			set.add(OJB);
			return this;
		}

		public Builder OLO() {
			set.add(OLO);
			return this;
		}

		public Builder OM() {
			set.add(OM);
			return this;
		}

		public Builder OR() {
			set.add(OR);
			return this;
		}

		public Builder OS() {
			set.add(OS);
			return this;
		}

		public Builder OSA_LATN() {
			set.add(OSA_LATN);
			return this;
		}

		public Builder OTA() {
			set.add(OTA);
			return this;
		}

		public Builder PA() {
			set.add(PA);
			return this;
		}

		public Builder PAG() {
			set.add(PAG);
			return this;
		}

		public Builder PAM() {
			set.add(PAM);
			return this;
		}

		public Builder PAP() {
			set.add(PAP);
			return this;
		}

		public Builder PAP_AW() {
			set.add(PAP_AW);
			return this;
		}

		public Builder PCD() {
			set.add(PCD);
			return this;
		}

		public Builder PCM() {
			set.add(PCM);
			return this;
		}

		public Builder PDC() {
			set.add(PDC);
			return this;
		}

		public Builder PDT() {
			set.add(PDT);
			return this;
		}

		public Builder PFL() {
			set.add(PFL);
			return this;
		}

		public Builder PI() {
			set.add(PI);
			return this;
		}

		public Builder PIH() {
			set.add(PIH);
			return this;
		}

		public Builder PL() {
			set.add(PL);
			return this;
		}

		public Builder PMS() {
			set.add(PMS);
			return this;
		}

		public Builder PNB() {
			set.add(PNB);
			return this;
		}

		public Builder PNT() {
			set.add(PNT);
			return this;
		}

		public Builder PPL() {
			set.add(PPL);
			return this;
		}

		public Builder PRG() {
			set.add(PRG);
			return this;
		}

		public Builder PS() {
			set.add(PS);
			return this;
		}

		public Builder PT() {
			set.add(PT);
			return this;
		}

		public Builder PT_BR() {
			set.add(PT_BR);
			return this;
		}

		public Builder PWN() {
			set.add(PWN);
			return this;
		}

		public Builder QU() {
			set.add(QU);
			return this;
		}

		public Builder QUC() {
			set.add(QUC);
			return this;
		}

		public Builder QUG() {
			set.add(QUG);
			return this;
		}

		public Builder RGN() {
			set.add(RGN);
			return this;
		}

		public Builder RIF() {
			set.add(RIF);
			return this;
		}

		public Builder RKI() {
			set.add(RKI);
			return this;
		}

		public Builder RM() {
			set.add(RM);
			return this;
		}

		public Builder RMC() {
			set.add(RMC);
			return this;
		}

		public Builder RMF() {
			set.add(RMF);
			return this;
		}

		public Builder RMY() {
			set.add(RMY);
			return this;
		}

		public Builder RN() {
			set.add(RN);
			return this;
		}

		public Builder RO() {
			set.add(RO);
			return this;
		}

		public Builder ROA_RUP() {
			set.add(ROA_RUP);
			return this;
		}

		public Builder ROA_TARA() {
			set.add(ROA_TARA);
			return this;
		}

		public Builder RSK() {
			set.add(RSK);
			return this;
		}

		public Builder RU() {
			set.add(RU);
			return this;
		}

		public Builder RUE() {
			set.add(RUE);
			return this;
		}

		public Builder RUP() {
			set.add(RUP);
			return this;
		}

		public Builder RUQ() {
			set.add(RUQ);
			return this;
		}

		public Builder RUQ_CYRL() {
			set.add(RUQ_CYRL);
			return this;
		}

		public Builder RUQ_LATN() {
			set.add(RUQ_LATN);
			return this;
		}

		public Builder RUT() {
			set.add(RUT);
			return this;
		}

		public Builder RW() {
			set.add(RW);
			return this;
		}

		public Builder RWR() {
			set.add(RWR);
			return this;
		}

		public Builder RYU() {
			set.add(RYU);
			return this;
		}

		public Builder SA() {
			set.add(SA);
			return this;
		}

		public Builder SAH() {
			set.add(SAH);
			return this;
		}

		public Builder SAS() {
			set.add(SAS);
			return this;
		}

		public Builder SAT() {
			set.add(SAT);
			return this;
		}

		public Builder SC() {
			set.add(SC);
			return this;
		}

		public Builder SCN() {
			set.add(SCN);
			return this;
		}

		public Builder SCO() {
			set.add(SCO);
			return this;
		}

		public Builder SD() {
			set.add(SD);
			return this;
		}

		public Builder SDC() {
			set.add(SDC);
			return this;
		}

		public Builder SDH() {
			set.add(SDH);
			return this;
		}

		public Builder SE() {
			set.add(SE);
			return this;
		}

		public Builder SE_FI() {
			set.add(SE_FI);
			return this;
		}

		public Builder SE_NO() {
			set.add(SE_NO);
			return this;
		}

		public Builder SE_SE() {
			set.add(SE_SE);
			return this;
		}

		public Builder SEI() {
			set.add(SEI);
			return this;
		}

		public Builder SES() {
			set.add(SES);
			return this;
		}

		public Builder SG() {
			set.add(SG);
			return this;
		}

		public Builder SGS() {
			set.add(SGS);
			return this;
		}

		public Builder SH() {
			set.add(SH);
			return this;
		}

		public Builder SH_CYRL() {
			set.add(SH_CYRL);
			return this;
		}

		public Builder SH_LATN() {
			set.add(SH_LATN);
			return this;
		}

		public Builder SHI() {
			set.add(SHI);
			return this;
		}

		public Builder SHI_LATN() {
			set.add(SHI_LATN);
			return this;
		}

		public Builder SHI_TFNG() {
			set.add(SHI_TFNG);
			return this;
		}

		public Builder SHN() {
			set.add(SHN);
			return this;
		}

		public Builder SHY() {
			set.add(SHY);
			return this;
		}

		public Builder SHY_LATN() {
			set.add(SHY_LATN);
			return this;
		}

		public Builder SI() {
			set.add(SI);
			return this;
		}

		public Builder SIMPLE() {
			set.add(SIMPLE);
			return this;
		}

		public Builder SJD() {
			set.add(SJD);
			return this;
		}

		public Builder SJE() {
			set.add(SJE);
			return this;
		}

		public Builder SJU() {
			set.add(SJU);
			return this;
		}

		public Builder SK() {
			set.add(SK);
			return this;
		}

		public Builder SKR() {
			set.add(SKR);
			return this;
		}

		public Builder SKR_ARAB() {
			set.add(SKR_ARAB);
			return this;
		}

		public Builder SL() {
			set.add(SL);
			return this;
		}

		public Builder SLI() {
			set.add(SLI);
			return this;
		}

		public Builder SM() {
			set.add(SM);
			return this;
		}

		public Builder SMA() {
			set.add(SMA);
			return this;
		}

		public Builder SMJ() {
			set.add(SMJ);
			return this;
		}

		public Builder SMN() {
			set.add(SMN);
			return this;
		}

		public Builder SMS() {
			set.add(SMS);
			return this;
		}

		public Builder SN() {
			set.add(SN);
			return this;
		}

		public Builder SO() {
			set.add(SO);
			return this;
		}

		public Builder SQ() {
			set.add(SQ);
			return this;
		}

		public Builder SR() {
			set.add(SR);
			return this;
		}

		public Builder SR_EC() {
			set.add(SR_EC);
			return this;
		}

		public Builder SR_EL() {
			set.add(SR_EL);
			return this;
		}

		public Builder SRN() {
			set.add(SRN);
			return this;
		}

		public Builder SRO() {
			set.add(SRO);
			return this;
		}

		public Builder SRQ() {
			set.add(SRQ);
			return this;
		}

		public Builder SS() {
			set.add(SS);
			return this;
		}

		public Builder ST() {
			set.add(ST);
			return this;
		}

		public Builder STQ() {
			set.add(STQ);
			return this;
		}

		public Builder STY() {
			set.add(STY);
			return this;
		}

		public Builder SU() {
			set.add(SU);
			return this;
		}

		public Builder SV() {
			set.add(SV);
			return this;
		}

		public Builder SVA() {
			set.add(SVA);
			return this;
		}

		public Builder SW() {
			set.add(SW);
			return this;
		}

		public Builder SYL() {
			set.add(SYL);
			return this;
		}

		public Builder SZL() {
			set.add(SZL);
			return this;
		}

		public Builder SZY() {
			set.add(SZY);
			return this;
		}

		public Builder TA() {
			set.add(TA);
			return this;
		}

		public Builder TAY() {
			set.add(TAY);
			return this;
		}

		public Builder TCY() {
			set.add(TCY);
			return this;
		}

		public Builder TDD() {
			set.add(TDD);
			return this;
		}

		public Builder TE() {
			set.add(TE);
			return this;
		}

		public Builder TET() {
			set.add(TET);
			return this;
		}

		public Builder TG() {
			set.add(TG);
			return this;
		}

		public Builder TG_CYRL() {
			set.add(TG_CYRL);
			return this;
		}

		public Builder TG_LATN() {
			set.add(TG_LATN);
			return this;
		}

		public Builder TH() {
			set.add(TH);
			return this;
		}

		public Builder THQ() {
			set.add(THQ);
			return this;
		}

		public Builder TI() {
			set.add(TI);
			return this;
		}

		public Builder TIG() {
			set.add(TIG);
			return this;
		}

		public Builder TK() {
			set.add(TK);
			return this;
		}

		public Builder TL() {
			set.add(TL);
			return this;
		}

		public Builder TLY() {
			set.add(TLY);
			return this;
		}

		public Builder TLY_CYRL() {
			set.add(TLY_CYRL);
			return this;
		}

		public Builder TN() {
			set.add(TN);
			return this;
		}

		public Builder TO() {
			set.add(TO);
			return this;
		}

		public Builder TOK() {
			set.add(TOK);
			return this;
		}

		public Builder TPI() {
			set.add(TPI);
			return this;
		}

		public Builder TPV() {
			set.add(TPV);
			return this;
		}

		public Builder TR() {
			set.add(TR);
			return this;
		}

		public Builder TRU() {
			set.add(TRU);
			return this;
		}

		public Builder TRV() {
			set.add(TRV);
			return this;
		}

		public Builder TS() {
			set.add(TS);
			return this;
		}

		public Builder TT() {
			set.add(TT);
			return this;
		}

		public Builder TT_CYRL() {
			set.add(TT_CYRL);
			return this;
		}

		public Builder TT_LATN() {
			set.add(TT_LATN);
			return this;
		}

		public Builder TTJ() {
			set.add(TTJ);
			return this;
		}

		public Builder TUM() {
			set.add(TUM);
			return this;
		}

		public Builder TVU() {
			set.add(TVU);
			return this;
		}

		public Builder TW() {
			set.add(TW);
			return this;
		}

		public Builder TY() {
			set.add(TY);
			return this;
		}

		public Builder TYV() {
			set.add(TYV);
			return this;
		}

		public Builder TZM() {
			set.add(TZM);
			return this;
		}

		public Builder UDM() {
			set.add(UDM);
			return this;
		}

		public Builder UG() {
			set.add(UG);
			return this;
		}

		public Builder UG_ARAB() {
			set.add(UG_ARAB);
			return this;
		}

		public Builder UG_LATN() {
			set.add(UG_LATN);
			return this;
		}

		public Builder UK() {
			set.add(UK);
			return this;
		}

		public Builder UR() {
			set.add(UR);
			return this;
		}

		public Builder UZ() {
			set.add(UZ);
			return this;
		}

		public Builder UZ_CYRL() {
			set.add(UZ_CYRL);
			return this;
		}

		public Builder UZ_LATN() {
			set.add(UZ_LATN);
			return this;
		}

		public Builder VE() {
			set.add(VE);
			return this;
		}

		public Builder VEC() {
			set.add(VEC);
			return this;
		}

		public Builder VEP() {
			set.add(VEP);
			return this;
		}

		public Builder VI() {
			set.add(VI);
			return this;
		}

		public Builder VLS() {
			set.add(VLS);
			return this;
		}

		public Builder VMF() {
			set.add(VMF);
			return this;
		}

		public Builder VMW() {
			set.add(VMW);
			return this;
		}

		public Builder VO() {
			set.add(VO);
			return this;
		}

		public Builder VOT() {
			set.add(VOT);
			return this;
		}

		public Builder VRO() {
			set.add(VRO);
			return this;
		}

		public Builder VUT() {
			set.add(VUT);
			return this;
		}

		public Builder WA() {
			set.add(WA);
			return this;
		}

		public Builder WAL() {
			set.add(WAL);
			return this;
		}

		public Builder WAR() {
			set.add(WAR);
			return this;
		}

		public Builder WES() {
			set.add(WES);
			return this;
		}

		public Builder WLS() {
			set.add(WLS);
			return this;
		}

		public Builder WLX() {
			set.add(WLX);
			return this;
		}

		public Builder WO() {
			set.add(WO);
			return this;
		}

		public Builder WUU() {
			set.add(WUU);
			return this;
		}

		public Builder WUU_HANS() {
			set.add(WUU_HANS);
			return this;
		}

		public Builder WUU_HANT() {
			set.add(WUU_HANT);
			return this;
		}

		public Builder WYA() {
			set.add(WYA);
			return this;
		}

		public Builder XAL() {
			set.add(XAL);
			return this;
		}

		public Builder XH() {
			set.add(XH);
			return this;
		}

		public Builder XMF() {
			set.add(XMF);
			return this;
		}

		public Builder XSY() {
			set.add(XSY);
			return this;
		}

		public Builder YAS() {
			set.add(YAS);
			return this;
		}

		public Builder YAT() {
			set.add(YAT);
			return this;
		}

		public Builder YAV() {
			set.add(YAV);
			return this;
		}

		public Builder YBB() {
			set.add(YBB);
			return this;
		}

		public Builder YI() {
			set.add(YI);
			return this;
		}

		public Builder YO() {
			set.add(YO);
			return this;
		}

		public Builder YRL() {
			set.add(YRL);
			return this;
		}

		public Builder YUA() {
			set.add(YUA);
			return this;
		}

		public Builder YUE() {
			set.add(YUE);
			return this;
		}

		public Builder YUE_HANS() {
			set.add(YUE_HANS);
			return this;
		}

		public Builder YUE_HANT() {
			set.add(YUE_HANT);
			return this;
		}

		public Builder ZA() {
			set.add(ZA);
			return this;
		}

		public Builder ZEA() {
			set.add(ZEA);
			return this;
		}

		public Builder ZGH() {
			set.add(ZGH);
			return this;
		}

		public Builder ZGH_LATN() {
			set.add(ZGH_LATN);
			return this;
		}

		public Builder ZH() {
			set.add(ZH);
			return this;
		}

		public Builder ZH_CLASSICAL() {
			set.add(ZH_CLASSICAL);
			return this;
		}

		public Builder ZH_CN() {
			set.add(ZH_CN);
			return this;
		}

		public Builder ZH_HANS() {
			set.add(ZH_HANS);
			return this;
		}

		public Builder ZH_HANT() {
			set.add(ZH_HANT);
			return this;
		}

		public Builder ZH_HK() {
			set.add(ZH_HK);
			return this;
		}

		public Builder ZH_MIN_NAN() {
			set.add(ZH_MIN_NAN);
			return this;
		}

		public Builder ZH_MO() {
			set.add(ZH_MO);
			return this;
		}

		public Builder ZH_MY() {
			set.add(ZH_MY);
			return this;
		}

		public Builder ZH_SG() {
			set.add(ZH_SG);
			return this;
		}

		public Builder ZH_TW() {
			set.add(ZH_TW);
			return this;
		}

		public Builder ZH_YUE() {
			set.add(ZH_YUE);
			return this;
		}

		public Builder ZU() {
			set.add(ZU);
			return this;
		}
	}
}

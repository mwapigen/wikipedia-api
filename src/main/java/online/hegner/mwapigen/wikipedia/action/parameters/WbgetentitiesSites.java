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
 * Identifier for the site on which the corresponding page resides. Use together with <code>title
 * </code>, but only give one site for several titles or several sites for one title.
 */
@Getter
@RequiredArgsConstructor
public enum WbgetentitiesSites {
	AAWIKI("aawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AAWIKIBOOKS("aawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AAWIKTIONARY("aawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ABSTRACTWIKI("abstractwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ABWIKI("abwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ABWIKTIONARY("abwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ACEWIKI("acewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ADYWIKI("adywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AFWIKI("afwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AFWIKIBOOKS("afwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AFWIKIQUOTE("afwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AFWIKTIONARY("afwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AKWIKI("akwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AKWIKIBOOKS("akwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AKWIKTIONARY("akwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ALSWIKI("alswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ALTWIKI("altwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AMIWIKI("amiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AMWIKI("amwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AMWIKIQUOTE("amwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AMWIKTIONARY("amwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANGWIKI("angwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANGWIKIBOOKS("angwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANGWIKIQUOTE("angwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANGWIKISOURCE("angwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANGWIKTIONARY("angwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANNWIKI("annwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANPWIKI("anpwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANWIKI("anwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ANWIKTIONARY("anwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARCWIKI("arcwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKI("arwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKIBOOKS("arwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKINEWS("arwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKIQUOTE("arwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKISOURCE("arwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKIVERSITY("arwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARWIKTIONARY("arwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARYWIKI("arywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ARZWIKI("arzwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASTWIKI("astwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASTWIKIBOOKS("astwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASTWIKIQUOTE("astwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASTWIKTIONARY("astwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASWIKI("aswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASWIKIBOOKS("aswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASWIKIQUOTE("aswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASWIKISOURCE("aswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ASWIKTIONARY("aswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ATJWIKI("atjwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AVKWIKI("avkwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AVWIKI("avwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AVWIKTIONARY("avwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AWAWIKI("awawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AYWIKI("aywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AYWIKIBOOKS("aywikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AYWIKTIONARY("aywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZBWIKI("azbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZWIKI("azwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZWIKIBOOKS("azwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZWIKIQUOTE("azwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZWIKISOURCE("azwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	AZWIKTIONARY("azwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BANWIKI("banwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BANWIKISOURCE("banwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BARWIKI("barwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAT_SMGWIKI("bat_smgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAWIKI("bawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BAWIKIBOOKS("bawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BBCWIKI("bbcwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCLWIKI("bclwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCLWIKIQUOTE("bclwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCLWIKISOURCE("bclwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BCLWIKTIONARY("bclwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BDRWIKI("bdrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BE_X_OLDWIKI("be_x_oldwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWIKI("bewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWIKIBOOKS("bewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWIKIQUOTE("bewikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWIKISOURCE("bewikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWIKTIONARY("bewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWWIKI("bewwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BEWWIKTIONARY("bewwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGWIKI("bgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGWIKIBOOKS("bgwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGWIKINEWS("bgwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGWIKIQUOTE("bgwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGWIKISOURCE("bgwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BGWIKTIONARY("bgwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BHWIKI("bhwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BHWIKTIONARY("bhwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BIWIKI("biwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BIWIKIBOOKS("biwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BIWIKTIONARY("biwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BJNWIKI("bjnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BJNWIKIQUOTE("bjnwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BJNWIKTIONARY("bjnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BLKWIKI("blkwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BLKWIKTIONARY("blkwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BMWIKI("bmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BMWIKIBOOKS("bmwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BMWIKIQUOTE("bmwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BMWIKTIONARY("bmwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BNWIKI("bnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BNWIKIBOOKS("bnwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BNWIKIQUOTE("bnwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BNWIKISOURCE("bnwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BNWIKIVOYAGE("bnwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BNWIKTIONARY("bnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BOLWIKI("bolwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BOWIKI("bowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BOWIKIBOOKS("bowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BOWIKTIONARY("bowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BPYWIKI("bpywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BRWIKI("brwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BRWIKIQUOTE("brwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BRWIKISOURCE("brwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BRWIKTIONARY("brwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BSWIKI("bswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BSWIKIBOOKS("bswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BSWIKINEWS("bswikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BSWIKIQUOTE("bswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BSWIKISOURCE("bswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BSWIKTIONARY("bswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BTMWIKI("btmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BTMWIKTIONARY("btmwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BUGWIKI("bugwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	BXRWIKI("bxrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAWIKI("cawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAWIKIBOOKS("cawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAWIKINEWS("cawikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAWIKIQUOTE("cawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAWIKISOURCE("cawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CAWIKTIONARY("cawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CBK_ZAMWIKI("cbk_zamwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CDOWIKI("cdowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CEBWIKI("cebwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CEWIKI("cewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHOWIKI("chowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHRWIKI("chrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHRWIKTIONARY("chrwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHWIKI("chwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHWIKIBOOKS("chwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHWIKTIONARY("chwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CHYWIKI("chywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CKBWIKI("ckbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CKBWIKTIONARY("ckbwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COMMONSWIKI("commonswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COWIKI("cowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COWIKIBOOKS("cowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COWIKIQUOTE("cowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	COWIKTIONARY("cowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRHWIKI("crhwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRWIKI("crwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRWIKIQUOTE("crwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CRWIKTIONARY("crwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSBWIKI("csbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSBWIKTIONARY("csbwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKI("cswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKIBOOKS("cswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKINEWS("cswikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKIQUOTE("cswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKISOURCE("cswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKIVERSITY("cswikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKIVOYAGE("cswikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CSWIKTIONARY("cswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CUWIKI("cuwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CVWIKI("cvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CVWIKIBOOKS("cvwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CYWIKI("cywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CYWIKIBOOKS("cywikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CYWIKIQUOTE("cywikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CYWIKISOURCE("cywikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	CYWIKTIONARY("cywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAGWIKI("dagwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAWIKI("dawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAWIKIBOOKS("dawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAWIKIQUOTE("dawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAWIKISOURCE("dawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DAWIKTIONARY("dawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKI("dewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKIBOOKS("dewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKINEWS("dewikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKIQUOTE("dewikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKISOURCE("dewikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKIVERSITY("dewikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKIVOYAGE("dewikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DEWIKTIONARY("dewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DGAWIKI("dgawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DINWIKI("dinwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DIQWIKI("diqwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DIQWIKTIONARY("diqwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DSBWIKI("dsbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DTPWIKI("dtpwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DTYWIKI("dtywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DVWIKI("dvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DVWIKTIONARY("dvwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DZWIKI("dzwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	DZWIKTIONARY("dzwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EEWIKI("eewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKI("elwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKIBOOKS("elwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKINEWS("elwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKIQUOTE("elwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKISOURCE("elwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKIVERSITY("elwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKIVOYAGE("elwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ELWIKTIONARY("elwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EMLWIKI("emlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKI("enwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKIBOOKS("enwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKINEWS("enwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKIQUOTE("enwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKISOURCE("enwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKIVERSITY("enwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKIVOYAGE("enwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ENWIKTIONARY("enwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKI("eowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKIBOOKS("eowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKINEWS("eowikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKIQUOTE("eowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKISOURCE("eowikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKIVOYAGE("eowikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EOWIKTIONARY("eowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKI("eswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKIBOOKS("eswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKINEWS("eswikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKIQUOTE("eswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKISOURCE("eswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKIVERSITY("eswikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKIVOYAGE("eswikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ESWIKTIONARY("eswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETWIKI("etwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETWIKIBOOKS("etwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETWIKIQUOTE("etwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETWIKISOURCE("etwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ETWIKTIONARY("etwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EUWIKI("euwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EUWIKIBOOKS("euwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EUWIKIQUOTE("euwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EUWIKISOURCE("euwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EUWIKTIONARY("euwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	EXTWIKI("extwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FATWIKI("fatwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKI("fawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKIBOOKS("fawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKINEWS("fawikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKIQUOTE("fawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKISOURCE("fawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKIVOYAGE("fawikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FAWIKTIONARY("fawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FFWIKI("ffwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIU_VROWIKI("fiu_vrowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKI("fiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKIBOOKS("fiwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKINEWS("fiwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKIQUOTE("fiwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKISOURCE("fiwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKIVERSITY("fiwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKIVOYAGE("fiwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FIWIKTIONARY("fiwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FJWIKI("fjwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FJWIKTIONARY("fjwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FONWIKI("fonwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FOUNDATIONWIKI("foundationwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FOWIKI("fowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FOWIKISOURCE("fowikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FOWIKTIONARY("fowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRPWIKI("frpwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRRWIKI("frrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKI("frwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKIBOOKS("frwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKINEWS("frwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKIQUOTE("frwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKISOURCE("frwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKIVERSITY("frwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKIVOYAGE("frwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FRWIKTIONARY("frwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FURWIKI("furwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FYWIKI("fywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FYWIKIBOOKS("fywikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	FYWIKTIONARY("fywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAGWIKI("gagwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GANWIKI("ganwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAWIKI("gawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAWIKIBOOKS("gawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAWIKIQUOTE("gawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GAWIKTIONARY("gawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GCRWIKI("gcrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GDWIKI("gdwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GDWIKTIONARY("gdwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLKWIKI("glkwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLWIKI("glwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLWIKIBOOKS("glwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLWIKIQUOTE("glwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLWIKISOURCE("glwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GLWIKTIONARY("glwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GNWIKI("gnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GNWIKIBOOKS("gnwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GNWIKTIONARY("gnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOMWIKI("gomwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOMWIKTIONARY("gomwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GORWIKI("gorwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GORWIKIQUOTE("gorwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GORWIKTIONARY("gorwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOTWIKI("gotwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GOTWIKIBOOKS("gotwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GPEWIKI("gpewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUCWIKI("gucwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GURWIKI("gurwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWIKI("guwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWIKIBOOKS("guwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWIKIQUOTE("guwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWIKISOURCE("guwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWIKTIONARY("guwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWWIKI("guwwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWWIKINEWS("guwwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWWIKIQUOTE("guwwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GUWWIKTIONARY("guwwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GVWIKI("gvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	GVWIKTIONARY("gvwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAKWIKI("hakwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAWIKI("hawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAWIKTIONARY("hawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HAWWIKI("hawwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKI("hewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKIBOOKS("hewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKINEWS("hewikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKIQUOTE("hewikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKISOURCE("hewikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKIVOYAGE("hewikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HEWIKTIONARY("hewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIFWIKI("hifwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIFWIKTIONARY("hifwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKI("hiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKIBOOKS("hiwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKIQUOTE("hiwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKISOURCE("hiwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKIVERSITY("hiwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKIVOYAGE("hiwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HIWIKTIONARY("hiwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HOWIKI("howiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HRWIKI("hrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HRWIKIBOOKS("hrwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HRWIKIQUOTE("hrwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HRWIKISOURCE("hrwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HRWIKTIONARY("hrwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HSBWIKI("hsbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HSBWIKTIONARY("hsbwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HTWIKI("htwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HTWIKISOURCE("htwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HUWIKI("huwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HUWIKIBOOKS("huwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HUWIKINEWS("huwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HUWIKIQUOTE("huwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HUWIKISOURCE("huwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HUWIKTIONARY("huwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYWIKI("hywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYWIKIBOOKS("hywikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYWIKIQUOTE("hywikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYWIKISOURCE("hywikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYWIKTIONARY("hywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HYWWIKI("hywwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	HZWIKI("hzwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IAWIKI("iawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IAWIKIBOOKS("iawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IAWIKTIONARY("iawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IBAWIKI("ibawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IDWIKI("idwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IDWIKIBOOKS("idwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IDWIKIQUOTE("idwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IDWIKISOURCE("idwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IDWIKIVOYAGE("idwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IDWIKTIONARY("idwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IEWIKI("iewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IEWIKIBOOKS("iewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IEWIKTIONARY("iewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IGLWIKI("iglwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IGWIKI("igwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IGWIKIQUOTE("igwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IGWIKTIONARY("igwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IIWIKI("iiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IKWIKI("ikwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IKWIKTIONARY("ikwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ILOWIKI("ilowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	INHWIKI("inhwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IOWIKI("iowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IOWIKTIONARY("iowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISVWIKI("isvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISWIKI("iswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISWIKIBOOKS("iswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISWIKIQUOTE("iswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISWIKISOURCE("iswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ISWIKTIONARY("iswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKI("itwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKIBOOKS("itwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKINEWS("itwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKIQUOTE("itwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKISOURCE("itwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKIVERSITY("itwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKIVOYAGE("itwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ITWIKTIONARY("itwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IUWIKI("iuwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	IUWIKTIONARY("iuwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAMWIKI("jamwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKI("jawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKIBOOKS("jawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKINEWS("jawikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKIQUOTE("jawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKISOURCE("jawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKIVERSITY("jawikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKIVOYAGE("jawikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JAWIKTIONARY("jawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JBOWIKI("jbowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JBOWIKTIONARY("jbowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JVWIKI("jvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JVWIKISOURCE("jvwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	JVWIKTIONARY("jvwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAAWIKI("kaawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAAWIKTIONARY("kaawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KABWIKI("kabwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAIWIKI("kaiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAJWIKI("kajwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAWIKI("kawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAWIKIBOOKS("kawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAWIKIQUOTE("kawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAWIKISOURCE("kawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KAWIKTIONARY("kawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KBDWIKI("kbdwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KBDWIKTIONARY("kbdwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KBPWIKI("kbpwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KCGWIKI("kcgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KCGWIKTIONARY("kcgwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KGEWIKI("kgewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KGWIKI("kgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KIWIKI("kiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KJWIKI("kjwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KKWIKI("kkwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KKWIKIBOOKS("kkwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KKWIKIQUOTE("kkwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KKWIKTIONARY("kkwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KLWIKI("klwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KLWIKTIONARY("klwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KMWIKI("kmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KMWIKIBOOKS("kmwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KMWIKTIONARY("kmwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNCWIKI("kncwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNWIKI("knwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNWIKIBOOKS("knwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNWIKIQUOTE("knwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNWIKISOURCE("knwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KNWIKTIONARY("knwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOIWIKI("koiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKI("kowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKIBOOKS("kowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKINEWS("kowikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKIQUOTE("kowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKISOURCE("kowikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKIVERSITY("kowikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KOWIKTIONARY("kowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRCWIKI("krcwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRWIKI("krwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KRWIKIQUOTE("krwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSHWIKI("kshwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSWIKI("kswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSWIKIBOOKS("kswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSWIKIQUOTE("kswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KSWIKTIONARY("kswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUSWIKI("kuswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUWIKI("kuwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUWIKIBOOKS("kuwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUWIKIQUOTE("kuwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KUWIKTIONARY("kuwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KVWIKI("kvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KWWIKI("kwwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KWWIKIQUOTE("kwwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KWWIKTIONARY("kwwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KYWIKI("kywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KYWIKIBOOKS("kywikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KYWIKIQUOTE("kywikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	KYWIKTIONARY("kywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LADWIKI("ladwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LAWIKI("lawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LAWIKIBOOKS("lawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LAWIKIQUOTE("lawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LAWIKISOURCE("lawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LAWIKTIONARY("lawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LBEWIKI("lbewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LBWIKI("lbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LBWIKIBOOKS("lbwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LBWIKIQUOTE("lbwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LBWIKTIONARY("lbwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LEZWIKI("lezwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LFNWIKI("lfnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LGWIKI("lgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIJWIKI("lijwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIJWIKISOURCE("lijwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIWIKI("liwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIWIKIBOOKS("liwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIWIKINEWS("liwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIWIKIQUOTE("liwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIWIKISOURCE("liwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LIWIKTIONARY("liwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LLDWIKI("lldwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LMOWIKI("lmowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LMOWIKTIONARY("lmowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LNWIKI("lnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LNWIKIBOOKS("lnwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LNWIKTIONARY("lnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LOWIKI("lowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LOWIKTIONARY("lowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LRCWIKI("lrcwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTGWIKI("ltgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTWIKI("ltwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTWIKIBOOKS("ltwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTWIKIQUOTE("ltwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTWIKISOURCE("ltwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LTWIKTIONARY("ltwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LVWIKI("lvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LVWIKIBOOKS("lvwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	LVWIKTIONARY("lvwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MADWIKI("madwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MADWIKISOURCE("madwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MADWIKTIONARY("madwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAGWIKI("magwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAIWIKI("maiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MAP_BMSWIKI("map_bmswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MDFWIKI("mdfwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MEDIAWIKIWIKI("mediawikiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	METAWIKI("metawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MGWIKI("mgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MGWIKIBOOKS("mgwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MGWIKTIONARY("mgwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MHRWIKI("mhrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MHWIKI("mhwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MHWIKTIONARY("mhwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MINWIKI("minwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MINWIKIBOOKS("minwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MINWIKIQUOTE("minwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MINWIKISOURCE("minwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MINWIKTIONARY("minwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MIWIKI("miwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MIWIKIBOOKS("miwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MIWIKTIONARY("miwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MKWIKI("mkwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MKWIKIBOOKS("mkwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MKWIKISOURCE("mkwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MKWIKTIONARY("mkwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MLWIKI("mlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MLWIKIBOOKS("mlwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MLWIKIQUOTE("mlwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MLWIKISOURCE("mlwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MLWIKIVOYAGE("mlwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MLWIKTIONARY("mlwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNIWIKI("mniwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNIWIKTIONARY("mniwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNWIKI("mnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNWIKIBOOKS("mnwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNWIKTIONARY("mnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNWWIKI("mnwwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MNWWIKTIONARY("mnwwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MOSWIKI("moswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRJWIKI("mrjwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRWIKI("mrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRWIKIBOOKS("mrwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRWIKIQUOTE("mrwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRWIKISOURCE("mrwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MRWIKTIONARY("mrwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MSWIKI("mswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MSWIKIBOOKS("mswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MSWIKIQUOTE("mswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MSWIKISOURCE("mswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MSWIKTIONARY("mswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MTWIKI("mtwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MTWIKTIONARY("mtwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MUSWIKI("muswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MWLWIKI("mwlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MYVWIKI("myvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MYWIKI("mywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MYWIKIBOOKS("mywikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MYWIKISOURCE("mywikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MYWIKTIONARY("mywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	MZNWIKI("mznwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAHWIKI("nahwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAHWIKIBOOKS("nahwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAHWIKTIONARY("nahwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAPWIKI("napwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAPWIKISOURCE("napwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAWIKI("nawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAWIKIBOOKS("nawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAWIKIQUOTE("nawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NAWIKTIONARY("nawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDS_NLWIKI("nds_nlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDSWIKI("ndswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDSWIKIBOOKS("ndswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDSWIKIQUOTE("ndswikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NDSWIKTIONARY("ndswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NEWIKI("newiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NEWIKIBOOKS("newikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NEWIKTIONARY("newiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NEWWIKI("newwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NGWIKI("ngwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NIAWIKI("niawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NIAWIKTIONARY("niawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKI("nlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKIBOOKS("nlwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKINEWS("nlwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKIQUOTE("nlwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKISOURCE("nlwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKIVOYAGE("nlwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NLWIKTIONARY("nlwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NNWIKI("nnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NNWIKIQUOTE("nnwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NNWIKTIONARY("nnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOVWIKI("novwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOWIKI("nowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOWIKIBOOKS("nowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOWIKINEWS("nowikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOWIKIQUOTE("nowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOWIKISOURCE("nowikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NOWIKTIONARY("nowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NQOWIKI("nqowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NRMWIKI("nrmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NRWIKI("nrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NSOWIKI("nsowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NUPWIKI("nupwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NVWIKI("nvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	NYWIKI("nywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OCWIKI("ocwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OCWIKIBOOKS("ocwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OCWIKTIONARY("ocwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OLOWIKI("olowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OMWIKI("omwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OMWIKTIONARY("omwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ORWIKI("orwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ORWIKISOURCE("orwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ORWIKTIONARY("orwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OSWIKI("oswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	OUTREACHWIKI("outreachwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAGWIKI("pagwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAMWIKI("pamwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAPWIKI("papwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAWIKI("pawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAWIKIBOOKS("pawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAWIKISOURCE("pawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PAWIKTIONARY("pawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PCDWIKI("pcdwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PCMWIKI("pcmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PCMWIKIQUOTE("pcmwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PDCWIKI("pdcwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PFLWIKI("pflwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PIHWIKI("pihwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PIWIKI("piwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PIWIKTIONARY("piwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKI("plwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKIBOOKS("plwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKINEWS("plwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKIQUOTE("plwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKISOURCE("plwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKIVOYAGE("plwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PLWIKTIONARY("plwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PMSWIKI("pmswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PMSWIKISOURCE("pmswikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PNBWIKI("pnbwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PNBWIKTIONARY("pnbwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PNTWIKI("pntwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PPLWIKI("pplwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PSWIKI("pswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PSWIKIBOOKS("pswikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PSWIKIVOYAGE("pswikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PSWIKTIONARY("pswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKI("ptwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKIBOOKS("ptwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKINEWS("ptwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKIQUOTE("ptwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKISOURCE("ptwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKIVERSITY("ptwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKIVOYAGE("ptwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PTWIKTIONARY("ptwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	PWNWIKI("pwnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUWIKI("quwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUWIKIBOOKS("quwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUWIKIQUOTE("quwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	QUWIKTIONARY("quwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RKIWIKI("rkiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMWIKI("rmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMWIKIBOOKS("rmwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMWIKTIONARY("rmwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RMYWIKI("rmywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RNWIKI("rnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RNWIKTIONARY("rnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROA_RUPWIKI("roa_rupwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROA_RUPWIKTIONARY("roa_rupwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROA_TARAWIKI("roa_tarawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKI("rowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKIBOOKS("rowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKINEWS("rowikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKIQUOTE("rowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKISOURCE("rowikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKIVOYAGE("rowikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ROWIKTIONARY("rowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RSKWIKI("rskwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUEWIKI("ruewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKI("ruwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKIBOOKS("ruwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKINEWS("ruwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKIQUOTE("ruwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKISOURCE("ruwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKIVERSITY("ruwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKIVOYAGE("ruwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RUWIKTIONARY("ruwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RWWIKI("rwwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	RWWIKTIONARY("rwwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAHWIKI("sahwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAHWIKIQUOTE("sahwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAHWIKISOURCE("sahwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SATWIKI("satwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SATWIKTIONARY("satwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAWIKI("sawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAWIKIBOOKS("sawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAWIKIQUOTE("sawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAWIKISOURCE("sawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SAWIKTIONARY("sawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCNWIKI("scnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCNWIKTIONARY("scnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCOWIKI("scowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCWIKI("scwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SCWIKTIONARY("scwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SDWIKI("sdwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SDWIKINEWS("sdwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SDWIKTIONARY("sdwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SEWIKI("sewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SEWIKIBOOKS("sewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SGWIKI("sgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SGWIKTIONARY("sgwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHIWIKI("shiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHNWIKI("shnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHNWIKIBOOKS("shnwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHNWIKINEWS("shnwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHNWIKIVOYAGE("shnwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHNWIKTIONARY("shnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHWIKI("shwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHWIKTIONARY("shwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SHYWIKTIONARY("shywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIMPLEWIKI("simplewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIMPLEWIKIBOOKS("simplewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIMPLEWIKIQUOTE("simplewikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIMPLEWIKTIONARY("simplewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIWIKI("siwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIWIKIBOOKS("siwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SIWIKTIONARY("siwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKRWIKI("skrwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKRWIKTIONARY("skrwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKWIKI("skwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKWIKIBOOKS("skwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKWIKIQUOTE("skwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKWIKISOURCE("skwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SKWIKTIONARY("skwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLWIKI("slwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLWIKIBOOKS("slwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLWIKIQUOTE("slwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLWIKISOURCE("slwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLWIKIVERSITY("slwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SLWIKTIONARY("slwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMNWIKI("smnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMWIKI("smwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SMWIKTIONARY("smwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SNWIKI("snwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SNWIKTIONARY("snwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SOURCESWIKI("sourceswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SOWIKI("sowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SOWIKTIONARY("sowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SPECIESWIKI("specieswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SQWIKI("sqwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SQWIKIBOOKS("sqwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SQWIKINEWS("sqwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SQWIKIQUOTE("sqwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SQWIKTIONARY("sqwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRNWIKI("srnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRWIKI("srwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRWIKIBOOKS("srwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRWIKINEWS("srwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRWIKIQUOTE("srwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRWIKISOURCE("srwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SRWIKTIONARY("srwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SSWIKI("sswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SSWIKTIONARY("sswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STQWIKI("stqwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STWIKI("stwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STWIKTIONARY("stwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SUWIKI("suwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SUWIKIBOOKS("suwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SUWIKIQUOTE("suwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SUWIKISOURCE("suwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SUWIKTIONARY("suwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKI("svwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKIBOOKS("svwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKINEWS("svwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKIQUOTE("svwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKISOURCE("svwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKIVERSITY("svwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKIVOYAGE("svwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SVWIKTIONARY("svwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SWWIKI("swwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SWWIKIBOOKS("swwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SWWIKTIONARY("swwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SYLWIKI("sylwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SZLWIKI("szlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SZYWIKI("szywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAWIKI("tawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAWIKIBOOKS("tawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAWIKINEWS("tawikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAWIKIQUOTE("tawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAWIKISOURCE("tawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAWIKTIONARY("tawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TAYWIKI("taywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TCYWIKI("tcywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TCYWIKISOURCE("tcywikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TCYWIKTIONARY("tcywiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TDDWIKI("tddwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TETWIKI("tetwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEWIKI("tewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEWIKIBOOKS("tewikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEWIKIQUOTE("tewikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEWIKISOURCE("tewikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TEWIKTIONARY("tewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TGWIKI("tgwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TGWIKIBOOKS("tgwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TGWIKTIONARY("tgwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THWIKI("thwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THWIKIBOOKS("thwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THWIKINEWS("thwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THWIKIQUOTE("thwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THWIKISOURCE("thwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	THWIKTIONARY("thwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TIGWIKI("tigwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TIWIKI("tiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TIWIKTIONARY("tiwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TKWIKI("tkwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TKWIKIBOOKS("tkwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TKWIKIQUOTE("tkwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TKWIKTIONARY("tkwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLWIKI("tlwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLWIKIBOOKS("tlwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLWIKIQUOTE("tlwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLWIKISOURCE("tlwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLWIKTIONARY("tlwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TLYWIKI("tlywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TNWIKI("tnwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TNWIKTIONARY("tnwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TOKWIKI("tokwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TOWIKI("towiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TOWIKTIONARY("towiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TPIWIKI("tpiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TPIWIKTIONARY("tpiwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRVWIKI("trvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKI("trwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKIBOOKS("trwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKINEWS("trwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKIQUOTE("trwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKISOURCE("trwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKIVOYAGE("trwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TRWIKTIONARY("trwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TSWIKI("tswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TSWIKTIONARY("tswiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TTWIKI("ttwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TTWIKIBOOKS("ttwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TTWIKIQUOTE("ttwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TTWIKTIONARY("ttwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TUMWIKI("tumwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TWWIKI("twwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TWWIKTIONARY("twwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TYVWIKI("tyvwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	TYWIKI("tywiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UDMWIKI("udmwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UGWIKI("ugwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UGWIKIBOOKS("ugwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UGWIKIQUOTE("ugwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UGWIKTIONARY("ugwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKI("ukwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKIBOOKS("ukwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKINEWS("ukwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKIQUOTE("ukwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKISOURCE("ukwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKIVOYAGE("ukwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UKWIKTIONARY("ukwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	URWIKI("urwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	URWIKIBOOKS("urwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	URWIKIQUOTE("urwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	URWIKISOURCE("urwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	URWIKTIONARY("urwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZWIKI("uzwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZWIKIBOOKS("uzwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZWIKIQUOTE("uzwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	UZWIKTIONARY("uzwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VECWIKI("vecwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VECWIKISOURCE("vecwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VECWIKTIONARY("vecwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VEPWIKI("vepwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VEWIKI("vewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIWIKI("viwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIWIKIBOOKS("viwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIWIKIQUOTE("viwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIWIKISOURCE("viwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIWIKIVOYAGE("viwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VIWIKTIONARY("viwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VLSWIKI("vlswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VOWIKI("vowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VOWIKIBOOKS("vowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VOWIKIQUOTE("vowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	VOWIKTIONARY("vowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WARWIKI("warwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WAWIKI("wawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WAWIKIBOOKS("wawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WAWIKISOURCE("wawikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WAWIKTIONARY("wawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKIDATAWIKI("wikidatawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKIFUNCTIONSWIKI("wikifunctionswiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WIKIMANIAWIKI("wikimaniawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WOWIKI("wowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WOWIKIQUOTE("wowikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WOWIKTIONARY("wowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	WUUWIKI("wuuwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XALWIKI("xalwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XHWIKI("xhwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XHWIKIBOOKS("xhwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XHWIKTIONARY("xhwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	XMFWIKI("xmfwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YIWIKI("yiwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YIWIKISOURCE("yiwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YIWIKTIONARY("yiwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YOWIKI("yowiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YOWIKIBOOKS("yowikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YOWIKTIONARY("yowiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	YUEWIKTIONARY("yuewiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZAWIKI("zawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZAWIKIBOOKS("zawikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZAWIKIQUOTE("zawikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZAWIKTIONARY("zawiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZEAWIKI("zeawiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZGHWIKI("zghwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZGHWIKTIONARY("zghwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_CLASSICALWIKI("zh_classicalwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MIN_NANWIKI("zh_min_nanwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MIN_NANWIKIBOOKS("zh_min_nanwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MIN_NANWIKIQUOTE("zh_min_nanwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MIN_NANWIKISOURCE("zh_min_nanwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_MIN_NANWIKTIONARY("zh_min_nanwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZH_YUEWIKI("zh_yuewiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKI("zhwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKIBOOKS("zhwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKINEWS("zhwikinews", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKIQUOTE("zhwikiquote", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKISOURCE("zhwikisource", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKIVERSITY("zhwikiversity", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKIVOYAGE("zhwikivoyage", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZHWIKTIONARY("zhwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZUWIKI("zuwiki", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZUWIKIBOOKS("zuwikibooks", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	ZUWIKTIONARY("zuwiktionary", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbgetentitiesSites> set = EnumSet.noneOf(WbgetentitiesSites.class);

		public WbgetentitiesSites[] build() {
			return set.toArray(WbgetentitiesSites[]::new);
		}

		public Builder AAWIKI() {
			set.add(AAWIKI);
			return this;
		}

		public Builder AAWIKIBOOKS() {
			set.add(AAWIKIBOOKS);
			return this;
		}

		public Builder AAWIKTIONARY() {
			set.add(AAWIKTIONARY);
			return this;
		}

		public Builder ABSTRACTWIKI() {
			set.add(ABSTRACTWIKI);
			return this;
		}

		public Builder ABWIKI() {
			set.add(ABWIKI);
			return this;
		}

		public Builder ABWIKTIONARY() {
			set.add(ABWIKTIONARY);
			return this;
		}

		public Builder ACEWIKI() {
			set.add(ACEWIKI);
			return this;
		}

		public Builder ADYWIKI() {
			set.add(ADYWIKI);
			return this;
		}

		public Builder AFWIKI() {
			set.add(AFWIKI);
			return this;
		}

		public Builder AFWIKIBOOKS() {
			set.add(AFWIKIBOOKS);
			return this;
		}

		public Builder AFWIKIQUOTE() {
			set.add(AFWIKIQUOTE);
			return this;
		}

		public Builder AFWIKTIONARY() {
			set.add(AFWIKTIONARY);
			return this;
		}

		public Builder AKWIKI() {
			set.add(AKWIKI);
			return this;
		}

		public Builder AKWIKIBOOKS() {
			set.add(AKWIKIBOOKS);
			return this;
		}

		public Builder AKWIKTIONARY() {
			set.add(AKWIKTIONARY);
			return this;
		}

		public Builder ALSWIKI() {
			set.add(ALSWIKI);
			return this;
		}

		public Builder ALTWIKI() {
			set.add(ALTWIKI);
			return this;
		}

		public Builder AMIWIKI() {
			set.add(AMIWIKI);
			return this;
		}

		public Builder AMWIKI() {
			set.add(AMWIKI);
			return this;
		}

		public Builder AMWIKIQUOTE() {
			set.add(AMWIKIQUOTE);
			return this;
		}

		public Builder AMWIKTIONARY() {
			set.add(AMWIKTIONARY);
			return this;
		}

		public Builder ANGWIKI() {
			set.add(ANGWIKI);
			return this;
		}

		public Builder ANGWIKIBOOKS() {
			set.add(ANGWIKIBOOKS);
			return this;
		}

		public Builder ANGWIKIQUOTE() {
			set.add(ANGWIKIQUOTE);
			return this;
		}

		public Builder ANGWIKISOURCE() {
			set.add(ANGWIKISOURCE);
			return this;
		}

		public Builder ANGWIKTIONARY() {
			set.add(ANGWIKTIONARY);
			return this;
		}

		public Builder ANNWIKI() {
			set.add(ANNWIKI);
			return this;
		}

		public Builder ANPWIKI() {
			set.add(ANPWIKI);
			return this;
		}

		public Builder ANWIKI() {
			set.add(ANWIKI);
			return this;
		}

		public Builder ANWIKTIONARY() {
			set.add(ANWIKTIONARY);
			return this;
		}

		public Builder ARCWIKI() {
			set.add(ARCWIKI);
			return this;
		}

		public Builder ARWIKI() {
			set.add(ARWIKI);
			return this;
		}

		public Builder ARWIKIBOOKS() {
			set.add(ARWIKIBOOKS);
			return this;
		}

		public Builder ARWIKINEWS() {
			set.add(ARWIKINEWS);
			return this;
		}

		public Builder ARWIKIQUOTE() {
			set.add(ARWIKIQUOTE);
			return this;
		}

		public Builder ARWIKISOURCE() {
			set.add(ARWIKISOURCE);
			return this;
		}

		public Builder ARWIKIVERSITY() {
			set.add(ARWIKIVERSITY);
			return this;
		}

		public Builder ARWIKTIONARY() {
			set.add(ARWIKTIONARY);
			return this;
		}

		public Builder ARYWIKI() {
			set.add(ARYWIKI);
			return this;
		}

		public Builder ARZWIKI() {
			set.add(ARZWIKI);
			return this;
		}

		public Builder ASTWIKI() {
			set.add(ASTWIKI);
			return this;
		}

		public Builder ASTWIKIBOOKS() {
			set.add(ASTWIKIBOOKS);
			return this;
		}

		public Builder ASTWIKIQUOTE() {
			set.add(ASTWIKIQUOTE);
			return this;
		}

		public Builder ASTWIKTIONARY() {
			set.add(ASTWIKTIONARY);
			return this;
		}

		public Builder ASWIKI() {
			set.add(ASWIKI);
			return this;
		}

		public Builder ASWIKIBOOKS() {
			set.add(ASWIKIBOOKS);
			return this;
		}

		public Builder ASWIKIQUOTE() {
			set.add(ASWIKIQUOTE);
			return this;
		}

		public Builder ASWIKISOURCE() {
			set.add(ASWIKISOURCE);
			return this;
		}

		public Builder ASWIKTIONARY() {
			set.add(ASWIKTIONARY);
			return this;
		}

		public Builder ATJWIKI() {
			set.add(ATJWIKI);
			return this;
		}

		public Builder AVKWIKI() {
			set.add(AVKWIKI);
			return this;
		}

		public Builder AVWIKI() {
			set.add(AVWIKI);
			return this;
		}

		public Builder AVWIKTIONARY() {
			set.add(AVWIKTIONARY);
			return this;
		}

		public Builder AWAWIKI() {
			set.add(AWAWIKI);
			return this;
		}

		public Builder AYWIKI() {
			set.add(AYWIKI);
			return this;
		}

		public Builder AYWIKIBOOKS() {
			set.add(AYWIKIBOOKS);
			return this;
		}

		public Builder AYWIKTIONARY() {
			set.add(AYWIKTIONARY);
			return this;
		}

		public Builder AZBWIKI() {
			set.add(AZBWIKI);
			return this;
		}

		public Builder AZWIKI() {
			set.add(AZWIKI);
			return this;
		}

		public Builder AZWIKIBOOKS() {
			set.add(AZWIKIBOOKS);
			return this;
		}

		public Builder AZWIKIQUOTE() {
			set.add(AZWIKIQUOTE);
			return this;
		}

		public Builder AZWIKISOURCE() {
			set.add(AZWIKISOURCE);
			return this;
		}

		public Builder AZWIKTIONARY() {
			set.add(AZWIKTIONARY);
			return this;
		}

		public Builder BANWIKI() {
			set.add(BANWIKI);
			return this;
		}

		public Builder BANWIKISOURCE() {
			set.add(BANWIKISOURCE);
			return this;
		}

		public Builder BARWIKI() {
			set.add(BARWIKI);
			return this;
		}

		public Builder BAT_SMGWIKI() {
			set.add(BAT_SMGWIKI);
			return this;
		}

		public Builder BAWIKI() {
			set.add(BAWIKI);
			return this;
		}

		public Builder BAWIKIBOOKS() {
			set.add(BAWIKIBOOKS);
			return this;
		}

		public Builder BBCWIKI() {
			set.add(BBCWIKI);
			return this;
		}

		public Builder BCLWIKI() {
			set.add(BCLWIKI);
			return this;
		}

		public Builder BCLWIKIQUOTE() {
			set.add(BCLWIKIQUOTE);
			return this;
		}

		public Builder BCLWIKISOURCE() {
			set.add(BCLWIKISOURCE);
			return this;
		}

		public Builder BCLWIKTIONARY() {
			set.add(BCLWIKTIONARY);
			return this;
		}

		public Builder BDRWIKI() {
			set.add(BDRWIKI);
			return this;
		}

		public Builder BE_X_OLDWIKI() {
			set.add(BE_X_OLDWIKI);
			return this;
		}

		public Builder BEWIKI() {
			set.add(BEWIKI);
			return this;
		}

		public Builder BEWIKIBOOKS() {
			set.add(BEWIKIBOOKS);
			return this;
		}

		public Builder BEWIKIQUOTE() {
			set.add(BEWIKIQUOTE);
			return this;
		}

		public Builder BEWIKISOURCE() {
			set.add(BEWIKISOURCE);
			return this;
		}

		public Builder BEWIKTIONARY() {
			set.add(BEWIKTIONARY);
			return this;
		}

		public Builder BEWWIKI() {
			set.add(BEWWIKI);
			return this;
		}

		public Builder BEWWIKTIONARY() {
			set.add(BEWWIKTIONARY);
			return this;
		}

		public Builder BGWIKI() {
			set.add(BGWIKI);
			return this;
		}

		public Builder BGWIKIBOOKS() {
			set.add(BGWIKIBOOKS);
			return this;
		}

		public Builder BGWIKINEWS() {
			set.add(BGWIKINEWS);
			return this;
		}

		public Builder BGWIKIQUOTE() {
			set.add(BGWIKIQUOTE);
			return this;
		}

		public Builder BGWIKISOURCE() {
			set.add(BGWIKISOURCE);
			return this;
		}

		public Builder BGWIKTIONARY() {
			set.add(BGWIKTIONARY);
			return this;
		}

		public Builder BHWIKI() {
			set.add(BHWIKI);
			return this;
		}

		public Builder BHWIKTIONARY() {
			set.add(BHWIKTIONARY);
			return this;
		}

		public Builder BIWIKI() {
			set.add(BIWIKI);
			return this;
		}

		public Builder BIWIKIBOOKS() {
			set.add(BIWIKIBOOKS);
			return this;
		}

		public Builder BIWIKTIONARY() {
			set.add(BIWIKTIONARY);
			return this;
		}

		public Builder BJNWIKI() {
			set.add(BJNWIKI);
			return this;
		}

		public Builder BJNWIKIQUOTE() {
			set.add(BJNWIKIQUOTE);
			return this;
		}

		public Builder BJNWIKTIONARY() {
			set.add(BJNWIKTIONARY);
			return this;
		}

		public Builder BLKWIKI() {
			set.add(BLKWIKI);
			return this;
		}

		public Builder BLKWIKTIONARY() {
			set.add(BLKWIKTIONARY);
			return this;
		}

		public Builder BMWIKI() {
			set.add(BMWIKI);
			return this;
		}

		public Builder BMWIKIBOOKS() {
			set.add(BMWIKIBOOKS);
			return this;
		}

		public Builder BMWIKIQUOTE() {
			set.add(BMWIKIQUOTE);
			return this;
		}

		public Builder BMWIKTIONARY() {
			set.add(BMWIKTIONARY);
			return this;
		}

		public Builder BNWIKI() {
			set.add(BNWIKI);
			return this;
		}

		public Builder BNWIKIBOOKS() {
			set.add(BNWIKIBOOKS);
			return this;
		}

		public Builder BNWIKIQUOTE() {
			set.add(BNWIKIQUOTE);
			return this;
		}

		public Builder BNWIKISOURCE() {
			set.add(BNWIKISOURCE);
			return this;
		}

		public Builder BNWIKIVOYAGE() {
			set.add(BNWIKIVOYAGE);
			return this;
		}

		public Builder BNWIKTIONARY() {
			set.add(BNWIKTIONARY);
			return this;
		}

		public Builder BOLWIKI() {
			set.add(BOLWIKI);
			return this;
		}

		public Builder BOWIKI() {
			set.add(BOWIKI);
			return this;
		}

		public Builder BOWIKIBOOKS() {
			set.add(BOWIKIBOOKS);
			return this;
		}

		public Builder BOWIKTIONARY() {
			set.add(BOWIKTIONARY);
			return this;
		}

		public Builder BPYWIKI() {
			set.add(BPYWIKI);
			return this;
		}

		public Builder BRWIKI() {
			set.add(BRWIKI);
			return this;
		}

		public Builder BRWIKIQUOTE() {
			set.add(BRWIKIQUOTE);
			return this;
		}

		public Builder BRWIKISOURCE() {
			set.add(BRWIKISOURCE);
			return this;
		}

		public Builder BRWIKTIONARY() {
			set.add(BRWIKTIONARY);
			return this;
		}

		public Builder BSWIKI() {
			set.add(BSWIKI);
			return this;
		}

		public Builder BSWIKIBOOKS() {
			set.add(BSWIKIBOOKS);
			return this;
		}

		public Builder BSWIKINEWS() {
			set.add(BSWIKINEWS);
			return this;
		}

		public Builder BSWIKIQUOTE() {
			set.add(BSWIKIQUOTE);
			return this;
		}

		public Builder BSWIKISOURCE() {
			set.add(BSWIKISOURCE);
			return this;
		}

		public Builder BSWIKTIONARY() {
			set.add(BSWIKTIONARY);
			return this;
		}

		public Builder BTMWIKI() {
			set.add(BTMWIKI);
			return this;
		}

		public Builder BTMWIKTIONARY() {
			set.add(BTMWIKTIONARY);
			return this;
		}

		public Builder BUGWIKI() {
			set.add(BUGWIKI);
			return this;
		}

		public Builder BXRWIKI() {
			set.add(BXRWIKI);
			return this;
		}

		public Builder CAWIKI() {
			set.add(CAWIKI);
			return this;
		}

		public Builder CAWIKIBOOKS() {
			set.add(CAWIKIBOOKS);
			return this;
		}

		public Builder CAWIKINEWS() {
			set.add(CAWIKINEWS);
			return this;
		}

		public Builder CAWIKIQUOTE() {
			set.add(CAWIKIQUOTE);
			return this;
		}

		public Builder CAWIKISOURCE() {
			set.add(CAWIKISOURCE);
			return this;
		}

		public Builder CAWIKTIONARY() {
			set.add(CAWIKTIONARY);
			return this;
		}

		public Builder CBK_ZAMWIKI() {
			set.add(CBK_ZAMWIKI);
			return this;
		}

		public Builder CDOWIKI() {
			set.add(CDOWIKI);
			return this;
		}

		public Builder CEBWIKI() {
			set.add(CEBWIKI);
			return this;
		}

		public Builder CEWIKI() {
			set.add(CEWIKI);
			return this;
		}

		public Builder CHOWIKI() {
			set.add(CHOWIKI);
			return this;
		}

		public Builder CHRWIKI() {
			set.add(CHRWIKI);
			return this;
		}

		public Builder CHRWIKTIONARY() {
			set.add(CHRWIKTIONARY);
			return this;
		}

		public Builder CHWIKI() {
			set.add(CHWIKI);
			return this;
		}

		public Builder CHWIKIBOOKS() {
			set.add(CHWIKIBOOKS);
			return this;
		}

		public Builder CHWIKTIONARY() {
			set.add(CHWIKTIONARY);
			return this;
		}

		public Builder CHYWIKI() {
			set.add(CHYWIKI);
			return this;
		}

		public Builder CKBWIKI() {
			set.add(CKBWIKI);
			return this;
		}

		public Builder CKBWIKTIONARY() {
			set.add(CKBWIKTIONARY);
			return this;
		}

		public Builder COMMONSWIKI() {
			set.add(COMMONSWIKI);
			return this;
		}

		public Builder COWIKI() {
			set.add(COWIKI);
			return this;
		}

		public Builder COWIKIBOOKS() {
			set.add(COWIKIBOOKS);
			return this;
		}

		public Builder COWIKIQUOTE() {
			set.add(COWIKIQUOTE);
			return this;
		}

		public Builder COWIKTIONARY() {
			set.add(COWIKTIONARY);
			return this;
		}

		public Builder CRHWIKI() {
			set.add(CRHWIKI);
			return this;
		}

		public Builder CRWIKI() {
			set.add(CRWIKI);
			return this;
		}

		public Builder CRWIKIQUOTE() {
			set.add(CRWIKIQUOTE);
			return this;
		}

		public Builder CRWIKTIONARY() {
			set.add(CRWIKTIONARY);
			return this;
		}

		public Builder CSBWIKI() {
			set.add(CSBWIKI);
			return this;
		}

		public Builder CSBWIKTIONARY() {
			set.add(CSBWIKTIONARY);
			return this;
		}

		public Builder CSWIKI() {
			set.add(CSWIKI);
			return this;
		}

		public Builder CSWIKIBOOKS() {
			set.add(CSWIKIBOOKS);
			return this;
		}

		public Builder CSWIKINEWS() {
			set.add(CSWIKINEWS);
			return this;
		}

		public Builder CSWIKIQUOTE() {
			set.add(CSWIKIQUOTE);
			return this;
		}

		public Builder CSWIKISOURCE() {
			set.add(CSWIKISOURCE);
			return this;
		}

		public Builder CSWIKIVERSITY() {
			set.add(CSWIKIVERSITY);
			return this;
		}

		public Builder CSWIKIVOYAGE() {
			set.add(CSWIKIVOYAGE);
			return this;
		}

		public Builder CSWIKTIONARY() {
			set.add(CSWIKTIONARY);
			return this;
		}

		public Builder CUWIKI() {
			set.add(CUWIKI);
			return this;
		}

		public Builder CVWIKI() {
			set.add(CVWIKI);
			return this;
		}

		public Builder CVWIKIBOOKS() {
			set.add(CVWIKIBOOKS);
			return this;
		}

		public Builder CYWIKI() {
			set.add(CYWIKI);
			return this;
		}

		public Builder CYWIKIBOOKS() {
			set.add(CYWIKIBOOKS);
			return this;
		}

		public Builder CYWIKIQUOTE() {
			set.add(CYWIKIQUOTE);
			return this;
		}

		public Builder CYWIKISOURCE() {
			set.add(CYWIKISOURCE);
			return this;
		}

		public Builder CYWIKTIONARY() {
			set.add(CYWIKTIONARY);
			return this;
		}

		public Builder DAGWIKI() {
			set.add(DAGWIKI);
			return this;
		}

		public Builder DAWIKI() {
			set.add(DAWIKI);
			return this;
		}

		public Builder DAWIKIBOOKS() {
			set.add(DAWIKIBOOKS);
			return this;
		}

		public Builder DAWIKIQUOTE() {
			set.add(DAWIKIQUOTE);
			return this;
		}

		public Builder DAWIKISOURCE() {
			set.add(DAWIKISOURCE);
			return this;
		}

		public Builder DAWIKTIONARY() {
			set.add(DAWIKTIONARY);
			return this;
		}

		public Builder DEWIKI() {
			set.add(DEWIKI);
			return this;
		}

		public Builder DEWIKIBOOKS() {
			set.add(DEWIKIBOOKS);
			return this;
		}

		public Builder DEWIKINEWS() {
			set.add(DEWIKINEWS);
			return this;
		}

		public Builder DEWIKIQUOTE() {
			set.add(DEWIKIQUOTE);
			return this;
		}

		public Builder DEWIKISOURCE() {
			set.add(DEWIKISOURCE);
			return this;
		}

		public Builder DEWIKIVERSITY() {
			set.add(DEWIKIVERSITY);
			return this;
		}

		public Builder DEWIKIVOYAGE() {
			set.add(DEWIKIVOYAGE);
			return this;
		}

		public Builder DEWIKTIONARY() {
			set.add(DEWIKTIONARY);
			return this;
		}

		public Builder DGAWIKI() {
			set.add(DGAWIKI);
			return this;
		}

		public Builder DINWIKI() {
			set.add(DINWIKI);
			return this;
		}

		public Builder DIQWIKI() {
			set.add(DIQWIKI);
			return this;
		}

		public Builder DIQWIKTIONARY() {
			set.add(DIQWIKTIONARY);
			return this;
		}

		public Builder DSBWIKI() {
			set.add(DSBWIKI);
			return this;
		}

		public Builder DTPWIKI() {
			set.add(DTPWIKI);
			return this;
		}

		public Builder DTYWIKI() {
			set.add(DTYWIKI);
			return this;
		}

		public Builder DVWIKI() {
			set.add(DVWIKI);
			return this;
		}

		public Builder DVWIKTIONARY() {
			set.add(DVWIKTIONARY);
			return this;
		}

		public Builder DZWIKI() {
			set.add(DZWIKI);
			return this;
		}

		public Builder DZWIKTIONARY() {
			set.add(DZWIKTIONARY);
			return this;
		}

		public Builder EEWIKI() {
			set.add(EEWIKI);
			return this;
		}

		public Builder ELWIKI() {
			set.add(ELWIKI);
			return this;
		}

		public Builder ELWIKIBOOKS() {
			set.add(ELWIKIBOOKS);
			return this;
		}

		public Builder ELWIKINEWS() {
			set.add(ELWIKINEWS);
			return this;
		}

		public Builder ELWIKIQUOTE() {
			set.add(ELWIKIQUOTE);
			return this;
		}

		public Builder ELWIKISOURCE() {
			set.add(ELWIKISOURCE);
			return this;
		}

		public Builder ELWIKIVERSITY() {
			set.add(ELWIKIVERSITY);
			return this;
		}

		public Builder ELWIKIVOYAGE() {
			set.add(ELWIKIVOYAGE);
			return this;
		}

		public Builder ELWIKTIONARY() {
			set.add(ELWIKTIONARY);
			return this;
		}

		public Builder EMLWIKI() {
			set.add(EMLWIKI);
			return this;
		}

		public Builder ENWIKI() {
			set.add(ENWIKI);
			return this;
		}

		public Builder ENWIKIBOOKS() {
			set.add(ENWIKIBOOKS);
			return this;
		}

		public Builder ENWIKINEWS() {
			set.add(ENWIKINEWS);
			return this;
		}

		public Builder ENWIKIQUOTE() {
			set.add(ENWIKIQUOTE);
			return this;
		}

		public Builder ENWIKISOURCE() {
			set.add(ENWIKISOURCE);
			return this;
		}

		public Builder ENWIKIVERSITY() {
			set.add(ENWIKIVERSITY);
			return this;
		}

		public Builder ENWIKIVOYAGE() {
			set.add(ENWIKIVOYAGE);
			return this;
		}

		public Builder ENWIKTIONARY() {
			set.add(ENWIKTIONARY);
			return this;
		}

		public Builder EOWIKI() {
			set.add(EOWIKI);
			return this;
		}

		public Builder EOWIKIBOOKS() {
			set.add(EOWIKIBOOKS);
			return this;
		}

		public Builder EOWIKINEWS() {
			set.add(EOWIKINEWS);
			return this;
		}

		public Builder EOWIKIQUOTE() {
			set.add(EOWIKIQUOTE);
			return this;
		}

		public Builder EOWIKISOURCE() {
			set.add(EOWIKISOURCE);
			return this;
		}

		public Builder EOWIKIVOYAGE() {
			set.add(EOWIKIVOYAGE);
			return this;
		}

		public Builder EOWIKTIONARY() {
			set.add(EOWIKTIONARY);
			return this;
		}

		public Builder ESWIKI() {
			set.add(ESWIKI);
			return this;
		}

		public Builder ESWIKIBOOKS() {
			set.add(ESWIKIBOOKS);
			return this;
		}

		public Builder ESWIKINEWS() {
			set.add(ESWIKINEWS);
			return this;
		}

		public Builder ESWIKIQUOTE() {
			set.add(ESWIKIQUOTE);
			return this;
		}

		public Builder ESWIKISOURCE() {
			set.add(ESWIKISOURCE);
			return this;
		}

		public Builder ESWIKIVERSITY() {
			set.add(ESWIKIVERSITY);
			return this;
		}

		public Builder ESWIKIVOYAGE() {
			set.add(ESWIKIVOYAGE);
			return this;
		}

		public Builder ESWIKTIONARY() {
			set.add(ESWIKTIONARY);
			return this;
		}

		public Builder ETWIKI() {
			set.add(ETWIKI);
			return this;
		}

		public Builder ETWIKIBOOKS() {
			set.add(ETWIKIBOOKS);
			return this;
		}

		public Builder ETWIKIQUOTE() {
			set.add(ETWIKIQUOTE);
			return this;
		}

		public Builder ETWIKISOURCE() {
			set.add(ETWIKISOURCE);
			return this;
		}

		public Builder ETWIKTIONARY() {
			set.add(ETWIKTIONARY);
			return this;
		}

		public Builder EUWIKI() {
			set.add(EUWIKI);
			return this;
		}

		public Builder EUWIKIBOOKS() {
			set.add(EUWIKIBOOKS);
			return this;
		}

		public Builder EUWIKIQUOTE() {
			set.add(EUWIKIQUOTE);
			return this;
		}

		public Builder EUWIKISOURCE() {
			set.add(EUWIKISOURCE);
			return this;
		}

		public Builder EUWIKTIONARY() {
			set.add(EUWIKTIONARY);
			return this;
		}

		public Builder EXTWIKI() {
			set.add(EXTWIKI);
			return this;
		}

		public Builder FATWIKI() {
			set.add(FATWIKI);
			return this;
		}

		public Builder FAWIKI() {
			set.add(FAWIKI);
			return this;
		}

		public Builder FAWIKIBOOKS() {
			set.add(FAWIKIBOOKS);
			return this;
		}

		public Builder FAWIKINEWS() {
			set.add(FAWIKINEWS);
			return this;
		}

		public Builder FAWIKIQUOTE() {
			set.add(FAWIKIQUOTE);
			return this;
		}

		public Builder FAWIKISOURCE() {
			set.add(FAWIKISOURCE);
			return this;
		}

		public Builder FAWIKIVOYAGE() {
			set.add(FAWIKIVOYAGE);
			return this;
		}

		public Builder FAWIKTIONARY() {
			set.add(FAWIKTIONARY);
			return this;
		}

		public Builder FFWIKI() {
			set.add(FFWIKI);
			return this;
		}

		public Builder FIU_VROWIKI() {
			set.add(FIU_VROWIKI);
			return this;
		}

		public Builder FIWIKI() {
			set.add(FIWIKI);
			return this;
		}

		public Builder FIWIKIBOOKS() {
			set.add(FIWIKIBOOKS);
			return this;
		}

		public Builder FIWIKINEWS() {
			set.add(FIWIKINEWS);
			return this;
		}

		public Builder FIWIKIQUOTE() {
			set.add(FIWIKIQUOTE);
			return this;
		}

		public Builder FIWIKISOURCE() {
			set.add(FIWIKISOURCE);
			return this;
		}

		public Builder FIWIKIVERSITY() {
			set.add(FIWIKIVERSITY);
			return this;
		}

		public Builder FIWIKIVOYAGE() {
			set.add(FIWIKIVOYAGE);
			return this;
		}

		public Builder FIWIKTIONARY() {
			set.add(FIWIKTIONARY);
			return this;
		}

		public Builder FJWIKI() {
			set.add(FJWIKI);
			return this;
		}

		public Builder FJWIKTIONARY() {
			set.add(FJWIKTIONARY);
			return this;
		}

		public Builder FONWIKI() {
			set.add(FONWIKI);
			return this;
		}

		public Builder FOUNDATIONWIKI() {
			set.add(FOUNDATIONWIKI);
			return this;
		}

		public Builder FOWIKI() {
			set.add(FOWIKI);
			return this;
		}

		public Builder FOWIKISOURCE() {
			set.add(FOWIKISOURCE);
			return this;
		}

		public Builder FOWIKTIONARY() {
			set.add(FOWIKTIONARY);
			return this;
		}

		public Builder FRPWIKI() {
			set.add(FRPWIKI);
			return this;
		}

		public Builder FRRWIKI() {
			set.add(FRRWIKI);
			return this;
		}

		public Builder FRWIKI() {
			set.add(FRWIKI);
			return this;
		}

		public Builder FRWIKIBOOKS() {
			set.add(FRWIKIBOOKS);
			return this;
		}

		public Builder FRWIKINEWS() {
			set.add(FRWIKINEWS);
			return this;
		}

		public Builder FRWIKIQUOTE() {
			set.add(FRWIKIQUOTE);
			return this;
		}

		public Builder FRWIKISOURCE() {
			set.add(FRWIKISOURCE);
			return this;
		}

		public Builder FRWIKIVERSITY() {
			set.add(FRWIKIVERSITY);
			return this;
		}

		public Builder FRWIKIVOYAGE() {
			set.add(FRWIKIVOYAGE);
			return this;
		}

		public Builder FRWIKTIONARY() {
			set.add(FRWIKTIONARY);
			return this;
		}

		public Builder FURWIKI() {
			set.add(FURWIKI);
			return this;
		}

		public Builder FYWIKI() {
			set.add(FYWIKI);
			return this;
		}

		public Builder FYWIKIBOOKS() {
			set.add(FYWIKIBOOKS);
			return this;
		}

		public Builder FYWIKTIONARY() {
			set.add(FYWIKTIONARY);
			return this;
		}

		public Builder GAGWIKI() {
			set.add(GAGWIKI);
			return this;
		}

		public Builder GANWIKI() {
			set.add(GANWIKI);
			return this;
		}

		public Builder GAWIKI() {
			set.add(GAWIKI);
			return this;
		}

		public Builder GAWIKIBOOKS() {
			set.add(GAWIKIBOOKS);
			return this;
		}

		public Builder GAWIKIQUOTE() {
			set.add(GAWIKIQUOTE);
			return this;
		}

		public Builder GAWIKTIONARY() {
			set.add(GAWIKTIONARY);
			return this;
		}

		public Builder GCRWIKI() {
			set.add(GCRWIKI);
			return this;
		}

		public Builder GDWIKI() {
			set.add(GDWIKI);
			return this;
		}

		public Builder GDWIKTIONARY() {
			set.add(GDWIKTIONARY);
			return this;
		}

		public Builder GLKWIKI() {
			set.add(GLKWIKI);
			return this;
		}

		public Builder GLWIKI() {
			set.add(GLWIKI);
			return this;
		}

		public Builder GLWIKIBOOKS() {
			set.add(GLWIKIBOOKS);
			return this;
		}

		public Builder GLWIKIQUOTE() {
			set.add(GLWIKIQUOTE);
			return this;
		}

		public Builder GLWIKISOURCE() {
			set.add(GLWIKISOURCE);
			return this;
		}

		public Builder GLWIKTIONARY() {
			set.add(GLWIKTIONARY);
			return this;
		}

		public Builder GNWIKI() {
			set.add(GNWIKI);
			return this;
		}

		public Builder GNWIKIBOOKS() {
			set.add(GNWIKIBOOKS);
			return this;
		}

		public Builder GNWIKTIONARY() {
			set.add(GNWIKTIONARY);
			return this;
		}

		public Builder GOMWIKI() {
			set.add(GOMWIKI);
			return this;
		}

		public Builder GOMWIKTIONARY() {
			set.add(GOMWIKTIONARY);
			return this;
		}

		public Builder GORWIKI() {
			set.add(GORWIKI);
			return this;
		}

		public Builder GORWIKIQUOTE() {
			set.add(GORWIKIQUOTE);
			return this;
		}

		public Builder GORWIKTIONARY() {
			set.add(GORWIKTIONARY);
			return this;
		}

		public Builder GOTWIKI() {
			set.add(GOTWIKI);
			return this;
		}

		public Builder GOTWIKIBOOKS() {
			set.add(GOTWIKIBOOKS);
			return this;
		}

		public Builder GPEWIKI() {
			set.add(GPEWIKI);
			return this;
		}

		public Builder GUCWIKI() {
			set.add(GUCWIKI);
			return this;
		}

		public Builder GURWIKI() {
			set.add(GURWIKI);
			return this;
		}

		public Builder GUWIKI() {
			set.add(GUWIKI);
			return this;
		}

		public Builder GUWIKIBOOKS() {
			set.add(GUWIKIBOOKS);
			return this;
		}

		public Builder GUWIKIQUOTE() {
			set.add(GUWIKIQUOTE);
			return this;
		}

		public Builder GUWIKISOURCE() {
			set.add(GUWIKISOURCE);
			return this;
		}

		public Builder GUWIKTIONARY() {
			set.add(GUWIKTIONARY);
			return this;
		}

		public Builder GUWWIKI() {
			set.add(GUWWIKI);
			return this;
		}

		public Builder GUWWIKINEWS() {
			set.add(GUWWIKINEWS);
			return this;
		}

		public Builder GUWWIKIQUOTE() {
			set.add(GUWWIKIQUOTE);
			return this;
		}

		public Builder GUWWIKTIONARY() {
			set.add(GUWWIKTIONARY);
			return this;
		}

		public Builder GVWIKI() {
			set.add(GVWIKI);
			return this;
		}

		public Builder GVWIKTIONARY() {
			set.add(GVWIKTIONARY);
			return this;
		}

		public Builder HAKWIKI() {
			set.add(HAKWIKI);
			return this;
		}

		public Builder HAWIKI() {
			set.add(HAWIKI);
			return this;
		}

		public Builder HAWIKTIONARY() {
			set.add(HAWIKTIONARY);
			return this;
		}

		public Builder HAWWIKI() {
			set.add(HAWWIKI);
			return this;
		}

		public Builder HEWIKI() {
			set.add(HEWIKI);
			return this;
		}

		public Builder HEWIKIBOOKS() {
			set.add(HEWIKIBOOKS);
			return this;
		}

		public Builder HEWIKINEWS() {
			set.add(HEWIKINEWS);
			return this;
		}

		public Builder HEWIKIQUOTE() {
			set.add(HEWIKIQUOTE);
			return this;
		}

		public Builder HEWIKISOURCE() {
			set.add(HEWIKISOURCE);
			return this;
		}

		public Builder HEWIKIVOYAGE() {
			set.add(HEWIKIVOYAGE);
			return this;
		}

		public Builder HEWIKTIONARY() {
			set.add(HEWIKTIONARY);
			return this;
		}

		public Builder HIFWIKI() {
			set.add(HIFWIKI);
			return this;
		}

		public Builder HIFWIKTIONARY() {
			set.add(HIFWIKTIONARY);
			return this;
		}

		public Builder HIWIKI() {
			set.add(HIWIKI);
			return this;
		}

		public Builder HIWIKIBOOKS() {
			set.add(HIWIKIBOOKS);
			return this;
		}

		public Builder HIWIKIQUOTE() {
			set.add(HIWIKIQUOTE);
			return this;
		}

		public Builder HIWIKISOURCE() {
			set.add(HIWIKISOURCE);
			return this;
		}

		public Builder HIWIKIVERSITY() {
			set.add(HIWIKIVERSITY);
			return this;
		}

		public Builder HIWIKIVOYAGE() {
			set.add(HIWIKIVOYAGE);
			return this;
		}

		public Builder HIWIKTIONARY() {
			set.add(HIWIKTIONARY);
			return this;
		}

		public Builder HOWIKI() {
			set.add(HOWIKI);
			return this;
		}

		public Builder HRWIKI() {
			set.add(HRWIKI);
			return this;
		}

		public Builder HRWIKIBOOKS() {
			set.add(HRWIKIBOOKS);
			return this;
		}

		public Builder HRWIKIQUOTE() {
			set.add(HRWIKIQUOTE);
			return this;
		}

		public Builder HRWIKISOURCE() {
			set.add(HRWIKISOURCE);
			return this;
		}

		public Builder HRWIKTIONARY() {
			set.add(HRWIKTIONARY);
			return this;
		}

		public Builder HSBWIKI() {
			set.add(HSBWIKI);
			return this;
		}

		public Builder HSBWIKTIONARY() {
			set.add(HSBWIKTIONARY);
			return this;
		}

		public Builder HTWIKI() {
			set.add(HTWIKI);
			return this;
		}

		public Builder HTWIKISOURCE() {
			set.add(HTWIKISOURCE);
			return this;
		}

		public Builder HUWIKI() {
			set.add(HUWIKI);
			return this;
		}

		public Builder HUWIKIBOOKS() {
			set.add(HUWIKIBOOKS);
			return this;
		}

		public Builder HUWIKINEWS() {
			set.add(HUWIKINEWS);
			return this;
		}

		public Builder HUWIKIQUOTE() {
			set.add(HUWIKIQUOTE);
			return this;
		}

		public Builder HUWIKISOURCE() {
			set.add(HUWIKISOURCE);
			return this;
		}

		public Builder HUWIKTIONARY() {
			set.add(HUWIKTIONARY);
			return this;
		}

		public Builder HYWIKI() {
			set.add(HYWIKI);
			return this;
		}

		public Builder HYWIKIBOOKS() {
			set.add(HYWIKIBOOKS);
			return this;
		}

		public Builder HYWIKIQUOTE() {
			set.add(HYWIKIQUOTE);
			return this;
		}

		public Builder HYWIKISOURCE() {
			set.add(HYWIKISOURCE);
			return this;
		}

		public Builder HYWIKTIONARY() {
			set.add(HYWIKTIONARY);
			return this;
		}

		public Builder HYWWIKI() {
			set.add(HYWWIKI);
			return this;
		}

		public Builder HZWIKI() {
			set.add(HZWIKI);
			return this;
		}

		public Builder IAWIKI() {
			set.add(IAWIKI);
			return this;
		}

		public Builder IAWIKIBOOKS() {
			set.add(IAWIKIBOOKS);
			return this;
		}

		public Builder IAWIKTIONARY() {
			set.add(IAWIKTIONARY);
			return this;
		}

		public Builder IBAWIKI() {
			set.add(IBAWIKI);
			return this;
		}

		public Builder IDWIKI() {
			set.add(IDWIKI);
			return this;
		}

		public Builder IDWIKIBOOKS() {
			set.add(IDWIKIBOOKS);
			return this;
		}

		public Builder IDWIKIQUOTE() {
			set.add(IDWIKIQUOTE);
			return this;
		}

		public Builder IDWIKISOURCE() {
			set.add(IDWIKISOURCE);
			return this;
		}

		public Builder IDWIKIVOYAGE() {
			set.add(IDWIKIVOYAGE);
			return this;
		}

		public Builder IDWIKTIONARY() {
			set.add(IDWIKTIONARY);
			return this;
		}

		public Builder IEWIKI() {
			set.add(IEWIKI);
			return this;
		}

		public Builder IEWIKIBOOKS() {
			set.add(IEWIKIBOOKS);
			return this;
		}

		public Builder IEWIKTIONARY() {
			set.add(IEWIKTIONARY);
			return this;
		}

		public Builder IGLWIKI() {
			set.add(IGLWIKI);
			return this;
		}

		public Builder IGWIKI() {
			set.add(IGWIKI);
			return this;
		}

		public Builder IGWIKIQUOTE() {
			set.add(IGWIKIQUOTE);
			return this;
		}

		public Builder IGWIKTIONARY() {
			set.add(IGWIKTIONARY);
			return this;
		}

		public Builder IIWIKI() {
			set.add(IIWIKI);
			return this;
		}

		public Builder IKWIKI() {
			set.add(IKWIKI);
			return this;
		}

		public Builder IKWIKTIONARY() {
			set.add(IKWIKTIONARY);
			return this;
		}

		public Builder ILOWIKI() {
			set.add(ILOWIKI);
			return this;
		}

		public Builder INHWIKI() {
			set.add(INHWIKI);
			return this;
		}

		public Builder IOWIKI() {
			set.add(IOWIKI);
			return this;
		}

		public Builder IOWIKTIONARY() {
			set.add(IOWIKTIONARY);
			return this;
		}

		public Builder ISVWIKI() {
			set.add(ISVWIKI);
			return this;
		}

		public Builder ISWIKI() {
			set.add(ISWIKI);
			return this;
		}

		public Builder ISWIKIBOOKS() {
			set.add(ISWIKIBOOKS);
			return this;
		}

		public Builder ISWIKIQUOTE() {
			set.add(ISWIKIQUOTE);
			return this;
		}

		public Builder ISWIKISOURCE() {
			set.add(ISWIKISOURCE);
			return this;
		}

		public Builder ISWIKTIONARY() {
			set.add(ISWIKTIONARY);
			return this;
		}

		public Builder ITWIKI() {
			set.add(ITWIKI);
			return this;
		}

		public Builder ITWIKIBOOKS() {
			set.add(ITWIKIBOOKS);
			return this;
		}

		public Builder ITWIKINEWS() {
			set.add(ITWIKINEWS);
			return this;
		}

		public Builder ITWIKIQUOTE() {
			set.add(ITWIKIQUOTE);
			return this;
		}

		public Builder ITWIKISOURCE() {
			set.add(ITWIKISOURCE);
			return this;
		}

		public Builder ITWIKIVERSITY() {
			set.add(ITWIKIVERSITY);
			return this;
		}

		public Builder ITWIKIVOYAGE() {
			set.add(ITWIKIVOYAGE);
			return this;
		}

		public Builder ITWIKTIONARY() {
			set.add(ITWIKTIONARY);
			return this;
		}

		public Builder IUWIKI() {
			set.add(IUWIKI);
			return this;
		}

		public Builder IUWIKTIONARY() {
			set.add(IUWIKTIONARY);
			return this;
		}

		public Builder JAMWIKI() {
			set.add(JAMWIKI);
			return this;
		}

		public Builder JAWIKI() {
			set.add(JAWIKI);
			return this;
		}

		public Builder JAWIKIBOOKS() {
			set.add(JAWIKIBOOKS);
			return this;
		}

		public Builder JAWIKINEWS() {
			set.add(JAWIKINEWS);
			return this;
		}

		public Builder JAWIKIQUOTE() {
			set.add(JAWIKIQUOTE);
			return this;
		}

		public Builder JAWIKISOURCE() {
			set.add(JAWIKISOURCE);
			return this;
		}

		public Builder JAWIKIVERSITY() {
			set.add(JAWIKIVERSITY);
			return this;
		}

		public Builder JAWIKIVOYAGE() {
			set.add(JAWIKIVOYAGE);
			return this;
		}

		public Builder JAWIKTIONARY() {
			set.add(JAWIKTIONARY);
			return this;
		}

		public Builder JBOWIKI() {
			set.add(JBOWIKI);
			return this;
		}

		public Builder JBOWIKTIONARY() {
			set.add(JBOWIKTIONARY);
			return this;
		}

		public Builder JVWIKI() {
			set.add(JVWIKI);
			return this;
		}

		public Builder JVWIKISOURCE() {
			set.add(JVWIKISOURCE);
			return this;
		}

		public Builder JVWIKTIONARY() {
			set.add(JVWIKTIONARY);
			return this;
		}

		public Builder KAAWIKI() {
			set.add(KAAWIKI);
			return this;
		}

		public Builder KAAWIKTIONARY() {
			set.add(KAAWIKTIONARY);
			return this;
		}

		public Builder KABWIKI() {
			set.add(KABWIKI);
			return this;
		}

		public Builder KAIWIKI() {
			set.add(KAIWIKI);
			return this;
		}

		public Builder KAJWIKI() {
			set.add(KAJWIKI);
			return this;
		}

		public Builder KAWIKI() {
			set.add(KAWIKI);
			return this;
		}

		public Builder KAWIKIBOOKS() {
			set.add(KAWIKIBOOKS);
			return this;
		}

		public Builder KAWIKIQUOTE() {
			set.add(KAWIKIQUOTE);
			return this;
		}

		public Builder KAWIKISOURCE() {
			set.add(KAWIKISOURCE);
			return this;
		}

		public Builder KAWIKTIONARY() {
			set.add(KAWIKTIONARY);
			return this;
		}

		public Builder KBDWIKI() {
			set.add(KBDWIKI);
			return this;
		}

		public Builder KBDWIKTIONARY() {
			set.add(KBDWIKTIONARY);
			return this;
		}

		public Builder KBPWIKI() {
			set.add(KBPWIKI);
			return this;
		}

		public Builder KCGWIKI() {
			set.add(KCGWIKI);
			return this;
		}

		public Builder KCGWIKTIONARY() {
			set.add(KCGWIKTIONARY);
			return this;
		}

		public Builder KGEWIKI() {
			set.add(KGEWIKI);
			return this;
		}

		public Builder KGWIKI() {
			set.add(KGWIKI);
			return this;
		}

		public Builder KIWIKI() {
			set.add(KIWIKI);
			return this;
		}

		public Builder KJWIKI() {
			set.add(KJWIKI);
			return this;
		}

		public Builder KKWIKI() {
			set.add(KKWIKI);
			return this;
		}

		public Builder KKWIKIBOOKS() {
			set.add(KKWIKIBOOKS);
			return this;
		}

		public Builder KKWIKIQUOTE() {
			set.add(KKWIKIQUOTE);
			return this;
		}

		public Builder KKWIKTIONARY() {
			set.add(KKWIKTIONARY);
			return this;
		}

		public Builder KLWIKI() {
			set.add(KLWIKI);
			return this;
		}

		public Builder KLWIKTIONARY() {
			set.add(KLWIKTIONARY);
			return this;
		}

		public Builder KMWIKI() {
			set.add(KMWIKI);
			return this;
		}

		public Builder KMWIKIBOOKS() {
			set.add(KMWIKIBOOKS);
			return this;
		}

		public Builder KMWIKTIONARY() {
			set.add(KMWIKTIONARY);
			return this;
		}

		public Builder KNCWIKI() {
			set.add(KNCWIKI);
			return this;
		}

		public Builder KNWIKI() {
			set.add(KNWIKI);
			return this;
		}

		public Builder KNWIKIBOOKS() {
			set.add(KNWIKIBOOKS);
			return this;
		}

		public Builder KNWIKIQUOTE() {
			set.add(KNWIKIQUOTE);
			return this;
		}

		public Builder KNWIKISOURCE() {
			set.add(KNWIKISOURCE);
			return this;
		}

		public Builder KNWIKTIONARY() {
			set.add(KNWIKTIONARY);
			return this;
		}

		public Builder KOIWIKI() {
			set.add(KOIWIKI);
			return this;
		}

		public Builder KOWIKI() {
			set.add(KOWIKI);
			return this;
		}

		public Builder KOWIKIBOOKS() {
			set.add(KOWIKIBOOKS);
			return this;
		}

		public Builder KOWIKINEWS() {
			set.add(KOWIKINEWS);
			return this;
		}

		public Builder KOWIKIQUOTE() {
			set.add(KOWIKIQUOTE);
			return this;
		}

		public Builder KOWIKISOURCE() {
			set.add(KOWIKISOURCE);
			return this;
		}

		public Builder KOWIKIVERSITY() {
			set.add(KOWIKIVERSITY);
			return this;
		}

		public Builder KOWIKTIONARY() {
			set.add(KOWIKTIONARY);
			return this;
		}

		public Builder KRCWIKI() {
			set.add(KRCWIKI);
			return this;
		}

		public Builder KRWIKI() {
			set.add(KRWIKI);
			return this;
		}

		public Builder KRWIKIQUOTE() {
			set.add(KRWIKIQUOTE);
			return this;
		}

		public Builder KSHWIKI() {
			set.add(KSHWIKI);
			return this;
		}

		public Builder KSWIKI() {
			set.add(KSWIKI);
			return this;
		}

		public Builder KSWIKIBOOKS() {
			set.add(KSWIKIBOOKS);
			return this;
		}

		public Builder KSWIKIQUOTE() {
			set.add(KSWIKIQUOTE);
			return this;
		}

		public Builder KSWIKTIONARY() {
			set.add(KSWIKTIONARY);
			return this;
		}

		public Builder KUSWIKI() {
			set.add(KUSWIKI);
			return this;
		}

		public Builder KUWIKI() {
			set.add(KUWIKI);
			return this;
		}

		public Builder KUWIKIBOOKS() {
			set.add(KUWIKIBOOKS);
			return this;
		}

		public Builder KUWIKIQUOTE() {
			set.add(KUWIKIQUOTE);
			return this;
		}

		public Builder KUWIKTIONARY() {
			set.add(KUWIKTIONARY);
			return this;
		}

		public Builder KVWIKI() {
			set.add(KVWIKI);
			return this;
		}

		public Builder KWWIKI() {
			set.add(KWWIKI);
			return this;
		}

		public Builder KWWIKIQUOTE() {
			set.add(KWWIKIQUOTE);
			return this;
		}

		public Builder KWWIKTIONARY() {
			set.add(KWWIKTIONARY);
			return this;
		}

		public Builder KYWIKI() {
			set.add(KYWIKI);
			return this;
		}

		public Builder KYWIKIBOOKS() {
			set.add(KYWIKIBOOKS);
			return this;
		}

		public Builder KYWIKIQUOTE() {
			set.add(KYWIKIQUOTE);
			return this;
		}

		public Builder KYWIKTIONARY() {
			set.add(KYWIKTIONARY);
			return this;
		}

		public Builder LADWIKI() {
			set.add(LADWIKI);
			return this;
		}

		public Builder LAWIKI() {
			set.add(LAWIKI);
			return this;
		}

		public Builder LAWIKIBOOKS() {
			set.add(LAWIKIBOOKS);
			return this;
		}

		public Builder LAWIKIQUOTE() {
			set.add(LAWIKIQUOTE);
			return this;
		}

		public Builder LAWIKISOURCE() {
			set.add(LAWIKISOURCE);
			return this;
		}

		public Builder LAWIKTIONARY() {
			set.add(LAWIKTIONARY);
			return this;
		}

		public Builder LBEWIKI() {
			set.add(LBEWIKI);
			return this;
		}

		public Builder LBWIKI() {
			set.add(LBWIKI);
			return this;
		}

		public Builder LBWIKIBOOKS() {
			set.add(LBWIKIBOOKS);
			return this;
		}

		public Builder LBWIKIQUOTE() {
			set.add(LBWIKIQUOTE);
			return this;
		}

		public Builder LBWIKTIONARY() {
			set.add(LBWIKTIONARY);
			return this;
		}

		public Builder LEZWIKI() {
			set.add(LEZWIKI);
			return this;
		}

		public Builder LFNWIKI() {
			set.add(LFNWIKI);
			return this;
		}

		public Builder LGWIKI() {
			set.add(LGWIKI);
			return this;
		}

		public Builder LIJWIKI() {
			set.add(LIJWIKI);
			return this;
		}

		public Builder LIJWIKISOURCE() {
			set.add(LIJWIKISOURCE);
			return this;
		}

		public Builder LIWIKI() {
			set.add(LIWIKI);
			return this;
		}

		public Builder LIWIKIBOOKS() {
			set.add(LIWIKIBOOKS);
			return this;
		}

		public Builder LIWIKINEWS() {
			set.add(LIWIKINEWS);
			return this;
		}

		public Builder LIWIKIQUOTE() {
			set.add(LIWIKIQUOTE);
			return this;
		}

		public Builder LIWIKISOURCE() {
			set.add(LIWIKISOURCE);
			return this;
		}

		public Builder LIWIKTIONARY() {
			set.add(LIWIKTIONARY);
			return this;
		}

		public Builder LLDWIKI() {
			set.add(LLDWIKI);
			return this;
		}

		public Builder LMOWIKI() {
			set.add(LMOWIKI);
			return this;
		}

		public Builder LMOWIKTIONARY() {
			set.add(LMOWIKTIONARY);
			return this;
		}

		public Builder LNWIKI() {
			set.add(LNWIKI);
			return this;
		}

		public Builder LNWIKIBOOKS() {
			set.add(LNWIKIBOOKS);
			return this;
		}

		public Builder LNWIKTIONARY() {
			set.add(LNWIKTIONARY);
			return this;
		}

		public Builder LOWIKI() {
			set.add(LOWIKI);
			return this;
		}

		public Builder LOWIKTIONARY() {
			set.add(LOWIKTIONARY);
			return this;
		}

		public Builder LRCWIKI() {
			set.add(LRCWIKI);
			return this;
		}

		public Builder LTGWIKI() {
			set.add(LTGWIKI);
			return this;
		}

		public Builder LTWIKI() {
			set.add(LTWIKI);
			return this;
		}

		public Builder LTWIKIBOOKS() {
			set.add(LTWIKIBOOKS);
			return this;
		}

		public Builder LTWIKIQUOTE() {
			set.add(LTWIKIQUOTE);
			return this;
		}

		public Builder LTWIKISOURCE() {
			set.add(LTWIKISOURCE);
			return this;
		}

		public Builder LTWIKTIONARY() {
			set.add(LTWIKTIONARY);
			return this;
		}

		public Builder LVWIKI() {
			set.add(LVWIKI);
			return this;
		}

		public Builder LVWIKIBOOKS() {
			set.add(LVWIKIBOOKS);
			return this;
		}

		public Builder LVWIKTIONARY() {
			set.add(LVWIKTIONARY);
			return this;
		}

		public Builder MADWIKI() {
			set.add(MADWIKI);
			return this;
		}

		public Builder MADWIKISOURCE() {
			set.add(MADWIKISOURCE);
			return this;
		}

		public Builder MADWIKTIONARY() {
			set.add(MADWIKTIONARY);
			return this;
		}

		public Builder MAGWIKI() {
			set.add(MAGWIKI);
			return this;
		}

		public Builder MAIWIKI() {
			set.add(MAIWIKI);
			return this;
		}

		public Builder MAP_BMSWIKI() {
			set.add(MAP_BMSWIKI);
			return this;
		}

		public Builder MDFWIKI() {
			set.add(MDFWIKI);
			return this;
		}

		public Builder MEDIAWIKIWIKI() {
			set.add(MEDIAWIKIWIKI);
			return this;
		}

		public Builder METAWIKI() {
			set.add(METAWIKI);
			return this;
		}

		public Builder MGWIKI() {
			set.add(MGWIKI);
			return this;
		}

		public Builder MGWIKIBOOKS() {
			set.add(MGWIKIBOOKS);
			return this;
		}

		public Builder MGWIKTIONARY() {
			set.add(MGWIKTIONARY);
			return this;
		}

		public Builder MHRWIKI() {
			set.add(MHRWIKI);
			return this;
		}

		public Builder MHWIKI() {
			set.add(MHWIKI);
			return this;
		}

		public Builder MHWIKTIONARY() {
			set.add(MHWIKTIONARY);
			return this;
		}

		public Builder MINWIKI() {
			set.add(MINWIKI);
			return this;
		}

		public Builder MINWIKIBOOKS() {
			set.add(MINWIKIBOOKS);
			return this;
		}

		public Builder MINWIKIQUOTE() {
			set.add(MINWIKIQUOTE);
			return this;
		}

		public Builder MINWIKISOURCE() {
			set.add(MINWIKISOURCE);
			return this;
		}

		public Builder MINWIKTIONARY() {
			set.add(MINWIKTIONARY);
			return this;
		}

		public Builder MIWIKI() {
			set.add(MIWIKI);
			return this;
		}

		public Builder MIWIKIBOOKS() {
			set.add(MIWIKIBOOKS);
			return this;
		}

		public Builder MIWIKTIONARY() {
			set.add(MIWIKTIONARY);
			return this;
		}

		public Builder MKWIKI() {
			set.add(MKWIKI);
			return this;
		}

		public Builder MKWIKIBOOKS() {
			set.add(MKWIKIBOOKS);
			return this;
		}

		public Builder MKWIKISOURCE() {
			set.add(MKWIKISOURCE);
			return this;
		}

		public Builder MKWIKTIONARY() {
			set.add(MKWIKTIONARY);
			return this;
		}

		public Builder MLWIKI() {
			set.add(MLWIKI);
			return this;
		}

		public Builder MLWIKIBOOKS() {
			set.add(MLWIKIBOOKS);
			return this;
		}

		public Builder MLWIKIQUOTE() {
			set.add(MLWIKIQUOTE);
			return this;
		}

		public Builder MLWIKISOURCE() {
			set.add(MLWIKISOURCE);
			return this;
		}

		public Builder MLWIKIVOYAGE() {
			set.add(MLWIKIVOYAGE);
			return this;
		}

		public Builder MLWIKTIONARY() {
			set.add(MLWIKTIONARY);
			return this;
		}

		public Builder MNIWIKI() {
			set.add(MNIWIKI);
			return this;
		}

		public Builder MNIWIKTIONARY() {
			set.add(MNIWIKTIONARY);
			return this;
		}

		public Builder MNWIKI() {
			set.add(MNWIKI);
			return this;
		}

		public Builder MNWIKIBOOKS() {
			set.add(MNWIKIBOOKS);
			return this;
		}

		public Builder MNWIKTIONARY() {
			set.add(MNWIKTIONARY);
			return this;
		}

		public Builder MNWWIKI() {
			set.add(MNWWIKI);
			return this;
		}

		public Builder MNWWIKTIONARY() {
			set.add(MNWWIKTIONARY);
			return this;
		}

		public Builder MOSWIKI() {
			set.add(MOSWIKI);
			return this;
		}

		public Builder MRJWIKI() {
			set.add(MRJWIKI);
			return this;
		}

		public Builder MRWIKI() {
			set.add(MRWIKI);
			return this;
		}

		public Builder MRWIKIBOOKS() {
			set.add(MRWIKIBOOKS);
			return this;
		}

		public Builder MRWIKIQUOTE() {
			set.add(MRWIKIQUOTE);
			return this;
		}

		public Builder MRWIKISOURCE() {
			set.add(MRWIKISOURCE);
			return this;
		}

		public Builder MRWIKTIONARY() {
			set.add(MRWIKTIONARY);
			return this;
		}

		public Builder MSWIKI() {
			set.add(MSWIKI);
			return this;
		}

		public Builder MSWIKIBOOKS() {
			set.add(MSWIKIBOOKS);
			return this;
		}

		public Builder MSWIKIQUOTE() {
			set.add(MSWIKIQUOTE);
			return this;
		}

		public Builder MSWIKISOURCE() {
			set.add(MSWIKISOURCE);
			return this;
		}

		public Builder MSWIKTIONARY() {
			set.add(MSWIKTIONARY);
			return this;
		}

		public Builder MTWIKI() {
			set.add(MTWIKI);
			return this;
		}

		public Builder MTWIKTIONARY() {
			set.add(MTWIKTIONARY);
			return this;
		}

		public Builder MUSWIKI() {
			set.add(MUSWIKI);
			return this;
		}

		public Builder MWLWIKI() {
			set.add(MWLWIKI);
			return this;
		}

		public Builder MYVWIKI() {
			set.add(MYVWIKI);
			return this;
		}

		public Builder MYWIKI() {
			set.add(MYWIKI);
			return this;
		}

		public Builder MYWIKIBOOKS() {
			set.add(MYWIKIBOOKS);
			return this;
		}

		public Builder MYWIKISOURCE() {
			set.add(MYWIKISOURCE);
			return this;
		}

		public Builder MYWIKTIONARY() {
			set.add(MYWIKTIONARY);
			return this;
		}

		public Builder MZNWIKI() {
			set.add(MZNWIKI);
			return this;
		}

		public Builder NAHWIKI() {
			set.add(NAHWIKI);
			return this;
		}

		public Builder NAHWIKIBOOKS() {
			set.add(NAHWIKIBOOKS);
			return this;
		}

		public Builder NAHWIKTIONARY() {
			set.add(NAHWIKTIONARY);
			return this;
		}

		public Builder NAPWIKI() {
			set.add(NAPWIKI);
			return this;
		}

		public Builder NAPWIKISOURCE() {
			set.add(NAPWIKISOURCE);
			return this;
		}

		public Builder NAWIKI() {
			set.add(NAWIKI);
			return this;
		}

		public Builder NAWIKIBOOKS() {
			set.add(NAWIKIBOOKS);
			return this;
		}

		public Builder NAWIKIQUOTE() {
			set.add(NAWIKIQUOTE);
			return this;
		}

		public Builder NAWIKTIONARY() {
			set.add(NAWIKTIONARY);
			return this;
		}

		public Builder NDS_NLWIKI() {
			set.add(NDS_NLWIKI);
			return this;
		}

		public Builder NDSWIKI() {
			set.add(NDSWIKI);
			return this;
		}

		public Builder NDSWIKIBOOKS() {
			set.add(NDSWIKIBOOKS);
			return this;
		}

		public Builder NDSWIKIQUOTE() {
			set.add(NDSWIKIQUOTE);
			return this;
		}

		public Builder NDSWIKTIONARY() {
			set.add(NDSWIKTIONARY);
			return this;
		}

		public Builder NEWIKI() {
			set.add(NEWIKI);
			return this;
		}

		public Builder NEWIKIBOOKS() {
			set.add(NEWIKIBOOKS);
			return this;
		}

		public Builder NEWIKTIONARY() {
			set.add(NEWIKTIONARY);
			return this;
		}

		public Builder NEWWIKI() {
			set.add(NEWWIKI);
			return this;
		}

		public Builder NGWIKI() {
			set.add(NGWIKI);
			return this;
		}

		public Builder NIAWIKI() {
			set.add(NIAWIKI);
			return this;
		}

		public Builder NIAWIKTIONARY() {
			set.add(NIAWIKTIONARY);
			return this;
		}

		public Builder NLWIKI() {
			set.add(NLWIKI);
			return this;
		}

		public Builder NLWIKIBOOKS() {
			set.add(NLWIKIBOOKS);
			return this;
		}

		public Builder NLWIKINEWS() {
			set.add(NLWIKINEWS);
			return this;
		}

		public Builder NLWIKIQUOTE() {
			set.add(NLWIKIQUOTE);
			return this;
		}

		public Builder NLWIKISOURCE() {
			set.add(NLWIKISOURCE);
			return this;
		}

		public Builder NLWIKIVOYAGE() {
			set.add(NLWIKIVOYAGE);
			return this;
		}

		public Builder NLWIKTIONARY() {
			set.add(NLWIKTIONARY);
			return this;
		}

		public Builder NNWIKI() {
			set.add(NNWIKI);
			return this;
		}

		public Builder NNWIKIQUOTE() {
			set.add(NNWIKIQUOTE);
			return this;
		}

		public Builder NNWIKTIONARY() {
			set.add(NNWIKTIONARY);
			return this;
		}

		public Builder NOVWIKI() {
			set.add(NOVWIKI);
			return this;
		}

		public Builder NOWIKI() {
			set.add(NOWIKI);
			return this;
		}

		public Builder NOWIKIBOOKS() {
			set.add(NOWIKIBOOKS);
			return this;
		}

		public Builder NOWIKINEWS() {
			set.add(NOWIKINEWS);
			return this;
		}

		public Builder NOWIKIQUOTE() {
			set.add(NOWIKIQUOTE);
			return this;
		}

		public Builder NOWIKISOURCE() {
			set.add(NOWIKISOURCE);
			return this;
		}

		public Builder NOWIKTIONARY() {
			set.add(NOWIKTIONARY);
			return this;
		}

		public Builder NQOWIKI() {
			set.add(NQOWIKI);
			return this;
		}

		public Builder NRMWIKI() {
			set.add(NRMWIKI);
			return this;
		}

		public Builder NRWIKI() {
			set.add(NRWIKI);
			return this;
		}

		public Builder NSOWIKI() {
			set.add(NSOWIKI);
			return this;
		}

		public Builder NUPWIKI() {
			set.add(NUPWIKI);
			return this;
		}

		public Builder NVWIKI() {
			set.add(NVWIKI);
			return this;
		}

		public Builder NYWIKI() {
			set.add(NYWIKI);
			return this;
		}

		public Builder OCWIKI() {
			set.add(OCWIKI);
			return this;
		}

		public Builder OCWIKIBOOKS() {
			set.add(OCWIKIBOOKS);
			return this;
		}

		public Builder OCWIKTIONARY() {
			set.add(OCWIKTIONARY);
			return this;
		}

		public Builder OLOWIKI() {
			set.add(OLOWIKI);
			return this;
		}

		public Builder OMWIKI() {
			set.add(OMWIKI);
			return this;
		}

		public Builder OMWIKTIONARY() {
			set.add(OMWIKTIONARY);
			return this;
		}

		public Builder ORWIKI() {
			set.add(ORWIKI);
			return this;
		}

		public Builder ORWIKISOURCE() {
			set.add(ORWIKISOURCE);
			return this;
		}

		public Builder ORWIKTIONARY() {
			set.add(ORWIKTIONARY);
			return this;
		}

		public Builder OSWIKI() {
			set.add(OSWIKI);
			return this;
		}

		public Builder OUTREACHWIKI() {
			set.add(OUTREACHWIKI);
			return this;
		}

		public Builder PAGWIKI() {
			set.add(PAGWIKI);
			return this;
		}

		public Builder PAMWIKI() {
			set.add(PAMWIKI);
			return this;
		}

		public Builder PAPWIKI() {
			set.add(PAPWIKI);
			return this;
		}

		public Builder PAWIKI() {
			set.add(PAWIKI);
			return this;
		}

		public Builder PAWIKIBOOKS() {
			set.add(PAWIKIBOOKS);
			return this;
		}

		public Builder PAWIKISOURCE() {
			set.add(PAWIKISOURCE);
			return this;
		}

		public Builder PAWIKTIONARY() {
			set.add(PAWIKTIONARY);
			return this;
		}

		public Builder PCDWIKI() {
			set.add(PCDWIKI);
			return this;
		}

		public Builder PCMWIKI() {
			set.add(PCMWIKI);
			return this;
		}

		public Builder PCMWIKIQUOTE() {
			set.add(PCMWIKIQUOTE);
			return this;
		}

		public Builder PDCWIKI() {
			set.add(PDCWIKI);
			return this;
		}

		public Builder PFLWIKI() {
			set.add(PFLWIKI);
			return this;
		}

		public Builder PIHWIKI() {
			set.add(PIHWIKI);
			return this;
		}

		public Builder PIWIKI() {
			set.add(PIWIKI);
			return this;
		}

		public Builder PIWIKTIONARY() {
			set.add(PIWIKTIONARY);
			return this;
		}

		public Builder PLWIKI() {
			set.add(PLWIKI);
			return this;
		}

		public Builder PLWIKIBOOKS() {
			set.add(PLWIKIBOOKS);
			return this;
		}

		public Builder PLWIKINEWS() {
			set.add(PLWIKINEWS);
			return this;
		}

		public Builder PLWIKIQUOTE() {
			set.add(PLWIKIQUOTE);
			return this;
		}

		public Builder PLWIKISOURCE() {
			set.add(PLWIKISOURCE);
			return this;
		}

		public Builder PLWIKIVOYAGE() {
			set.add(PLWIKIVOYAGE);
			return this;
		}

		public Builder PLWIKTIONARY() {
			set.add(PLWIKTIONARY);
			return this;
		}

		public Builder PMSWIKI() {
			set.add(PMSWIKI);
			return this;
		}

		public Builder PMSWIKISOURCE() {
			set.add(PMSWIKISOURCE);
			return this;
		}

		public Builder PNBWIKI() {
			set.add(PNBWIKI);
			return this;
		}

		public Builder PNBWIKTIONARY() {
			set.add(PNBWIKTIONARY);
			return this;
		}

		public Builder PNTWIKI() {
			set.add(PNTWIKI);
			return this;
		}

		public Builder PPLWIKI() {
			set.add(PPLWIKI);
			return this;
		}

		public Builder PSWIKI() {
			set.add(PSWIKI);
			return this;
		}

		public Builder PSWIKIBOOKS() {
			set.add(PSWIKIBOOKS);
			return this;
		}

		public Builder PSWIKIVOYAGE() {
			set.add(PSWIKIVOYAGE);
			return this;
		}

		public Builder PSWIKTIONARY() {
			set.add(PSWIKTIONARY);
			return this;
		}

		public Builder PTWIKI() {
			set.add(PTWIKI);
			return this;
		}

		public Builder PTWIKIBOOKS() {
			set.add(PTWIKIBOOKS);
			return this;
		}

		public Builder PTWIKINEWS() {
			set.add(PTWIKINEWS);
			return this;
		}

		public Builder PTWIKIQUOTE() {
			set.add(PTWIKIQUOTE);
			return this;
		}

		public Builder PTWIKISOURCE() {
			set.add(PTWIKISOURCE);
			return this;
		}

		public Builder PTWIKIVERSITY() {
			set.add(PTWIKIVERSITY);
			return this;
		}

		public Builder PTWIKIVOYAGE() {
			set.add(PTWIKIVOYAGE);
			return this;
		}

		public Builder PTWIKTIONARY() {
			set.add(PTWIKTIONARY);
			return this;
		}

		public Builder PWNWIKI() {
			set.add(PWNWIKI);
			return this;
		}

		public Builder QUWIKI() {
			set.add(QUWIKI);
			return this;
		}

		public Builder QUWIKIBOOKS() {
			set.add(QUWIKIBOOKS);
			return this;
		}

		public Builder QUWIKIQUOTE() {
			set.add(QUWIKIQUOTE);
			return this;
		}

		public Builder QUWIKTIONARY() {
			set.add(QUWIKTIONARY);
			return this;
		}

		public Builder RKIWIKI() {
			set.add(RKIWIKI);
			return this;
		}

		public Builder RMWIKI() {
			set.add(RMWIKI);
			return this;
		}

		public Builder RMWIKIBOOKS() {
			set.add(RMWIKIBOOKS);
			return this;
		}

		public Builder RMWIKTIONARY() {
			set.add(RMWIKTIONARY);
			return this;
		}

		public Builder RMYWIKI() {
			set.add(RMYWIKI);
			return this;
		}

		public Builder RNWIKI() {
			set.add(RNWIKI);
			return this;
		}

		public Builder RNWIKTIONARY() {
			set.add(RNWIKTIONARY);
			return this;
		}

		public Builder ROA_RUPWIKI() {
			set.add(ROA_RUPWIKI);
			return this;
		}

		public Builder ROA_RUPWIKTIONARY() {
			set.add(ROA_RUPWIKTIONARY);
			return this;
		}

		public Builder ROA_TARAWIKI() {
			set.add(ROA_TARAWIKI);
			return this;
		}

		public Builder ROWIKI() {
			set.add(ROWIKI);
			return this;
		}

		public Builder ROWIKIBOOKS() {
			set.add(ROWIKIBOOKS);
			return this;
		}

		public Builder ROWIKINEWS() {
			set.add(ROWIKINEWS);
			return this;
		}

		public Builder ROWIKIQUOTE() {
			set.add(ROWIKIQUOTE);
			return this;
		}

		public Builder ROWIKISOURCE() {
			set.add(ROWIKISOURCE);
			return this;
		}

		public Builder ROWIKIVOYAGE() {
			set.add(ROWIKIVOYAGE);
			return this;
		}

		public Builder ROWIKTIONARY() {
			set.add(ROWIKTIONARY);
			return this;
		}

		public Builder RSKWIKI() {
			set.add(RSKWIKI);
			return this;
		}

		public Builder RUEWIKI() {
			set.add(RUEWIKI);
			return this;
		}

		public Builder RUWIKI() {
			set.add(RUWIKI);
			return this;
		}

		public Builder RUWIKIBOOKS() {
			set.add(RUWIKIBOOKS);
			return this;
		}

		public Builder RUWIKINEWS() {
			set.add(RUWIKINEWS);
			return this;
		}

		public Builder RUWIKIQUOTE() {
			set.add(RUWIKIQUOTE);
			return this;
		}

		public Builder RUWIKISOURCE() {
			set.add(RUWIKISOURCE);
			return this;
		}

		public Builder RUWIKIVERSITY() {
			set.add(RUWIKIVERSITY);
			return this;
		}

		public Builder RUWIKIVOYAGE() {
			set.add(RUWIKIVOYAGE);
			return this;
		}

		public Builder RUWIKTIONARY() {
			set.add(RUWIKTIONARY);
			return this;
		}

		public Builder RWWIKI() {
			set.add(RWWIKI);
			return this;
		}

		public Builder RWWIKTIONARY() {
			set.add(RWWIKTIONARY);
			return this;
		}

		public Builder SAHWIKI() {
			set.add(SAHWIKI);
			return this;
		}

		public Builder SAHWIKIQUOTE() {
			set.add(SAHWIKIQUOTE);
			return this;
		}

		public Builder SAHWIKISOURCE() {
			set.add(SAHWIKISOURCE);
			return this;
		}

		public Builder SATWIKI() {
			set.add(SATWIKI);
			return this;
		}

		public Builder SATWIKTIONARY() {
			set.add(SATWIKTIONARY);
			return this;
		}

		public Builder SAWIKI() {
			set.add(SAWIKI);
			return this;
		}

		public Builder SAWIKIBOOKS() {
			set.add(SAWIKIBOOKS);
			return this;
		}

		public Builder SAWIKIQUOTE() {
			set.add(SAWIKIQUOTE);
			return this;
		}

		public Builder SAWIKISOURCE() {
			set.add(SAWIKISOURCE);
			return this;
		}

		public Builder SAWIKTIONARY() {
			set.add(SAWIKTIONARY);
			return this;
		}

		public Builder SCNWIKI() {
			set.add(SCNWIKI);
			return this;
		}

		public Builder SCNWIKTIONARY() {
			set.add(SCNWIKTIONARY);
			return this;
		}

		public Builder SCOWIKI() {
			set.add(SCOWIKI);
			return this;
		}

		public Builder SCWIKI() {
			set.add(SCWIKI);
			return this;
		}

		public Builder SCWIKTIONARY() {
			set.add(SCWIKTIONARY);
			return this;
		}

		public Builder SDWIKI() {
			set.add(SDWIKI);
			return this;
		}

		public Builder SDWIKINEWS() {
			set.add(SDWIKINEWS);
			return this;
		}

		public Builder SDWIKTIONARY() {
			set.add(SDWIKTIONARY);
			return this;
		}

		public Builder SEWIKI() {
			set.add(SEWIKI);
			return this;
		}

		public Builder SEWIKIBOOKS() {
			set.add(SEWIKIBOOKS);
			return this;
		}

		public Builder SGWIKI() {
			set.add(SGWIKI);
			return this;
		}

		public Builder SGWIKTIONARY() {
			set.add(SGWIKTIONARY);
			return this;
		}

		public Builder SHIWIKI() {
			set.add(SHIWIKI);
			return this;
		}

		public Builder SHNWIKI() {
			set.add(SHNWIKI);
			return this;
		}

		public Builder SHNWIKIBOOKS() {
			set.add(SHNWIKIBOOKS);
			return this;
		}

		public Builder SHNWIKINEWS() {
			set.add(SHNWIKINEWS);
			return this;
		}

		public Builder SHNWIKIVOYAGE() {
			set.add(SHNWIKIVOYAGE);
			return this;
		}

		public Builder SHNWIKTIONARY() {
			set.add(SHNWIKTIONARY);
			return this;
		}

		public Builder SHWIKI() {
			set.add(SHWIKI);
			return this;
		}

		public Builder SHWIKTIONARY() {
			set.add(SHWIKTIONARY);
			return this;
		}

		public Builder SHYWIKTIONARY() {
			set.add(SHYWIKTIONARY);
			return this;
		}

		public Builder SIMPLEWIKI() {
			set.add(SIMPLEWIKI);
			return this;
		}

		public Builder SIMPLEWIKIBOOKS() {
			set.add(SIMPLEWIKIBOOKS);
			return this;
		}

		public Builder SIMPLEWIKIQUOTE() {
			set.add(SIMPLEWIKIQUOTE);
			return this;
		}

		public Builder SIMPLEWIKTIONARY() {
			set.add(SIMPLEWIKTIONARY);
			return this;
		}

		public Builder SIWIKI() {
			set.add(SIWIKI);
			return this;
		}

		public Builder SIWIKIBOOKS() {
			set.add(SIWIKIBOOKS);
			return this;
		}

		public Builder SIWIKTIONARY() {
			set.add(SIWIKTIONARY);
			return this;
		}

		public Builder SKRWIKI() {
			set.add(SKRWIKI);
			return this;
		}

		public Builder SKRWIKTIONARY() {
			set.add(SKRWIKTIONARY);
			return this;
		}

		public Builder SKWIKI() {
			set.add(SKWIKI);
			return this;
		}

		public Builder SKWIKIBOOKS() {
			set.add(SKWIKIBOOKS);
			return this;
		}

		public Builder SKWIKIQUOTE() {
			set.add(SKWIKIQUOTE);
			return this;
		}

		public Builder SKWIKISOURCE() {
			set.add(SKWIKISOURCE);
			return this;
		}

		public Builder SKWIKTIONARY() {
			set.add(SKWIKTIONARY);
			return this;
		}

		public Builder SLWIKI() {
			set.add(SLWIKI);
			return this;
		}

		public Builder SLWIKIBOOKS() {
			set.add(SLWIKIBOOKS);
			return this;
		}

		public Builder SLWIKIQUOTE() {
			set.add(SLWIKIQUOTE);
			return this;
		}

		public Builder SLWIKISOURCE() {
			set.add(SLWIKISOURCE);
			return this;
		}

		public Builder SLWIKIVERSITY() {
			set.add(SLWIKIVERSITY);
			return this;
		}

		public Builder SLWIKTIONARY() {
			set.add(SLWIKTIONARY);
			return this;
		}

		public Builder SMNWIKI() {
			set.add(SMNWIKI);
			return this;
		}

		public Builder SMWIKI() {
			set.add(SMWIKI);
			return this;
		}

		public Builder SMWIKTIONARY() {
			set.add(SMWIKTIONARY);
			return this;
		}

		public Builder SNWIKI() {
			set.add(SNWIKI);
			return this;
		}

		public Builder SNWIKTIONARY() {
			set.add(SNWIKTIONARY);
			return this;
		}

		public Builder SOURCESWIKI() {
			set.add(SOURCESWIKI);
			return this;
		}

		public Builder SOWIKI() {
			set.add(SOWIKI);
			return this;
		}

		public Builder SOWIKTIONARY() {
			set.add(SOWIKTIONARY);
			return this;
		}

		public Builder SPECIESWIKI() {
			set.add(SPECIESWIKI);
			return this;
		}

		public Builder SQWIKI() {
			set.add(SQWIKI);
			return this;
		}

		public Builder SQWIKIBOOKS() {
			set.add(SQWIKIBOOKS);
			return this;
		}

		public Builder SQWIKINEWS() {
			set.add(SQWIKINEWS);
			return this;
		}

		public Builder SQWIKIQUOTE() {
			set.add(SQWIKIQUOTE);
			return this;
		}

		public Builder SQWIKTIONARY() {
			set.add(SQWIKTIONARY);
			return this;
		}

		public Builder SRNWIKI() {
			set.add(SRNWIKI);
			return this;
		}

		public Builder SRWIKI() {
			set.add(SRWIKI);
			return this;
		}

		public Builder SRWIKIBOOKS() {
			set.add(SRWIKIBOOKS);
			return this;
		}

		public Builder SRWIKINEWS() {
			set.add(SRWIKINEWS);
			return this;
		}

		public Builder SRWIKIQUOTE() {
			set.add(SRWIKIQUOTE);
			return this;
		}

		public Builder SRWIKISOURCE() {
			set.add(SRWIKISOURCE);
			return this;
		}

		public Builder SRWIKTIONARY() {
			set.add(SRWIKTIONARY);
			return this;
		}

		public Builder SSWIKI() {
			set.add(SSWIKI);
			return this;
		}

		public Builder SSWIKTIONARY() {
			set.add(SSWIKTIONARY);
			return this;
		}

		public Builder STQWIKI() {
			set.add(STQWIKI);
			return this;
		}

		public Builder STWIKI() {
			set.add(STWIKI);
			return this;
		}

		public Builder STWIKTIONARY() {
			set.add(STWIKTIONARY);
			return this;
		}

		public Builder SUWIKI() {
			set.add(SUWIKI);
			return this;
		}

		public Builder SUWIKIBOOKS() {
			set.add(SUWIKIBOOKS);
			return this;
		}

		public Builder SUWIKIQUOTE() {
			set.add(SUWIKIQUOTE);
			return this;
		}

		public Builder SUWIKISOURCE() {
			set.add(SUWIKISOURCE);
			return this;
		}

		public Builder SUWIKTIONARY() {
			set.add(SUWIKTIONARY);
			return this;
		}

		public Builder SVWIKI() {
			set.add(SVWIKI);
			return this;
		}

		public Builder SVWIKIBOOKS() {
			set.add(SVWIKIBOOKS);
			return this;
		}

		public Builder SVWIKINEWS() {
			set.add(SVWIKINEWS);
			return this;
		}

		public Builder SVWIKIQUOTE() {
			set.add(SVWIKIQUOTE);
			return this;
		}

		public Builder SVWIKISOURCE() {
			set.add(SVWIKISOURCE);
			return this;
		}

		public Builder SVWIKIVERSITY() {
			set.add(SVWIKIVERSITY);
			return this;
		}

		public Builder SVWIKIVOYAGE() {
			set.add(SVWIKIVOYAGE);
			return this;
		}

		public Builder SVWIKTIONARY() {
			set.add(SVWIKTIONARY);
			return this;
		}

		public Builder SWWIKI() {
			set.add(SWWIKI);
			return this;
		}

		public Builder SWWIKIBOOKS() {
			set.add(SWWIKIBOOKS);
			return this;
		}

		public Builder SWWIKTIONARY() {
			set.add(SWWIKTIONARY);
			return this;
		}

		public Builder SYLWIKI() {
			set.add(SYLWIKI);
			return this;
		}

		public Builder SZLWIKI() {
			set.add(SZLWIKI);
			return this;
		}

		public Builder SZYWIKI() {
			set.add(SZYWIKI);
			return this;
		}

		public Builder TAWIKI() {
			set.add(TAWIKI);
			return this;
		}

		public Builder TAWIKIBOOKS() {
			set.add(TAWIKIBOOKS);
			return this;
		}

		public Builder TAWIKINEWS() {
			set.add(TAWIKINEWS);
			return this;
		}

		public Builder TAWIKIQUOTE() {
			set.add(TAWIKIQUOTE);
			return this;
		}

		public Builder TAWIKISOURCE() {
			set.add(TAWIKISOURCE);
			return this;
		}

		public Builder TAWIKTIONARY() {
			set.add(TAWIKTIONARY);
			return this;
		}

		public Builder TAYWIKI() {
			set.add(TAYWIKI);
			return this;
		}

		public Builder TCYWIKI() {
			set.add(TCYWIKI);
			return this;
		}

		public Builder TCYWIKISOURCE() {
			set.add(TCYWIKISOURCE);
			return this;
		}

		public Builder TCYWIKTIONARY() {
			set.add(TCYWIKTIONARY);
			return this;
		}

		public Builder TDDWIKI() {
			set.add(TDDWIKI);
			return this;
		}

		public Builder TETWIKI() {
			set.add(TETWIKI);
			return this;
		}

		public Builder TEWIKI() {
			set.add(TEWIKI);
			return this;
		}

		public Builder TEWIKIBOOKS() {
			set.add(TEWIKIBOOKS);
			return this;
		}

		public Builder TEWIKIQUOTE() {
			set.add(TEWIKIQUOTE);
			return this;
		}

		public Builder TEWIKISOURCE() {
			set.add(TEWIKISOURCE);
			return this;
		}

		public Builder TEWIKTIONARY() {
			set.add(TEWIKTIONARY);
			return this;
		}

		public Builder TGWIKI() {
			set.add(TGWIKI);
			return this;
		}

		public Builder TGWIKIBOOKS() {
			set.add(TGWIKIBOOKS);
			return this;
		}

		public Builder TGWIKTIONARY() {
			set.add(TGWIKTIONARY);
			return this;
		}

		public Builder THWIKI() {
			set.add(THWIKI);
			return this;
		}

		public Builder THWIKIBOOKS() {
			set.add(THWIKIBOOKS);
			return this;
		}

		public Builder THWIKINEWS() {
			set.add(THWIKINEWS);
			return this;
		}

		public Builder THWIKIQUOTE() {
			set.add(THWIKIQUOTE);
			return this;
		}

		public Builder THWIKISOURCE() {
			set.add(THWIKISOURCE);
			return this;
		}

		public Builder THWIKTIONARY() {
			set.add(THWIKTIONARY);
			return this;
		}

		public Builder TIGWIKI() {
			set.add(TIGWIKI);
			return this;
		}

		public Builder TIWIKI() {
			set.add(TIWIKI);
			return this;
		}

		public Builder TIWIKTIONARY() {
			set.add(TIWIKTIONARY);
			return this;
		}

		public Builder TKWIKI() {
			set.add(TKWIKI);
			return this;
		}

		public Builder TKWIKIBOOKS() {
			set.add(TKWIKIBOOKS);
			return this;
		}

		public Builder TKWIKIQUOTE() {
			set.add(TKWIKIQUOTE);
			return this;
		}

		public Builder TKWIKTIONARY() {
			set.add(TKWIKTIONARY);
			return this;
		}

		public Builder TLWIKI() {
			set.add(TLWIKI);
			return this;
		}

		public Builder TLWIKIBOOKS() {
			set.add(TLWIKIBOOKS);
			return this;
		}

		public Builder TLWIKIQUOTE() {
			set.add(TLWIKIQUOTE);
			return this;
		}

		public Builder TLWIKISOURCE() {
			set.add(TLWIKISOURCE);
			return this;
		}

		public Builder TLWIKTIONARY() {
			set.add(TLWIKTIONARY);
			return this;
		}

		public Builder TLYWIKI() {
			set.add(TLYWIKI);
			return this;
		}

		public Builder TNWIKI() {
			set.add(TNWIKI);
			return this;
		}

		public Builder TNWIKTIONARY() {
			set.add(TNWIKTIONARY);
			return this;
		}

		public Builder TOKWIKI() {
			set.add(TOKWIKI);
			return this;
		}

		public Builder TOWIKI() {
			set.add(TOWIKI);
			return this;
		}

		public Builder TOWIKTIONARY() {
			set.add(TOWIKTIONARY);
			return this;
		}

		public Builder TPIWIKI() {
			set.add(TPIWIKI);
			return this;
		}

		public Builder TPIWIKTIONARY() {
			set.add(TPIWIKTIONARY);
			return this;
		}

		public Builder TRVWIKI() {
			set.add(TRVWIKI);
			return this;
		}

		public Builder TRWIKI() {
			set.add(TRWIKI);
			return this;
		}

		public Builder TRWIKIBOOKS() {
			set.add(TRWIKIBOOKS);
			return this;
		}

		public Builder TRWIKINEWS() {
			set.add(TRWIKINEWS);
			return this;
		}

		public Builder TRWIKIQUOTE() {
			set.add(TRWIKIQUOTE);
			return this;
		}

		public Builder TRWIKISOURCE() {
			set.add(TRWIKISOURCE);
			return this;
		}

		public Builder TRWIKIVOYAGE() {
			set.add(TRWIKIVOYAGE);
			return this;
		}

		public Builder TRWIKTIONARY() {
			set.add(TRWIKTIONARY);
			return this;
		}

		public Builder TSWIKI() {
			set.add(TSWIKI);
			return this;
		}

		public Builder TSWIKTIONARY() {
			set.add(TSWIKTIONARY);
			return this;
		}

		public Builder TTWIKI() {
			set.add(TTWIKI);
			return this;
		}

		public Builder TTWIKIBOOKS() {
			set.add(TTWIKIBOOKS);
			return this;
		}

		public Builder TTWIKIQUOTE() {
			set.add(TTWIKIQUOTE);
			return this;
		}

		public Builder TTWIKTIONARY() {
			set.add(TTWIKTIONARY);
			return this;
		}

		public Builder TUMWIKI() {
			set.add(TUMWIKI);
			return this;
		}

		public Builder TWWIKI() {
			set.add(TWWIKI);
			return this;
		}

		public Builder TWWIKTIONARY() {
			set.add(TWWIKTIONARY);
			return this;
		}

		public Builder TYVWIKI() {
			set.add(TYVWIKI);
			return this;
		}

		public Builder TYWIKI() {
			set.add(TYWIKI);
			return this;
		}

		public Builder UDMWIKI() {
			set.add(UDMWIKI);
			return this;
		}

		public Builder UGWIKI() {
			set.add(UGWIKI);
			return this;
		}

		public Builder UGWIKIBOOKS() {
			set.add(UGWIKIBOOKS);
			return this;
		}

		public Builder UGWIKIQUOTE() {
			set.add(UGWIKIQUOTE);
			return this;
		}

		public Builder UGWIKTIONARY() {
			set.add(UGWIKTIONARY);
			return this;
		}

		public Builder UKWIKI() {
			set.add(UKWIKI);
			return this;
		}

		public Builder UKWIKIBOOKS() {
			set.add(UKWIKIBOOKS);
			return this;
		}

		public Builder UKWIKINEWS() {
			set.add(UKWIKINEWS);
			return this;
		}

		public Builder UKWIKIQUOTE() {
			set.add(UKWIKIQUOTE);
			return this;
		}

		public Builder UKWIKISOURCE() {
			set.add(UKWIKISOURCE);
			return this;
		}

		public Builder UKWIKIVOYAGE() {
			set.add(UKWIKIVOYAGE);
			return this;
		}

		public Builder UKWIKTIONARY() {
			set.add(UKWIKTIONARY);
			return this;
		}

		public Builder URWIKI() {
			set.add(URWIKI);
			return this;
		}

		public Builder URWIKIBOOKS() {
			set.add(URWIKIBOOKS);
			return this;
		}

		public Builder URWIKIQUOTE() {
			set.add(URWIKIQUOTE);
			return this;
		}

		public Builder URWIKISOURCE() {
			set.add(URWIKISOURCE);
			return this;
		}

		public Builder URWIKTIONARY() {
			set.add(URWIKTIONARY);
			return this;
		}

		public Builder UZWIKI() {
			set.add(UZWIKI);
			return this;
		}

		public Builder UZWIKIBOOKS() {
			set.add(UZWIKIBOOKS);
			return this;
		}

		public Builder UZWIKIQUOTE() {
			set.add(UZWIKIQUOTE);
			return this;
		}

		public Builder UZWIKTIONARY() {
			set.add(UZWIKTIONARY);
			return this;
		}

		public Builder VECWIKI() {
			set.add(VECWIKI);
			return this;
		}

		public Builder VECWIKISOURCE() {
			set.add(VECWIKISOURCE);
			return this;
		}

		public Builder VECWIKTIONARY() {
			set.add(VECWIKTIONARY);
			return this;
		}

		public Builder VEPWIKI() {
			set.add(VEPWIKI);
			return this;
		}

		public Builder VEWIKI() {
			set.add(VEWIKI);
			return this;
		}

		public Builder VIWIKI() {
			set.add(VIWIKI);
			return this;
		}

		public Builder VIWIKIBOOKS() {
			set.add(VIWIKIBOOKS);
			return this;
		}

		public Builder VIWIKIQUOTE() {
			set.add(VIWIKIQUOTE);
			return this;
		}

		public Builder VIWIKISOURCE() {
			set.add(VIWIKISOURCE);
			return this;
		}

		public Builder VIWIKIVOYAGE() {
			set.add(VIWIKIVOYAGE);
			return this;
		}

		public Builder VIWIKTIONARY() {
			set.add(VIWIKTIONARY);
			return this;
		}

		public Builder VLSWIKI() {
			set.add(VLSWIKI);
			return this;
		}

		public Builder VOWIKI() {
			set.add(VOWIKI);
			return this;
		}

		public Builder VOWIKIBOOKS() {
			set.add(VOWIKIBOOKS);
			return this;
		}

		public Builder VOWIKIQUOTE() {
			set.add(VOWIKIQUOTE);
			return this;
		}

		public Builder VOWIKTIONARY() {
			set.add(VOWIKTIONARY);
			return this;
		}

		public Builder WARWIKI() {
			set.add(WARWIKI);
			return this;
		}

		public Builder WAWIKI() {
			set.add(WAWIKI);
			return this;
		}

		public Builder WAWIKIBOOKS() {
			set.add(WAWIKIBOOKS);
			return this;
		}

		public Builder WAWIKISOURCE() {
			set.add(WAWIKISOURCE);
			return this;
		}

		public Builder WAWIKTIONARY() {
			set.add(WAWIKTIONARY);
			return this;
		}

		public Builder WIKIDATAWIKI() {
			set.add(WIKIDATAWIKI);
			return this;
		}

		public Builder WIKIFUNCTIONSWIKI() {
			set.add(WIKIFUNCTIONSWIKI);
			return this;
		}

		public Builder WIKIMANIAWIKI() {
			set.add(WIKIMANIAWIKI);
			return this;
		}

		public Builder WOWIKI() {
			set.add(WOWIKI);
			return this;
		}

		public Builder WOWIKIQUOTE() {
			set.add(WOWIKIQUOTE);
			return this;
		}

		public Builder WOWIKTIONARY() {
			set.add(WOWIKTIONARY);
			return this;
		}

		public Builder WUUWIKI() {
			set.add(WUUWIKI);
			return this;
		}

		public Builder XALWIKI() {
			set.add(XALWIKI);
			return this;
		}

		public Builder XHWIKI() {
			set.add(XHWIKI);
			return this;
		}

		public Builder XHWIKIBOOKS() {
			set.add(XHWIKIBOOKS);
			return this;
		}

		public Builder XHWIKTIONARY() {
			set.add(XHWIKTIONARY);
			return this;
		}

		public Builder XMFWIKI() {
			set.add(XMFWIKI);
			return this;
		}

		public Builder YIWIKI() {
			set.add(YIWIKI);
			return this;
		}

		public Builder YIWIKISOURCE() {
			set.add(YIWIKISOURCE);
			return this;
		}

		public Builder YIWIKTIONARY() {
			set.add(YIWIKTIONARY);
			return this;
		}

		public Builder YOWIKI() {
			set.add(YOWIKI);
			return this;
		}

		public Builder YOWIKIBOOKS() {
			set.add(YOWIKIBOOKS);
			return this;
		}

		public Builder YOWIKTIONARY() {
			set.add(YOWIKTIONARY);
			return this;
		}

		public Builder YUEWIKTIONARY() {
			set.add(YUEWIKTIONARY);
			return this;
		}

		public Builder ZAWIKI() {
			set.add(ZAWIKI);
			return this;
		}

		public Builder ZAWIKIBOOKS() {
			set.add(ZAWIKIBOOKS);
			return this;
		}

		public Builder ZAWIKIQUOTE() {
			set.add(ZAWIKIQUOTE);
			return this;
		}

		public Builder ZAWIKTIONARY() {
			set.add(ZAWIKTIONARY);
			return this;
		}

		public Builder ZEAWIKI() {
			set.add(ZEAWIKI);
			return this;
		}

		public Builder ZGHWIKI() {
			set.add(ZGHWIKI);
			return this;
		}

		public Builder ZGHWIKTIONARY() {
			set.add(ZGHWIKTIONARY);
			return this;
		}

		public Builder ZH_CLASSICALWIKI() {
			set.add(ZH_CLASSICALWIKI);
			return this;
		}

		public Builder ZH_MIN_NANWIKI() {
			set.add(ZH_MIN_NANWIKI);
			return this;
		}

		public Builder ZH_MIN_NANWIKIBOOKS() {
			set.add(ZH_MIN_NANWIKIBOOKS);
			return this;
		}

		public Builder ZH_MIN_NANWIKIQUOTE() {
			set.add(ZH_MIN_NANWIKIQUOTE);
			return this;
		}

		public Builder ZH_MIN_NANWIKISOURCE() {
			set.add(ZH_MIN_NANWIKISOURCE);
			return this;
		}

		public Builder ZH_MIN_NANWIKTIONARY() {
			set.add(ZH_MIN_NANWIKTIONARY);
			return this;
		}

		public Builder ZH_YUEWIKI() {
			set.add(ZH_YUEWIKI);
			return this;
		}

		public Builder ZHWIKI() {
			set.add(ZHWIKI);
			return this;
		}

		public Builder ZHWIKIBOOKS() {
			set.add(ZHWIKIBOOKS);
			return this;
		}

		public Builder ZHWIKINEWS() {
			set.add(ZHWIKINEWS);
			return this;
		}

		public Builder ZHWIKIQUOTE() {
			set.add(ZHWIKIQUOTE);
			return this;
		}

		public Builder ZHWIKISOURCE() {
			set.add(ZHWIKISOURCE);
			return this;
		}

		public Builder ZHWIKIVERSITY() {
			set.add(ZHWIKIVERSITY);
			return this;
		}

		public Builder ZHWIKIVOYAGE() {
			set.add(ZHWIKIVOYAGE);
			return this;
		}

		public Builder ZHWIKTIONARY() {
			set.add(ZHWIKTIONARY);
			return this;
		}

		public Builder ZUWIKI() {
			set.add(ZUWIKI);
			return this;
		}

		public Builder ZUWIKIBOOKS() {
			set.add(ZUWIKIBOOKS);
			return this;
		}

		public Builder ZUWIKTIONARY() {
			set.add(ZUWIKTIONARY);
			return this;
		}
	}
}

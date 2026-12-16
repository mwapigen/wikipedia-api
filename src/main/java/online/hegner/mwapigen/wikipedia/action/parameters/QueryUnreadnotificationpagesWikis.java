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

/** List of wikis to fetch pages with unread notifications from (defaults to only current wiki). */
@Getter
@RequiredArgsConstructor
public enum QueryUnreadnotificationpagesWikis {
	V_42("*", Site.SET_ALL),
	AAWIKI("aawiki", Site.SET_ALL),
	AAWIKIBOOKS("aawikibooks", Site.SET_ALL),
	AAWIKTIONARY("aawiktionary", Site.SET_ALL),
	ABSTRACTWIKI("abstractwiki", Site.SET_ALL),
	ABWIKI("abwiki", Site.SET_ALL),
	ABWIKTIONARY("abwiktionary", Site.SET_ALL),
	ACEWIKI("acewiki", Site.SET_ALL),
	ADVISORSWIKI("advisorswiki", Site.SET_ALL),
	ADVISORYWIKI("advisorywiki", Site.SET_ALL),
	ADYWIKI("adywiki", Site.SET_ALL),
	AEWIKIMEDIA("aewikimedia", Site.SET_ALL),
	AFWIKI("afwiki", Site.SET_ALL),
	AFWIKIBOOKS("afwikibooks", Site.SET_ALL),
	AFWIKIQUOTE("afwikiquote", Site.SET_ALL),
	AFWIKTIONARY("afwiktionary", Site.SET_ALL),
	AKWIKI("akwiki", Site.SET_ALL),
	AKWIKIBOOKS("akwikibooks", Site.SET_ALL),
	AKWIKTIONARY("akwiktionary", Site.SET_ALL),
	ALSWIKI("alswiki", Site.SET_ALL),
	ALTWIKI("altwiki", Site.SET_ALL),
	AMIWIKI("amiwiki", Site.SET_ALL),
	AMWIKI("amwiki", Site.SET_ALL),
	AMWIKIMEDIA("amwikimedia", Site.SET_ALL),
	AMWIKIQUOTE("amwikiquote", Site.SET_ALL),
	AMWIKTIONARY("amwiktionary", Site.SET_ALL),
	ANGWIKI("angwiki", Site.SET_ALL),
	ANGWIKIBOOKS("angwikibooks", Site.SET_ALL),
	ANGWIKIQUOTE("angwikiquote", Site.SET_ALL),
	ANGWIKISOURCE("angwikisource", Site.SET_ALL),
	ANGWIKTIONARY("angwiktionary", Site.SET_ALL),
	ANNWIKI("annwiki", Site.SET_ALL),
	ANPWIKI("anpwiki", Site.SET_ALL),
	ANWIKI("anwiki", Site.SET_ALL),
	ANWIKTIONARY("anwiktionary", Site.SET_ALL),
	ARBCOM_CSWIKI("arbcom_cswiki", Site.SET_ALL),
	ARBCOM_DEWIKI("arbcom_dewiki", Site.SET_ALL),
	ARBCOM_ENWIKI("arbcom_enwiki", Site.SET_ALL),
	ARBCOM_FIWIKI("arbcom_fiwiki", Site.SET_ALL),
	ARBCOM_ITWIKI("arbcom_itwiki", Site.SET_ALL),
	ARBCOM_NLWIKI("arbcom_nlwiki", Site.SET_ALL),
	ARBCOM_PLWIKI("arbcom_plwiki", Site.SET_ALL),
	ARBCOM_RUWIKI("arbcom_ruwiki", Site.SET_ALL),
	ARBCOM_ZHWIKI("arbcom_zhwiki", Site.SET_ALL),
	ARCWIKI("arcwiki", Site.SET_ALL),
	ARWIKI("arwiki", Site.SET_ALL),
	ARWIKIBOOKS("arwikibooks", Site.SET_ALL),
	ARWIKIMEDIA("arwikimedia", Site.SET_ALL),
	ARWIKINEWS("arwikinews", Site.SET_ALL),
	ARWIKIQUOTE("arwikiquote", Site.SET_ALL),
	ARWIKISOURCE("arwikisource", Site.SET_ALL),
	ARWIKIVERSITY("arwikiversity", Site.SET_ALL),
	ARWIKTIONARY("arwiktionary", Site.SET_ALL),
	ARYWIKI("arywiki", Site.SET_ALL),
	ARZWIKI("arzwiki", Site.SET_ALL),
	ASTWIKI("astwiki", Site.SET_ALL),
	ASTWIKIBOOKS("astwikibooks", Site.SET_ALL),
	ASTWIKIQUOTE("astwikiquote", Site.SET_ALL),
	ASTWIKTIONARY("astwiktionary", Site.SET_ALL),
	ASWIKI("aswiki", Site.SET_ALL),
	ASWIKIBOOKS("aswikibooks", Site.SET_ALL),
	ASWIKIQUOTE("aswikiquote", Site.SET_ALL),
	ASWIKISOURCE("aswikisource", Site.SET_ALL),
	ASWIKTIONARY("aswiktionary", Site.SET_ALL),
	ATJWIKI("atjwiki", Site.SET_ALL),
	AUDITCOMWIKI("auditcomwiki", Site.SET_ALL),
	AVKWIKI("avkwiki", Site.SET_ALL),
	AVWIKI("avwiki", Site.SET_ALL),
	AVWIKTIONARY("avwiktionary", Site.SET_ALL),
	AWAWIKI("awawiki", Site.SET_ALL),
	AYWIKI("aywiki", Site.SET_ALL),
	AYWIKIBOOKS("aywikibooks", Site.SET_ALL),
	AYWIKTIONARY("aywiktionary", Site.SET_ALL),
	AZBWIKI("azbwiki", Site.SET_ALL),
	AZWIKI("azwiki", Site.SET_ALL),
	AZWIKIBOOKS("azwikibooks", Site.SET_ALL),
	AZWIKIMEDIA("azwikimedia", Site.SET_ALL),
	AZWIKIQUOTE("azwikiquote", Site.SET_ALL),
	AZWIKISOURCE("azwikisource", Site.SET_ALL),
	AZWIKTIONARY("azwiktionary", Site.SET_ALL),
	BANWIKI("banwiki", Site.SET_ALL),
	BANWIKISOURCE("banwikisource", Site.SET_ALL),
	BARWIKI("barwiki", Site.SET_ALL),
	BAT_SMGWIKI("bat_smgwiki", Site.SET_ALL),
	BAWIKI("bawiki", Site.SET_ALL),
	BAWIKIBOOKS("bawikibooks", Site.SET_ALL),
	BBCWIKI("bbcwiki", Site.SET_ALL),
	BCLWIKI("bclwiki", Site.SET_ALL),
	BCLWIKIQUOTE("bclwikiquote", Site.SET_ALL),
	BCLWIKISOURCE("bclwikisource", Site.SET_ALL),
	BCLWIKTIONARY("bclwiktionary", Site.SET_ALL),
	BDRWIKI("bdrwiki", Site.SET_ALL),
	BDWIKIMEDIA("bdwikimedia", Site.SET_ALL),
	BE_X_OLDWIKI("be_x_oldwiki", Site.SET_ALL),
	BETAWIKIVERSITY("betawikiversity", Site.SET_ALL),
	BEWIKI("bewiki", Site.SET_ALL),
	BEWIKIBOOKS("bewikibooks", Site.SET_ALL),
	BEWIKIMEDIA("bewikimedia", Site.SET_ALL),
	BEWIKIQUOTE("bewikiquote", Site.SET_ALL),
	BEWIKISOURCE("bewikisource", Site.SET_ALL),
	BEWIKTIONARY("bewiktionary", Site.SET_ALL),
	BEWWIKI("bewwiki", Site.SET_ALL),
	BEWWIKTIONARY("bewwiktionary", Site.SET_ALL),
	BGWIKI("bgwiki", Site.SET_ALL),
	BGWIKIBOOKS("bgwikibooks", Site.SET_ALL),
	BGWIKINEWS("bgwikinews", Site.SET_ALL),
	BGWIKIQUOTE("bgwikiquote", Site.SET_ALL),
	BGWIKISOURCE("bgwikisource", Site.SET_ALL),
	BGWIKTIONARY("bgwiktionary", Site.SET_ALL),
	BHWIKI("bhwiki", Site.SET_ALL),
	BHWIKTIONARY("bhwiktionary", Site.SET_ALL),
	BIWIKI("biwiki", Site.SET_ALL),
	BIWIKIBOOKS("biwikibooks", Site.SET_ALL),
	BIWIKTIONARY("biwiktionary", Site.SET_ALL),
	BJNWIKI("bjnwiki", Site.SET_ALL),
	BJNWIKIQUOTE("bjnwikiquote", Site.SET_ALL),
	BJNWIKTIONARY("bjnwiktionary", Site.SET_ALL),
	BLKWIKI("blkwiki", Site.SET_ALL),
	BLKWIKTIONARY("blkwiktionary", Site.SET_ALL),
	BMWIKI("bmwiki", Site.SET_ALL),
	BMWIKIBOOKS("bmwikibooks", Site.SET_ALL),
	BMWIKIQUOTE("bmwikiquote", Site.SET_ALL),
	BMWIKTIONARY("bmwiktionary", Site.SET_ALL),
	BNWIKI("bnwiki", Site.SET_ALL),
	BNWIKIBOOKS("bnwikibooks", Site.SET_ALL),
	BNWIKIQUOTE("bnwikiquote", Site.SET_ALL),
	BNWIKISOURCE("bnwikisource", Site.SET_ALL),
	BNWIKIVOYAGE("bnwikivoyage", Site.SET_ALL),
	BNWIKTIONARY("bnwiktionary", Site.SET_ALL),
	BOARDGOVCOMWIKI("boardgovcomwiki", Site.SET_ALL),
	BOARDWIKI("boardwiki", Site.SET_ALL),
	BOLWIKI("bolwiki", Site.SET_ALL),
	BOWIKI("bowiki", Site.SET_ALL),
	BOWIKIBOOKS("bowikibooks", Site.SET_ALL),
	BOWIKTIONARY("bowiktionary", Site.SET_ALL),
	BPYWIKI("bpywiki", Site.SET_ALL),
	BRWIKI("brwiki", Site.SET_ALL),
	BRWIKIMEDIA("brwikimedia", Site.SET_ALL),
	BRWIKIQUOTE("brwikiquote", Site.SET_ALL),
	BRWIKISOURCE("brwikisource", Site.SET_ALL),
	BRWIKTIONARY("brwiktionary", Site.SET_ALL),
	BSWIKI("bswiki", Site.SET_ALL),
	BSWIKIBOOKS("bswikibooks", Site.SET_ALL),
	BSWIKINEWS("bswikinews", Site.SET_ALL),
	BSWIKIQUOTE("bswikiquote", Site.SET_ALL),
	BSWIKISOURCE("bswikisource", Site.SET_ALL),
	BSWIKTIONARY("bswiktionary", Site.SET_ALL),
	BTMWIKI("btmwiki", Site.SET_ALL),
	BTMWIKTIONARY("btmwiktionary", Site.SET_ALL),
	BUGWIKI("bugwiki", Site.SET_ALL),
	BXRWIKI("bxrwiki", Site.SET_ALL),
	CAWIKI("cawiki", Site.SET_ALL),
	CAWIKIBOOKS("cawikibooks", Site.SET_ALL),
	CAWIKIMEDIA("cawikimedia", Site.SET_ALL),
	CAWIKINEWS("cawikinews", Site.SET_ALL),
	CAWIKIQUOTE("cawikiquote", Site.SET_ALL),
	CAWIKISOURCE("cawikisource", Site.SET_ALL),
	CAWIKTIONARY("cawiktionary", Site.SET_ALL),
	CBK_ZAMWIKI("cbk_zamwiki", Site.SET_ALL),
	CDOWIKI("cdowiki", Site.SET_ALL),
	CEBWIKI("cebwiki", Site.SET_ALL),
	CEWIKI("cewiki", Site.SET_ALL),
	CHAIRWIKI("chairwiki", Site.SET_ALL),
	CHAPCOMWIKI("chapcomwiki", Site.SET_ALL),
	CHECKUSERWIKI("checkuserwiki", Site.SET_ALL),
	CHOWIKI("chowiki", Site.SET_ALL),
	CHRWIKI("chrwiki", Site.SET_ALL),
	CHRWIKTIONARY("chrwiktionary", Site.SET_ALL),
	CHWIKI("chwiki", Site.SET_ALL),
	CHWIKIBOOKS("chwikibooks", Site.SET_ALL),
	CHWIKTIONARY("chwiktionary", Site.SET_ALL),
	CHYWIKI("chywiki", Site.SET_ALL),
	CKBWIKI("ckbwiki", Site.SET_ALL),
	CKBWIKTIONARY("ckbwiktionary", Site.SET_ALL),
	CNWIKIMEDIA("cnwikimedia", Site.SET_ALL),
	COLLABWIKI("collabwiki", Site.SET_ALL),
	COMMONSWIKI("commonswiki", Site.SET_ALL),
	CONDUCTWIKI("conductwiki", Site.SET_ALL),
	COWIKI("cowiki", Site.SET_ALL),
	COWIKIBOOKS("cowikibooks", Site.SET_ALL),
	COWIKIMEDIA("cowikimedia", Site.SET_ALL),
	COWIKIQUOTE("cowikiquote", Site.SET_ALL),
	COWIKTIONARY("cowiktionary", Site.SET_ALL),
	CRHWIKI("crhwiki", Site.SET_ALL),
	CRWIKI("crwiki", Site.SET_ALL),
	CRWIKIQUOTE("crwikiquote", Site.SET_ALL),
	CRWIKTIONARY("crwiktionary", Site.SET_ALL),
	CSBWIKI("csbwiki", Site.SET_ALL),
	CSBWIKTIONARY("csbwiktionary", Site.SET_ALL),
	CSWIKI("cswiki", Site.SET_ALL),
	CSWIKIBOOKS("cswikibooks", Site.SET_ALL),
	CSWIKINEWS("cswikinews", Site.SET_ALL),
	CSWIKIQUOTE("cswikiquote", Site.SET_ALL),
	CSWIKISOURCE("cswikisource", Site.SET_ALL),
	CSWIKIVERSITY("cswikiversity", Site.SET_ALL),
	CSWIKIVOYAGE("cswikivoyage", Site.SET_ALL),
	CSWIKTIONARY("cswiktionary", Site.SET_ALL),
	CUWIKI("cuwiki", Site.SET_ALL),
	CVWIKI("cvwiki", Site.SET_ALL),
	CVWIKIBOOKS("cvwikibooks", Site.SET_ALL),
	CYWIKI("cywiki", Site.SET_ALL),
	CYWIKIBOOKS("cywikibooks", Site.SET_ALL),
	CYWIKIQUOTE("cywikiquote", Site.SET_ALL),
	CYWIKISOURCE("cywikisource", Site.SET_ALL),
	CYWIKTIONARY("cywiktionary", Site.SET_ALL),
	DAGWIKI("dagwiki", Site.SET_ALL),
	DAWIKI("dawiki", Site.SET_ALL),
	DAWIKIBOOKS("dawikibooks", Site.SET_ALL),
	DAWIKIQUOTE("dawikiquote", Site.SET_ALL),
	DAWIKISOURCE("dawikisource", Site.SET_ALL),
	DAWIKTIONARY("dawiktionary", Site.SET_ALL),
	DEWIKI("dewiki", Site.SET_ALL),
	DEWIKIBOOKS("dewikibooks", Site.SET_ALL),
	DEWIKINEWS("dewikinews", Site.SET_ALL),
	DEWIKIQUOTE("dewikiquote", Site.SET_ALL),
	DEWIKISOURCE("dewikisource", Site.SET_ALL),
	DEWIKIVERSITY("dewikiversity", Site.SET_ALL),
	DEWIKIVOYAGE("dewikivoyage", Site.SET_ALL),
	DEWIKTIONARY("dewiktionary", Site.SET_ALL),
	DGAWIKI("dgawiki", Site.SET_ALL),
	DINWIKI("dinwiki", Site.SET_ALL),
	DIQWIKI("diqwiki", Site.SET_ALL),
	DIQWIKTIONARY("diqwiktionary", Site.SET_ALL),
	DKWIKIMEDIA("dkwikimedia", Site.SET_ALL),
	DONATEWIKI("donatewiki", Site.SET_ALL),
	DSBWIKI("dsbwiki", Site.SET_ALL),
	DTPWIKI("dtpwiki", Site.SET_ALL),
	DTYWIKI("dtywiki", Site.SET_ALL),
	DVWIKI("dvwiki", Site.SET_ALL),
	DVWIKTIONARY("dvwiktionary", Site.SET_ALL),
	DZWIKI("dzwiki", Site.SET_ALL),
	DZWIKTIONARY("dzwiktionary", Site.SET_ALL),
	ECWIKIMEDIA("ecwikimedia", Site.SET_ALL),
	EEWIKI("eewiki", Site.SET_ALL),
	ELECTCOMWIKI("electcomwiki", Site.SET_ALL),
	ELWIKI("elwiki", Site.SET_ALL),
	ELWIKIBOOKS("elwikibooks", Site.SET_ALL),
	ELWIKINEWS("elwikinews", Site.SET_ALL),
	ELWIKIQUOTE("elwikiquote", Site.SET_ALL),
	ELWIKISOURCE("elwikisource", Site.SET_ALL),
	ELWIKIVERSITY("elwikiversity", Site.SET_ALL),
	ELWIKIVOYAGE("elwikivoyage", Site.SET_ALL),
	ELWIKTIONARY("elwiktionary", Site.SET_ALL),
	EMLWIKI("emlwiki", Site.SET_ALL),
	ENWIKI("enwiki", Site.SET_ALL),
	ENWIKIBOOKS("enwikibooks", Site.SET_ALL),
	ENWIKINEWS("enwikinews", Site.SET_ALL),
	ENWIKIQUOTE("enwikiquote", Site.SET_ALL),
	ENWIKISOURCE("enwikisource", Site.SET_ALL),
	ENWIKIVERSITY("enwikiversity", Site.SET_ALL),
	ENWIKIVOYAGE("enwikivoyage", Site.SET_ALL),
	ENWIKTIONARY("enwiktionary", Site.SET_ALL),
	EOWIKI("eowiki", Site.SET_ALL),
	EOWIKIBOOKS("eowikibooks", Site.SET_ALL),
	EOWIKINEWS("eowikinews", Site.SET_ALL),
	EOWIKIQUOTE("eowikiquote", Site.SET_ALL),
	EOWIKISOURCE("eowikisource", Site.SET_ALL),
	EOWIKIVOYAGE("eowikivoyage", Site.SET_ALL),
	EOWIKTIONARY("eowiktionary", Site.SET_ALL),
	ESWIKI("eswiki", Site.SET_ALL),
	ESWIKIBOOKS("eswikibooks", Site.SET_ALL),
	ESWIKINEWS("eswikinews", Site.SET_ALL),
	ESWIKIQUOTE("eswikiquote", Site.SET_ALL),
	ESWIKISOURCE("eswikisource", Site.SET_ALL),
	ESWIKIVERSITY("eswikiversity", Site.SET_ALL),
	ESWIKIVOYAGE("eswikivoyage", Site.SET_ALL),
	ESWIKTIONARY("eswiktionary", Site.SET_ALL),
	ETWIKI("etwiki", Site.SET_ALL),
	ETWIKIBOOKS("etwikibooks", Site.SET_ALL),
	ETWIKIMEDIA("etwikimedia", Site.SET_ALL),
	ETWIKIQUOTE("etwikiquote", Site.SET_ALL),
	ETWIKISOURCE("etwikisource", Site.SET_ALL),
	ETWIKTIONARY("etwiktionary", Site.SET_ALL),
	EUWIKI("euwiki", Site.SET_ALL),
	EUWIKIBOOKS("euwikibooks", Site.SET_ALL),
	EUWIKIQUOTE("euwikiquote", Site.SET_ALL),
	EUWIKISOURCE("euwikisource", Site.SET_ALL),
	EUWIKTIONARY("euwiktionary", Site.SET_ALL),
	EXECWIKI("execwiki", Site.SET_ALL),
	EXTWIKI("extwiki", Site.SET_ALL),
	FATWIKI("fatwiki", Site.SET_ALL),
	FAWIKI("fawiki", Site.SET_ALL),
	FAWIKIBOOKS("fawikibooks", Site.SET_ALL),
	FAWIKINEWS("fawikinews", Site.SET_ALL),
	FAWIKIQUOTE("fawikiquote", Site.SET_ALL),
	FAWIKISOURCE("fawikisource", Site.SET_ALL),
	FAWIKIVOYAGE("fawikivoyage", Site.SET_ALL),
	FAWIKTIONARY("fawiktionary", Site.SET_ALL),
	FDCWIKI("fdcwiki", Site.SET_ALL),
	FFWIKI("ffwiki", Site.SET_ALL),
	FIU_VROWIKI("fiu_vrowiki", Site.SET_ALL),
	FIWIKI("fiwiki", Site.SET_ALL),
	FIWIKIBOOKS("fiwikibooks", Site.SET_ALL),
	FIWIKIMEDIA("fiwikimedia", Site.SET_ALL),
	FIWIKINEWS("fiwikinews", Site.SET_ALL),
	FIWIKIQUOTE("fiwikiquote", Site.SET_ALL),
	FIWIKISOURCE("fiwikisource", Site.SET_ALL),
	FIWIKIVERSITY("fiwikiversity", Site.SET_ALL),
	FIWIKIVOYAGE("fiwikivoyage", Site.SET_ALL),
	FIWIKTIONARY("fiwiktionary", Site.SET_ALL),
	FJWIKI("fjwiki", Site.SET_ALL),
	FJWIKTIONARY("fjwiktionary", Site.SET_ALL),
	FONWIKI("fonwiki", Site.SET_ALL),
	FOUNDATIONWIKI("foundationwiki", Site.SET_ALL),
	FOWIKI("fowiki", Site.SET_ALL),
	FOWIKISOURCE("fowikisource", Site.SET_ALL),
	FOWIKTIONARY("fowiktionary", Site.SET_ALL),
	FRPWIKI("frpwiki", Site.SET_ALL),
	FRRWIKI("frrwiki", Site.SET_ALL),
	FRWIKI("frwiki", Site.SET_ALL),
	FRWIKIBOOKS("frwikibooks", Site.SET_ALL),
	FRWIKINEWS("frwikinews", Site.SET_ALL),
	FRWIKIQUOTE("frwikiquote", Site.SET_ALL),
	FRWIKISOURCE("frwikisource", Site.SET_ALL),
	FRWIKIVERSITY("frwikiversity", Site.SET_ALL),
	FRWIKIVOYAGE("frwikivoyage", Site.SET_ALL),
	FRWIKTIONARY("frwiktionary", Site.SET_ALL),
	FURWIKI("furwiki", Site.SET_ALL),
	FYWIKI("fywiki", Site.SET_ALL),
	FYWIKIBOOKS("fywikibooks", Site.SET_ALL),
	FYWIKTIONARY("fywiktionary", Site.SET_ALL),
	GAGWIKI("gagwiki", Site.SET_ALL),
	GANWIKI("ganwiki", Site.SET_ALL),
	GAWIKI("gawiki", Site.SET_ALL),
	GAWIKIBOOKS("gawikibooks", Site.SET_ALL),
	GAWIKIQUOTE("gawikiquote", Site.SET_ALL),
	GAWIKTIONARY("gawiktionary", Site.SET_ALL),
	GCRWIKI("gcrwiki", Site.SET_ALL),
	GDWIKI("gdwiki", Site.SET_ALL),
	GDWIKTIONARY("gdwiktionary", Site.SET_ALL),
	GEWIKIMEDIA("gewikimedia", Site.SET_ALL),
	GLKWIKI("glkwiki", Site.SET_ALL),
	GLWIKI("glwiki", Site.SET_ALL),
	GLWIKIBOOKS("glwikibooks", Site.SET_ALL),
	GLWIKIQUOTE("glwikiquote", Site.SET_ALL),
	GLWIKISOURCE("glwikisource", Site.SET_ALL),
	GLWIKTIONARY("glwiktionary", Site.SET_ALL),
	GNWIKI("gnwiki", Site.SET_ALL),
	GNWIKIBOOKS("gnwikibooks", Site.SET_ALL),
	GNWIKTIONARY("gnwiktionary", Site.SET_ALL),
	GOMWIKI("gomwiki", Site.SET_ALL),
	GOMWIKTIONARY("gomwiktionary", Site.SET_ALL),
	GORWIKI("gorwiki", Site.SET_ALL),
	GORWIKIQUOTE("gorwikiquote", Site.SET_ALL),
	GORWIKTIONARY("gorwiktionary", Site.SET_ALL),
	GOTWIKI("gotwiki", Site.SET_ALL),
	GOTWIKIBOOKS("gotwikibooks", Site.SET_ALL),
	GPEWIKI("gpewiki", Site.SET_ALL),
	GRANTSWIKI("grantswiki", Site.SET_ALL),
	GRWIKIMEDIA("grwikimedia", Site.SET_ALL),
	GUCWIKI("gucwiki", Site.SET_ALL),
	GURWIKI("gurwiki", Site.SET_ALL),
	GUWIKI("guwiki", Site.SET_ALL),
	GUWIKIBOOKS("guwikibooks", Site.SET_ALL),
	GUWIKIQUOTE("guwikiquote", Site.SET_ALL),
	GUWIKISOURCE("guwikisource", Site.SET_ALL),
	GUWIKTIONARY("guwiktionary", Site.SET_ALL),
	GUWWIKI("guwwiki", Site.SET_ALL),
	GUWWIKINEWS("guwwikinews", Site.SET_ALL),
	GUWWIKIQUOTE("guwwikiquote", Site.SET_ALL),
	GUWWIKTIONARY("guwwiktionary", Site.SET_ALL),
	GVWIKI("gvwiki", Site.SET_ALL),
	GVWIKTIONARY("gvwiktionary", Site.SET_ALL),
	HAKWIKI("hakwiki", Site.SET_ALL),
	HAWIKI("hawiki", Site.SET_ALL),
	HAWIKTIONARY("hawiktionary", Site.SET_ALL),
	HAWWIKI("hawwiki", Site.SET_ALL),
	HEWIKI("hewiki", Site.SET_ALL),
	HEWIKIBOOKS("hewikibooks", Site.SET_ALL),
	HEWIKINEWS("hewikinews", Site.SET_ALL),
	HEWIKIQUOTE("hewikiquote", Site.SET_ALL),
	HEWIKISOURCE("hewikisource", Site.SET_ALL),
	HEWIKIVOYAGE("hewikivoyage", Site.SET_ALL),
	HEWIKTIONARY("hewiktionary", Site.SET_ALL),
	HIFWIKI("hifwiki", Site.SET_ALL),
	HIFWIKTIONARY("hifwiktionary", Site.SET_ALL),
	HIWIKI("hiwiki", Site.SET_ALL),
	HIWIKIBOOKS("hiwikibooks", Site.SET_ALL),
	HIWIKIMEDIA("hiwikimedia", Site.SET_ALL),
	HIWIKIQUOTE("hiwikiquote", Site.SET_ALL),
	HIWIKISOURCE("hiwikisource", Site.SET_ALL),
	HIWIKIVERSITY("hiwikiversity", Site.SET_ALL),
	HIWIKIVOYAGE("hiwikivoyage", Site.SET_ALL),
	HIWIKTIONARY("hiwiktionary", Site.SET_ALL),
	HOWIKI("howiki", Site.SET_ALL),
	HRWIKI("hrwiki", Site.SET_ALL),
	HRWIKIBOOKS("hrwikibooks", Site.SET_ALL),
	HRWIKIQUOTE("hrwikiquote", Site.SET_ALL),
	HRWIKISOURCE("hrwikisource", Site.SET_ALL),
	HRWIKTIONARY("hrwiktionary", Site.SET_ALL),
	HSBWIKI("hsbwiki", Site.SET_ALL),
	HSBWIKTIONARY("hsbwiktionary", Site.SET_ALL),
	HTWIKI("htwiki", Site.SET_ALL),
	HTWIKISOURCE("htwikisource", Site.SET_ALL),
	HUWIKI("huwiki", Site.SET_ALL),
	HUWIKIBOOKS("huwikibooks", Site.SET_ALL),
	HUWIKINEWS("huwikinews", Site.SET_ALL),
	HUWIKIQUOTE("huwikiquote", Site.SET_ALL),
	HUWIKISOURCE("huwikisource", Site.SET_ALL),
	HUWIKTIONARY("huwiktionary", Site.SET_ALL),
	HYWIKI("hywiki", Site.SET_ALL),
	HYWIKIBOOKS("hywikibooks", Site.SET_ALL),
	HYWIKIQUOTE("hywikiquote", Site.SET_ALL),
	HYWIKISOURCE("hywikisource", Site.SET_ALL),
	HYWIKTIONARY("hywiktionary", Site.SET_ALL),
	HYWWIKI("hywwiki", Site.SET_ALL),
	HZWIKI("hzwiki", Site.SET_ALL),
	IAWIKI("iawiki", Site.SET_ALL),
	IAWIKIBOOKS("iawikibooks", Site.SET_ALL),
	IAWIKTIONARY("iawiktionary", Site.SET_ALL),
	IBAWIKI("ibawiki", Site.SET_ALL),
	ID_INTERNALWIKIMEDIA("id_internalwikimedia", Site.SET_ALL),
	IDWIKI("idwiki", Site.SET_ALL),
	IDWIKIBOOKS("idwikibooks", Site.SET_ALL),
	IDWIKIMEDIA("idwikimedia", Site.SET_ALL),
	IDWIKIQUOTE("idwikiquote", Site.SET_ALL),
	IDWIKISOURCE("idwikisource", Site.SET_ALL),
	IDWIKIVOYAGE("idwikivoyage", Site.SET_ALL),
	IDWIKTIONARY("idwiktionary", Site.SET_ALL),
	IEGCOMWIKI("iegcomwiki", Site.SET_ALL),
	IEWIKI("iewiki", Site.SET_ALL),
	IEWIKIBOOKS("iewikibooks", Site.SET_ALL),
	IEWIKTIONARY("iewiktionary", Site.SET_ALL),
	IGLWIKI("iglwiki", Site.SET_ALL),
	IGWIKI("igwiki", Site.SET_ALL),
	IGWIKIQUOTE("igwikiquote", Site.SET_ALL),
	IGWIKTIONARY("igwiktionary", Site.SET_ALL),
	IIWIKI("iiwiki", Site.SET_ALL),
	IKWIKI("ikwiki", Site.SET_ALL),
	IKWIKTIONARY("ikwiktionary", Site.SET_ALL),
	ILOWIKI("ilowiki", Site.SET_ALL),
	ILWIKIMEDIA("ilwikimedia", Site.SET_ALL),
	INCUBATORWIKI("incubatorwiki", Site.SET_ALL),
	INHWIKI("inhwiki", Site.SET_ALL),
	INTERNALWIKI("internalwiki", Site.SET_ALL),
	IOWIKI("iowiki", Site.SET_ALL),
	IOWIKTIONARY("iowiktionary", Site.SET_ALL),
	ISVWIKI("isvwiki", Site.SET_ALL),
	ISWIKI("iswiki", Site.SET_ALL),
	ISWIKIBOOKS("iswikibooks", Site.SET_ALL),
	ISWIKIQUOTE("iswikiquote", Site.SET_ALL),
	ISWIKISOURCE("iswikisource", Site.SET_ALL),
	ISWIKTIONARY("iswiktionary", Site.SET_ALL),
	ITWIKI("itwiki", Site.SET_ALL),
	ITWIKIBOOKS("itwikibooks", Site.SET_ALL),
	ITWIKINEWS("itwikinews", Site.SET_ALL),
	ITWIKIQUOTE("itwikiquote", Site.SET_ALL),
	ITWIKISOURCE("itwikisource", Site.SET_ALL),
	ITWIKIVERSITY("itwikiversity", Site.SET_ALL),
	ITWIKIVOYAGE("itwikivoyage", Site.SET_ALL),
	ITWIKTIONARY("itwiktionary", Site.SET_ALL),
	IUWIKI("iuwiki", Site.SET_ALL),
	IUWIKTIONARY("iuwiktionary", Site.SET_ALL),
	JAMWIKI("jamwiki", Site.SET_ALL),
	JAWIKI("jawiki", Site.SET_ALL),
	JAWIKIBOOKS("jawikibooks", Site.SET_ALL),
	JAWIKINEWS("jawikinews", Site.SET_ALL),
	JAWIKIQUOTE("jawikiquote", Site.SET_ALL),
	JAWIKISOURCE("jawikisource", Site.SET_ALL),
	JAWIKIVERSITY("jawikiversity", Site.SET_ALL),
	JAWIKIVOYAGE("jawikivoyage", Site.SET_ALL),
	JAWIKTIONARY("jawiktionary", Site.SET_ALL),
	JBOWIKI("jbowiki", Site.SET_ALL),
	JBOWIKTIONARY("jbowiktionary", Site.SET_ALL),
	JVWIKI("jvwiki", Site.SET_ALL),
	JVWIKISOURCE("jvwikisource", Site.SET_ALL),
	JVWIKTIONARY("jvwiktionary", Site.SET_ALL),
	KAAWIKI("kaawiki", Site.SET_ALL),
	KAAWIKTIONARY("kaawiktionary", Site.SET_ALL),
	KABWIKI("kabwiki", Site.SET_ALL),
	KAIWIKI("kaiwiki", Site.SET_ALL),
	KAJWIKI("kajwiki", Site.SET_ALL),
	KAWIKI("kawiki", Site.SET_ALL),
	KAWIKIBOOKS("kawikibooks", Site.SET_ALL),
	KAWIKIQUOTE("kawikiquote", Site.SET_ALL),
	KAWIKISOURCE("kawikisource", Site.SET_ALL),
	KAWIKTIONARY("kawiktionary", Site.SET_ALL),
	KBDWIKI("kbdwiki", Site.SET_ALL),
	KBDWIKTIONARY("kbdwiktionary", Site.SET_ALL),
	KBPWIKI("kbpwiki", Site.SET_ALL),
	KCGWIKI("kcgwiki", Site.SET_ALL),
	KCGWIKTIONARY("kcgwiktionary", Site.SET_ALL),
	KGEWIKI("kgewiki", Site.SET_ALL),
	KGWIKI("kgwiki", Site.SET_ALL),
	KIWIKI("kiwiki", Site.SET_ALL),
	KJWIKI("kjwiki", Site.SET_ALL),
	KKWIKI("kkwiki", Site.SET_ALL),
	KKWIKIBOOKS("kkwikibooks", Site.SET_ALL),
	KKWIKIQUOTE("kkwikiquote", Site.SET_ALL),
	KKWIKTIONARY("kkwiktionary", Site.SET_ALL),
	KLWIKI("klwiki", Site.SET_ALL),
	KLWIKTIONARY("klwiktionary", Site.SET_ALL),
	KMWIKI("kmwiki", Site.SET_ALL),
	KMWIKIBOOKS("kmwikibooks", Site.SET_ALL),
	KMWIKTIONARY("kmwiktionary", Site.SET_ALL),
	KNCWIKI("kncwiki", Site.SET_ALL),
	KNWIKI("knwiki", Site.SET_ALL),
	KNWIKIBOOKS("knwikibooks", Site.SET_ALL),
	KNWIKIQUOTE("knwikiquote", Site.SET_ALL),
	KNWIKISOURCE("knwikisource", Site.SET_ALL),
	KNWIKTIONARY("knwiktionary", Site.SET_ALL),
	KOIWIKI("koiwiki", Site.SET_ALL),
	KOWIKI("kowiki", Site.SET_ALL),
	KOWIKIBOOKS("kowikibooks", Site.SET_ALL),
	KOWIKINEWS("kowikinews", Site.SET_ALL),
	KOWIKIQUOTE("kowikiquote", Site.SET_ALL),
	KOWIKISOURCE("kowikisource", Site.SET_ALL),
	KOWIKIVERSITY("kowikiversity", Site.SET_ALL),
	KOWIKTIONARY("kowiktionary", Site.SET_ALL),
	KRCWIKI("krcwiki", Site.SET_ALL),
	KRWIKI("krwiki", Site.SET_ALL),
	KRWIKIQUOTE("krwikiquote", Site.SET_ALL),
	KSHWIKI("kshwiki", Site.SET_ALL),
	KSWIKI("kswiki", Site.SET_ALL),
	KSWIKIBOOKS("kswikibooks", Site.SET_ALL),
	KSWIKIQUOTE("kswikiquote", Site.SET_ALL),
	KSWIKTIONARY("kswiktionary", Site.SET_ALL),
	KUSWIKI("kuswiki", Site.SET_ALL),
	KUWIKI("kuwiki", Site.SET_ALL),
	KUWIKIBOOKS("kuwikibooks", Site.SET_ALL),
	KUWIKIQUOTE("kuwikiquote", Site.SET_ALL),
	KUWIKTIONARY("kuwiktionary", Site.SET_ALL),
	KVWIKI("kvwiki", Site.SET_ALL),
	KWWIKI("kwwiki", Site.SET_ALL),
	KWWIKIQUOTE("kwwikiquote", Site.SET_ALL),
	KWWIKTIONARY("kwwiktionary", Site.SET_ALL),
	KYWIKI("kywiki", Site.SET_ALL),
	KYWIKIBOOKS("kywikibooks", Site.SET_ALL),
	KYWIKIQUOTE("kywikiquote", Site.SET_ALL),
	KYWIKTIONARY("kywiktionary", Site.SET_ALL),
	LABSWIKI("labswiki", Site.SET_ALL),
	LADWIKI("ladwiki", Site.SET_ALL),
	LAWIKI("lawiki", Site.SET_ALL),
	LAWIKIBOOKS("lawikibooks", Site.SET_ALL),
	LAWIKIQUOTE("lawikiquote", Site.SET_ALL),
	LAWIKISOURCE("lawikisource", Site.SET_ALL),
	LAWIKTIONARY("lawiktionary", Site.SET_ALL),
	LBEWIKI("lbewiki", Site.SET_ALL),
	LBWIKI("lbwiki", Site.SET_ALL),
	LBWIKIBOOKS("lbwikibooks", Site.SET_ALL),
	LBWIKIQUOTE("lbwikiquote", Site.SET_ALL),
	LBWIKTIONARY("lbwiktionary", Site.SET_ALL),
	LEGALTEAMWIKI("legalteamwiki", Site.SET_ALL),
	LEZWIKI("lezwiki", Site.SET_ALL),
	LFNWIKI("lfnwiki", Site.SET_ALL),
	LGWIKI("lgwiki", Site.SET_ALL),
	LIJWIKI("lijwiki", Site.SET_ALL),
	LIJWIKISOURCE("lijwikisource", Site.SET_ALL),
	LIWIKI("liwiki", Site.SET_ALL),
	LIWIKIBOOKS("liwikibooks", Site.SET_ALL),
	LIWIKINEWS("liwikinews", Site.SET_ALL),
	LIWIKIQUOTE("liwikiquote", Site.SET_ALL),
	LIWIKISOURCE("liwikisource", Site.SET_ALL),
	LIWIKTIONARY("liwiktionary", Site.SET_ALL),
	LLDWIKI("lldwiki", Site.SET_ALL),
	LMOWIKI("lmowiki", Site.SET_ALL),
	LMOWIKTIONARY("lmowiktionary", Site.SET_ALL),
	LNWIKI("lnwiki", Site.SET_ALL),
	LNWIKIBOOKS("lnwikibooks", Site.SET_ALL),
	LNWIKTIONARY("lnwiktionary", Site.SET_ALL),
	LOGINWIKI("loginwiki", Site.SET_ALL),
	LOWIKI("lowiki", Site.SET_ALL),
	LOWIKTIONARY("lowiktionary", Site.SET_ALL),
	LRCWIKI("lrcwiki", Site.SET_ALL),
	LTGWIKI("ltgwiki", Site.SET_ALL),
	LTWIKI("ltwiki", Site.SET_ALL),
	LTWIKIBOOKS("ltwikibooks", Site.SET_ALL),
	LTWIKIQUOTE("ltwikiquote", Site.SET_ALL),
	LTWIKISOURCE("ltwikisource", Site.SET_ALL),
	LTWIKTIONARY("ltwiktionary", Site.SET_ALL),
	LVWIKI("lvwiki", Site.SET_ALL),
	LVWIKIBOOKS("lvwikibooks", Site.SET_ALL),
	LVWIKTIONARY("lvwiktionary", Site.SET_ALL),
	MADWIKI("madwiki", Site.SET_ALL),
	MADWIKISOURCE("madwikisource", Site.SET_ALL),
	MADWIKTIONARY("madwiktionary", Site.SET_ALL),
	MAGWIKI("magwiki", Site.SET_ALL),
	MAIWIKI("maiwiki", Site.SET_ALL),
	MAIWIKIMEDIA("maiwikimedia", Site.SET_ALL),
	MAP_BMSWIKI("map_bmswiki", Site.SET_ALL),
	MDFWIKI("mdfwiki", Site.SET_ALL),
	MEDIAWIKIWIKI("mediawikiwiki", Site.SET_ALL),
	METAWIKI("metawiki", Site.SET_ALL),
	MGWIKI("mgwiki", Site.SET_ALL),
	MGWIKIBOOKS("mgwikibooks", Site.SET_ALL),
	MGWIKTIONARY("mgwiktionary", Site.SET_ALL),
	MHRWIKI("mhrwiki", Site.SET_ALL),
	MHWIKI("mhwiki", Site.SET_ALL),
	MHWIKTIONARY("mhwiktionary", Site.SET_ALL),
	MINWIKI("minwiki", Site.SET_ALL),
	MINWIKIBOOKS("minwikibooks", Site.SET_ALL),
	MINWIKIQUOTE("minwikiquote", Site.SET_ALL),
	MINWIKISOURCE("minwikisource", Site.SET_ALL),
	MINWIKTIONARY("minwiktionary", Site.SET_ALL),
	MIWIKI("miwiki", Site.SET_ALL),
	MIWIKIBOOKS("miwikibooks", Site.SET_ALL),
	MIWIKTIONARY("miwiktionary", Site.SET_ALL),
	MKWIKI("mkwiki", Site.SET_ALL),
	MKWIKIBOOKS("mkwikibooks", Site.SET_ALL),
	MKWIKIMEDIA("mkwikimedia", Site.SET_ALL),
	MKWIKISOURCE("mkwikisource", Site.SET_ALL),
	MKWIKTIONARY("mkwiktionary", Site.SET_ALL),
	MLWIKI("mlwiki", Site.SET_ALL),
	MLWIKIBOOKS("mlwikibooks", Site.SET_ALL),
	MLWIKIQUOTE("mlwikiquote", Site.SET_ALL),
	MLWIKISOURCE("mlwikisource", Site.SET_ALL),
	MLWIKIVOYAGE("mlwikivoyage", Site.SET_ALL),
	MLWIKTIONARY("mlwiktionary", Site.SET_ALL),
	MNIWIKI("mniwiki", Site.SET_ALL),
	MNIWIKTIONARY("mniwiktionary", Site.SET_ALL),
	MNWIKI("mnwiki", Site.SET_ALL),
	MNWIKIBOOKS("mnwikibooks", Site.SET_ALL),
	MNWIKTIONARY("mnwiktionary", Site.SET_ALL),
	MNWWIKI("mnwwiki", Site.SET_ALL),
	MNWWIKTIONARY("mnwwiktionary", Site.SET_ALL),
	MOSWIKI("moswiki", Site.SET_ALL),
	MOVEMENTROLESWIKI("movementroleswiki", Site.SET_ALL),
	MRJWIKI("mrjwiki", Site.SET_ALL),
	MRWIKI("mrwiki", Site.SET_ALL),
	MRWIKIBOOKS("mrwikibooks", Site.SET_ALL),
	MRWIKIQUOTE("mrwikiquote", Site.SET_ALL),
	MRWIKISOURCE("mrwikisource", Site.SET_ALL),
	MRWIKTIONARY("mrwiktionary", Site.SET_ALL),
	MSWIKI("mswiki", Site.SET_ALL),
	MSWIKIBOOKS("mswikibooks", Site.SET_ALL),
	MSWIKIQUOTE("mswikiquote", Site.SET_ALL),
	MSWIKISOURCE("mswikisource", Site.SET_ALL),
	MSWIKTIONARY("mswiktionary", Site.SET_ALL),
	MTWIKI("mtwiki", Site.SET_ALL),
	MTWIKTIONARY("mtwiktionary", Site.SET_ALL),
	MUSWIKI("muswiki", Site.SET_ALL),
	MWLWIKI("mwlwiki", Site.SET_ALL),
	MXWIKIMEDIA("mxwikimedia", Site.SET_ALL),
	MYVWIKI("myvwiki", Site.SET_ALL),
	MYWIKI("mywiki", Site.SET_ALL),
	MYWIKIBOOKS("mywikibooks", Site.SET_ALL),
	MYWIKISOURCE("mywikisource", Site.SET_ALL),
	MYWIKTIONARY("mywiktionary", Site.SET_ALL),
	MZNWIKI("mznwiki", Site.SET_ALL),
	NAHWIKI("nahwiki", Site.SET_ALL),
	NAHWIKIBOOKS("nahwikibooks", Site.SET_ALL),
	NAHWIKTIONARY("nahwiktionary", Site.SET_ALL),
	NAPWIKI("napwiki", Site.SET_ALL),
	NAPWIKISOURCE("napwikisource", Site.SET_ALL),
	NAWIKI("nawiki", Site.SET_ALL),
	NAWIKIBOOKS("nawikibooks", Site.SET_ALL),
	NAWIKIQUOTE("nawikiquote", Site.SET_ALL),
	NAWIKTIONARY("nawiktionary", Site.SET_ALL),
	NDS_NLWIKI("nds_nlwiki", Site.SET_ALL),
	NDSWIKI("ndswiki", Site.SET_ALL),
	NDSWIKIBOOKS("ndswikibooks", Site.SET_ALL),
	NDSWIKIQUOTE("ndswikiquote", Site.SET_ALL),
	NDSWIKTIONARY("ndswiktionary", Site.SET_ALL),
	NEWIKI("newiki", Site.SET_ALL),
	NEWIKIBOOKS("newikibooks", Site.SET_ALL),
	NEWIKTIONARY("newiktionary", Site.SET_ALL),
	NEWWIKI("newwiki", Site.SET_ALL),
	NGWIKI("ngwiki", Site.SET_ALL),
	NGWIKIMEDIA("ngwikimedia", Site.SET_ALL),
	NIAWIKI("niawiki", Site.SET_ALL),
	NIAWIKTIONARY("niawiktionary", Site.SET_ALL),
	NLWIKI("nlwiki", Site.SET_ALL),
	NLWIKIBOOKS("nlwikibooks", Site.SET_ALL),
	NLWIKIMEDIA("nlwikimedia", Site.SET_ALL),
	NLWIKINEWS("nlwikinews", Site.SET_ALL),
	NLWIKIQUOTE("nlwikiquote", Site.SET_ALL),
	NLWIKISOURCE("nlwikisource", Site.SET_ALL),
	NLWIKIVOYAGE("nlwikivoyage", Site.SET_ALL),
	NLWIKTIONARY("nlwiktionary", Site.SET_ALL),
	NNWIKI("nnwiki", Site.SET_ALL),
	NNWIKIQUOTE("nnwikiquote", Site.SET_ALL),
	NNWIKTIONARY("nnwiktionary", Site.SET_ALL),
	NOBOARD_CHAPTERSWIKIMEDIA("noboard_chapterswikimedia", Site.SET_ALL),
	NOSTALGIAWIKI("nostalgiawiki", Site.SET_ALL),
	NOVWIKI("novwiki", Site.SET_ALL),
	NOWIKI("nowiki", Site.SET_ALL),
	NOWIKIBOOKS("nowikibooks", Site.SET_ALL),
	NOWIKIMEDIA("nowikimedia", Site.SET_ALL),
	NOWIKINEWS("nowikinews", Site.SET_ALL),
	NOWIKIQUOTE("nowikiquote", Site.SET_ALL),
	NOWIKISOURCE("nowikisource", Site.SET_ALL),
	NOWIKTIONARY("nowiktionary", Site.SET_ALL),
	NQOWIKI("nqowiki", Site.SET_ALL),
	NRMWIKI("nrmwiki", Site.SET_ALL),
	NRWIKI("nrwiki", Site.SET_ALL),
	NSOWIKI("nsowiki", Site.SET_ALL),
	NUPWIKI("nupwiki", Site.SET_ALL),
	NVWIKI("nvwiki", Site.SET_ALL),
	NYCWIKIMEDIA("nycwikimedia", Site.SET_ALL),
	NYWIKI("nywiki", Site.SET_ALL),
	NZWIKIMEDIA("nzwikimedia", Site.SET_ALL),
	OCWIKI("ocwiki", Site.SET_ALL),
	OCWIKIBOOKS("ocwikibooks", Site.SET_ALL),
	OCWIKTIONARY("ocwiktionary", Site.SET_ALL),
	OFFICEWIKI("officewiki", Site.SET_ALL),
	OLOWIKI("olowiki", Site.SET_ALL),
	OMBUDSMENWIKI("ombudsmenwiki", Site.SET_ALL),
	OMWIKI("omwiki", Site.SET_ALL),
	OMWIKTIONARY("omwiktionary", Site.SET_ALL),
	ORWIKI("orwiki", Site.SET_ALL),
	ORWIKISOURCE("orwikisource", Site.SET_ALL),
	ORWIKTIONARY("orwiktionary", Site.SET_ALL),
	OSWIKI("oswiki", Site.SET_ALL),
	OTRS_WIKIWIKI("otrs_wikiwiki", Site.SET_ALL),
	OUTREACHWIKI("outreachwiki", Site.SET_ALL),
	PA_USWIKIMEDIA("pa_uswikimedia", Site.SET_ALL),
	PAGWIKI("pagwiki", Site.SET_ALL),
	PAMWIKI("pamwiki", Site.SET_ALL),
	PAPWIKI("papwiki", Site.SET_ALL),
	PAWIKI("pawiki", Site.SET_ALL),
	PAWIKIBOOKS("pawikibooks", Site.SET_ALL),
	PAWIKISOURCE("pawikisource", Site.SET_ALL),
	PAWIKTIONARY("pawiktionary", Site.SET_ALL),
	PCDWIKI("pcdwiki", Site.SET_ALL),
	PCMWIKI("pcmwiki", Site.SET_ALL),
	PCMWIKIQUOTE("pcmwikiquote", Site.SET_ALL),
	PDCWIKI("pdcwiki", Site.SET_ALL),
	PFLWIKI("pflwiki", Site.SET_ALL),
	PIHWIKI("pihwiki", Site.SET_ALL),
	PIWIKI("piwiki", Site.SET_ALL),
	PIWIKTIONARY("piwiktionary", Site.SET_ALL),
	PLWIKI("plwiki", Site.SET_ALL),
	PLWIKIBOOKS("plwikibooks", Site.SET_ALL),
	PLWIKIMEDIA("plwikimedia", Site.SET_ALL),
	PLWIKINEWS("plwikinews", Site.SET_ALL),
	PLWIKIQUOTE("plwikiquote", Site.SET_ALL),
	PLWIKISOURCE("plwikisource", Site.SET_ALL),
	PLWIKIVOYAGE("plwikivoyage", Site.SET_ALL),
	PLWIKTIONARY("plwiktionary", Site.SET_ALL),
	PMSWIKI("pmswiki", Site.SET_ALL),
	PMSWIKISOURCE("pmswikisource", Site.SET_ALL),
	PNBWIKI("pnbwiki", Site.SET_ALL),
	PNBWIKTIONARY("pnbwiktionary", Site.SET_ALL),
	PNTWIKI("pntwiki", Site.SET_ALL),
	PPLWIKI("pplwiki", Site.SET_ALL),
	PROJECTCOMWIKI("projectcomwiki", Site.SET_ALL),
	PSWIKI("pswiki", Site.SET_ALL),
	PSWIKIBOOKS("pswikibooks", Site.SET_ALL),
	PSWIKIVOYAGE("pswikivoyage", Site.SET_ALL),
	PSWIKTIONARY("pswiktionary", Site.SET_ALL),
	PTWIKI("ptwiki", Site.SET_ALL),
	PTWIKIBOOKS("ptwikibooks", Site.SET_ALL),
	PTWIKIMEDIA("ptwikimedia", Site.SET_ALL),
	PTWIKINEWS("ptwikinews", Site.SET_ALL),
	PTWIKIQUOTE("ptwikiquote", Site.SET_ALL),
	PTWIKISOURCE("ptwikisource", Site.SET_ALL),
	PTWIKIVERSITY("ptwikiversity", Site.SET_ALL),
	PTWIKIVOYAGE("ptwikivoyage", Site.SET_ALL),
	PTWIKTIONARY("ptwiktionary", Site.SET_ALL),
	PUNJABIWIKIMEDIA("punjabiwikimedia", Site.SET_ALL),
	PWNWIKI("pwnwiki", Site.SET_ALL),
	QUALITYWIKI("qualitywiki", Site.SET_ALL),
	QUWIKI("quwiki", Site.SET_ALL),
	QUWIKIBOOKS("quwikibooks", Site.SET_ALL),
	QUWIKIQUOTE("quwikiquote", Site.SET_ALL),
	QUWIKTIONARY("quwiktionary", Site.SET_ALL),
	RKIWIKI("rkiwiki", Site.SET_ALL),
	RMWIKI("rmwiki", Site.SET_ALL),
	RMWIKIBOOKS("rmwikibooks", Site.SET_ALL),
	RMWIKTIONARY("rmwiktionary", Site.SET_ALL),
	RMYWIKI("rmywiki", Site.SET_ALL),
	RNWIKI("rnwiki", Site.SET_ALL),
	RNWIKTIONARY("rnwiktionary", Site.SET_ALL),
	ROA_RUPWIKI("roa_rupwiki", Site.SET_ALL),
	ROA_RUPWIKTIONARY("roa_rupwiktionary", Site.SET_ALL),
	ROA_TARAWIKI("roa_tarawiki", Site.SET_ALL),
	ROMDWIKIMEDIA("romdwikimedia", Site.SET_ALL),
	ROWIKI("rowiki", Site.SET_ALL),
	ROWIKIBOOKS("rowikibooks", Site.SET_ALL),
	ROWIKINEWS("rowikinews", Site.SET_ALL),
	ROWIKIQUOTE("rowikiquote", Site.SET_ALL),
	ROWIKISOURCE("rowikisource", Site.SET_ALL),
	ROWIKIVOYAGE("rowikivoyage", Site.SET_ALL),
	ROWIKTIONARY("rowiktionary", Site.SET_ALL),
	RSKWIKI("rskwiki", Site.SET_ALL),
	RSWIKIMEDIA("rswikimedia", Site.SET_ALL),
	RUEWIKI("ruewiki", Site.SET_ALL),
	RUWIKI("ruwiki", Site.SET_ALL),
	RUWIKIBOOKS("ruwikibooks", Site.SET_ALL),
	RUWIKIMEDIA("ruwikimedia", Site.SET_ALL),
	RUWIKINEWS("ruwikinews", Site.SET_ALL),
	RUWIKIQUOTE("ruwikiquote", Site.SET_ALL),
	RUWIKISOURCE("ruwikisource", Site.SET_ALL),
	RUWIKIVERSITY("ruwikiversity", Site.SET_ALL),
	RUWIKIVOYAGE("ruwikivoyage", Site.SET_ALL),
	RUWIKTIONARY("ruwiktionary", Site.SET_ALL),
	RWWIKI("rwwiki", Site.SET_ALL),
	RWWIKTIONARY("rwwiktionary", Site.SET_ALL),
	SAHWIKI("sahwiki", Site.SET_ALL),
	SAHWIKIQUOTE("sahwikiquote", Site.SET_ALL),
	SAHWIKISOURCE("sahwikisource", Site.SET_ALL),
	SATWIKI("satwiki", Site.SET_ALL),
	SATWIKTIONARY("satwiktionary", Site.SET_ALL),
	SAWIKI("sawiki", Site.SET_ALL),
	SAWIKIBOOKS("sawikibooks", Site.SET_ALL),
	SAWIKIQUOTE("sawikiquote", Site.SET_ALL),
	SAWIKISOURCE("sawikisource", Site.SET_ALL),
	SAWIKTIONARY("sawiktionary", Site.SET_ALL),
	SCNWIKI("scnwiki", Site.SET_ALL),
	SCNWIKTIONARY("scnwiktionary", Site.SET_ALL),
	SCOWIKI("scowiki", Site.SET_ALL),
	SCWIKI("scwiki", Site.SET_ALL),
	SCWIKTIONARY("scwiktionary", Site.SET_ALL),
	SDWIKI("sdwiki", Site.SET_ALL),
	SDWIKINEWS("sdwikinews", Site.SET_ALL),
	SDWIKTIONARY("sdwiktionary", Site.SET_ALL),
	SEARCHCOMWIKI("searchcomwiki", Site.SET_ALL),
	SEWIKI("sewiki", Site.SET_ALL),
	SEWIKIBOOKS("sewikibooks", Site.SET_ALL),
	SEWIKIMEDIA("sewikimedia", Site.SET_ALL),
	SGWIKI("sgwiki", Site.SET_ALL),
	SGWIKTIONARY("sgwiktionary", Site.SET_ALL),
	SHIWIKI("shiwiki", Site.SET_ALL),
	SHNWIKI("shnwiki", Site.SET_ALL),
	SHNWIKIBOOKS("shnwikibooks", Site.SET_ALL),
	SHNWIKINEWS("shnwikinews", Site.SET_ALL),
	SHNWIKIVOYAGE("shnwikivoyage", Site.SET_ALL),
	SHNWIKTIONARY("shnwiktionary", Site.SET_ALL),
	SHWIKI("shwiki", Site.SET_ALL),
	SHWIKTIONARY("shwiktionary", Site.SET_ALL),
	SHYWIKTIONARY("shywiktionary", Site.SET_ALL),
	SIMPLEWIKI("simplewiki", Site.SET_ALL),
	SIMPLEWIKIBOOKS("simplewikibooks", Site.SET_ALL),
	SIMPLEWIKIQUOTE("simplewikiquote", Site.SET_ALL),
	SIMPLEWIKTIONARY("simplewiktionary", Site.SET_ALL),
	SIWIKI("siwiki", Site.SET_ALL),
	SIWIKIBOOKS("siwikibooks", Site.SET_ALL),
	SIWIKTIONARY("siwiktionary", Site.SET_ALL),
	SKRWIKI("skrwiki", Site.SET_ALL),
	SKRWIKTIONARY("skrwiktionary", Site.SET_ALL),
	SKWIKI("skwiki", Site.SET_ALL),
	SKWIKIBOOKS("skwikibooks", Site.SET_ALL),
	SKWIKIQUOTE("skwikiquote", Site.SET_ALL),
	SKWIKISOURCE("skwikisource", Site.SET_ALL),
	SKWIKTIONARY("skwiktionary", Site.SET_ALL),
	SLWIKI("slwiki", Site.SET_ALL),
	SLWIKIBOOKS("slwikibooks", Site.SET_ALL),
	SLWIKIQUOTE("slwikiquote", Site.SET_ALL),
	SLWIKISOURCE("slwikisource", Site.SET_ALL),
	SLWIKIVERSITY("slwikiversity", Site.SET_ALL),
	SLWIKTIONARY("slwiktionary", Site.SET_ALL),
	SMNWIKI("smnwiki", Site.SET_ALL),
	SMWIKI("smwiki", Site.SET_ALL),
	SMWIKTIONARY("smwiktionary", Site.SET_ALL),
	SNWIKI("snwiki", Site.SET_ALL),
	SNWIKTIONARY("snwiktionary", Site.SET_ALL),
	SOURCESWIKI("sourceswiki", Site.SET_ALL),
	SOWIKI("sowiki", Site.SET_ALL),
	SOWIKTIONARY("sowiktionary", Site.SET_ALL),
	SPCOMWIKI("spcomwiki", Site.SET_ALL),
	SPECIESWIKI("specieswiki", Site.SET_ALL),
	SQWIKI("sqwiki", Site.SET_ALL),
	SQWIKIBOOKS("sqwikibooks", Site.SET_ALL),
	SQWIKINEWS("sqwikinews", Site.SET_ALL),
	SQWIKIQUOTE("sqwikiquote", Site.SET_ALL),
	SQWIKTIONARY("sqwiktionary", Site.SET_ALL),
	SRNWIKI("srnwiki", Site.SET_ALL),
	SRWIKI("srwiki", Site.SET_ALL),
	SRWIKIBOOKS("srwikibooks", Site.SET_ALL),
	SRWIKINEWS("srwikinews", Site.SET_ALL),
	SRWIKIQUOTE("srwikiquote", Site.SET_ALL),
	SRWIKISOURCE("srwikisource", Site.SET_ALL),
	SRWIKTIONARY("srwiktionary", Site.SET_ALL),
	SSWIKI("sswiki", Site.SET_ALL),
	SSWIKTIONARY("sswiktionary", Site.SET_ALL),
	STEWARDWIKI("stewardwiki", Site.SET_ALL),
	STQWIKI("stqwiki", Site.SET_ALL),
	STRATEGYWIKI("strategywiki", Site.SET_ALL),
	STWIKI("stwiki", Site.SET_ALL),
	STWIKTIONARY("stwiktionary", Site.SET_ALL),
	SUWIKI("suwiki", Site.SET_ALL),
	SUWIKIBOOKS("suwikibooks", Site.SET_ALL),
	SUWIKIQUOTE("suwikiquote", Site.SET_ALL),
	SUWIKISOURCE("suwikisource", Site.SET_ALL),
	SUWIKTIONARY("suwiktionary", Site.SET_ALL),
	SVWIKI("svwiki", Site.SET_ALL),
	SVWIKIBOOKS("svwikibooks", Site.SET_ALL),
	SVWIKINEWS("svwikinews", Site.SET_ALL),
	SVWIKIQUOTE("svwikiquote", Site.SET_ALL),
	SVWIKISOURCE("svwikisource", Site.SET_ALL),
	SVWIKIVERSITY("svwikiversity", Site.SET_ALL),
	SVWIKIVOYAGE("svwikivoyage", Site.SET_ALL),
	SVWIKTIONARY("svwiktionary", Site.SET_ALL),
	SWWIKI("swwiki", Site.SET_ALL),
	SWWIKIBOOKS("swwikibooks", Site.SET_ALL),
	SWWIKTIONARY("swwiktionary", Site.SET_ALL),
	SYLWIKI("sylwiki", Site.SET_ALL),
	SYSOP_ITWIKI("sysop_itwiki", Site.SET_ALL),
	SYSOP_PLWIKI("sysop_plwiki", Site.SET_ALL),
	SZLWIKI("szlwiki", Site.SET_ALL),
	SZYWIKI("szywiki", Site.SET_ALL),
	TAWIKI("tawiki", Site.SET_ALL),
	TAWIKIBOOKS("tawikibooks", Site.SET_ALL),
	TAWIKINEWS("tawikinews", Site.SET_ALL),
	TAWIKIQUOTE("tawikiquote", Site.SET_ALL),
	TAWIKISOURCE("tawikisource", Site.SET_ALL),
	TAWIKTIONARY("tawiktionary", Site.SET_ALL),
	TAYWIKI("taywiki", Site.SET_ALL),
	TCYWIKI("tcywiki", Site.SET_ALL),
	TCYWIKISOURCE("tcywikisource", Site.SET_ALL),
	TCYWIKTIONARY("tcywiktionary", Site.SET_ALL),
	TDDWIKI("tddwiki", Site.SET_ALL),
	TECHCONDUCTWIKI("techconductwiki", Site.SET_ALL),
	TENWIKI("tenwiki", Site.SET_ALL),
	TEST2WIKI("test2wiki", Site.SET_ALL),
	TESTCOMMONSWIKI("testcommonswiki", Site.SET_ALL),
	TESTWIKI("testwiki", Site.SET_ALL),
	TESTWIKIDATAWIKI("testwikidatawiki", Site.SET_ALL),
	TETWIKI("tetwiki", Site.SET_ALL),
	TEWIKI("tewiki", Site.SET_ALL),
	TEWIKIBOOKS("tewikibooks", Site.SET_ALL),
	TEWIKIQUOTE("tewikiquote", Site.SET_ALL),
	TEWIKISOURCE("tewikisource", Site.SET_ALL),
	TEWIKTIONARY("tewiktionary", Site.SET_ALL),
	TGWIKI("tgwiki", Site.SET_ALL),
	TGWIKIBOOKS("tgwikibooks", Site.SET_ALL),
	TGWIKTIONARY("tgwiktionary", Site.SET_ALL),
	THANKYOUWIKI("thankyouwiki", Site.SET_ALL),
	THWIKI("thwiki", Site.SET_ALL),
	THWIKIBOOKS("thwikibooks", Site.SET_ALL),
	THWIKIMEDIA("thwikimedia", Site.SET_ALL),
	THWIKINEWS("thwikinews", Site.SET_ALL),
	THWIKIQUOTE("thwikiquote", Site.SET_ALL),
	THWIKISOURCE("thwikisource", Site.SET_ALL),
	THWIKTIONARY("thwiktionary", Site.SET_ALL),
	TIGWIKI("tigwiki", Site.SET_ALL),
	TIWIKI("tiwiki", Site.SET_ALL),
	TIWIKTIONARY("tiwiktionary", Site.SET_ALL),
	TKWIKI("tkwiki", Site.SET_ALL),
	TKWIKIBOOKS("tkwikibooks", Site.SET_ALL),
	TKWIKIQUOTE("tkwikiquote", Site.SET_ALL),
	TKWIKTIONARY("tkwiktionary", Site.SET_ALL),
	TLWIKI("tlwiki", Site.SET_ALL),
	TLWIKIBOOKS("tlwikibooks", Site.SET_ALL),
	TLWIKIQUOTE("tlwikiquote", Site.SET_ALL),
	TLWIKISOURCE("tlwikisource", Site.SET_ALL),
	TLWIKTIONARY("tlwiktionary", Site.SET_ALL),
	TLYWIKI("tlywiki", Site.SET_ALL),
	TNWIKI("tnwiki", Site.SET_ALL),
	TNWIKTIONARY("tnwiktionary", Site.SET_ALL),
	TOKWIKI("tokwiki", Site.SET_ALL),
	TOWIKI("towiki", Site.SET_ALL),
	TOWIKTIONARY("towiktionary", Site.SET_ALL),
	TPIWIKI("tpiwiki", Site.SET_ALL),
	TPIWIKTIONARY("tpiwiktionary", Site.SET_ALL),
	TRANSITIONTEAMWIKI("transitionteamwiki", Site.SET_ALL),
	TRVWIKI("trvwiki", Site.SET_ALL),
	TRWIKI("trwiki", Site.SET_ALL),
	TRWIKIBOOKS("trwikibooks", Site.SET_ALL),
	TRWIKIMEDIA("trwikimedia", Site.SET_ALL),
	TRWIKINEWS("trwikinews", Site.SET_ALL),
	TRWIKIQUOTE("trwikiquote", Site.SET_ALL),
	TRWIKISOURCE("trwikisource", Site.SET_ALL),
	TRWIKIVOYAGE("trwikivoyage", Site.SET_ALL),
	TRWIKTIONARY("trwiktionary", Site.SET_ALL),
	TSWIKI("tswiki", Site.SET_ALL),
	TSWIKTIONARY("tswiktionary", Site.SET_ALL),
	TTWIKI("ttwiki", Site.SET_ALL),
	TTWIKIBOOKS("ttwikibooks", Site.SET_ALL),
	TTWIKIQUOTE("ttwikiquote", Site.SET_ALL),
	TTWIKTIONARY("ttwiktionary", Site.SET_ALL),
	TUMWIKI("tumwiki", Site.SET_ALL),
	TWWIKI("twwiki", Site.SET_ALL),
	TWWIKTIONARY("twwiktionary", Site.SET_ALL),
	TYVWIKI("tyvwiki", Site.SET_ALL),
	TYWIKI("tywiki", Site.SET_ALL),
	U4CWIKI("u4cwiki", Site.SET_ALL),
	UAWIKIMEDIA("uawikimedia", Site.SET_ALL),
	UDMWIKI("udmwiki", Site.SET_ALL),
	UGWIKI("ugwiki", Site.SET_ALL),
	UGWIKIBOOKS("ugwikibooks", Site.SET_ALL),
	UGWIKIQUOTE("ugwikiquote", Site.SET_ALL),
	UGWIKTIONARY("ugwiktionary", Site.SET_ALL),
	UKWIKI("ukwiki", Site.SET_ALL),
	UKWIKIBOOKS("ukwikibooks", Site.SET_ALL),
	UKWIKINEWS("ukwikinews", Site.SET_ALL),
	UKWIKIQUOTE("ukwikiquote", Site.SET_ALL),
	UKWIKISOURCE("ukwikisource", Site.SET_ALL),
	UKWIKIVOYAGE("ukwikivoyage", Site.SET_ALL),
	UKWIKTIONARY("ukwiktionary", Site.SET_ALL),
	URWIKI("urwiki", Site.SET_ALL),
	URWIKIBOOKS("urwikibooks", Site.SET_ALL),
	URWIKIQUOTE("urwikiquote", Site.SET_ALL),
	URWIKISOURCE("urwikisource", Site.SET_ALL),
	URWIKTIONARY("urwiktionary", Site.SET_ALL),
	USABILITYWIKI("usabilitywiki", Site.SET_ALL),
	UZWIKI("uzwiki", Site.SET_ALL),
	UZWIKIBOOKS("uzwikibooks", Site.SET_ALL),
	UZWIKIQUOTE("uzwikiquote", Site.SET_ALL),
	UZWIKTIONARY("uzwiktionary", Site.SET_ALL),
	VECWIKI("vecwiki", Site.SET_ALL),
	VECWIKISOURCE("vecwikisource", Site.SET_ALL),
	VECWIKTIONARY("vecwiktionary", Site.SET_ALL),
	VEPWIKI("vepwiki", Site.SET_ALL),
	VEWIKI("vewiki", Site.SET_ALL),
	VEWIKIMEDIA("vewikimedia", Site.SET_ALL),
	VIWIKI("viwiki", Site.SET_ALL),
	VIWIKIBOOKS("viwikibooks", Site.SET_ALL),
	VIWIKIQUOTE("viwikiquote", Site.SET_ALL),
	VIWIKISOURCE("viwikisource", Site.SET_ALL),
	VIWIKIVOYAGE("viwikivoyage", Site.SET_ALL),
	VIWIKTIONARY("viwiktionary", Site.SET_ALL),
	VLSWIKI("vlswiki", Site.SET_ALL),
	VOTEWIKI("votewiki", Site.SET_ALL),
	VOWIKI("vowiki", Site.SET_ALL),
	VOWIKIBOOKS("vowikibooks", Site.SET_ALL),
	VOWIKIQUOTE("vowikiquote", Site.SET_ALL),
	VOWIKTIONARY("vowiktionary", Site.SET_ALL),
	WARWIKI("warwiki", Site.SET_ALL),
	WAWIKI("wawiki", Site.SET_ALL),
	WAWIKIBOOKS("wawikibooks", Site.SET_ALL),
	WAWIKISOURCE("wawikisource", Site.SET_ALL),
	WAWIKTIONARY("wawiktionary", Site.SET_ALL),
	WBWIKIMEDIA("wbwikimedia", Site.SET_ALL),
	WG_ENWIKI("wg_enwiki", Site.SET_ALL),
	WIKIDATAWIKI("wikidatawiki", Site.SET_ALL),
	WIKIFUNCTIONSWIKI("wikifunctionswiki", Site.SET_ALL),
	WIKIMANIA2005WIKI("wikimania2005wiki", Site.SET_ALL),
	WIKIMANIA2006WIKI("wikimania2006wiki", Site.SET_ALL),
	WIKIMANIA2007WIKI("wikimania2007wiki", Site.SET_ALL),
	WIKIMANIA2008WIKI("wikimania2008wiki", Site.SET_ALL),
	WIKIMANIA2009WIKI("wikimania2009wiki", Site.SET_ALL),
	WIKIMANIA2010WIKI("wikimania2010wiki", Site.SET_ALL),
	WIKIMANIA2011WIKI("wikimania2011wiki", Site.SET_ALL),
	WIKIMANIA2012WIKI("wikimania2012wiki", Site.SET_ALL),
	WIKIMANIA2013WIKI("wikimania2013wiki", Site.SET_ALL),
	WIKIMANIA2014WIKI("wikimania2014wiki", Site.SET_ALL),
	WIKIMANIA2015WIKI("wikimania2015wiki", Site.SET_ALL),
	WIKIMANIA2016WIKI("wikimania2016wiki", Site.SET_ALL),
	WIKIMANIA2017WIKI("wikimania2017wiki", Site.SET_ALL),
	WIKIMANIA2018WIKI("wikimania2018wiki", Site.SET_ALL),
	WIKIMANIATEAMWIKI("wikimaniateamwiki", Site.SET_ALL),
	WIKIMANIAWIKI("wikimaniawiki", Site.SET_ALL),
	WOWIKI("wowiki", Site.SET_ALL),
	WOWIKIQUOTE("wowikiquote", Site.SET_ALL),
	WOWIKTIONARY("wowiktionary", Site.SET_ALL),
	WUUWIKI("wuuwiki", Site.SET_ALL),
	XALWIKI("xalwiki", Site.SET_ALL),
	XHWIKI("xhwiki", Site.SET_ALL),
	XHWIKIBOOKS("xhwikibooks", Site.SET_ALL),
	XHWIKTIONARY("xhwiktionary", Site.SET_ALL),
	XMFWIKI("xmfwiki", Site.SET_ALL),
	YIWIKI("yiwiki", Site.SET_ALL),
	YIWIKISOURCE("yiwikisource", Site.SET_ALL),
	YIWIKTIONARY("yiwiktionary", Site.SET_ALL),
	YOWIKI("yowiki", Site.SET_ALL),
	YOWIKIBOOKS("yowikibooks", Site.SET_ALL),
	YOWIKTIONARY("yowiktionary", Site.SET_ALL),
	YUEWIKTIONARY("yuewiktionary", Site.SET_ALL),
	ZAWIKI("zawiki", Site.SET_ALL),
	ZAWIKIBOOKS("zawikibooks", Site.SET_ALL),
	ZAWIKIQUOTE("zawikiquote", Site.SET_ALL),
	ZAWIKTIONARY("zawiktionary", Site.SET_ALL),
	ZEAWIKI("zeawiki", Site.SET_ALL),
	ZGHWIKI("zghwiki", Site.SET_ALL),
	ZGHWIKTIONARY("zghwiktionary", Site.SET_ALL),
	ZH_CLASSICALWIKI("zh_classicalwiki", Site.SET_ALL),
	ZH_MIN_NANWIKI("zh_min_nanwiki", Site.SET_ALL),
	ZH_MIN_NANWIKIBOOKS("zh_min_nanwikibooks", Site.SET_ALL),
	ZH_MIN_NANWIKIQUOTE("zh_min_nanwikiquote", Site.SET_ALL),
	ZH_MIN_NANWIKISOURCE("zh_min_nanwikisource", Site.SET_ALL),
	ZH_MIN_NANWIKTIONARY("zh_min_nanwiktionary", Site.SET_ALL),
	ZH_YUEWIKI("zh_yuewiki", Site.SET_ALL),
	ZHWIKI("zhwiki", Site.SET_ALL),
	ZHWIKIBOOKS("zhwikibooks", Site.SET_ALL),
	ZHWIKINEWS("zhwikinews", Site.SET_ALL),
	ZHWIKIQUOTE("zhwikiquote", Site.SET_ALL),
	ZHWIKISOURCE("zhwikisource", Site.SET_ALL),
	ZHWIKIVERSITY("zhwikiversity", Site.SET_ALL),
	ZHWIKIVOYAGE("zhwikivoyage", Site.SET_ALL),
	ZHWIKTIONARY("zhwiktionary", Site.SET_ALL),
	ZUWIKI("zuwiki", Site.SET_ALL),
	ZUWIKIBOOKS("zuwikibooks", Site.SET_ALL),
	ZUWIKTIONARY("zuwiktionary", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryUnreadnotificationpagesWikis> set =
				EnumSet.noneOf(QueryUnreadnotificationpagesWikis.class);

		public QueryUnreadnotificationpagesWikis[] build() {
			return set.toArray(QueryUnreadnotificationpagesWikis[]::new);
		}

		public Builder V_42() {
			set.add(V_42);
			return this;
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

		public Builder ADVISORSWIKI() {
			set.add(ADVISORSWIKI);
			return this;
		}

		public Builder ADVISORYWIKI() {
			set.add(ADVISORYWIKI);
			return this;
		}

		public Builder ADYWIKI() {
			set.add(ADYWIKI);
			return this;
		}

		public Builder AEWIKIMEDIA() {
			set.add(AEWIKIMEDIA);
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

		public Builder AMWIKIMEDIA() {
			set.add(AMWIKIMEDIA);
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

		public Builder ARBCOM_CSWIKI() {
			set.add(ARBCOM_CSWIKI);
			return this;
		}

		public Builder ARBCOM_DEWIKI() {
			set.add(ARBCOM_DEWIKI);
			return this;
		}

		public Builder ARBCOM_ENWIKI() {
			set.add(ARBCOM_ENWIKI);
			return this;
		}

		public Builder ARBCOM_FIWIKI() {
			set.add(ARBCOM_FIWIKI);
			return this;
		}

		public Builder ARBCOM_ITWIKI() {
			set.add(ARBCOM_ITWIKI);
			return this;
		}

		public Builder ARBCOM_NLWIKI() {
			set.add(ARBCOM_NLWIKI);
			return this;
		}

		public Builder ARBCOM_PLWIKI() {
			set.add(ARBCOM_PLWIKI);
			return this;
		}

		public Builder ARBCOM_RUWIKI() {
			set.add(ARBCOM_RUWIKI);
			return this;
		}

		public Builder ARBCOM_ZHWIKI() {
			set.add(ARBCOM_ZHWIKI);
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

		public Builder ARWIKIMEDIA() {
			set.add(ARWIKIMEDIA);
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

		public Builder AUDITCOMWIKI() {
			set.add(AUDITCOMWIKI);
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

		public Builder AZWIKIMEDIA() {
			set.add(AZWIKIMEDIA);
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

		public Builder BDWIKIMEDIA() {
			set.add(BDWIKIMEDIA);
			return this;
		}

		public Builder BE_X_OLDWIKI() {
			set.add(BE_X_OLDWIKI);
			return this;
		}

		public Builder BETAWIKIVERSITY() {
			set.add(BETAWIKIVERSITY);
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

		public Builder BEWIKIMEDIA() {
			set.add(BEWIKIMEDIA);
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

		public Builder BOARDGOVCOMWIKI() {
			set.add(BOARDGOVCOMWIKI);
			return this;
		}

		public Builder BOARDWIKI() {
			set.add(BOARDWIKI);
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

		public Builder BRWIKIMEDIA() {
			set.add(BRWIKIMEDIA);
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

		public Builder CAWIKIMEDIA() {
			set.add(CAWIKIMEDIA);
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

		public Builder CHAIRWIKI() {
			set.add(CHAIRWIKI);
			return this;
		}

		public Builder CHAPCOMWIKI() {
			set.add(CHAPCOMWIKI);
			return this;
		}

		public Builder CHECKUSERWIKI() {
			set.add(CHECKUSERWIKI);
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

		public Builder CNWIKIMEDIA() {
			set.add(CNWIKIMEDIA);
			return this;
		}

		public Builder COLLABWIKI() {
			set.add(COLLABWIKI);
			return this;
		}

		public Builder COMMONSWIKI() {
			set.add(COMMONSWIKI);
			return this;
		}

		public Builder CONDUCTWIKI() {
			set.add(CONDUCTWIKI);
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

		public Builder COWIKIMEDIA() {
			set.add(COWIKIMEDIA);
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

		public Builder DKWIKIMEDIA() {
			set.add(DKWIKIMEDIA);
			return this;
		}

		public Builder DONATEWIKI() {
			set.add(DONATEWIKI);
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

		public Builder ECWIKIMEDIA() {
			set.add(ECWIKIMEDIA);
			return this;
		}

		public Builder EEWIKI() {
			set.add(EEWIKI);
			return this;
		}

		public Builder ELECTCOMWIKI() {
			set.add(ELECTCOMWIKI);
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

		public Builder ETWIKIMEDIA() {
			set.add(ETWIKIMEDIA);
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

		public Builder EXECWIKI() {
			set.add(EXECWIKI);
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

		public Builder FDCWIKI() {
			set.add(FDCWIKI);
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

		public Builder FIWIKIMEDIA() {
			set.add(FIWIKIMEDIA);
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

		public Builder GEWIKIMEDIA() {
			set.add(GEWIKIMEDIA);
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

		public Builder GRANTSWIKI() {
			set.add(GRANTSWIKI);
			return this;
		}

		public Builder GRWIKIMEDIA() {
			set.add(GRWIKIMEDIA);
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

		public Builder HIWIKIMEDIA() {
			set.add(HIWIKIMEDIA);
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

		public Builder ID_INTERNALWIKIMEDIA() {
			set.add(ID_INTERNALWIKIMEDIA);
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

		public Builder IDWIKIMEDIA() {
			set.add(IDWIKIMEDIA);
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

		public Builder IEGCOMWIKI() {
			set.add(IEGCOMWIKI);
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

		public Builder ILWIKIMEDIA() {
			set.add(ILWIKIMEDIA);
			return this;
		}

		public Builder INCUBATORWIKI() {
			set.add(INCUBATORWIKI);
			return this;
		}

		public Builder INHWIKI() {
			set.add(INHWIKI);
			return this;
		}

		public Builder INTERNALWIKI() {
			set.add(INTERNALWIKI);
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

		public Builder LABSWIKI() {
			set.add(LABSWIKI);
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

		public Builder LEGALTEAMWIKI() {
			set.add(LEGALTEAMWIKI);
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

		public Builder LOGINWIKI() {
			set.add(LOGINWIKI);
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

		public Builder MAIWIKIMEDIA() {
			set.add(MAIWIKIMEDIA);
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

		public Builder MKWIKIMEDIA() {
			set.add(MKWIKIMEDIA);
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

		public Builder MOVEMENTROLESWIKI() {
			set.add(MOVEMENTROLESWIKI);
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

		public Builder MXWIKIMEDIA() {
			set.add(MXWIKIMEDIA);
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

		public Builder NGWIKIMEDIA() {
			set.add(NGWIKIMEDIA);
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

		public Builder NLWIKIMEDIA() {
			set.add(NLWIKIMEDIA);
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

		public Builder NOBOARD_CHAPTERSWIKIMEDIA() {
			set.add(NOBOARD_CHAPTERSWIKIMEDIA);
			return this;
		}

		public Builder NOSTALGIAWIKI() {
			set.add(NOSTALGIAWIKI);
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

		public Builder NOWIKIMEDIA() {
			set.add(NOWIKIMEDIA);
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

		public Builder NYCWIKIMEDIA() {
			set.add(NYCWIKIMEDIA);
			return this;
		}

		public Builder NYWIKI() {
			set.add(NYWIKI);
			return this;
		}

		public Builder NZWIKIMEDIA() {
			set.add(NZWIKIMEDIA);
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

		public Builder OFFICEWIKI() {
			set.add(OFFICEWIKI);
			return this;
		}

		public Builder OLOWIKI() {
			set.add(OLOWIKI);
			return this;
		}

		public Builder OMBUDSMENWIKI() {
			set.add(OMBUDSMENWIKI);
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

		public Builder OTRS_WIKIWIKI() {
			set.add(OTRS_WIKIWIKI);
			return this;
		}

		public Builder OUTREACHWIKI() {
			set.add(OUTREACHWIKI);
			return this;
		}

		public Builder PA_USWIKIMEDIA() {
			set.add(PA_USWIKIMEDIA);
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

		public Builder PLWIKIMEDIA() {
			set.add(PLWIKIMEDIA);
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

		public Builder PROJECTCOMWIKI() {
			set.add(PROJECTCOMWIKI);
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

		public Builder PTWIKIMEDIA() {
			set.add(PTWIKIMEDIA);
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

		public Builder PUNJABIWIKIMEDIA() {
			set.add(PUNJABIWIKIMEDIA);
			return this;
		}

		public Builder PWNWIKI() {
			set.add(PWNWIKI);
			return this;
		}

		public Builder QUALITYWIKI() {
			set.add(QUALITYWIKI);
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

		public Builder ROMDWIKIMEDIA() {
			set.add(ROMDWIKIMEDIA);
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

		public Builder RSWIKIMEDIA() {
			set.add(RSWIKIMEDIA);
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

		public Builder RUWIKIMEDIA() {
			set.add(RUWIKIMEDIA);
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

		public Builder SEARCHCOMWIKI() {
			set.add(SEARCHCOMWIKI);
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

		public Builder SEWIKIMEDIA() {
			set.add(SEWIKIMEDIA);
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

		public Builder SPCOMWIKI() {
			set.add(SPCOMWIKI);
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

		public Builder STEWARDWIKI() {
			set.add(STEWARDWIKI);
			return this;
		}

		public Builder STQWIKI() {
			set.add(STQWIKI);
			return this;
		}

		public Builder STRATEGYWIKI() {
			set.add(STRATEGYWIKI);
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

		public Builder SYSOP_ITWIKI() {
			set.add(SYSOP_ITWIKI);
			return this;
		}

		public Builder SYSOP_PLWIKI() {
			set.add(SYSOP_PLWIKI);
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

		public Builder TECHCONDUCTWIKI() {
			set.add(TECHCONDUCTWIKI);
			return this;
		}

		public Builder TENWIKI() {
			set.add(TENWIKI);
			return this;
		}

		public Builder TEST2WIKI() {
			set.add(TEST2WIKI);
			return this;
		}

		public Builder TESTCOMMONSWIKI() {
			set.add(TESTCOMMONSWIKI);
			return this;
		}

		public Builder TESTWIKI() {
			set.add(TESTWIKI);
			return this;
		}

		public Builder TESTWIKIDATAWIKI() {
			set.add(TESTWIKIDATAWIKI);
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

		public Builder THANKYOUWIKI() {
			set.add(THANKYOUWIKI);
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

		public Builder THWIKIMEDIA() {
			set.add(THWIKIMEDIA);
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

		public Builder TRANSITIONTEAMWIKI() {
			set.add(TRANSITIONTEAMWIKI);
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

		public Builder TRWIKIMEDIA() {
			set.add(TRWIKIMEDIA);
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

		public Builder U4CWIKI() {
			set.add(U4CWIKI);
			return this;
		}

		public Builder UAWIKIMEDIA() {
			set.add(UAWIKIMEDIA);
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

		public Builder USABILITYWIKI() {
			set.add(USABILITYWIKI);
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

		public Builder VEWIKIMEDIA() {
			set.add(VEWIKIMEDIA);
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

		public Builder VOTEWIKI() {
			set.add(VOTEWIKI);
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

		public Builder WBWIKIMEDIA() {
			set.add(WBWIKIMEDIA);
			return this;
		}

		public Builder WG_ENWIKI() {
			set.add(WG_ENWIKI);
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

		public Builder WIKIMANIA2005WIKI() {
			set.add(WIKIMANIA2005WIKI);
			return this;
		}

		public Builder WIKIMANIA2006WIKI() {
			set.add(WIKIMANIA2006WIKI);
			return this;
		}

		public Builder WIKIMANIA2007WIKI() {
			set.add(WIKIMANIA2007WIKI);
			return this;
		}

		public Builder WIKIMANIA2008WIKI() {
			set.add(WIKIMANIA2008WIKI);
			return this;
		}

		public Builder WIKIMANIA2009WIKI() {
			set.add(WIKIMANIA2009WIKI);
			return this;
		}

		public Builder WIKIMANIA2010WIKI() {
			set.add(WIKIMANIA2010WIKI);
			return this;
		}

		public Builder WIKIMANIA2011WIKI() {
			set.add(WIKIMANIA2011WIKI);
			return this;
		}

		public Builder WIKIMANIA2012WIKI() {
			set.add(WIKIMANIA2012WIKI);
			return this;
		}

		public Builder WIKIMANIA2013WIKI() {
			set.add(WIKIMANIA2013WIKI);
			return this;
		}

		public Builder WIKIMANIA2014WIKI() {
			set.add(WIKIMANIA2014WIKI);
			return this;
		}

		public Builder WIKIMANIA2015WIKI() {
			set.add(WIKIMANIA2015WIKI);
			return this;
		}

		public Builder WIKIMANIA2016WIKI() {
			set.add(WIKIMANIA2016WIKI);
			return this;
		}

		public Builder WIKIMANIA2017WIKI() {
			set.add(WIKIMANIA2017WIKI);
			return this;
		}

		public Builder WIKIMANIA2018WIKI() {
			set.add(WIKIMANIA2018WIKI);
			return this;
		}

		public Builder WIKIMANIATEAMWIKI() {
			set.add(WIKIMANIATEAMWIKI);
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

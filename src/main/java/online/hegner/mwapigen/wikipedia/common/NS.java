package online.hegner.mwapigen.wikipedia.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.RequiredArgsConstructor;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import online.hegner.mwapigen.wikipedia.Site;

@Getter
@RequiredArgsConstructor
public enum NS {
	MEDIA(
			-2,
			false,
			"Media:",
			"Media",
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Medium"), Map.entry(Site.FR, "Média"))),
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Medium:"), Map.entry(Site.FR, "Média:")))),
	SPECIAL(
			-1,
			false,
			"Special:",
			"Special",
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Spezial"), Map.entry(Site.FR, "Spécial"))),
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Spezial:"), Map.entry(Site.FR, "Spécial:")))),
	MAIN(0, false, "", "Main", null, null),
	TALK(
			1,
			true,
			"Talk:",
			"Talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Diskussion"), Map.entry(Site.FR, "Discussion"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Diskussion:"), Map.entry(Site.FR, "Discussion:")))),
	USER(
			2,
			false,
			"User:",
			"User",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Benutzer"), Map.entry(Site.FR, "Utilisateur"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Benutzer:"), Map.entry(Site.FR, "Utilisateur:")))),
	USER_TALK(
			3,
			true,
			"User talk:",
			"User talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Benutzer Diskussion"),
							Map.entry(Site.FR, "Discussion utilisateur"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Benutzer Diskussion:"),
							Map.entry(Site.FR, "Discussion utilisateur:")))),
	PROJECT(
			4,
			false,
			"Project:",
			"Project",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.EN, "Wikipedia"),
							Map.entry(Site.EN_WIKTIONARY, "Wiktionary"),
							Map.entry(Site.DE, "Wikipedia"),
							Map.entry(Site.FR, "Wikipédia"),
							Map.entry(Site.COMMONS, "Commons"),
							Map.entry(Site.WIKIDATA, "Wikidata"),
							Map.entry(Site.META, "Meta"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.EN, "Wikipedia:"),
							Map.entry(Site.EN_WIKTIONARY, "Wiktionary:"),
							Map.entry(Site.DE, "Wikipedia:"),
							Map.entry(Site.FR, "Wikipédia:"),
							Map.entry(Site.COMMONS, "Commons:"),
							Map.entry(Site.WIKIDATA, "Wikidata:"),
							Map.entry(Site.META, "Meta:")))),
	PROJECT_TALK(
			5,
			true,
			"Project talk:",
			"Project talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.EN, "Wikipedia talk"),
							Map.entry(Site.EN_WIKTIONARY, "Wiktionary talk"),
							Map.entry(Site.DE, "Wikipedia Diskussion"),
							Map.entry(Site.FR, "Discussion Wikipédia"),
							Map.entry(Site.COMMONS, "Commons talk"),
							Map.entry(Site.WIKIDATA, "Wikidata talk"),
							Map.entry(Site.META, "Meta talk"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.EN, "Wikipedia talk:"),
							Map.entry(Site.EN_WIKTIONARY, "Wiktionary talk:"),
							Map.entry(Site.DE, "Wikipedia Diskussion:"),
							Map.entry(Site.FR, "Discussion Wikipédia:"),
							Map.entry(Site.COMMONS, "Commons talk:"),
							Map.entry(Site.WIKIDATA, "Wikidata talk:"),
							Map.entry(Site.META, "Meta talk:")))),
	FILE(
			6,
			false,
			"File:",
			"File",
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Datei"), Map.entry(Site.FR, "Fichier"))),
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Datei:"), Map.entry(Site.FR, "Fichier:")))),
	FILE_TALK(
			7,
			true,
			"File talk:",
			"File talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Datei Diskussion"),
							Map.entry(Site.FR, "Discussion fichier"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Datei Diskussion:"),
							Map.entry(Site.FR, "Discussion fichier:")))),
	MEDIAWIKI(8, false, "MediaWiki:", "MediaWiki", null, null),
	MEDIAWIKI_TALK(
			9,
			true,
			"MediaWiki talk:",
			"MediaWiki talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "MediaWiki Diskussion"),
							Map.entry(Site.FR, "Discussion MediaWiki"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "MediaWiki Diskussion:"),
							Map.entry(Site.FR, "Discussion MediaWiki:")))),
	TEMPLATE(
			10,
			false,
			"Template:",
			"Template",
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Vorlage"), Map.entry(Site.FR, "Modèle"))),
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Vorlage:"), Map.entry(Site.FR, "Modèle:")))),
	TEMPLATE_TALK(
			11,
			true,
			"Template talk:",
			"Template talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Vorlage Diskussion"),
							Map.entry(Site.FR, "Discussion modèle"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Vorlage Diskussion:"),
							Map.entry(Site.FR, "Discussion modèle:")))),
	HELP(
			12,
			false,
			"Help:",
			"Help",
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Hilfe"), Map.entry(Site.FR, "Aide"))),
			new EnumMap<>(
					Map.ofEntries(Map.entry(Site.DE, "Hilfe:"), Map.entry(Site.FR, "Aide:")))),
	HELP_TALK(
			13,
			true,
			"Help talk:",
			"Help talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Hilfe Diskussion"),
							Map.entry(Site.FR, "Discussion aide"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Hilfe Diskussion:"),
							Map.entry(Site.FR, "Discussion aide:")))),
	CATEGORY(
			14,
			false,
			"Category:",
			"Category",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Kategorie"), Map.entry(Site.FR, "Catégorie"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Kategorie:"), Map.entry(Site.FR, "Catégorie:")))),
	CATEGORY_TALK(
			15,
			true,
			"Category talk:",
			"Category talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Kategorie Diskussion"),
							Map.entry(Site.FR, "Discussion catégorie"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Kategorie Diskussion:"),
							Map.entry(Site.FR, "Discussion catégorie:")))),
	THREAD(90, false, "Thread:", "Thread", null, null),
	THREAD_TALK(91, true, "Thread talk:", "Thread talk", null, null),
	SUMMARY(92, false, "Summary:", "Summary", null, null),
	SUMMARY_TALK(93, true, "Summary talk:", "Summary talk", null, null),
	PORTAL(100, false, "Portal:", "Portal", null, null),
	PORTAL_TALK(101, true, "Portal talk:", "Portal talk", null, null),
	PROJET(102, false, "Projet:", "Projet", null, null),
	DISCUSSION_PROJET(103, true, "Discussion Projet:", "Discussion Projet", null, null),
	REFERENCE(104, false, "Référence:", "Référence", null, null),
	DISCUSSION_REFERENCE(105, true, "Discussion Référence:", "Discussion Référence", null, null),
	RHYMES(106, false, "Rhymes:", "Rhymes", null, null),
	RHYMES_TALK(107, true, "Rhymes talk:", "Rhymes talk", null, null),
	TRANSWIKI(108, false, "Transwiki:", "Transwiki", null, null),
	TRANSWIKI_TALK(109, true, "Transwiki talk:", "Transwiki talk", null, null),
	THESAURUS(110, false, "Thesaurus:", "Thesaurus", null, null),
	THESAURUS_TALK(111, true, "Thesaurus talk:", "Thesaurus talk", null, null),
	CITATIONS(114, false, "Citations:", "Citations", null, null),
	CITATIONS_TALK(115, true, "Citations talk:", "Citations talk", null, null),
	SIGN_GLOSS(116, false, "Sign gloss:", "Sign gloss", null, null),
	SIGN_GLOSS_TALK(117, true, "Sign gloss talk:", "Sign gloss talk", null, null),
	DRAFT(118, false, "Draft:", "Draft", null, null),
	DRAFT_TALK(119, true, "Draft talk:", "Draft talk", null, null),
	PROPERTY(120, false, "Property:", "Property", null, null),
	PROPERTY_TALK(121, true, "Property talk:", "Property talk", null, null),
	QUERY(122, false, "Query:", "Query", null, null),
	QUERY_TALK(123, true, "Query talk:", "Query talk", null, null),
	MOS(126, false, "MOS:", "MOS", null, null),
	MOS_TALK(127, true, "MOS talk:", "MOS talk", null, null),
	LEXEME(146, false, "Lexeme:", "Lexeme", null, null),
	LEXEME_TALK(147, true, "Lexeme talk:", "Lexeme talk", null, null),
	GRANTS(200, false, "Grants:", "Grants", null, null),
	GRANTS_TALK(201, true, "Grants talk:", "Grants talk", null, null),
	RESEARCH(202, false, "Research:", "Research", null, null),
	RESEARCH_TALK(203, true, "Research talk:", "Research talk", null, null),
	IBEROCOOP(206, false, "Iberocoop:", "Iberocoop", null, null),
	IBEROCOOP_TALK(207, true, "Iberocoop talk:", "Iberocoop talk", null, null),
	CAMPAIGN(460, false, "Campaign:", "Campaign", null, null),
	CAMPAIGN_TALK(461, true, "Campaign talk:", "Campaign talk", null, null),
	SCHEMA(470, false, "Schema:", "Schema", null, null),
	SCHEMA_TALK(471, true, "Schema talk:", "Schema talk", null, null),
	CONFIG(482, false, "Config:", "Config", null, null),
	CONFIG_TALK(483, true, "Config talk:", "Config talk", null, null),
	DATA(486, false, "Data:", "Data", null, null),
	DATA_TALK(487, true, "Data talk:", "Data talk", null, null),
	ENTITYSCHEMA(640, false, "EntitySchema:", "EntitySchema", null, null),
	ENTITYSCHEMA_TALK(641, true, "EntitySchema talk:", "EntitySchema talk", null, null),
	TIMEDTEXT(710, false, "TimedText:", "TimedText", null, null),
	TIMEDTEXT_TALK(711, true, "TimedText talk:", "TimedText talk", null, null),
	MODULE(
			828,
			false,
			"Module:",
			"Module",
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Modul"))),
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Modul:")))),
	MODULE_TALK(
			829,
			true,
			"Module talk:",
			"Module talk",
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Modul Diskussion"),
							Map.entry(Site.FR, "Discussion module"))),
			new EnumMap<>(
					Map.ofEntries(
							Map.entry(Site.DE, "Modul Diskussion:"),
							Map.entry(Site.FR, "Discussion module:")))),
	PACKAGE(850, false, "Package:", "Package", null, null),
	PACKAGE_TALK(851, true, "Package talk:", "Package talk", null, null),
	CNBANNER(866, false, "CNBanner:", "CNBanner", null, null),
	CNBANNER_TALK(867, true, "CNBanner talk:", "CNBanner talk", null, null),
	TRANSLATIONS(1198, false, "Translations:", "Translations", null, null),
	TRANSLATIONS_TALK(1199, true, "Translations talk:", "Translations talk", null, null),
	EVENT(
			1728,
			false,
			"Event:",
			"Event",
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Veranstaltung"))),
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Veranstaltung:")))),
	EVENT_TALK(
			1729,
			true,
			"Event talk:",
			"Event talk",
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Veranstaltung Diskussion"))),
			new EnumMap<>(Map.ofEntries(Map.entry(Site.DE, "Veranstaltung Diskussion:")))),
	TOPIC(
			2600,
			false,
			"Topic:",
			"Topic",
			new EnumMap<>(Map.ofEntries(Map.entry(Site.FR, "Sujet"))),
			new EnumMap<>(Map.ofEntries(Map.entry(Site.FR, "Sujet:")))),
	NEWSLETTER(5500, false, "Newsletter:", "Newsletter", null, null),
	NEWSLETTER_TALK(5501, true, "Newsletter talk:", "Newsletter talk", null, null);
	private static final Map<String, NS> BY_NAME = new HashMap<>();

	static {
		for (var ns : values()) BY_NAME.putIfAbsent(ns.label.toLowerCase(Locale.ROOT), ns);
		for (var ns : values()) {
			if (ns.alternativeLabels == null) continue;
			for (var alt : ns.alternativeLabels.values())
				BY_NAME.putIfAbsent(alt.toLowerCase(Locale.ROOT), ns);
		}
	}

	private final int id;
	private final boolean talk;
	private final String prefix;
	private final String label;
	private final @Nullable EnumMap<Site, String> alternativeLabels;
	private final @Nullable EnumMap<Site, String> alternativePrefixes;

	@JsonValue
	public int getJsonValue() {
		return id;
	}

	@JsonCreator
	public static @Nullable NS fromJson(int id) {
		try {
			return fromId(id);
		} catch (IllegalArgumentException e) {
			// pages with invalid titles may carry a namespace this client does
			// not know; keep the rest of the response usable
			return null;
		}
	}

	public static NS fromId(int id) {
		return switch (id) {
			case -2 -> MEDIA;
			case -1 -> SPECIAL;
			case 0 -> MAIN;
			case 1 -> TALK;
			case 2 -> USER;
			case 3 -> USER_TALK;
			case 4 -> PROJECT;
			case 5 -> PROJECT_TALK;
			case 6 -> FILE;
			case 7 -> FILE_TALK;
			case 8 -> MEDIAWIKI;
			case 9 -> MEDIAWIKI_TALK;
			case 10 -> TEMPLATE;
			case 11 -> TEMPLATE_TALK;
			case 12 -> HELP;
			case 13 -> HELP_TALK;
			case 14 -> CATEGORY;
			case 15 -> CATEGORY_TALK;
			case 90 -> THREAD;
			case 91 -> THREAD_TALK;
			case 92 -> SUMMARY;
			case 93 -> SUMMARY_TALK;
			case 100 -> PORTAL;
			case 101 -> PORTAL_TALK;
			case 102 -> PROJET;
			case 103 -> DISCUSSION_PROJET;
			case 104 -> REFERENCE;
			case 105 -> DISCUSSION_REFERENCE;
			case 106 -> RHYMES;
			case 107 -> RHYMES_TALK;
			case 108 -> TRANSWIKI;
			case 109 -> TRANSWIKI_TALK;
			case 110 -> THESAURUS;
			case 111 -> THESAURUS_TALK;
			case 114 -> CITATIONS;
			case 115 -> CITATIONS_TALK;
			case 116 -> SIGN_GLOSS;
			case 117 -> SIGN_GLOSS_TALK;
			case 118 -> DRAFT;
			case 119 -> DRAFT_TALK;
			case 120 -> PROPERTY;
			case 121 -> PROPERTY_TALK;
			case 122 -> QUERY;
			case 123 -> QUERY_TALK;
			case 126 -> MOS;
			case 127 -> MOS_TALK;
			case 146 -> LEXEME;
			case 147 -> LEXEME_TALK;
			case 200 -> GRANTS;
			case 201 -> GRANTS_TALK;
			case 202 -> RESEARCH;
			case 203 -> RESEARCH_TALK;
			case 206 -> IBEROCOOP;
			case 207 -> IBEROCOOP_TALK;
			case 460 -> CAMPAIGN;
			case 461 -> CAMPAIGN_TALK;
			case 470 -> SCHEMA;
			case 471 -> SCHEMA_TALK;
			case 482 -> CONFIG;
			case 483 -> CONFIG_TALK;
			case 486 -> DATA;
			case 487 -> DATA_TALK;
			case 640 -> ENTITYSCHEMA;
			case 641 -> ENTITYSCHEMA_TALK;
			case 710 -> TIMEDTEXT;
			case 711 -> TIMEDTEXT_TALK;
			case 828 -> MODULE;
			case 829 -> MODULE_TALK;
			case 850 -> PACKAGE;
			case 851 -> PACKAGE_TALK;
			case 866 -> CNBANNER;
			case 867 -> CNBANNER_TALK;
			case 1198 -> TRANSLATIONS;
			case 1199 -> TRANSLATIONS_TALK;
			case 1728 -> EVENT;
			case 1729 -> EVENT_TALK;
			case 2600 -> TOPIC;
			case 5500 -> NEWSLETTER;
			case 5501 -> NEWSLETTER_TALK;
			default -> throw new IllegalArgumentException("Unknown namespace id " + id);
		};
	}

	public static NS fromName(String name) {
		NS result = fromNameOrNull(name);
		if (result == null) {
			throw new IllegalArgumentException("Unknown namespace name " + name);
		}
		return result;
	}

	public static @Nullable NS fromNameOrNull(String name) {
		if (name == null) return null;
		return BY_NAME.get(name.strip().toLowerCase(Locale.ROOT));
	}
}

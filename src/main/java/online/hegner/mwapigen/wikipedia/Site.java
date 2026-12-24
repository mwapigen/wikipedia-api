package online.hegner.mwapigen.wikipedia;

import java.util.EnumSet;
import lombok.RequiredArgsConstructor;
import lombok.Getter;

@Getter
@RequiredArgsConstructor
public enum Site {
	EN(
			"https://en.wikipedia.org",
			"https://en.wikipedia.org/w/api.php",
			"https://en.wikipedia.org/w/rest.php",
			"Wikipedia",
			"Wikipedia talk"),
	EN_WIKTIONARY(
			"https://en.wiktionary.org",
			"https://en.wiktionary.org/w/api.php",
			"https://en.wiktionary.org/w/rest.php",
			"Wiktionary",
			"Wiktionary talk"),
	DE(
			"https://de.wikipedia.org",
			"https://de.wikipedia.org/w/api.php",
			"https://de.wikipedia.org/w/rest.php",
			"Wikipedia",
			"Wikipedia Diskussion"),
	FR(
			"https://fr.wikipedia.org",
			"https://fr.wikipedia.org/w/api.php",
			"https://fr.wikipedia.org/w/rest.php",
			"Wikipédia",
			"Discussion Wikipédia"),
	COMMONS(
			"https://commons.wikimedia.org",
			"https://commons.wikimedia.org/w/api.php",
			"https://commons.wikimedia.org/w/rest.php",
			"Commons",
			"Commons talk"),
	WIKIDATA(
			"https://www.wikidata.org",
			"https://www.wikidata.org/w/api.php",
			"https://www.wikidata.org/w/rest.php",
			"Wikidata",
			"Wikidata talk"),
	META(
			"https://meta.wikimedia.org",
			"https://meta.wikimedia.org/w/api.php",
			"https://meta.wikimedia.org/w/rest.php",
			"Meta",
			"Meta talk"),
	MWORG(
			"https://www.mediawiki.org",
			"https://www.mediawiki.org/w/api.php",
			"https://www.mediawiki.org/w/rest.php",
			"Project",
			"Project talk");
	public static final EnumSet<Site> SET_ALL = EnumSet.allOf(Site.class);
	private final String baseURL;
	private final String apiURL;
	private final String restURL;
	private final String projectNamespace;
	private final String projectTalkNamespace;

	public String getProjectNamespacePrefix() {
		return projectNamespace + ":";
	}

	public String getProjectTalkNamespacePrefix() {
		return projectTalkNamespace + ":";
	}
}

package online.hegner.mwapigen.wikipedia;

import java.util.EnumSet;
import lombok.RequiredArgsConstructor;
import lombok.Getter;

@Getter
@RequiredArgsConstructor
public enum Site {
	EN("https://en.wikipedia.org/w/api.php", "https://en.wikipedia.org/w/rest.php"),
	EN_WIKTIONARY("https://en.wiktionary.org/w/api.php", "https://en.wiktionary.org/w/rest.php"),
	DE("https://de.wikipedia.org/w/api.php", "https://de.wikipedia.org/w/rest.php"),
	FR("https://fr.wikipedia.org/w/api.php", "https://fr.wikipedia.org/w/rest.php"),
	COMMONS("https://commons.wikimedia.org/w/api.php", "https://commons.wikimedia.org/w/rest.php"),
	WIKIDATA("https://www.wikidata.org/w/api.php", "https://www.wikidata.org/w/rest.php"),
	META("https://meta.wikimedia.org/w/api.php", "https://meta.wikimedia.org/w/rest.php"),
	MWORG("https://www.mediawiki.org/w/api.php", "https://www.mediawiki.org/w/rest.php");
	public static final EnumSet<Site> SET_ALL = EnumSet.allOf(Site.class);
	private final String apiURL;
	private final String restURL;
}

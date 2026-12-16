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
 * Array of elements of the item to ignore conflicts for. Can only contain values of
 * "<var>description</var>", "<var>sitelink</var>" and "<var>statement</var>"
 */
@Getter
@RequiredArgsConstructor
public enum WbmergeitemsIgnoreconflicts {
	DESCRIPTION("description", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	SITELINK("sitelink", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA)),
	STATEMENT("statement", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbmergeitemsIgnoreconflicts> set =
				EnumSet.noneOf(WbmergeitemsIgnoreconflicts.class);

		public WbmergeitemsIgnoreconflicts[] build() {
			return set.toArray(WbmergeitemsIgnoreconflicts[]::new);
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder SITELINK() {
			set.add(SITELINK);
			return this;
		}

		public Builder STATEMENT() {
			set.add(STATEMENT);
			return this;
		}
	}
}

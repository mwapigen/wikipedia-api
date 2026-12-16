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
 * Some parts of the claim are returned optionally. This parameter controls which ones are returned.
 */
@Getter
@RequiredArgsConstructor
public enum WbgetclaimsProps {
	REFERENCES("references", java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WbgetclaimsProps> set = EnumSet.noneOf(WbgetclaimsProps.class);

		public WbgetclaimsProps[] build() {
			return set.toArray(WbgetclaimsProps[]::new);
		}

		public Builder REFERENCES() {
			set.add(REFERENCES);
			return this;
		}
	}
}

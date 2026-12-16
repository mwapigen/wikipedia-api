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

/** Return individual diffs for these slots, rather than one combined diff for all slots. */
@Getter
@RequiredArgsConstructor
public enum CompareSlots {
	MAIN("main", Site.SET_ALL),
	/** supported by: COMMONS */
	MEDIAINFO("mediainfo", java.util.EnumSet.of(Site.COMMONS));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<CompareSlots> set = EnumSet.noneOf(CompareSlots.class);

		public CompareSlots[] build() {
			return set.toArray(CompareSlots[]::new);
		}

		public Builder MAIN() {
			set.add(MAIN);
			return this;
		}

		/** supported by: COMMONS */
		public Builder MEDIAINFO() {
			set.add(MEDIAINFO);
			return this;
		}
	}
}

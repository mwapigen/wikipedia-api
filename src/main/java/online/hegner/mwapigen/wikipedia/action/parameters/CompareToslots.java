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
 * Override content of the revision specified by <var>totitle</var>, <var>toid</var> or
 * <var>torev</var>. This parameter specifies the slots that are to be modified. Use
 * <var>totext-&#x7B;slot}</var>, <var>tocontentmodel-&#x7B;slot}</var>, and
 * <var>tocontentformat-&#x7B;slot}</var> to specify content for each slot.
 */
@Getter
@RequiredArgsConstructor
public enum CompareToslots {
	MAIN("main", Site.SET_ALL),
	/** supported by: COMMONS */
	MEDIAINFO("mediainfo", java.util.EnumSet.of(Site.COMMONS));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<CompareToslots> set = EnumSet.noneOf(CompareToslots.class);

		public CompareToslots[] build() {
			return set.toArray(CompareToslots[]::new);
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

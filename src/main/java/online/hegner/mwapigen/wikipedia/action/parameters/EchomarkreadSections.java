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

/** A list of sections to mark as read. */
@Getter
@RequiredArgsConstructor
public enum EchomarkreadSections {
	ALERT("alert", Site.SET_ALL),
	MESSAGE("message", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<EchomarkreadSections> set = EnumSet.noneOf(EchomarkreadSections.class);

		public EchomarkreadSections[] build() {
			return set.toArray(EchomarkreadSections[]::new);
		}

		public Builder ALERT() {
			set.add(ALERT);
			return this;
		}

		public Builder MESSAGE() {
			set.add(MESSAGE);
			return this;
		}
	}
}

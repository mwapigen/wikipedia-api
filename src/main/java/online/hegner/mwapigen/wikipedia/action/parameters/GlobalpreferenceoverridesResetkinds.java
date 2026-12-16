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

/** List of types of overrides to reset when the <var>reset</var> option is set. */
@Getter
@RequiredArgsConstructor
public enum GlobalpreferenceoverridesResetkinds {
	ALL("all", Site.SET_ALL),
	LOCAL_EXCEPTION("local-exception", Site.SET_ALL),
	REGISTERED("registered", Site.SET_ALL),
	REGISTERED_CHECKMATRIX("registered-checkmatrix", Site.SET_ALL),
	REGISTERED_MULTISELECT("registered-multiselect", Site.SET_ALL),
	SPECIAL("special", Site.SET_ALL),
	UNUSED("unused", Site.SET_ALL),
	USERJS("userjs", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<GlobalpreferenceoverridesResetkinds> set =
				EnumSet.noneOf(GlobalpreferenceoverridesResetkinds.class);

		public GlobalpreferenceoverridesResetkinds[] build() {
			return set.toArray(GlobalpreferenceoverridesResetkinds[]::new);
		}

		public Builder ALL() {
			set.add(ALL);
			return this;
		}

		public Builder LOCAL_EXCEPTION() {
			set.add(LOCAL_EXCEPTION);
			return this;
		}

		public Builder REGISTERED() {
			set.add(REGISTERED);
			return this;
		}

		public Builder REGISTERED_CHECKMATRIX() {
			set.add(REGISTERED_CHECKMATRIX);
			return this;
		}

		public Builder REGISTERED_MULTISELECT() {
			set.add(REGISTERED_MULTISELECT);
			return this;
		}

		public Builder SPECIAL() {
			set.add(SPECIAL);
			return this;
		}

		public Builder UNUSED() {
			set.add(UNUSED);
			return this;
		}

		public Builder USERJS() {
			set.add(USERJS);
			return this;
		}
	}
}

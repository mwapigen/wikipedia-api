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

/** Only return entity IDs that used this aspect. */
@Getter
@RequiredArgsConstructor
public enum QueryWblistentityusageAspect {
	C("C", Site.SET_ALL),
	D("D", Site.SET_ALL),
	L("L", Site.SET_ALL),
	O("O", Site.SET_ALL),
	S("S", Site.SET_ALL),
	T("T", Site.SET_ALL),
	X("X", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWblistentityusageAspect> set =
				EnumSet.noneOf(QueryWblistentityusageAspect.class);

		public QueryWblistentityusageAspect[] build() {
			return set.toArray(QueryWblistentityusageAspect[]::new);
		}

		public Builder C() {
			set.add(C);
			return this;
		}

		public Builder D() {
			set.add(D);
			return this;
		}

		public Builder L() {
			set.add(L);
			return this;
		}

		public Builder O() {
			set.add(O);
			return this;
		}

		public Builder S() {
			set.add(S);
			return this;
		}

		public Builder T() {
			set.add(T);
			return this;
		}

		public Builder X() {
			set.add(X);
			return this;
		}
	}
}

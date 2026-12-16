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
 * Show only items that meet these criteria. For example, to see only indefinite blocks on IP
 * addresses, set <kbd>bkshow=ip|!temp</kbd>.
 */
@Getter
@RequiredArgsConstructor
public enum QueryBlocksShow {
	NOT_ACCOUNT("!account", Site.SET_ALL),
	NOT_IP("!ip", Site.SET_ALL),
	NOT_RANGE("!range", Site.SET_ALL),
	NOT_TEMP("!temp", Site.SET_ALL),
	ACCOUNT("account", Site.SET_ALL),
	IP("ip", Site.SET_ALL),
	RANGE("range", Site.SET_ALL),
	TEMP("temp", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryBlocksShow> set = EnumSet.noneOf(QueryBlocksShow.class);

		public QueryBlocksShow[] build() {
			return set.toArray(QueryBlocksShow[]::new);
		}

		public Builder NOT_ACCOUNT() {
			set.add(NOT_ACCOUNT);
			return this;
		}

		public Builder NOT_IP() {
			set.add(NOT_IP);
			return this;
		}

		public Builder NOT_RANGE() {
			set.add(NOT_RANGE);
			return this;
		}

		public Builder NOT_TEMP() {
			set.add(NOT_TEMP);
			return this;
		}

		public Builder ACCOUNT() {
			set.add(ACCOUNT);
			return this;
		}

		public Builder IP() {
			set.add(IP);
			return this;
		}

		public Builder RANGE() {
			set.add(RANGE);
			return this;
		}

		public Builder TEMP() {
			set.add(TEMP);
			return this;
		}
	}
}

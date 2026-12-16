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
 * List of actions to block the user from performing. Only applies when <var>partial</var> is set to
 * true.
 */
@Getter
@RequiredArgsConstructor
public enum BlockActionrestrictions {
	CREATE("create", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	THANKS("thanks", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<BlockActionrestrictions> set =
				EnumSet.noneOf(BlockActionrestrictions.class);

		public BlockActionrestrictions[] build() {
			return set.toArray(BlockActionrestrictions[]::new);
		}

		public Builder CREATE() {
			set.add(CREATE);
			return this;
		}

		public Builder MOVE() {
			set.add(MOVE);
			return this;
		}

		public Builder THANKS() {
			set.add(THANKS);
			return this;
		}

		public Builder UPLOAD() {
			set.add(UPLOAD);
			return this;
		}
	}
}

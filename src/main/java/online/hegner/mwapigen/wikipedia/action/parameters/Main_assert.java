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
 * Verify that the user is logged in (including possibly as a temporary user) if set to
 * <kbd>user</kbd>, <em>not</em> logged in if set to <kbd>anon</kbd>, or has the bot user right if
 * <kbd>bot</kbd>.
 */
@Getter
@RequiredArgsConstructor
public enum Main_assert {
	ANON("anon", Site.SET_ALL),
	BOT("bot", Site.SET_ALL),
	USER("user", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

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

/** Action to do. Should be either <kbd>subscribe</kbd> or <kbd>unsubscribe</kbd>. */
@Getter
@RequiredArgsConstructor
public enum Newslettersubscribe_do {
	SUBSCRIBE("subscribe", java.util.EnumSet.of(Site.MWORG)),
	UNSUBSCRIBE("unsubscribe", java.util.EnumSet.of(Site.MWORG));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

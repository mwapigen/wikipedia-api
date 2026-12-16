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
 * Timestamp format to use for output, 'ISO_8601' or 'MW'. 'MW' is deprecated here, so all clients
 * should switch to 'ISO_8601'. This parameter will be removed, and 'ISO_8601' will become the only
 * output format.
 */
@Getter
@RequiredArgsConstructor
public enum EchomarkseenTimestampFormat {
	ISO_8601("ISO_8601", Site.SET_ALL),
	MW("MW", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}

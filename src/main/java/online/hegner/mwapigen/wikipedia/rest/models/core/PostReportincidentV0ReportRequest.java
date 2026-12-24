package online.hegner.mwapigen.wikipedia.rest.models.core;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.common.AnyJson;
import online.hegner.mwapigen.wikipedia.common.pageref.PageId;
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.common.pageref.PageTitle;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostReportincidentV0ReportRequest extends AnyJson {
	/** behaviorType parameter */
	private @Nullable String behaviorType;

	/** details parameter */
	private @Nullable String details;

	/** directReport parameter */
	private @Nullable String directReport;

	/** incidentType parameter */
	private String incidentType;

	/** page parameter */
	private @Nullable String page;

	/** physicalHarmType parameter */
	private @Nullable String physicalHarmType;

	/** reportedUser parameter */
	private @Nullable String reportedUser;

	/** revisionId parameter */
	private Long revisionId;

	/** somethingElseDetails parameter */
	private @Nullable String somethingElseDetails;

	/** threadId parameter */
	private @Nullable String threadId;

	/**
	 * CSRF token. *Required** if authenticating via the MediaWiki-Session-CookieSessionProvider
	 * cookies. *Not required** if using a CSRF-safe mechanism, such as OAuth2.0.
	 */
	private @Nullable String token;
}

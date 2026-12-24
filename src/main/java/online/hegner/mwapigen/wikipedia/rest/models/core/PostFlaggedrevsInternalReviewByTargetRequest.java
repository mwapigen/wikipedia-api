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
public class PostFlaggedrevsInternalReviewByTargetRequest extends AnyJson {
	/** changetime parameter */
	private @Nullable String changetime;

	/** oldid parameter */
	private @Nullable String oldid;

	/** refid parameter */
	private @Nullable String refid;

	/** validatedParams parameter */
	private @Nullable String validatedParams;

	/** wpApprove parameter */
	private @Nullable String wpApprove;

	/** wpEditToken parameter */
	private String wpEditToken;

	/** wpReason parameter */
	private @Nullable String wpReason;

	/** wpReject parameter */
	private @Nullable String wpReject;

	/** wpUnapprove parameter */
	private @Nullable String wpUnapprove;

	/** wpaccuracy parameter */
	private @Nullable String wpaccuracy;

	/** wpstatus parameter */
	private @Nullable String wpstatus;
}

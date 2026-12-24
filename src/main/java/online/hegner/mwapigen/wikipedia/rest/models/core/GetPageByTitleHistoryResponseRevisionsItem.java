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
import online.hegner.mwapigen.wikipedia.rest.models.common.*;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetPageByTitleHistoryResponseRevisionsItem extends AnyJson {
	/** The comment the author associated with the revision */
	private String comment;

	/** The difference in size compared to the previous revision. */
	private Long delta;

	/** Revision id */
	private Long id;

	/** Whether or not this is a minor edit */
	private Boolean minor;

	/** Size of this revision in bytes */
	private Long size;

	/** Revision timestamp */
	private Instant timestamp;

	/** Information about the user who made the revision */
	private User user;
}

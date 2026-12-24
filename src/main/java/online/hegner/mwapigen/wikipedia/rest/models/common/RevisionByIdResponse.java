package online.hegner.mwapigen.wikipedia.rest.models.common;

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

/** Revision metadata */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RevisionByIdResponse extends AnyJson {
	/** The comment the author associated with the revision */
	private String comment;

	/** Type of content */
	@JsonProperty("content_model")
	private String contentModel;

	/** The difference in size compared to the previous revision. */
	private Long delta;

	/** Revision content in HTML, following the HTML specification */
	private @Nullable String html;

	/** Url to retrieve the revision content in html format */
	@JsonProperty("html_url")
	private @Nullable String htmlUrl;

	/** Revision id */
	private Long id;

	/** Information about the wiki's license */
	private License license;

	/** Whether or not this is a minor edit */
	private Boolean minor;

	/** The page the revision belongs to */
	private Page page;

	/** Size of this revision in bytes */
	private Long size;

	/** The revision source content */
	private @Nullable String source;

	/** Revision timestamp */
	private Instant timestamp;

	/** User who made the edit */
	private User user;
}

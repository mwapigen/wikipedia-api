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

/** Information about the file's original format */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Original extends AnyJson {
	/** The length of the video, audio, or multimedia file or null for other media types */
	private Double duration;

	/** Maximum recommended image height in pixels or null if not available */
	private Long height;

	/** The file type */
	private String mediatype;

	/** File size in bytes or null if not available */
	private Long size;

	/** URL to download the file. URL may start with https or //. */
	private String url;

	/** Maximum recommended image width in pixels or null if not available */
	private Long width;
}

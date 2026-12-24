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

/** Returns the standard thumbnail derivatives available for a file. */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFileByTitleThumbnailsResponse extends AnyJson {
	private GetFileByTitleThumbnailsResponseOriginal original;
	private List<GetFileByTitleThumbnailsResponseThumbnailsItem> thumbnails;

	/**
	 * File title. To format the title, replace spaces with underscores, and then URL-encode the
	 * result (example: File%3AFennec_Fox.jpg). In the API sandbox, replace spaces with underscores,
	 * but do not URL-encode (example: File:Fennec_Fox.jpg).
	 */
	private PageTitle title;
}

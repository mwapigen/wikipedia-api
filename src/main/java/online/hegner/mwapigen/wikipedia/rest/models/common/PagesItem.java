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

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagesItem extends AnyJson {
	/**
	 * Section of the target page, if the search term matched a redirect to a specific section, in
	 * human-readable format
	 */
	private String anchor;

	/** Short summary of the page topic or null if no summary exists. */
	private String description;

	/**
	 * For /search/page, a short sample of page content with search terms tagged with `<span
	 * class="searchmatch">`. Excerpts may end mid-sentence. For /search/title, the page title in
	 * reading-friendly format
	 */
	private String excerpt;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/**
	 * Title of the page redirected from, if the search term matched a redirect page, or else null
	 */
	@JsonProperty("matched_title")
	private PageTitle matchedTitle;

	/** Information about the thumbnail image for the page, or null if no thumbnail exists. */
	private PagesItemThumbnail thumbnail;

	/** Page title */
	private PageTitle title;
}

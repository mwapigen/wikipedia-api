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
public class GetRevisionByFromCompareByToResponseDiffItem extends AnyJson {
	/**
	 * Array of objects that indicate where and in what style text should be highlighted to visually
	 * represent changes
	 */
	private @Nullable List<GetRevisionByFromCompareByToResponseDiffItemHighlightRangesItem>
			highlightRanges;

	/** Line number of the change based on the `to` revision */
	private @Nullable Long lineNumber;

	/**
	 * Visual indicators to use when a paragraph's location differs between the two revisions.
	 * moveInfo objects occur in pairs within the diff.
	 */
	private @Nullable GetRevisionByFromCompareByToResponseDiffItemMoveInfo moveInfo;

	/** Location of the line in bytes from the beginning of the page */
	private GetRevisionByFromCompareByToResponseDiffItemOffset offset;

	/**
	 * Text of the line, including content from both revisions. For a line containing text that
	 * differs between the two revisions, use highlightRanges to visually indicate added and removed
	 * text. For a line containing a new line, the API returns "" (empty string).
	 */
	private String text;

	/**
	 * Type of change, one of the following:
	 *
	 * <ul>
	 *   <li>`0`: Same content in both revisions, included to provide context when viewing the diff.
	 *	   The API returns up to two context lines around each change.
	 *   <li>`1`: Line included in the `to` revision but not in the `from` revision.
	 *   <li>`2`: Line included in the `from` revision but not in the `to` revision.
	 *   <li>`3`: Line containing text that differs between the two revisions.
	 *   <li>`4`: Location of moved content in the `from` revision.
	 *   <li>`5`: Location of moved content in the `to` revision. This type can also include
	 *	   word-level differences between the two revisions.
	 * </ul>
	 */
	private Long type;
}

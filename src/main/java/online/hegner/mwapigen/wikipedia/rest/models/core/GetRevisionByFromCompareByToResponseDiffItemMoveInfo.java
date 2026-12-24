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

/**
 * Visual indicators to use when a paragraph's location differs between the two revisions. moveInfo
 * objects occur in pairs within the diff.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetRevisionByFromCompareByToResponseDiffItemMoveInfo extends AnyJson {
	/** Identifier of the paragraph described by the diff object */
	private String id;

	/**
	 * Visual indicator of the relationship between the two locations. Use this property to display
	 * an arrow icon within the diff. 0 indicates that the linkId paragraph is lower on the page
	 * than the id paragraph. 1 indicates that the linkId paragraph is higher on the page than the
	 * id paragraph.
	 */
	private Long linkDirection;

	/**
	 * Identifier of the corresponding paragraph. For type 4, the location in the `to` revision. For
	 * type 5, the location in the `from` revision.
	 */
	private String linkId;
}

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
public class Item extends AnyJson {
	/**
	 * Information about the relevant DOM source range. The array will always contain, in order:
	 * starting position (inclusive), ending position (exclusive), width of the opening tag, and
	 * width of the closing tag. In some cases, the array will contain two more elements, in order:
	 * width of whitespace characters between the opening tag and first child, and width of
	 * whitespace characters between the last child and closing tag. All of these positions and
	 * widths are measured in UTF-8 bytes.
	 */
	private List<Double> dsr;

	/** Additional information specific to the lint error type */
	private JsonNode params;

	/** Information about which template was being processed */
	private JsonNode templateInfo;

	/** Lint error type */
	private String type;
}

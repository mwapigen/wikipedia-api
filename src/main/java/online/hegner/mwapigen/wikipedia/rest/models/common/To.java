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

/** Revision used as the base for comparison */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class To extends AnyJson {
	/** Revision identifier */
	private @Nullable Long id;

	/** Preprocessor sections for the revision, without template expansion */
	private @Nullable List<SectionsItem> sections;

	/** Role for the slot being compared (always 'main') */
	@JsonProperty("slot_role")
	private @Nullable String slotRole;
}

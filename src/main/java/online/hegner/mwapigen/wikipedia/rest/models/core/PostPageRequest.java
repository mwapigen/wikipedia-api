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

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostPageRequest extends AnyJson {
	/**
	 * Reason for editing the page. To allow the comment to be filled in by the server, use
	 * "comment: null."
	 */
	private @Nullable String comment;

	/** Page content format: wikitext (default), css, javascript, json, or text. */
	@JsonProperty("content_model")
	private @Nullable String contentModel;

	/** Page content in the format specified by the content_model property */
	private @Nullable String source;

	/** Page title. Visit individual wikis for policies about page title formats and characters. */
	private @Nullable String title;

	/**
	 * CSRF token. *Required** if authenticating via the MediaWiki-Session-CookieSessionProvider
	 * cookies. *Not required** if using a CSRF-safe mechanism, such as OAuth2.0.
	 */
	private @Nullable String token;
}

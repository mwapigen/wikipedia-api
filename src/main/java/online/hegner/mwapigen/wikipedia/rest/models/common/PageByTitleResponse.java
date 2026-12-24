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

/** Page without content */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PageByTitleResponse extends AnyJson {
	/** Page content type */
	@JsonProperty("content_model")
	private String contentModel;

	/** Latest page content in HTML, following the HTML specification */
	private @Nullable String html;

	/** API route to fetch the content of the page in HTML */
	@JsonProperty("html_url")
	private @Nullable String htmlUrl;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/** Information about the latest revision */
	private PageLatest latest;

	/** Information about the wiki's license */
	private License license;

	/** API route to access information about the target of a wiki redirect */
	@JsonProperty("redirect_url")
	private @Nullable String redirectUrl;

	/** Latest page content in the format specified by the content_model property */
	private @Nullable String source;

	/** Page title */
	private PageTitle title;
}

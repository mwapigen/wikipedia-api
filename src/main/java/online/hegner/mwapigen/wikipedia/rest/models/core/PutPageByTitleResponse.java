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
import online.hegner.mwapigen.wikipedia.rest.models.common.*;

/** Page with source (usually wikitext) */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PutPageByTitleResponse extends AnyJson {
	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable String comment;

	/** Page content type */
	@JsonProperty("content_model")
	private String contentModel;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/** Information about the latest revision */
	private PutPageByTitleResponseLatest latest;

	/** Information about the wiki's license */
	private License license;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable Long namespace;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	@JsonProperty("page_id")
	private @Nullable PageId pageId;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	@JsonProperty("page_language")
	private @Nullable String pageLanguage;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable Boolean redirect;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable List<String> restrictions;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable Long rev;

	/** Latest page content in the format specified by the content_model property */
	private String source;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable List<String> tags;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	private @Nullable String tid;

	/** Page title */
	private PageTitle title;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	@JsonProperty("user_id")
	private @Nullable Long userId;

	/** Included only if the x-restbase-compat header is used to activate RESTBase compatibility */
	@JsonProperty("user_text")
	private @Nullable String userText;
}

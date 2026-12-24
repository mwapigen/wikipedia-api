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
public class PostOauth2ClientRequest extends AnyJson {
	/**
	 * Whether the callback URL is treated as a prefix, allowing redirects to any URL that starts
	 * with it. Only allowed for OAuth 1.0 clients.
	 */
	@JsonProperty("callback_is_prefix")
	private @Nullable Boolean callbackIsPrefix;

	/** The URL users are redirected to after authorizing the application. */
	@JsonProperty("callback_url")
	private @Nullable String callbackUrl;

	/** A plaintext description of what the OAuth application does. */
	private String description;

	/**
	 * Deprecated and ignored. The contact email address for the application is always taken from
	 * the account of the MediaWiki user who is making this request.
	 */
	private @Nullable String email;

	/** The OAuth 2.0 grant types the application may use. */
	@JsonProperty("grant_types")
	private JsonNode grantTypes;

	/** Whether the application is a confidential client that can securely store a client secret. */
	@JsonProperty("is_confidential")
	private Boolean isConfidential;

	/** The name of the OAuth application. */
	private String name;

	/**
	 * Whether the application is for the owner's personal use only. Owner-only clients receive an
	 * access token with infinite validity during registration, and cannot use the authorization and
	 * token endpoints.
	 */
	@JsonProperty("owner_only")
	private @Nullable Boolean ownerOnly;

	/** The permission scopes the application requests access to. */
	private JsonNode scopes;

	/** The OAuth protocol version the application uses. */
	private @Nullable String version;

	/**
	 * The ID of the wiki the application is authorized for (e.g. <code>enwiki</code>). Use <code>*
	 * </code> for all wikis.
	 */
	private @Nullable String wiki;
}

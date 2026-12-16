package online.hegner.mwapigen.wikipedia.action.responses;

import org.jspecify.annotations.Nullable;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonUnwrapped;

import online.hegner.mwapigen.wikipedia.common.AnyJson;
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.PageRef;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One category entry of {@code prop=categories}; see
 * <a href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryCategories.php">includes/Api/ApiQueryCategories.php</a>.
 * The {@code title} field (with the category namespace prefix) is unwrapped
 * into {@link #page}; parse categories are a different shape and live in
 * {@link ParseResponse}.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Category extends AnyJson implements ContainsPageRef {

	@JsonUnwrapped
	private @Nullable PageRef page;
	private @Nullable NS ns;
	/** hex-encoded binary sort key */
	private @Nullable String sortkey;
	private @Nullable String sortkeyprefix;
	private @Nullable Instant timestamp;
	private @Nullable Boolean hidden;
	private @Nullable Boolean missing;
	private @Nullable Boolean known;

	@Override
	public @Nullable PageRef toPageRef() {
		return page;
	}
}

package online.hegner.mwapigen.wikipedia.action.responses;

import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import org.jspecify.annotations.Nullable;

import com.fasterxml.jackson.annotation.JsonUnwrapped;

import online.hegner.mwapigen.wikipedia.common.AnyJson;
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.common.PageRef;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Delete">action=delete</a>.
 * See <a href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiDelete.php">includes/Api/ApiDelete.php</a>.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeleteResponse extends AnyJson implements ApiResponse, ContainsPageRef {

	@JsonUnwrapped
	private @Nullable PageRef page;
	private @Nullable String reason;
	private @Nullable Long logid;
	/** true when the deletion was scheduled instead of performed */
	private @Nullable Boolean scheduled;

	@Override
	public @Nullable PageRef toPageRef() {
		return page;
	}
}

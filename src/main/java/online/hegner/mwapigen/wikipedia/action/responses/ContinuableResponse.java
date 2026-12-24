package online.hegner.mwapigen.wikipedia.action.responses;

import online.hegner.mwapigen.wikipedia.common.ApiResponse;
/**
 * Optional interface for response types that merge their own continuation
 * batches. The built-in executor merges raw JSON before binding, so this is
 * only needed by custom response classes that want to control the merge.
 */
public interface ContinuableResponse<T extends ApiResponse> extends ApiResponse {

	/**
	 * Merges another continuation batch into this response.
	 */
	public void addContinuedResults(T more);
}

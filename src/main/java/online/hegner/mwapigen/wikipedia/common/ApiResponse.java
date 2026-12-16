package online.hegner.mwapigen.wikipedia.common;

/**
 * Marker interface for typed API responses. Responses may validate themselves
 * after deserialization; the executor calls {@link #validate()} exactly once,
 * after continuation batches have been merged.
 */
public interface ApiResponse {

	public default void validate() {}
}

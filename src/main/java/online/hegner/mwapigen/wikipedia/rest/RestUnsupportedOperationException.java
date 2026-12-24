package online.hegner.mwapigen.wikipedia.rest;

import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.common.Exceptions.ApiRuntimeException;
import lombok.Getter;

/**
 * Thrown when a REST operation is not supported on the target site.
 */
@Getter
public class RestUnsupportedOperationException extends ApiRuntimeException {
	private final String operation;
	private final Site site;

	/**
	 * Creates an unsupported-operation exception.
	 */
	public RestUnsupportedOperationException(String operation, Site site) {
		super("REST operation "+operation+" is not supported by site "+site);
		this.operation = operation;
		this.site = site;
	}
}

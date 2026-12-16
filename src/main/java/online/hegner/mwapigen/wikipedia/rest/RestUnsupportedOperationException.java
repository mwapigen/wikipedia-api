package online.hegner.mwapigen.wikipedia.rest;

import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.common.Exceptions.ApiRuntimeException;
import lombok.Getter;

@Getter
public class RestUnsupportedOperationException extends ApiRuntimeException {
	private final String operation;
	private final Site site;

	public RestUnsupportedOperationException(String operation, Site site) {
		super("REST operation "+operation+" is not supported by site "+site);
		this.operation = operation;
		this.site = site;
	}
}

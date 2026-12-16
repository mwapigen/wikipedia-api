package online.hegner.mwapigen.wikipedia.rest;

import java.util.EnumSet;

import org.apache.hc.core5.http.Method;

import online.hegner.mwapigen.wikipedia.Site;
import org.jspecify.annotations.Nullable;

/**
 * A generated typed REST operation. Implementations provide the request
 * metadata and decode the response into a generated model.
 */
public interface RestAction<T> {

	String operation();

	Method method();

	/** module base path (relative to /rest.php) or an absolute server URL */
	String base();

	String pathTemplate();

	EnumSet<Site> supportedSites();

	void configure(RestRequestContext ctx);

	@Nullable T decode(RestResponseContext response);
}

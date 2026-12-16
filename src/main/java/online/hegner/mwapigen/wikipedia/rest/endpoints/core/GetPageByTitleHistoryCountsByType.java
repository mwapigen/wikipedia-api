package online.hegner.mwapigen.wikipedia.rest.endpoints.core;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.EnumSet;
import org.apache.hc.core5.http.Method;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.common.PageTitle;
import online.hegner.mwapigen.wikipedia.rest.RestAction;
import online.hegner.mwapigen.wikipedia.rest.RestRequestContext;
import online.hegner.mwapigen.wikipedia.rest.RestResponseContext;
import online.hegner.mwapigen.wikipedia.rest.models.core.*;

/**
 * Get page history counts Returns data about a page's history, such as the number of edits made by
 * different types of users. For more data about how readers and editors interact with Wikimedia
 * projects, see the [Analytics
 * API](https://doc.wikimedia.org/generated-data-platform/aqs/analytics-api/).
 */
public class GetPageByTitleHistoryCountsByType
		implements RestAction<GetPageByTitleHistoryCountsByTypeResponse> {
	private final String title;
	private final String type;
	private @Nullable Long from;
	private @Nullable Long to;

	public static GetPageByTitleHistoryCountsByType create(String title, String type) {
		return new GetPageByTitleHistoryCountsByType(title, type);
	}

	public static GetPageByTitleHistoryCountsByType create(PageTitle title, String type) {
		return new GetPageByTitleHistoryCountsByType(title.toFullTitle(), type);
	}

	private GetPageByTitleHistoryCountsByType(String title, String type) {
		this.title = title;
		this.type = type;
	}

	public GetPageByTitleHistoryCountsByType from(@Nullable Long value) {
		this.from = value;
		return this;
	}

	public GetPageByTitleHistoryCountsByType to(@Nullable Long value) {
		this.to = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1PageByTitleHistoryCountsByType";
	}

	@Override
	public Method method() {
		return Method.GET;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/v1/page/{title}/history/counts/{type}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.path("type", type);
		ctx.query("from", from);
		ctx.query("to", to);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetPageByTitleHistoryCountsByTypeResponse decode(
			RestResponseContext response) {
		return response.readJson(GetPageByTitleHistoryCountsByTypeResponse.class);
	}
}

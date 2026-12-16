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
 * Get page history Returns information about the latest revisions to a page, in segments of 20
 * revisions, starting with the latest revision. The response includes URLs to get the next oldest,
 * next newest, and latest revision segments, letting you scroll through page history.
 */
public class GetPageByTitleHistory implements RestAction<GetPageByTitleHistoryResponse> {
	private final String title;
	private @Nullable String filter;
	private @Nullable Long newerThan;
	private @Nullable Long olderThan;

	public static GetPageByTitleHistory create(String title) {
		return new GetPageByTitleHistory(title);
	}

	public static GetPageByTitleHistory create(PageTitle title) {
		return new GetPageByTitleHistory(title.toFullTitle());
	}

	private GetPageByTitleHistory(String title) {
		this.title = title;
	}

	public GetPageByTitleHistory filter(@Nullable String value) {
		this.filter = value;
		return this;
	}

	public GetPageByTitleHistory newerThan(@Nullable Long value) {
		this.newerThan = value;
		return this;
	}

	public GetPageByTitleHistory olderThan(@Nullable Long value) {
		this.olderThan = value;
		return this;
	}

	@Override
	public String operation() {
		return "getV1PageByTitleHistory";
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
		return "/v1/page/{title}/history";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.query("filter", filter);
		ctx.query("newer_than", newerThan);
		ctx.query("older_than", olderThan);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetPageByTitleHistoryResponse decode(RestResponseContext response) {
		return response.readJson(GetPageByTitleHistoryResponse.class);
	}
}

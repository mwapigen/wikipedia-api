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
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.rest.RestAction;
import online.hegner.mwapigen.wikipedia.rest.RestRequestContext;
import online.hegner.mwapigen.wikipedia.rest.RestResponseContext;

public class GetMathV0PopupHtmlByQid implements RestAction<Void> {
	private final Long qid;

	public static GetMathV0PopupHtmlByQid create(Long qid) {
		return new GetMathV0PopupHtmlByQid(qid);
	}

	private GetMathV0PopupHtmlByQid(Long qid) {
		this.qid = qid;
	}

	@Override
	public String operation() {
		return "getMathV0PopupHtmlByQid";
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
		return "/math/v0/popup/html/{qid}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("qid", qid);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}

package online.hegner.mwapigen.wikipedia.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Module.RequestContext;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.action.common.TokenModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.common.pageref.MWRef;
import online.hegner.mwapigen.wikipedia.common.pageref.PageId;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPageviewsMetric;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Shows per-page pageview data (the number of daily pageviews for each of the last
 * <var>pvipdays</var> days).
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageViewInfo">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageViewInfo</a>
 */
public class QueryPageviews implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryPageviews create() {
		return new QueryPageviews();
	}

	private QueryPageviews() {}

	private @Nullable Long days;
	private @Nullable QueryPageviewsMetric metric;

	public QueryPageviews days(Long days) {
		this.days = days;
		return this;
	}

	public @Nullable Long getDays() {
		return this.days;
	}

	public QueryPageviews metric(QueryPageviewsMetric metric) {
		this.metric = metric;
		return this;
	}

	public @Nullable QueryPageviewsMetric getMetric() {
		return this.metric;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "pvipcontinue";
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("pageviews");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryPageviews(");
		{
			var __value_days = days;
			if (__value_days != null) {
				sb.append("pvipdays").append("=").append(__value_days.toString());
				sb.append(", ");
			}
		}
		{
			var __value_metric = metric;
			if (__value_metric != null) {
				sb.append("pvipmetric").append("=").append(__value_metric.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_days = days;
			if (__value_days != null) {
				ctx.addParameter("pvipdays", __value_days.toString());
			}
		}
		{
			var __value_metric = metric;
			if (__value_metric != null) {
				ctx.addParameter("pvipmetric", __value_metric.getJsonValue());
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(QueryPageviews.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryPageviews.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

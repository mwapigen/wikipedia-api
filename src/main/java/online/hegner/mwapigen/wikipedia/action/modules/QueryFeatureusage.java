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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Get a summary of logged API feature usages for a user agent.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:ApiFeatureUsage">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:ApiFeatureUsage</a>
 */
public class QueryFeatureusage implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryFeatureusage create() {
		return new QueryFeatureusage();
	}

	private QueryFeatureusage() {}

	private @Nullable String agent;
	private @Nullable Instant end;
	private @Nullable List<String> features;
	private @Nullable Instant start;

	/** User agent to query. If not specified, the agent in the request will be queried. */
	public QueryFeatureusage agent(String agent) {
		this.agent = agent;
		return this;
	}

	/** User agent to query. If not specified, the agent in the request will be queried. */
	public @Nullable String getAgent() {
		return this.agent;
	}

	/** End of date range to query. */
	public QueryFeatureusage end(Instant end) {
		this.end = end;
		return this;
	}

	/** End of date range to query. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** If specified, return details on only these features. */
	public QueryFeatureusage features(String features) {
		this.features = List.of(features);
		return this;
	}

	/** If specified, return details on only these features. */
	public QueryFeatureusage features(String... features) {
		this.features = List.of(features);
		return this;
	}

	/** If specified, return details on only these features. */
	public @Nullable List<String> getFeatures() {
		return this.features;
	}

	/** Start of date range to query. */
	public QueryFeatureusage start(Instant start) {
		this.start = start;
		return this;
	}

	/** Start of date range to query. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("featureusage");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryFeatureusage(");
		{
			var __value_agent = agent;
			if (__value_agent != null) {
				sb.append("afuagent").append("=").append(__value_agent);
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("afuend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_features = features;
			if (__value_features != null) {
				sb.append("afufeatures")
						.append("=")
						.append(
								__value_features.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("afustart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_agent = agent;
			if (__value_agent != null) {
				ctx.addParameter("afuagent", __value_agent);
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"afuend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_features = features;
			if (__value_features != null) {
				ctx.addParameter(
						"afufeatures",
						__value_features.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"afustart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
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
			c.accept(QueryFeatureusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryFeatureusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

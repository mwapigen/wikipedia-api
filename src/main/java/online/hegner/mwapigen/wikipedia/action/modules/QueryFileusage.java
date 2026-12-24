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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryFileusageProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryFileusageShow;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Find all pages that use the given files.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Fileusage">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Fileusage</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryBacklinksprop.php">includes/Api/ApiQueryBacklinksprop.php</a>
 */
public class QueryFileusage
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryPropModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryFileusage create() {
		return new QueryFileusage();
	}

	private QueryFileusage() {}

	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryFileusageProp> prop;
	private @Nullable List<QueryFileusageShow> show;
	private @Nullable Integer limitOverride;

	/** How many to return. */
	public QueryFileusage limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only include pages in these namespaces. */
	public QueryFileusage namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only include pages in these namespaces. */
	public QueryFileusage namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only include pages in these namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Which properties to get: */
	public QueryFileusage prop(QueryFileusageProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryFileusage prop(QueryFileusageProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryFileusageProp> getProp() {
		return this.prop;
	}

	/** Show only items that meet these criteria: */
	public QueryFileusage show(QueryFileusageShow show) {
		this.show = List.of(show);
		return this;
	}

	/** Show only items that meet these criteria: */
	public QueryFileusage show(QueryFileusageShow... show) {
		this.show = List.of(show);
		return this;
	}

	/** Show only items that meet these criteria: */
	public @Nullable List<QueryFileusageShow> getShow() {
		return this.show;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "fucontinue";
	}

	@Override
	public @Nullable Long requestedLimit() {
		return limit == null ? null : limit.longValue();
	}

	@Override
	public void applyLimitOverride(@Nullable Integer limit) {
		this.limitOverride = limit;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("fileusage");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryFileusage(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("fulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("funamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("fuprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				sb.append("fushow")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("fulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("fulimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"funamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"fuprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				ctx.addParameter(
						"fushow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(QueryFileusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryFileusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

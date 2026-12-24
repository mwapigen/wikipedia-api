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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryExturlusageProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryExturlusageProtocol;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Enumerate pages that contain a given URL.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Exturlusage">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Exturlusage</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryExtLinksUsage.php">includes/Api/ApiQueryExtLinksUsage.php</a>
 */
public class QueryExturlusage
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryExturlusage create() {
		return new QueryExturlusage();
	}

	private QueryExturlusage() {}

	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryExturlusageProp> prop;
	private @Nullable QueryExturlusageProtocol protocol;
	private @Nullable String query;
	private @Nullable Integer limitOverride;

	/** How many pages to return. */
	public QueryExturlusage limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** The page namespaces to enumerate. */
	public QueryExturlusage namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The page namespaces to enumerate. */
	public QueryExturlusage namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** The page namespaces to enumerate. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Which pieces of information to include: */
	public QueryExturlusage prop(QueryExturlusageProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryExturlusage prop(QueryExturlusageProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryExturlusageProp> getProp() {
		return this.prop;
	}

	/**
	 * Protocol of the URL. If empty and <var>euquery</var> is set, the protocol is <kbd>http</kbd>
	 * and <kbd>https</kbd>. Leave both this and <var>euquery</var> empty to list all external
	 * links.
	 */
	public QueryExturlusage protocol(QueryExturlusageProtocol protocol) {
		this.protocol = protocol;
		return this;
	}

	/**
	 * Protocol of the URL. If empty and <var>euquery</var> is set, the protocol is <kbd>http</kbd>
	 * and <kbd>https</kbd>. Leave both this and <var>euquery</var> empty to list all external
	 * links.
	 */
	public @Nullable QueryExturlusageProtocol getProtocol() {
		return this.protocol;
	}

	/**
	 * Search string without protocol. See [[Special:LinkSearch]]. Leave empty to list all external
	 * links.
	 */
	public QueryExturlusage query(String query) {
		this.query = query;
		return this;
	}

	/**
	 * Search string without protocol. See [[Special:LinkSearch]]. Leave empty to list all external
	 * links.
	 */
	public @Nullable String getQuery() {
		return this.query;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "eucontinue";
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
		var value = response.path("exturlusage");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryExturlusage(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("eulimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("eunamespace")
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
				sb.append("euprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_protocol = protocol;
			if (__value_protocol != null) {
				sb.append("euprotocol").append("=").append(__value_protocol.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				sb.append("euquery").append("=").append(__value_query);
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
			ctx.addParameter("eulimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("eulimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"eunamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"euprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_protocol = protocol;
			if (__value_protocol != null) {
				ctx.addParameter("euprotocol", __value_protocol.getJsonValue());
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				ctx.addParameter("euquery", __value_query);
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
			c.accept(QueryExturlusage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryExturlusage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

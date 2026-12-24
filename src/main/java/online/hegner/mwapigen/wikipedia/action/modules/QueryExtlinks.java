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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryExtlinksProtocol;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns all external URLs (not interwikis) from the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Extlinks">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Extlinks</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryExternalLinks.php">includes/Api/ApiQueryExternalLinks.php</a>
 */
public class QueryExtlinks implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryExtlinks create() {
		return new QueryExtlinks();
	}

	private QueryExtlinks() {}

	private @Nullable Integer limit;
	private @Nullable QueryExtlinksProtocol protocol;
	private @Nullable String query;
	private @Nullable Integer limitOverride;

	/** How many links to return. */
	public QueryExtlinks limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many links to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/**
	 * Protocol of the URL. If empty and <var>elquery</var> is set, the protocol is <kbd>http</kbd>
	 * and <kbd>https</kbd>. Leave both this and <var>elquery</var> empty to list all external
	 * links.
	 */
	public QueryExtlinks protocol(QueryExtlinksProtocol protocol) {
		this.protocol = protocol;
		return this;
	}

	/**
	 * Protocol of the URL. If empty and <var>elquery</var> is set, the protocol is <kbd>http</kbd>
	 * and <kbd>https</kbd>. Leave both this and <var>elquery</var> empty to list all external
	 * links.
	 */
	public @Nullable QueryExtlinksProtocol getProtocol() {
		return this.protocol;
	}

	/**
	 * Search string without protocol. Useful for checking whether a certain page contains a certain
	 * external url.
	 */
	public QueryExtlinks query(String query) {
		this.query = query;
		return this;
	}

	/**
	 * Search string without protocol. Useful for checking whether a certain page contains a certain
	 * external url.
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
		return "elcontinue";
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
			var value = page.path("extlinks");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryExtlinks(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("ellimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_protocol = protocol;
			if (__value_protocol != null) {
				sb.append("elprotocol").append("=").append(__value_protocol.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				sb.append("elquery").append("=").append(__value_query);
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
			ctx.addParameter("ellimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("ellimit", "max");
		}
		{
			var __value_protocol = protocol;
			if (__value_protocol != null) {
				ctx.addParameter("elprotocol", __value_protocol.getJsonValue());
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				ctx.addParameter("elquery", __value_query);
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
			c.accept(QueryExtlinks.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryExtlinks.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

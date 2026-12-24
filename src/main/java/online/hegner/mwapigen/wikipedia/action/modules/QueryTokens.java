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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Gets tokens for data-modifying actions.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Tokens">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Tokens</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryTokens.php">includes/Api/ApiQueryTokens.php</a>
 */
public class QueryTokens implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryTokens create() {
		return new QueryTokens();
	}

	private QueryTokens() {}

	private @Nullable List<QueryTokensType> type;

	/** Types of token to request. */
	public QueryTokens type(QueryTokensType type) {
		this.type = List.of(type);
		return this;
	}

	/** Types of token to request. */
	public QueryTokens type(QueryTokensType... type) {
		this.type = List.of(type);
		return this;
	}

	/** Types of token to request. */
	public @Nullable List<QueryTokensType> getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("tokens");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryTokens(");
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type")
						.append("=")
						.append(
								__value_type.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter(
						"type",
						__value_type.stream()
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
			c.accept(QueryTokens.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryTokens.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

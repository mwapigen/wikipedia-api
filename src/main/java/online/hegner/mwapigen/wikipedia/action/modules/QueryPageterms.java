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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPagetermsLanguage;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPagetermsTerms;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Get the {{WBREPONAME}} terms (typically labels, descriptions and aliases) associated with a page
 * via a sitelink.
 */
public class QueryPageterms implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryPageterms create() {
		return new QueryPageterms();
	}

	private QueryPageterms() {}

	private @Nullable QueryPagetermsLanguage language;
	private @Nullable List<QueryPagetermsTerms> terms;

	/** The language code to get terms in. If not specified, the user language is used. */
	public QueryPageterms language(QueryPagetermsLanguage language) {
		this.language = language;
		return this;
	}

	/** The language code to get terms in. If not specified, the user language is used. */
	public @Nullable QueryPagetermsLanguage getLanguage() {
		return this.language;
	}

	/**
	 * The types of terms to get, e.g. 'description', each returned as an array of strings keyed by
	 * their type, e.g. {"description": ["foo"]}. If not specified, all types are returned.
	 */
	public QueryPageterms terms(QueryPagetermsTerms terms) {
		this.terms = List.of(terms);
		return this;
	}

	/**
	 * The types of terms to get, e.g. 'description', each returned as an array of strings keyed by
	 * their type, e.g. {"description": ["foo"]}. If not specified, all types are returned.
	 */
	public QueryPageterms terms(QueryPagetermsTerms... terms) {
		this.terms = List.of(terms);
		return this;
	}

	/**
	 * The types of terms to get, e.g. 'description', each returned as an array of strings keyed by
	 * their type, e.g. {"description": ["foo"]}. If not specified, all types are returned.
	 */
	public @Nullable List<QueryPagetermsTerms> getTerms() {
		return this.terms;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "wbptcontinue";
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("pageterms");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryPageterms(");
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("wbptlanguage").append("=").append(__value_language.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_terms = terms;
			if (__value_terms != null) {
				sb.append("wbptterms")
						.append("=")
						.append(
								__value_terms.stream()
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
			var __value_language = language;
			if (__value_language != null) {
				var __supported = __value_language.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("wbptlanguage", __supported);
				ctx.addParameter("wbptlanguage", __value_language.getJsonValue());
			}
		}
		{
			var __value_terms = terms;
			if (__value_terms != null) {
				ctx.addParameter(
						"wbptterms",
						__value_terms.stream()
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
			c.accept(QueryPageterms.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryPageterms.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

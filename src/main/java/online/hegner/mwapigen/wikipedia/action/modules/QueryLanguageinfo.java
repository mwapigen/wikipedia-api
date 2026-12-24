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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLanguageinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Return information about available languages.
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryLanguageinfo.php">includes/Api/ApiQueryLanguageinfo.php</a>
 */
public class QueryLanguageinfo implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryLanguageinfo create() {
		return new QueryLanguageinfo();
	}

	private QueryLanguageinfo() {}

	private @Nullable List<String> code;
	private @Nullable List<QueryLanguageinfoProp> prop;

	/**
	 * Language codes of the languages that should be returned, or <code>*</code> for all languages.
	 */
	public QueryLanguageinfo code(String code) {
		this.code = List.of(code);
		return this;
	}

	/**
	 * Language codes of the languages that should be returned, or <code>*</code> for all languages.
	 */
	public QueryLanguageinfo code(String... code) {
		this.code = List.of(code);
		return this;
	}

	/**
	 * Language codes of the languages that should be returned, or <code>*</code> for all languages.
	 */
	public @Nullable List<String> getCode() {
		return this.code;
	}

	/** Which information to get for each language. */
	public QueryLanguageinfo prop(QueryLanguageinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which information to get for each language. */
	public QueryLanguageinfo prop(QueryLanguageinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which information to get for each language. */
	public @Nullable List<QueryLanguageinfoProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "licontinue";
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("languageinfo");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryLanguageinfo(");
		{
			var __value_code = code;
			if (__value_code != null) {
				sb.append("licode")
						.append("=")
						.append(__value_code.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("liprop")
						.append("=")
						.append(
								__value_prop.stream()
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
			var __value_code = code;
			if (__value_code != null) {
				ctx.addParameter(
						"licode",
						__value_code.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"liprop",
						__value_prop.stream()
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
			c.accept(QueryLanguageinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryLanguageinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

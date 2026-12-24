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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWbcontentlanguagesContext;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryWbcontentlanguagesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/** Returns information about the content languages Wikibase accepts in different contexts. */
public class QueryWbcontentlanguages implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryWbcontentlanguages create() {
		return new QueryWbcontentlanguages();
	}

	private QueryWbcontentlanguages() {}

	private @Nullable QueryWbcontentlanguagesContext context;
	private @Nullable List<QueryWbcontentlanguagesProp> prop;

	/** The context in which the content languages should be valid. */
	public QueryWbcontentlanguages context(QueryWbcontentlanguagesContext context) {
		this.context = context;
		return this;
	}

	/** The context in which the content languages should be valid. */
	public @Nullable QueryWbcontentlanguagesContext getContext() {
		return this.context;
	}

	/** The properties that should be returned about each language. */
	public QueryWbcontentlanguages prop(QueryWbcontentlanguagesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** The properties that should be returned about each language. */
	public QueryWbcontentlanguages prop(QueryWbcontentlanguagesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** The properties that should be returned about each language. */
	public @Nullable List<QueryWbcontentlanguagesProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("wbcontentlanguages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryWbcontentlanguages(");
		{
			var __value_context = context;
			if (__value_context != null) {
				sb.append("wbclcontext").append("=").append(__value_context.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("wbclprop")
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
			var __value_context = context;
			if (__value_context != null) {
				ctx.addParameter("wbclcontext", __value_context.getJsonValue());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"wbclprop",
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
			c.accept(QueryWbcontentlanguages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryWbcontentlanguages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

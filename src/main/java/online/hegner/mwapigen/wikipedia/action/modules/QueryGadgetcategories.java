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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGadgetcategoriesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Returns a list of gadget sections. */
public class QueryGadgetcategories implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryGadgetcategories create() {
		return new QueryGadgetcategories();
	}

	private QueryGadgetcategories() {}

	private @Nullable List<String> names;
	private @Nullable List<QueryGadgetcategoriesProp> prop;

	/** Names of sections to retrieve. */
	public QueryGadgetcategories names(String names) {
		this.names = List.of(names);
		return this;
	}

	/** Names of sections to retrieve. */
	public QueryGadgetcategories names(String... names) {
		this.names = List.of(names);
		return this;
	}

	/** Names of sections to retrieve. */
	public @Nullable List<String> getNames() {
		return this.names;
	}

	/** What gadget section information to get: */
	public QueryGadgetcategories prop(QueryGadgetcategoriesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** What gadget section information to get: */
	public QueryGadgetcategories prop(QueryGadgetcategoriesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** What gadget section information to get: */
	public @Nullable List<QueryGadgetcategoriesProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("gadgetcategories");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGadgetcategories(");
		{
			var __value_names = names;
			if (__value_names != null) {
				sb.append("gcnames")
						.append("=")
						.append(
								__value_names.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("gcprop")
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
			var __value_names = names;
			if (__value_names != null) {
				ctx.addParameter(
						"gcnames",
						__value_names.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"gcprop",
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
			c.accept(QueryGadgetcategories.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGadgetcategories.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

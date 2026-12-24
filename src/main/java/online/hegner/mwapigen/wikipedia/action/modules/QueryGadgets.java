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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGadgetsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Returns a list of gadgets used on this wiki. */
public class QueryGadgets implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryGadgets create() {
		return new QueryGadgets();
	}

	private QueryGadgets() {}

	private @Nullable Boolean allowedonly;
	private @Nullable List<String> categories;
	private @Nullable Boolean enabledonly;
	private @Nullable List<String> ids;
	private @Nullable List<QueryGadgetsProp> prop;

	/** List only gadgets allowed to current user. */
	public QueryGadgets allowedonly(Boolean allowedonly) {
		this.allowedonly = allowedonly;
		return this;
	}

	/** List only gadgets allowed to current user. */
	public @Nullable Boolean getAllowedonly() {
		return this.allowedonly;
	}

	/** Gadgets from what categories to retrieve. */
	public QueryGadgets categories(String categories) {
		this.categories = List.of(categories);
		return this;
	}

	/** Gadgets from what categories to retrieve. */
	public QueryGadgets categories(String... categories) {
		this.categories = List.of(categories);
		return this;
	}

	/** Gadgets from what categories to retrieve. */
	public @Nullable List<String> getCategories() {
		return this.categories;
	}

	/** List only gadgets enabled by current user. */
	public QueryGadgets enabledonly(Boolean enabledonly) {
		this.enabledonly = enabledonly;
		return this;
	}

	/** List only gadgets enabled by current user. */
	public @Nullable Boolean getEnabledonly() {
		return this.enabledonly;
	}

	/** IDs of gadgets to retrieve. */
	public QueryGadgets ids(String ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** IDs of gadgets to retrieve. */
	public QueryGadgets ids(String... ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** IDs of gadgets to retrieve. */
	public @Nullable List<String> getIds() {
		return this.ids;
	}

	/** What gadget information to get: */
	public QueryGadgets prop(QueryGadgetsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** What gadget information to get: */
	public QueryGadgets prop(QueryGadgetsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** What gadget information to get: */
	public @Nullable List<QueryGadgetsProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("gadgets");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGadgets(");
		{
			var __value_allowedonly = allowedonly;
			if (__value_allowedonly != null) {
				sb.append("gaallowedonly").append("=").append(__value_allowedonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_categories = categories;
			if (__value_categories != null) {
				sb.append("gacategories")
						.append("=")
						.append(
								__value_categories.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_enabledonly = enabledonly;
			if (__value_enabledonly != null) {
				sb.append("gaenabledonly").append("=").append(__value_enabledonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				sb.append("gaids")
						.append("=")
						.append(__value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("gaprop")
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
			var __value_allowedonly = allowedonly;
			if (__value_allowedonly != null) {
				ctx.addParameter("gaallowedonly", __value_allowedonly.toString());
			}
		}
		{
			var __value_categories = categories;
			if (__value_categories != null) {
				ctx.addParameter(
						"gacategories",
						__value_categories.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_enabledonly = enabledonly;
			if (__value_enabledonly != null) {
				ctx.addParameter("gaenabledonly", __value_enabledonly.toString());
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"gaids", __value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"gaprop",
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
			c.accept(QueryGadgets.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGadgets.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

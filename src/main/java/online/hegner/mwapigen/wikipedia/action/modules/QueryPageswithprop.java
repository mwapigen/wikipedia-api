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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPageswithpropDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPageswithpropProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all pages using a given page property.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Pageswithprop">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Pageswithprop</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryPagesWithProp.php">includes/Api/ApiQueryPagesWithProp.php</a>
 */
public class QueryPageswithprop
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param propname Page property for which to enumerate pages
	 *	 (<kbd>[[Special:ApiHelp/query+pagepropnames|action=query&list=pagepropnames]]</kbd>
	 *	 returns page property names in use).
	 */
	public static QueryPageswithprop create(@NonNull String propname) {
		return new QueryPageswithprop(propname);
	}

	private QueryPageswithprop(@NonNull String propname) {
		this.propname = propname;
	}

	private @Nullable QueryPageswithpropDir dir;
	private @Nullable Integer limit;
	private @Nullable List<QueryPageswithpropProp> prop;
	private String propname;
	private @Nullable Integer limitOverride;

	/** In which direction to sort. */
	public QueryPageswithprop dir(QueryPageswithpropDir dir) {
		this.dir = dir;
		return this;
	}

	/** In which direction to sort. */
	public @Nullable QueryPageswithpropDir getDir() {
		return this.dir;
	}

	/** The maximum number of pages to return. */
	public QueryPageswithprop limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which pieces of information to include: */
	public QueryPageswithprop prop(QueryPageswithpropProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryPageswithprop prop(QueryPageswithpropProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryPageswithpropProp> getProp() {
		return this.prop;
	}

	/**
	 * Page property for which to enumerate pages
	 * (<kbd>[[Special:ApiHelp/query+pagepropnames|action=query&list=pagepropnames]]</kbd> returns
	 * page property names in use).
	 */
	public String getPropname() {
		return this.propname;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "pwpcontinue";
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
		var value = response.path("pageswithprop");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryPageswithprop(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("pwpdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("pwplimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("pwpprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_propname = propname;
			if (__value_propname != null) {
				sb.append("pwppropname").append("=").append(__value_propname);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("pwpdir", __value_dir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("pwplimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("pwplimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"pwpprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_propname = propname;
			if (__value_propname != null) {
				ctx.addParameter("pwppropname", __value_propname);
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
			c.accept(QueryPageswithprop.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryPageswithprop.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGrowthimagesuggestiondataTasktype;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Fetch associated [https://www.mediawiki.org/wiki/wikitech:Add_Image image suggestion data], if
 * available
 */
public class QueryGrowthimagesuggestiondata
		implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryGrowthimagesuggestiondata create() {
		return new QueryGrowthimagesuggestiondata();
	}

	private QueryGrowthimagesuggestiondata() {}

	private @Nullable QueryGrowthimagesuggestiondataTasktype tasktype;

	/**
	 * Task type ID (to specify whether to fetch data for top-level or section-level image
	 * recommendations)
	 */
	public QueryGrowthimagesuggestiondata tasktype(
			QueryGrowthimagesuggestiondataTasktype tasktype) {
		this.tasktype = tasktype;
		return this;
	}

	/**
	 * Task type ID (to specify whether to fetch data for top-level or section-level image
	 * recommendations)
	 */
	public @Nullable QueryGrowthimagesuggestiondataTasktype getTasktype() {
		return this.tasktype;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA);
	}

	@Override
	public String continuationKey() {
		return "gisdcontinue";
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("growthimagesuggestiondata");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGrowthimagesuggestiondata(");
		{
			var __value_tasktype = tasktype;
			if (__value_tasktype != null) {
				sb.append("gisdtasktype").append("=").append(__value_tasktype.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_tasktype = tasktype;
			if (__value_tasktype != null) {
				ctx.addParameter("gisdtasktype", __value_tasktype.getJsonValue());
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
			c.accept(QueryGrowthimagesuggestiondata.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGrowthimagesuggestiondata.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

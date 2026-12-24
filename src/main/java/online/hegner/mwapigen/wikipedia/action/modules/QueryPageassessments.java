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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Return associated projects and assessments for the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageAssessments">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageAssessments</a>
 */
public class QueryPageassessments implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryPageassessments create() {
		return new QueryPageassessments();
	}

	private QueryPageassessments() {}

	private @Nullable Integer limit;
	private @Nullable Boolean subprojects;
	private @Nullable Integer limitOverride;

	/** Limit for total number of projects returned (total for all pages). */
	public QueryPageassessments limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Limit for total number of projects returned (total for all pages). */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Also return assessments by subprojects. */
	public QueryPageassessments subprojects(Boolean subprojects) {
		this.subprojects = subprojects;
		return this;
	}

	/** Also return assessments by subprojects. */
	public @Nullable Boolean getSubprojects() {
		return this.subprojects;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.FR);
	}

	@Override
	public String continuationKey() {
		return "pacontinue";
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
			var value = page.path("pageassessments");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryPageassessments(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("palimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_subprojects = subprojects;
			if (__value_subprojects != null) {
				sb.append("pasubprojects").append("=").append(__value_subprojects.toString());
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
			ctx.addParameter("palimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("palimit", "max");
		}
		{
			var __value_subprojects = subprojects;
			if (__value_subprojects != null) {
				ctx.checkSupported("pasubprojects", Site.EN);
				ctx.addParameter("pasubprojects", __value_subprojects.toString());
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
			c.accept(QueryPageassessments.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryPageassessments.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

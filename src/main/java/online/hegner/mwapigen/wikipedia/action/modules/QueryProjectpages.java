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
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all pages associated with one or more projects.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageAssessments">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageAssessments</a>
 */
public class QueryProjectpages
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param projects The projects to list pages for. If this parameter is omitted, all projects
	 *	 will be included.
	 */
	public static QueryProjectpages create(@NonNull String projects) {
		return new QueryProjectpages(projects);
	}

	private QueryProjectpages(@NonNull String projects) {
		this.projects = List.of(projects);
	}

	private @Nullable Boolean assessments;
	private @Nullable Integer limit;
	private List<String> projects;
	private @Nullable Integer limitOverride;

	/** Also return assessments for the pages returned. */
	public QueryProjectpages assessments(Boolean assessments) {
		this.assessments = assessments;
		return this;
	}

	/** Also return assessments for the pages returned. */
	public @Nullable Boolean getAssessments() {
		return this.assessments;
	}

	/** The maximum number of pages to return. */
	public QueryProjectpages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/**
	 * The projects to list pages for. If this parameter is omitted, all projects will be included.
	 */
	public List<String> getProjects() {
		return this.projects;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.FR);
	}

	@Override
	public String continuationKey() {
		return "wppcontinue";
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
		var value = response.path("projectpages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryProjectpages(");
		{
			var __value_assessments = assessments;
			if (__value_assessments != null) {
				sb.append("wppassessments").append("=").append(__value_assessments.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("wpplimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_projects = projects;
			if (__value_projects != null) {
				sb.append("wppprojects")
						.append("=")
						.append(
								__value_projects.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_assessments = assessments;
			if (__value_assessments != null) {
				ctx.addParameter("wppassessments", __value_assessments.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("wpplimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("wpplimit", "max");
		}
		{
			var __value_projects = projects;
			if (__value_projects != null) {
				ctx.addParameter(
						"wppprojects",
						__value_projects.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryProjectpages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryProjectpages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

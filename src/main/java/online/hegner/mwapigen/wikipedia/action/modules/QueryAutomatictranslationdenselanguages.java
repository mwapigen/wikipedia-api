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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Fetch the list of sitelinks for the article that corresponds to a given Wikidata ID, ordered by
 * article size.
 */
public class QueryAutomatictranslationdenselanguages
		implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	/**
	 * @param qid The Wikidata ID.
	 */
	public static QueryAutomatictranslationdenselanguages create(@NonNull String qid) {
		return new QueryAutomatictranslationdenselanguages(qid);
	}

	private QueryAutomatictranslationdenselanguages(@NonNull String qid) {
		this.qid = qid;
	}

	private @Nullable Long limit;
	private String qid;
	private @Nullable Boolean sectionTitles;

	/** The maximum number of sitelinks to fetch. */
	public QueryAutomatictranslationdenselanguages limit(Long limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of sitelinks to fetch. */
	public @Nullable Long getLimit() {
		return this.limit;
	}

	/** The Wikidata ID. */
	public String getQid() {
		return this.qid;
	}

	/** A boolean value indicating whether the section titles should be included in the response. */
	public QueryAutomatictranslationdenselanguages sectionTitles(Boolean sectionTitles) {
		this.sectionTitles = sectionTitles;
		return this;
	}

	/** A boolean value indicating whether the section titles should be included in the response. */
	public @Nullable Boolean getSectionTitles() {
		return this.sectionTitles;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("automatictranslationdenselanguages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAutomatictranslationdenselanguages(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_qid = qid;
			if (__value_qid != null) {
				sb.append("qid").append("=").append(__value_qid);
				sb.append(", ");
			}
		}
		{
			var __value_sectionTitles = sectionTitles;
			if (__value_sectionTitles != null) {
				sb.append("section-titles").append("=").append(__value_sectionTitles.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("limit", __value_limit.toString());
			}
		}
		{
			var __value_qid = qid;
			if (__value_qid != null) {
				ctx.addParameter("qid", __value_qid);
			}
		}
		{
			var __value_sectionTitles = sectionTitles;
			if (__value_sectionTitles != null) {
				ctx.addParameter("section-titles", __value_sectionTitles.toString());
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
			c.accept(QueryAutomatictranslationdenselanguages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAutomatictranslationdenselanguages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

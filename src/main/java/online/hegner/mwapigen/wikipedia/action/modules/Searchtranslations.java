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
import online.hegner.mwapigen.wikipedia.action.parameters.SearchtranslationsFilter;
import online.hegner.mwapigen.wikipedia.action.parameters.SearchtranslationsService;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Search translations. */
public class Searchtranslations implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param query The string to search for.
	 */
	public static Searchtranslations create(@NonNull String query) {
		return new Searchtranslations(query);
	}

	private Searchtranslations(@NonNull String query) {
		this.query = query;
	}

	private @Nullable String _case;
	private @Nullable SearchtranslationsFilter filter;
	private @Nullable String group;
	private @Nullable String language;
	private @Nullable Integer limit;
	private @Nullable String match;
	private String query;
	private @Nullable SearchtranslationsService service;
	private @Nullable String sourcelanguage;
	private @Nullable Integer limitOverride;

	/** Case-sensitive search. */
	public Searchtranslations _case(String _case) {
		this._case = _case;
		return this;
	}

	/** Case-sensitive search. */
	public @Nullable String get_case() {
		return this._case;
	}

	/** Message translation status filter. */
	public Searchtranslations filter(SearchtranslationsFilter filter) {
		this.filter = filter;
		return this;
	}

	/** Message translation status filter. */
	public @Nullable SearchtranslationsFilter getFilter() {
		return this.filter;
	}

	/**
	 * The group ID to search string in. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public Searchtranslations group(String group) {
		this.group = group;
		return this;
	}

	/**
	 * The group ID to search string in. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public @Nullable String getGroup() {
		return this.group;
	}

	/** The language code to search string for. */
	public Searchtranslations language(String language) {
		this.language = language;
		return this;
	}

	/** The language code to search string for. */
	public @Nullable String getLanguage() {
		return this.language;
	}

	/** Size of the result. */
	public Searchtranslations limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Size of the result. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Match any/all search words. */
	public Searchtranslations match(String match) {
		this.match = match;
		return this;
	}

	/** Match any/all search words. */
	public @Nullable String getMatch() {
		return this.match;
	}

	/** The string to search for. */
	public String getQuery() {
		return this.query;
	}

	/** Which of the available translation services to use. */
	public Searchtranslations service(SearchtranslationsService service) {
		this.service = service;
		return this;
	}

	/** Which of the available translation services to use. */
	public @Nullable SearchtranslationsService getService() {
		return this.service;
	}

	/** The language code of the source text. */
	public Searchtranslations sourcelanguage(String sourcelanguage) {
		this.sourcelanguage = sourcelanguage;
		return this;
	}

	/** The language code of the source text. */
	public @Nullable String getSourcelanguage() {
		return this.sourcelanguage;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Searchtranslations(");
		{
			var __value__case = _case;
			if (__value__case != null) {
				sb.append("case").append("=").append(__value__case);
				sb.append(", ");
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("filter").append("=").append(__value_filter.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("group").append("=").append(__value_group);
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_match = match;
			if (__value_match != null) {
				sb.append("match").append("=").append(__value_match);
				sb.append(", ");
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				sb.append("query").append("=").append(__value_query);
				sb.append(", ");
			}
		}
		{
			var __value_service = service;
			if (__value_service != null) {
				sb.append("service").append("=").append(__value_service.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_sourcelanguage = sourcelanguage;
			if (__value_sourcelanguage != null) {
				sb.append("sourcelanguage").append("=").append(__value_sourcelanguage);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value__case = _case;
			if (__value__case != null) {
				ctx.addParameter("case", __value__case);
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter("filter", __value_filter.getJsonValue());
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter("group", __value_group);
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("limit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("limit", "max");
		}
		{
			var __value_match = match;
			if (__value_match != null) {
				ctx.addParameter("match", __value_match);
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				ctx.addParameter("query", __value_query);
			}
		}
		{
			var __value_service = service;
			if (__value_service != null) {
				ctx.addParameter("service", __value_service.getJsonValue());
			}
		}
		{
			var __value_sourcelanguage = sourcelanguage;
			if (__value_sourcelanguage != null) {
				ctx.addParameter("sourcelanguage", __value_sourcelanguage);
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
			c.accept(Searchtranslations.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Searchtranslations.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

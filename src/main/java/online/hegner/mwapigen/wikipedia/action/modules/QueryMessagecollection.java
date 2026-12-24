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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMessagecollectionProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/** Query MessageCollection about translations. */
public class QueryMessagecollection
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param group Message group. See
	 *	 <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public static QueryMessagecollection create(@NonNull String group) {
		return new QueryMessagecollection(group);
	}

	private QueryMessagecollection(@NonNull String group) {
		this.group = group;
	}

	private @Nullable List<String> filter;
	private String group;
	private @Nullable String language;
	private @Nullable Integer limit;
	private @Nullable List<QueryMessagecollectionProp> prop;
	private @Nullable Integer limitOverride;

	/**
	 * Message collection filters. Use <kbd>!</kbd> to negate condition. For example
	 * <kbd>!fuzzy</kbd> means list only all non-fuzzy messages. Filters are applied in the order
	 * given. ;fuzzy:Messages with fuzzy tag. ;optional:Messages which should be translated only if
	 * changes are necessary. ;ignored:Messages which are never translated. ;hastranslation:Messages
	 * which have a translation regardless if it is fuzzy or not. ;translated:Messages which have a
	 * translation which is not fuzzy. ;changed:Messages which have been translated or changed since
	 * last export. ;reviewer&#58;N:Messages where the user number <kbd>N</kbd> is among reviewers.
	 * ;last-translator&#58;N:Messages where the user number <kbd>N</kbd> is the last translator.
	 */
	public QueryMessagecollection filter(String filter) {
		this.filter = List.of(filter);
		return this;
	}

	/**
	 * Message collection filters. Use <kbd>!</kbd> to negate condition. For example
	 * <kbd>!fuzzy</kbd> means list only all non-fuzzy messages. Filters are applied in the order
	 * given. ;fuzzy:Messages with fuzzy tag. ;optional:Messages which should be translated only if
	 * changes are necessary. ;ignored:Messages which are never translated. ;hastranslation:Messages
	 * which have a translation regardless if it is fuzzy or not. ;translated:Messages which have a
	 * translation which is not fuzzy. ;changed:Messages which have been translated or changed since
	 * last export. ;reviewer&#58;N:Messages where the user number <kbd>N</kbd> is among reviewers.
	 * ;last-translator&#58;N:Messages where the user number <kbd>N</kbd> is the last translator.
	 */
	public QueryMessagecollection filter(String... filter) {
		this.filter = List.of(filter);
		return this;
	}

	/**
	 * Message collection filters. Use <kbd>!</kbd> to negate condition. For example
	 * <kbd>!fuzzy</kbd> means list only all non-fuzzy messages. Filters are applied in the order
	 * given. ;fuzzy:Messages with fuzzy tag. ;optional:Messages which should be translated only if
	 * changes are necessary. ;ignored:Messages which are never translated. ;hastranslation:Messages
	 * which have a translation regardless if it is fuzzy or not. ;translated:Messages which have a
	 * translation which is not fuzzy. ;changed:Messages which have been translated or changed since
	 * last export. ;reviewer&#58;N:Messages where the user number <kbd>N</kbd> is among reviewers.
	 * ;last-translator&#58;N:Messages where the user number <kbd>N</kbd> is the last translator.
	 */
	public @Nullable List<String> getFilter() {
		return this.filter;
	}

	/**
	 * Message group. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public String getGroup() {
		return this.group;
	}

	/** Language code. */
	public QueryMessagecollection language(String language) {
		this.language = language;
		return this;
	}

	/** Language code. */
	public @Nullable String getLanguage() {
		return this.language;
	}

	/** How many messages to show (after filtering). */
	public QueryMessagecollection limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many messages to show (after filtering). */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which properties to get: */
	public QueryMessagecollection prop(QueryMessagecollectionProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryMessagecollection prop(QueryMessagecollectionProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryMessagecollectionProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	@Override
	public String continuationKey() {
		return "mcoffset";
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
		var value = response.path("messagecollection");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryMessagecollection(");
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("mcfilter")
						.append("=")
						.append(
								__value_filter.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("mcgroup").append("=").append(__value_group);
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("mclanguage").append("=").append(__value_language);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("mclimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("mcprop")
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
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter(
						"mcfilter",
						__value_filter.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter("mcgroup", __value_group);
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("mclanguage", __value_language);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("mclimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("mclimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"mcprop",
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
			c.accept(QueryMessagecollection.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryMessagecollection.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

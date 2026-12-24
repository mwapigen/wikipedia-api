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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryContenttranslationcorporaTypes;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Get the section-aligned parallel text for a given translation. See also <code>
 * list=cxpublishedtranslations</code>. Dumps are provided in different formats for high volume
 * access.
 */
public class QueryContenttranslationcorpora
		implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	/**
	 * @param translationid ID of the translation.
	 */
	public static QueryContenttranslationcorpora create(@NonNull Long translationid) {
		return new QueryContenttranslationcorpora(translationid);
	}

	private QueryContenttranslationcorpora(@NonNull Long translationid) {
		this.translationid = translationid;
	}

	private @Nullable Boolean striphtml;
	private Long translationid;
	private @Nullable List<QueryContenttranslationcorporaTypes> types;

	/** Whether to strip all HTML tags to return plaintext. */
	public QueryContenttranslationcorpora striphtml(Boolean striphtml) {
		this.striphtml = striphtml;
		return this;
	}

	/** Whether to strip all HTML tags to return plaintext. */
	public @Nullable Boolean getStriphtml() {
		return this.striphtml;
	}

	/** ID of the translation. */
	public Long getTranslationid() {
		return this.translationid;
	}

	/**
	 * By default you will get all three of following if available: source text, machine translation
	 * and the postedited translation by the user. This parameter allows you not return some of
	 * these types.
	 */
	public QueryContenttranslationcorpora types(QueryContenttranslationcorporaTypes types) {
		this.types = List.of(types);
		return this;
	}

	/**
	 * By default you will get all three of following if available: source text, machine translation
	 * and the postedited translation by the user. This parameter allows you not return some of
	 * these types.
	 */
	public QueryContenttranslationcorpora types(QueryContenttranslationcorporaTypes... types) {
		this.types = List.of(types);
		return this;
	}

	/**
	 * By default you will get all three of following if available: source text, machine translation
	 * and the postedited translation by the user. This parameter allows you not return some of
	 * these types.
	 */
	public @Nullable List<QueryContenttranslationcorporaTypes> getTypes() {
		return this.types;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("contenttranslationcorpora");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryContenttranslationcorpora(");
		{
			var __value_striphtml = striphtml;
			if (__value_striphtml != null) {
				sb.append("striphtml").append("=").append(__value_striphtml.toString());
				sb.append(", ");
			}
		}
		{
			var __value_translationid = translationid;
			if (__value_translationid != null) {
				sb.append("translationid").append("=").append(__value_translationid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_types = types;
			if (__value_types != null) {
				sb.append("types")
						.append("=")
						.append(
								__value_types.stream()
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
			var __value_striphtml = striphtml;
			if (__value_striphtml != null) {
				ctx.addParameter("striphtml", __value_striphtml.toString());
			}
		}
		{
			var __value_translationid = translationid;
			if (__value_translationid != null) {
				ctx.addParameter("translationid", __value_translationid.toString());
			}
		}
		{
			var __value_types = types;
			if (__value_types != null) {
				ctx.addParameter(
						"types",
						__value_types.stream()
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
			c.accept(QueryContenttranslationcorpora.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryContenttranslationcorpora.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

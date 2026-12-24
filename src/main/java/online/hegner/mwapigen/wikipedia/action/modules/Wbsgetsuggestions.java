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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsgetsuggestionsContext;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsgetsuggestionsInclude;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsgetsuggestionsLanguage;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * API module for getting suggestions of additional properties to add to a Wikibase entity. The API
 * module is primarily intended for use by the suggester widget when users are editing Wikibase
 * entities.
 */
public class Wbsgetsuggestions implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Wbsgetsuggestions create() {
		return new Wbsgetsuggestions();
	}

	private Wbsgetsuggestions() {}

	private @Nullable WbsgetsuggestionsContext context;
	private @Nullable String entity;
	private @Nullable String event;
	private @Nullable WbsgetsuggestionsInclude include;
	private @Nullable WbsgetsuggestionsLanguage language;
	private @Nullable Integer limit;
	private @Nullable List<String> properties;
	private @Nullable String search;
	private @Nullable List<String> types;
	private @Nullable Integer limitOverride;

	/** Either item, reference or qualifier. */
	public Wbsgetsuggestions context(WbsgetsuggestionsContext context) {
		this.context = context;
		return this;
	}

	/** Either item, reference or qualifier. */
	public @Nullable WbsgetsuggestionsContext getContext() {
		return this.context;
	}

	/**
	 * Suggest properties for the given entity, based on existing list of properties that the entity
	 * has.
	 */
	public Wbsgetsuggestions entity(String entity) {
		this.entity = entity;
		return this;
	}

	/**
	 * Suggest properties for the given entity, based on existing list of properties that the entity
	 * has.
	 */
	public @Nullable String getEntity() {
		return this.entity;
	}

	/** Event ID used to match events recorded client and server side. */
	public Wbsgetsuggestions event(String event) {
		this.event = event;
		return this;
	}

	/** Event ID used to match events recorded client and server side. */
	public @Nullable String getEvent() {
		return this.event;
	}

	/**
	 * Which suggestions to include: Per default only properties that might be added
	 * (non-deprecated, not yet present) will be suggested.
	 */
	public Wbsgetsuggestions include(WbsgetsuggestionsInclude include) {
		this.include = include;
		return this;
	}

	/**
	 * Which suggestions to include: Per default only properties that might be added
	 * (non-deprecated, not yet present) will be suggested.
	 */
	public @Nullable WbsgetsuggestionsInclude getInclude() {
		return this.include;
	}

	/** Language for result. */
	public Wbsgetsuggestions language(WbsgetsuggestionsLanguage language) {
		this.language = language;
		return this;
	}

	/** Language for result. */
	public @Nullable WbsgetsuggestionsLanguage getLanguage() {
		return this.language;
	}

	/** Maximum number of results. */
	public Wbsgetsuggestions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of results. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Suggest additional properties for the given list of properties. */
	public Wbsgetsuggestions properties(String properties) {
		this.properties = List.of(properties);
		return this;
	}

	/** Suggest additional properties for the given list of properties. */
	public Wbsgetsuggestions properties(String... properties) {
		this.properties = List.of(properties);
		return this;
	}

	/** Suggest additional properties for the given list of properties. */
	public @Nullable List<String> getProperties() {
		return this.properties;
	}

	/** Search for this text. */
	public Wbsgetsuggestions search(String search) {
		this.search = search;
		return this;
	}

	/** Search for this text. */
	public @Nullable String getSearch() {
		return this.search;
	}

	/**
	 * Suggest additional properties for the given list of types (these values are equal to ones
	 * that would be gathered through the classifyingPropertyIds if an entity is provided in the API
	 * call). Used in combination with the properties parameter.
	 */
	public Wbsgetsuggestions types(String types) {
		this.types = List.of(types);
		return this;
	}

	/**
	 * Suggest additional properties for the given list of types (these values are equal to ones
	 * that would be gathered through the classifyingPropertyIds if an entity is provided in the API
	 * call). Used in combination with the properties parameter.
	 */
	public Wbsgetsuggestions types(String... types) {
		this.types = List.of(types);
		return this;
	}

	/**
	 * Suggest additional properties for the given list of types (these values are equal to ones
	 * that would be gathered through the classifyingPropertyIds if an entity is provided in the API
	 * call). Used in combination with the properties parameter.
	 */
	public @Nullable List<String> getTypes() {
		return this.types;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbsgetsuggestions(");
		{
			var __value_context = context;
			if (__value_context != null) {
				sb.append("context").append("=").append(__value_context.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_entity = entity;
			if (__value_entity != null) {
				sb.append("entity").append("=").append(__value_entity);
				sb.append(", ");
			}
		}
		{
			var __value_event = event;
			if (__value_event != null) {
				sb.append("event").append("=").append(__value_event);
				sb.append(", ");
			}
		}
		{
			var __value_include = include;
			if (__value_include != null) {
				sb.append("include").append("=").append(__value_include.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language.getJsonValue());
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
			var __value_properties = properties;
			if (__value_properties != null) {
				sb.append("properties")
						.append("=")
						.append(
								__value_properties.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				sb.append("search").append("=").append(__value_search);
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
			var __value_context = context;
			if (__value_context != null) {
				ctx.addParameter("context", __value_context.getJsonValue());
			}
		}
		{
			var __value_entity = entity;
			if (__value_entity != null) {
				ctx.addParameter("entity", __value_entity);
			}
		}
		{
			var __value_event = event;
			if (__value_event != null) {
				ctx.addParameter("event", __value_event);
			}
		}
		{
			var __value_include = include;
			if (__value_include != null) {
				ctx.addParameter("include", __value_include.getJsonValue());
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language.getJsonValue());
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
			var __value_properties = properties;
			if (__value_properties != null) {
				ctx.addParameter(
						"properties",
						__value_properties.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("search", __value_search);
			}
		}
		{
			var __value_types = types;
			if (__value_types != null) {
				ctx.addParameter(
						"types",
						__value_types.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Wbsgetsuggestions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsgetsuggestions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

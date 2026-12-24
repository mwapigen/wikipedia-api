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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsearchentitiesLanguage;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsearchentitiesProfile;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsearchentitiesProps;
import online.hegner.mwapigen.wikipedia.action.parameters.WbsearchentitiesType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Searches for entities using labels and aliases. */
public class Wbsearchentities implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param language Search in this language. This only affects how entities are selected, not the
	 *	 language in which the results are returned: this is controlled by the "uselang"
	 *	 parameter.
	 * @param search Search for this text.
	 */
	public static Wbsearchentities create(
			@NonNull WbsearchentitiesLanguage language, @NonNull String search) {
		return new Wbsearchentities(language, search);
	}

	private Wbsearchentities(@NonNull WbsearchentitiesLanguage language, @NonNull String search) {
		this.language = language;
		this.search = search;
	}

	private WbsearchentitiesLanguage language;
	private @Nullable Integer limit;
	private @Nullable WbsearchentitiesProfile profile;
	private @Nullable List<WbsearchentitiesProps> props;
	private String search;
	private @Nullable Boolean strictlanguage;
	private @Nullable WbsearchentitiesType type;
	private @Nullable Integer limitOverride;

	/**
	 * Search in this language. This only affects how entities are selected, not the language in
	 * which the results are returned: this is controlled by the "uselang" parameter.
	 */
	public WbsearchentitiesLanguage getLanguage() {
		return this.language;
	}

	/** Maximal number of results */
	public Wbsearchentities limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximal number of results */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** The search profile to use. */
	public Wbsearchentities profile(WbsearchentitiesProfile profile) {
		this.profile = profile;
		return this;
	}

	/** The search profile to use. */
	public @Nullable WbsearchentitiesProfile getProfile() {
		return this.profile;
	}

	/** Return these properties for each entity. */
	public Wbsearchentities props(WbsearchentitiesProps props) {
		this.props = List.of(props);
		return this;
	}

	/** Return these properties for each entity. */
	public Wbsearchentities props(WbsearchentitiesProps... props) {
		this.props = List.of(props);
		return this;
	}

	/** Return these properties for each entity. */
	public @Nullable List<WbsearchentitiesProps> getProps() {
		return this.props;
	}

	/** Search for this text. */
	public String getSearch() {
		return this.search;
	}

	/** Whether to disable language fallback */
	public Wbsearchentities strictlanguage(Boolean strictlanguage) {
		this.strictlanguage = strictlanguage;
		return this;
	}

	/** Whether to disable language fallback */
	public @Nullable Boolean getStrictlanguage() {
		return this.strictlanguage;
	}

	/** Search for this type of entity. */
	public Wbsearchentities type(WbsearchentitiesType type) {
		this.type = type;
		return this;
	}

	/** Search for this type of entity. */
	public @Nullable WbsearchentitiesType getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbsearchentities(");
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
			var __value_profile = profile;
			if (__value_profile != null) {
				sb.append("profile").append("=").append(__value_profile.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_props = props;
			if (__value_props != null) {
				sb.append("props")
						.append("=")
						.append(
								__value_props.stream()
										.map(v -> v.getJsonValue())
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
			var __value_strictlanguage = strictlanguage;
			if (__value_strictlanguage != null) {
				sb.append("strictlanguage").append("=").append(__value_strictlanguage.toString());
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type").append("=").append(__value_type.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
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
			var __value_profile = profile;
			if (__value_profile != null) {
				var __supported = __value_profile.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("profile", __supported);
				ctx.addParameter("profile", __value_profile.getJsonValue());
			}
		}
		{
			var __value_props = props;
			if (__value_props != null) {
				ctx.addParameter(
						"props",
						__value_props.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("search", __value_search);
			}
		}
		{
			var __value_strictlanguage = strictlanguage;
			if (__value_strictlanguage != null) {
				ctx.addParameter("strictlanguage", __value_strictlanguage.toString());
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				var __supported = __value_type.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("type", __supported);
				ctx.addParameter("type", __value_type.getJsonValue());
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
			c.accept(Wbsearchentities.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsearchentities.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

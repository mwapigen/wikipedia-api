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
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetentitiesLanguages;
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetentitiesProps;
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetentitiesRedirects;
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetentitiesSitefilter;
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetentitiesSites;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Gets the data for multiple Wikibase entities. */
public class Wbgetentities implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Wbgetentities create() {
		return new Wbgetentities();
	}

	private Wbgetentities() {}

	private @Nullable List<String> ids;
	private @Nullable Boolean languagefallback;
	private @Nullable List<WbgetentitiesLanguages> languages;
	private @Nullable Boolean normalize;
	private @Nullable List<WbgetentitiesProps> props;
	private @Nullable WbgetentitiesRedirects redirects;
	private @Nullable List<WbgetentitiesSitefilter> sitefilter;
	private @Nullable List<WbgetentitiesSites> sites;
	private @Nullable List<String> titles;

	/** The IDs of the entities to get the data from */
	public Wbgetentities ids(String ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** The IDs of the entities to get the data from */
	public Wbgetentities ids(String... ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** The IDs of the entities to get the data from */
	public @Nullable List<String> getIds() {
		return this.ids;
	}

	/**
	 * Apply language fallback for languages defined in the <var>languages</var> parameter, with the
	 * current context of API call.
	 */
	public Wbgetentities languagefallback(Boolean languagefallback) {
		this.languagefallback = languagefallback;
		return this;
	}

	/**
	 * Apply language fallback for languages defined in the <var>languages</var> parameter, with the
	 * current context of API call.
	 */
	public @Nullable Boolean getLanguagefallback() {
		return this.languagefallback;
	}

	/**
	 * By default the internationalized values are returned in all available languages. This
	 * parameter allows filtering these down to one or more languages by providing one or more
	 * language codes.
	 */
	public Wbgetentities languages(WbgetentitiesLanguages languages) {
		this.languages = List.of(languages);
		return this;
	}

	/**
	 * By default the internationalized values are returned in all available languages. This
	 * parameter allows filtering these down to one or more languages by providing one or more
	 * language codes.
	 */
	public Wbgetentities languages(WbgetentitiesLanguages... languages) {
		this.languages = List.of(languages);
		return this;
	}

	/**
	 * By default the internationalized values are returned in all available languages. This
	 * parameter allows filtering these down to one or more languages by providing one or more
	 * language codes.
	 */
	public @Nullable List<WbgetentitiesLanguages> getLanguages() {
		return this.languages;
	}

	/**
	 * Try to normalize the page title against the client site. This only works if exactly one site
	 * and one page have been given.
	 */
	public Wbgetentities normalize(Boolean normalize) {
		this.normalize = normalize;
		return this;
	}

	/**
	 * Try to normalize the page title against the client site. This only works if exactly one site
	 * and one page have been given.
	 */
	public @Nullable Boolean getNormalize() {
		return this.normalize;
	}

	/**
	 * The names of the properties to get back from each entity. Will be further filtered by any
	 * languages given.
	 */
	public Wbgetentities props(WbgetentitiesProps props) {
		this.props = List.of(props);
		return this;
	}

	/**
	 * The names of the properties to get back from each entity. Will be further filtered by any
	 * languages given.
	 */
	public Wbgetentities props(WbgetentitiesProps... props) {
		this.props = List.of(props);
		return this;
	}

	/**
	 * The names of the properties to get back from each entity. Will be further filtered by any
	 * languages given.
	 */
	public @Nullable List<WbgetentitiesProps> getProps() {
		return this.props;
	}

	/**
	 * Whether redirects shall be resolved. If set to "no", redirects will be treated like deleted
	 * entities.
	 */
	public Wbgetentities redirects(WbgetentitiesRedirects redirects) {
		this.redirects = redirects;
		return this;
	}

	/**
	 * Whether redirects shall be resolved. If set to "no", redirects will be treated like deleted
	 * entities.
	 */
	public @Nullable WbgetentitiesRedirects getRedirects() {
		return this.redirects;
	}

	/** Filter sitelinks in entities to those with these site IDs. */
	public Wbgetentities sitefilter(WbgetentitiesSitefilter sitefilter) {
		this.sitefilter = List.of(sitefilter);
		return this;
	}

	/** Filter sitelinks in entities to those with these site IDs. */
	public Wbgetentities sitefilter(WbgetentitiesSitefilter... sitefilter) {
		this.sitefilter = List.of(sitefilter);
		return this;
	}

	/** Filter sitelinks in entities to those with these site IDs. */
	public @Nullable List<WbgetentitiesSitefilter> getSitefilter() {
		return this.sitefilter;
	}

	/**
	 * Identifier for the site on which the corresponding page resides. Use together with <code>
	 * title</code>, but only give one site for several titles or several sites for one title.
	 */
	public Wbgetentities sites(WbgetentitiesSites sites) {
		this.sites = List.of(sites);
		return this;
	}

	/**
	 * Identifier for the site on which the corresponding page resides. Use together with <code>
	 * title</code>, but only give one site for several titles or several sites for one title.
	 */
	public Wbgetentities sites(WbgetentitiesSites... sites) {
		this.sites = List.of(sites);
		return this;
	}

	/**
	 * Identifier for the site on which the corresponding page resides. Use together with <code>
	 * title</code>, but only give one site for several titles or several sites for one title.
	 */
	public @Nullable List<WbgetentitiesSites> getSites() {
		return this.sites;
	}

	/**
	 * The title of the corresponding page. Use together with <code>sites</code>, but only give one
	 * site for several titles or several sites for one title.
	 */
	public Wbgetentities titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	/**
	 * The title of the corresponding page. Use together with <code>sites</code>, but only give one
	 * site for several titles or several sites for one title.
	 */
	public Wbgetentities titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	/**
	 * The title of the corresponding page. Use together with <code>sites</code>, but only give one
	 * site for several titles or several sites for one title.
	 */
	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbgetentities(");
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				sb.append("ids")
						.append("=")
						.append(__value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_languagefallback = languagefallback;
			if (__value_languagefallback != null) {
				sb.append("languagefallback")
						.append("=")
						.append(__value_languagefallback.toString());
				sb.append(", ");
			}
		}
		{
			var __value_languages = languages;
			if (__value_languages != null) {
				sb.append("languages")
						.append("=")
						.append(
								__value_languages.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_normalize = normalize;
			if (__value_normalize != null) {
				sb.append("normalize").append("=").append(__value_normalize.toString());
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
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_sitefilter = sitefilter;
			if (__value_sitefilter != null) {
				sb.append("sitefilter")
						.append("=")
						.append(
								__value_sitefilter.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_sites = sites;
			if (__value_sites != null) {
				sb.append("sites")
						.append("=")
						.append(
								__value_sites.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				sb.append("titles")
						.append("=")
						.append(
								__value_titles.stream()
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
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"ids", __value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_languagefallback = languagefallback;
			if (__value_languagefallback != null) {
				ctx.addParameter("languagefallback", __value_languagefallback.toString());
			}
		}
		{
			var __value_languages = languages;
			if (__value_languages != null) {
				ctx.addParameter(
						"languages",
						__value_languages.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_normalize = normalize;
			if (__value_normalize != null) {
				ctx.addParameter("normalize", __value_normalize.toString());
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
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.getJsonValue());
			}
		}
		{
			var __value_sitefilter = sitefilter;
			if (__value_sitefilter != null) {
				ctx.addParameter(
						"sitefilter",
						__value_sitefilter.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sites = sites;
			if (__value_sites != null) {
				ctx.addParameter(
						"sites",
						__value_sites.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				ctx.addParameter(
						"titles",
						__value_titles.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Wbgetentities.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbgetentities.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

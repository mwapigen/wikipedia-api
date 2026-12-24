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
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Fetch data stored by the TemplateData extension.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:TemplateData">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:TemplateData</a>
 */
public class Templatedata implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Templatedata create() {
		return new Templatedata();
	}

	private Templatedata() {}

	private @Nullable Boolean converttitles;
	private @Nullable TemplatedataGeneratorSubmodule generator;
	private @Nullable Boolean includeMissingTitles;
	private @Nullable String lang;
	private @Nullable List<Long> pageids;
	private @Nullable Boolean redirects;
	private @Nullable List<Long> revids;
	private @Nullable List<String> titles;

	public Templatedata converttitles(Boolean converttitles) {
		this.converttitles = converttitles;
		return this;
	}

	public @Nullable Boolean getConverttitles() {
		return this.converttitles;
	}

	public Templatedata generator(TemplatedataGeneratorModule<?> generator) {
		this.generator = TemplatedataGenerator.createSubmodule(generator);
		return this;
	}

	public @Nullable TemplatedataGeneratorSubmodule getGenerator() {
		return this.generator;
	}

	/**
	 * Return data about titles even if they are missing or lack TemplateData. By default titles are
	 * only returned if they exist and have TemplateData.
	 */
	public Templatedata includeMissingTitles(Boolean includeMissingTitles) {
		this.includeMissingTitles = includeMissingTitles;
		return this;
	}

	/**
	 * Return data about titles even if they are missing or lack TemplateData. By default titles are
	 * only returned if they exist and have TemplateData.
	 */
	public @Nullable Boolean getIncludeMissingTitles() {
		return this.includeMissingTitles;
	}

	/**
	 * Return localized values in this language. By default all available translations are returned.
	 */
	public Templatedata lang(String lang) {
		this.lang = lang;
		return this;
	}

	/**
	 * Return localized values in this language. By default all available translations are returned.
	 */
	public @Nullable String getLang() {
		return this.lang;
	}

	public Templatedata pageids(Long pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public Templatedata pageids(Long... pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public @Nullable List<Long> getPageids() {
		return this.pageids;
	}

	public Templatedata redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	public Templatedata revids(Long revids) {
		this.revids = List.of(revids);
		return this;
	}

	public Templatedata revids(Long... revids) {
		this.revids = List.of(revids);
		return this;
	}

	public @Nullable List<Long> getRevids() {
		return this.revids;
	}

	public Templatedata titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	public Templatedata titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Templatedata(");
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				sb.append("converttitles").append("=").append(__value_converttitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				sb.append("generator").append("=").append(__value_generator.getValue().toString());
				sb.append(", ");
			}
		}
		{
			var __value_includeMissingTitles = includeMissingTitles;
			if (__value_includeMissingTitles != null) {
				sb.append("includeMissingTitles")
						.append("=")
						.append(__value_includeMissingTitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				sb.append("lang").append("=").append(__value_lang);
				sb.append(", ");
			}
		}
		{
			var __value_pageids = pageids;
			if (__value_pageids != null) {
				sb.append("pageids")
						.append("=")
						.append(
								__value_pageids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.toString());
				sb.append(", ");
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				sb.append("revids")
						.append("=")
						.append(
								__value_revids.stream()
										.map(v -> v.toString())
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
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				ctx.addParameter("converttitles", __value_converttitles.toString());
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				var __supported = __value_generator.getKey().getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("generator", __supported);
				ctx.addParameter("generator", __value_generator.getKey().getJsonValue());
				var subCtx = ctx.appendParamPrefix("g");
				__value_generator.getValue().buildRequest(subCtx);
			}
		}
		{
			var __value_includeMissingTitles = includeMissingTitles;
			if (__value_includeMissingTitles != null) {
				ctx.addParameter("includeMissingTitles", __value_includeMissingTitles.toString());
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				ctx.addParameter("lang", __value_lang);
			}
		}
		{
			var __value_pageids = pageids;
			if (__value_pageids != null) {
				ctx.addParameter(
						"pageids",
						__value_pageids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.toString());
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				ctx.addParameter(
						"revids",
						__value_revids.stream()
								.map(v -> v.toString())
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
			c.accept(Templatedata.this);
			if (generator != null) {
				generator.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Templatedata.this);
			if (generator != null) {
				value = reduce.apply(value, generator.getValue().builder().mapReduce(map, reduce));
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

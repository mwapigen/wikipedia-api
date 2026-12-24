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
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Purge the cache for the given titles.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Purge">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Purge</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiPurge.php">includes/Api/ApiPurge.php</a>
 */
public class Purge implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Purge create() {
		return new Purge();
	}

	private Purge() {}

	private @Nullable Boolean converttitles;
	private @Nullable Boolean forcelinkupdate;
	private @Nullable Boolean forcerecursivelinkupdate;
	private @Nullable PurgeGeneratorSubmodule generator;
	private @Nullable List<Long> pageids;
	private @Nullable Boolean redirects;
	private @Nullable List<Long> revids;
	private @Nullable List<String> titles;

	public Purge converttitles(Boolean converttitles) {
		this.converttitles = converttitles;
		return this;
	}

	public @Nullable Boolean getConverttitles() {
		return this.converttitles;
	}

	/** Update the links tables and do other secondary data updates. */
	public Purge forcelinkupdate(Boolean forcelinkupdate) {
		this.forcelinkupdate = forcelinkupdate;
		return this;
	}

	/** Update the links tables and do other secondary data updates. */
	public @Nullable Boolean getForcelinkupdate() {
		return this.forcelinkupdate;
	}

	/**
	 * Same as <kbd>forcelinkupdate</kbd>, and update the links tables for any page that uses this
	 * page as a template.
	 */
	public Purge forcerecursivelinkupdate(Boolean forcerecursivelinkupdate) {
		this.forcerecursivelinkupdate = forcerecursivelinkupdate;
		return this;
	}

	/**
	 * Same as <kbd>forcelinkupdate</kbd>, and update the links tables for any page that uses this
	 * page as a template.
	 */
	public @Nullable Boolean getForcerecursivelinkupdate() {
		return this.forcerecursivelinkupdate;
	}

	public Purge generator(PurgeGeneratorModule<?> generator) {
		this.generator = PurgeGenerator.createSubmodule(generator);
		return this;
	}

	public @Nullable PurgeGeneratorSubmodule getGenerator() {
		return this.generator;
	}

	public Purge pageids(Long pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public Purge pageids(Long... pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public @Nullable List<Long> getPageids() {
		return this.pageids;
	}

	public Purge redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	public Purge revids(Long revids) {
		this.revids = List.of(revids);
		return this;
	}

	public Purge revids(Long... revids) {
		this.revids = List.of(revids);
		return this;
	}

	public @Nullable List<Long> getRevids() {
		return this.revids;
	}

	public Purge titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	public Purge titles(String... titles) {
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
		var sb = new StringBuilder().append("Purge(");
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				sb.append("converttitles").append("=").append(__value_converttitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_forcelinkupdate = forcelinkupdate;
			if (__value_forcelinkupdate != null) {
				sb.append("forcelinkupdate").append("=").append(__value_forcelinkupdate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_forcerecursivelinkupdate = forcerecursivelinkupdate;
			if (__value_forcerecursivelinkupdate != null) {
				sb.append("forcerecursivelinkupdate")
						.append("=")
						.append(__value_forcerecursivelinkupdate.toString());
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
			var __value_forcelinkupdate = forcelinkupdate;
			if (__value_forcelinkupdate != null) {
				ctx.addParameter("forcelinkupdate", __value_forcelinkupdate.toString());
			}
		}
		{
			var __value_forcerecursivelinkupdate = forcerecursivelinkupdate;
			if (__value_forcerecursivelinkupdate != null) {
				ctx.addParameter(
						"forcerecursivelinkupdate", __value_forcerecursivelinkupdate.toString());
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
			c.accept(Purge.this);
			if (generator != null) {
				generator.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Purge.this);
			if (generator != null) {
				value = reduce.apply(value, generator.getValue().builder().mapReduce(map, reduce));
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

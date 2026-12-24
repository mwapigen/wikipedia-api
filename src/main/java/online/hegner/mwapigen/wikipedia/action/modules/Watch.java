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
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Add or remove pages from the current user's watchlist.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watch">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Watch</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiWatch.php">includes/Api/ApiWatch.php</a>
 */
public class Watch implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Watch create() {
		return new Watch();
	}

	private Watch() {}

	private @Nullable Boolean converttitles;
	private @Nullable Instant expiry;
	private @Nullable WatchGeneratorSubmodule generator;
	private @Nullable List<Long> labels;
	private @Nullable List<Long> pageids;
	private @Nullable Boolean redirects;
	private @Nullable List<Long> revids;
	private @Nullable List<String> titles;
	private @Nullable String token;
	private @Nullable Boolean unwatch;

	public Watch converttitles(Boolean converttitles) {
		this.converttitles = converttitles;
		return this;
	}

	public @Nullable Boolean getConverttitles() {
		return this.converttitles;
	}

	/**
	 * Expiry timestamp to be applied to all given pages. Omit this parameter entirely to leave any
	 * current expiries unchanged.
	 */
	public Watch expiry(Instant expiry) {
		this.expiry = expiry;
		return this;
	}

	/**
	 * Expiry timestamp to be applied to all given pages. Omit this parameter entirely to leave any
	 * current expiries unchanged.
	 */
	public @Nullable Instant getExpiry() {
		return this.expiry;
	}

	public Watch generator(WatchGeneratorModule<?> generator) {
		this.generator = WatchGenerator.createSubmodule(generator);
		return this;
	}

	public @Nullable WatchGeneratorSubmodule getGenerator() {
		return this.generator;
	}

	/**
	 * Label IDs to assign to the pages being watched. This will replace all existing labels on the
	 * pages with the ones specified.
	 */
	public Watch labels(Long labels) {
		this.labels = List.of(labels);
		return this;
	}

	/**
	 * Label IDs to assign to the pages being watched. This will replace all existing labels on the
	 * pages with the ones specified.
	 */
	public Watch labels(Long... labels) {
		this.labels = List.of(labels);
		return this;
	}

	/**
	 * Label IDs to assign to the pages being watched. This will replace all existing labels on the
	 * pages with the ones specified.
	 */
	public @Nullable List<Long> getLabels() {
		return this.labels;
	}

	public Watch pageids(Long pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public Watch pageids(Long... pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public @Nullable List<Long> getPageids() {
		return this.pageids;
	}

	public Watch redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	public Watch revids(Long revids) {
		this.revids = List.of(revids);
		return this;
	}

	public Watch revids(Long... revids) {
		this.revids = List.of(revids);
		return this;
	}

	public @Nullable List<Long> getRevids() {
		return this.revids;
	}

	public Watch titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	public Watch titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	public Watch token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** If set the page will be unwatched rather than watched. */
	public Watch unwatch(Boolean unwatch) {
		this.unwatch = unwatch;
		return this;
	}

	/** If set the page will be unwatched rather than watched. */
	public @Nullable Boolean getUnwatch() {
		return this.unwatch;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Watch(");
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				sb.append("converttitles").append("=").append(__value_converttitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				sb.append("expiry")
						.append("=")
						.append(
								__value_expiry
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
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
			var __value_labels = labels;
			if (__value_labels != null) {
				sb.append("labels")
						.append("=")
						.append(
								__value_labels.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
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
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_unwatch = unwatch;
			if (__value_unwatch != null) {
				sb.append("unwatch").append("=").append(__value_unwatch.toString());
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
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				ctx.addParameter(
						"expiry",
						__value_expiry
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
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
			var __value_labels = labels;
			if (__value_labels != null) {
				ctx.addParameter(
						"labels",
						__value_labels.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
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
		token = ctx.requestToken(QueryTokensType.WATCH);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_unwatch = unwatch;
			if (__value_unwatch != null) {
				ctx.addParameter("unwatch", __value_unwatch.toString());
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
			c.accept(Watch.this);
			if (generator != null) {
				generator.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Watch.this);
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

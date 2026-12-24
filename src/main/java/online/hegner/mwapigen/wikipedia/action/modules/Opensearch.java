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
import online.hegner.mwapigen.wikipedia.action.parameters.OpensearchFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.OpensearchProfile;
import online.hegner.mwapigen.wikipedia.action.parameters.OpensearchRedirects;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Search the wiki using the OpenSearch protocol.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Opensearch">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Opensearch</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiOpenSearch.php">includes/Api/ApiOpenSearch.php</a>
 */
public class Opensearch implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param search Search string.
	 */
	public static Opensearch create(@NonNull String search) {
		return new Opensearch(search);
	}

	private Opensearch(@NonNull String search) {
		this.search = search;
	}

	private @Nullable OpensearchFormat format;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable OpensearchProfile profile;
	private @Nullable OpensearchRedirects redirects;
	private String search;
	private @Nullable Boolean warningsaserror;

	/** The format of the output. */
	public Opensearch format(OpensearchFormat format) {
		this.format = format;
		return this;
	}

	/** The format of the output. */
	public @Nullable OpensearchFormat getFormat() {
		return this.format;
	}

	/** Maximum number of results to return. */
	public Opensearch limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of results to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Namespaces to search. Ignored if <var>search</var> begins with a valid namespace prefix. */
	public Opensearch namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Namespaces to search. Ignored if <var>search</var> begins with a valid namespace prefix. */
	public Opensearch namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Namespaces to search. Ignored if <var>search</var> begins with a valid namespace prefix. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	public Opensearch profile(OpensearchProfile profile) {
		this.profile = profile;
		return this;
	}

	public @Nullable OpensearchProfile getProfile() {
		return this.profile;
	}

	/** How to handle redirects: */
	public Opensearch redirects(OpensearchRedirects redirects) {
		this.redirects = redirects;
		return this;
	}

	/** How to handle redirects: */
	public @Nullable OpensearchRedirects getRedirects() {
		return this.redirects;
	}

	/** Search string. */
	public String getSearch() {
		return this.search;
	}

	/**
	 * If warnings are raised with <kbd>format=json</kbd>, return an API error instead of ignoring
	 * them.
	 */
	public Opensearch warningsaserror(Boolean warningsaserror) {
		this.warningsaserror = warningsaserror;
		return this;
	}

	/**
	 * If warnings are raised with <kbd>format=json</kbd>, return an API error instead of ignoring
	 * them.
	 */
	public @Nullable Boolean getWarningsaserror() {
		return this.warningsaserror;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Opensearch(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("format").append("=").append(__value_format.getJsonValue());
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
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("namespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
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
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.getJsonValue());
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
			var __value_warningsaserror = warningsaserror;
			if (__value_warningsaserror != null) {
				sb.append("warningsaserror").append("=").append(__value_warningsaserror.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("format", __value_format.getJsonValue());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("limit", __value_limit.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"namespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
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
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.getJsonValue());
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("search", __value_search);
			}
		}
		{
			var __value_warningsaserror = warningsaserror;
			if (__value_warningsaserror != null) {
				ctx.addParameter("warningsaserror", __value_warningsaserror.toString());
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
			c.accept(Opensearch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Opensearch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

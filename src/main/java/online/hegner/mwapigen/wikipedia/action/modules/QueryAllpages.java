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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesFilterlanglinks;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesFilterredir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesPrexpiry;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesPrfiltercascade;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesPrlevel;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllpagesPrtype;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Enumerate all pages sequentially in a given namespace.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allpages">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allpages</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllPages.php">includes/Api/ApiQueryAllPages.php</a>
 */
public class QueryAllpages
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryAllpages create() {
		return new QueryAllpages();
	}

	private QueryAllpages() {}

	private @Nullable QueryAllpagesDir dir;
	private @Nullable QueryAllpagesFilterlanglinks filterlanglinks;
	private @Nullable QueryAllpagesFilterredir filterredir;
	private @Nullable String from;
	private @Nullable Integer limit;
	private @Nullable Long maxsize;
	private @Nullable Long minsize;
	private @Nullable NS namespace;
	private @Nullable String prefix;
	private @Nullable QueryAllpagesPrexpiry prexpiry;
	private @Nullable QueryAllpagesPrfiltercascade prfiltercascade;
	private @Nullable List<QueryAllpagesPrlevel> prlevel;
	private @Nullable List<QueryAllpagesPrtype> prtype;
	private @Nullable String to;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryAllpages dir(QueryAllpagesDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryAllpagesDir getDir() {
		return this.dir;
	}

	/**
	 * Filter based on whether a page has langlinks. Note that this may not consider langlinks added
	 * by extensions.
	 */
	public QueryAllpages filterlanglinks(QueryAllpagesFilterlanglinks filterlanglinks) {
		this.filterlanglinks = filterlanglinks;
		return this;
	}

	/**
	 * Filter based on whether a page has langlinks. Note that this may not consider langlinks added
	 * by extensions.
	 */
	public @Nullable QueryAllpagesFilterlanglinks getFilterlanglinks() {
		return this.filterlanglinks;
	}

	/** Which pages to list. */
	public QueryAllpages filterredir(QueryAllpagesFilterredir filterredir) {
		this.filterredir = filterredir;
		return this;
	}

	/** Which pages to list. */
	public @Nullable QueryAllpagesFilterredir getFilterredir() {
		return this.filterredir;
	}

	/** The page title to start enumerating from. */
	public QueryAllpages from(String from) {
		this.from = from;
		return this;
	}

	/** The page title to start enumerating from. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/** How many total pages to return. */
	public QueryAllpages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Limit to pages with at most this many bytes. */
	public QueryAllpages maxsize(Long maxsize) {
		this.maxsize = maxsize;
		return this;
	}

	/** Limit to pages with at most this many bytes. */
	public @Nullable Long getMaxsize() {
		return this.maxsize;
	}

	/** Limit to pages with at least this many bytes. */
	public QueryAllpages minsize(Long minsize) {
		this.minsize = minsize;
		return this;
	}

	/** Limit to pages with at least this many bytes. */
	public @Nullable Long getMinsize() {
		return this.minsize;
	}

	/** The namespace to enumerate. */
	public QueryAllpages namespace(NS namespace) {
		this.namespace = namespace;
		return this;
	}

	/** The namespace to enumerate. */
	public @Nullable NS getNamespace() {
		return this.namespace;
	}

	/** Search for all page titles that begin with this value. */
	public QueryAllpages prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all page titles that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which protection expiry to filter the page on: */
	public QueryAllpages prexpiry(QueryAllpagesPrexpiry prexpiry) {
		this.prexpiry = prexpiry;
		return this;
	}

	/** Which protection expiry to filter the page on: */
	public @Nullable QueryAllpagesPrexpiry getPrexpiry() {
		return this.prexpiry;
	}

	/** Filter protections based on cascadingness (ignored when apprtype isn't set). */
	public QueryAllpages prfiltercascade(QueryAllpagesPrfiltercascade prfiltercascade) {
		this.prfiltercascade = prfiltercascade;
		return this;
	}

	/** Filter protections based on cascadingness (ignored when apprtype isn't set). */
	public @Nullable QueryAllpagesPrfiltercascade getPrfiltercascade() {
		return this.prfiltercascade;
	}

	/** Filter protections based on protection level (must be used with apprtype= parameter). */
	public QueryAllpages prlevel(QueryAllpagesPrlevel prlevel) {
		this.prlevel = List.of(prlevel);
		return this;
	}

	/** Filter protections based on protection level (must be used with apprtype= parameter). */
	public QueryAllpages prlevel(QueryAllpagesPrlevel... prlevel) {
		this.prlevel = List.of(prlevel);
		return this;
	}

	/** Filter protections based on protection level (must be used with apprtype= parameter). */
	public @Nullable List<QueryAllpagesPrlevel> getPrlevel() {
		return this.prlevel;
	}

	/** Limit to protected pages only. */
	public QueryAllpages prtype(QueryAllpagesPrtype prtype) {
		this.prtype = List.of(prtype);
		return this;
	}

	/** Limit to protected pages only. */
	public QueryAllpages prtype(QueryAllpagesPrtype... prtype) {
		this.prtype = List.of(prtype);
		return this;
	}

	/** Limit to protected pages only. */
	public @Nullable List<QueryAllpagesPrtype> getPrtype() {
		return this.prtype;
	}

	/** The page title to stop enumerating at. */
	public QueryAllpages to(String to) {
		this.to = to;
		return this;
	}

	/** The page title to stop enumerating at. */
	public @Nullable String getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "apcontinue";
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
		var value = response.path("allpages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllpages(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("apdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_filterlanglinks = filterlanglinks;
			if (__value_filterlanglinks != null) {
				sb.append("apfilterlanglinks")
						.append("=")
						.append(__value_filterlanglinks.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				sb.append("apfilterredir").append("=").append(__value_filterredir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("apfrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("aplimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				sb.append("apmaxsize").append("=").append(__value_maxsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_minsize = minsize;
			if (__value_minsize != null) {
				sb.append("apminsize").append("=").append(__value_minsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("apnamespace")
						.append("=")
						.append(Integer.toString(__value_namespace.getId()));
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("apprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prexpiry = prexpiry;
			if (__value_prexpiry != null) {
				sb.append("apprexpiry").append("=").append(__value_prexpiry.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prfiltercascade = prfiltercascade;
			if (__value_prfiltercascade != null) {
				sb.append("apprfiltercascade")
						.append("=")
						.append(__value_prfiltercascade.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prlevel = prlevel;
			if (__value_prlevel != null) {
				sb.append("apprlevel")
						.append("=")
						.append(
								__value_prlevel.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prtype = prtype;
			if (__value_prtype != null) {
				sb.append("apprtype")
						.append("=")
						.append(
								__value_prtype.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("apto").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("apdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_filterlanglinks = filterlanglinks;
			if (__value_filterlanglinks != null) {
				ctx.addParameter("apfilterlanglinks", __value_filterlanglinks.getJsonValue());
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				ctx.addParameter("apfilterredir", __value_filterredir.getJsonValue());
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("apfrom", __value_from);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("aplimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("aplimit", "max");
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				ctx.addParameter("apmaxsize", __value_maxsize.toString());
			}
		}
		{
			var __value_minsize = minsize;
			if (__value_minsize != null) {
				ctx.addParameter("apminsize", __value_minsize.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("apnamespace", Integer.toString(__value_namespace.getId()));
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("apprefix", __value_prefix);
			}
		}
		{
			var __value_prexpiry = prexpiry;
			if (__value_prexpiry != null) {
				ctx.addParameter("apprexpiry", __value_prexpiry.getJsonValue());
			}
		}
		{
			var __value_prfiltercascade = prfiltercascade;
			if (__value_prfiltercascade != null) {
				ctx.addParameter("apprfiltercascade", __value_prfiltercascade.getJsonValue());
			}
		}
		{
			var __value_prlevel = prlevel;
			if (__value_prlevel != null) {
				__value_prlevel.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("apprlevel", __supported);
				});
				ctx.addParameter(
						"apprlevel",
						__value_prlevel.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prtype = prtype;
			if (__value_prtype != null) {
				ctx.addParameter(
						"apprtype",
						__value_prtype.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("apto", __value_to);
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
			c.accept(QueryAllpages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllpages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

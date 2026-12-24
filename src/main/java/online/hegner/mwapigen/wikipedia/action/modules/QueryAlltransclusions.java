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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAlltransclusionsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAlltransclusionsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all transclusions (pages embedded using &#123;&#123;x&#125;&#125;), including non-existing.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Alltransclusions">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Alltransclusions</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllLinks.php">includes/Api/ApiQueryAllLinks.php</a>
 */
public class QueryAlltransclusions
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryAlltransclusions create() {
		return new QueryAlltransclusions();
	}

	private QueryAlltransclusions() {}

	private @Nullable QueryAlltransclusionsDir dir;
	private @Nullable String from;
	private @Nullable Integer limit;
	private @Nullable NS namespace;
	private @Nullable String prefix;
	private @Nullable List<QueryAlltransclusionsProp> prop;
	private @Nullable String to;
	private @Nullable Boolean unique;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryAlltransclusions dir(QueryAlltransclusionsDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryAlltransclusionsDir getDir() {
		return this.dir;
	}

	/** The title of the transclusion to start enumerating from. */
	public QueryAlltransclusions from(String from) {
		this.from = from;
		return this;
	}

	/** The title of the transclusion to start enumerating from. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/** How many total items to return. */
	public QueryAlltransclusions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total items to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** The namespace to enumerate. */
	public QueryAlltransclusions namespace(NS namespace) {
		this.namespace = namespace;
		return this;
	}

	/** The namespace to enumerate. */
	public @Nullable NS getNamespace() {
		return this.namespace;
	}

	/** Search for all transcluded titles that begin with this value. */
	public QueryAlltransclusions prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all transcluded titles that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which pieces of information to include: */
	public QueryAlltransclusions prop(QueryAlltransclusionsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryAlltransclusions prop(QueryAlltransclusionsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryAlltransclusionsProp> getProp() {
		return this.prop;
	}

	/** The title of the transclusion to stop enumerating at. */
	public QueryAlltransclusions to(String to) {
		this.to = to;
		return this;
	}

	/** The title of the transclusion to stop enumerating at. */
	public @Nullable String getTo() {
		return this.to;
	}

	/**
	 * Only show distinct transcluded titles. Cannot be used with atprop=ids. When used as a
	 * generator, yields target pages instead of source pages.
	 */
	public QueryAlltransclusions unique(Boolean unique) {
		this.unique = unique;
		return this;
	}

	/**
	 * Only show distinct transcluded titles. Cannot be used with atprop=ids. When used as a
	 * generator, yields target pages instead of source pages.
	 */
	public @Nullable Boolean getUnique() {
		return this.unique;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "atcontinue";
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
		var value = response.path("alltransclusions");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAlltransclusions(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("atdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("atfrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("atlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("atnamespace")
						.append("=")
						.append(Integer.toString(__value_namespace.getId()));
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("atprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("atprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("atto").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_unique = unique;
			if (__value_unique != null) {
				sb.append("atunique").append("=").append(__value_unique.toString());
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
				ctx.addParameter("atdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("atfrom", __value_from);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("atlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("atlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("atnamespace", Integer.toString(__value_namespace.getId()));
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("atprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"atprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("atto", __value_to);
			}
		}
		{
			var __value_unique = unique;
			if (__value_unique != null) {
				ctx.addParameter("atunique", __value_unique.toString());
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
			c.accept(QueryAlltransclusions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAlltransclusions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

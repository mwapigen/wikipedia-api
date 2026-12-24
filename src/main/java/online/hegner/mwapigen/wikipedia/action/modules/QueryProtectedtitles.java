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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProtectedtitlesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProtectedtitlesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all titles protected from creation.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Protectedtitles">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Protectedtitles</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryProtectedTitles.php">includes/Api/ApiQueryProtectedTitles.php</a>
 */
public class QueryProtectedtitles
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryProtectedtitles create() {
		return new QueryProtectedtitles();
	}

	private QueryProtectedtitles() {}

	private @Nullable QueryProtectedtitlesDir dir;
	private @Nullable Instant end;
	private @Nullable List<String> level;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryProtectedtitlesProp> prop;
	private @Nullable Instant start;
	private @Nullable Integer limitOverride;

	public QueryProtectedtitles dir(QueryProtectedtitlesDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryProtectedtitlesDir getDir() {
		return this.dir;
	}

	/** Stop listing at this protection timestamp. */
	public QueryProtectedtitles end(Instant end) {
		this.end = end;
		return this;
	}

	/** Stop listing at this protection timestamp. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Only list titles with these protection levels. */
	public QueryProtectedtitles level(String level) {
		this.level = List.of(level);
		return this;
	}

	/** Only list titles with these protection levels. */
	public QueryProtectedtitles level(String... level) {
		this.level = List.of(level);
		return this;
	}

	/** Only list titles with these protection levels. */
	public @Nullable List<String> getLevel() {
		return this.level;
	}

	/** How many total pages to return. */
	public QueryProtectedtitles limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only list titles in these namespaces. */
	public QueryProtectedtitles namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list titles in these namespaces. */
	public QueryProtectedtitles namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list titles in these namespaces. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Which properties to get: */
	public QueryProtectedtitles prop(QueryProtectedtitlesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryProtectedtitles prop(QueryProtectedtitlesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryProtectedtitlesProp> getProp() {
		return this.prop;
	}

	/** Start listing at this protection timestamp. */
	public QueryProtectedtitles start(Instant start) {
		this.start = start;
		return this;
	}

	/** Start listing at this protection timestamp. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "ptcontinue";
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
		var value = response.path("protectedtitles");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryProtectedtitles(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("ptdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("ptend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_level = level;
			if (__value_level != null) {
				sb.append("ptlevel")
						.append("=")
						.append(
								__value_level.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("ptlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("ptnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("ptprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("ptstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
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
				ctx.addParameter("ptdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"ptend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_level = level;
			if (__value_level != null) {
				ctx.addParameter(
						"ptlevel",
						__value_level.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("ptlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("ptlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"ptnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"ptprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"ptstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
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
			c.accept(QueryProtectedtitles.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryProtectedtitles.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbuselogDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbuselogProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Show events that were caught by one of the edit filters. */
public class QueryAbuselog implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryAbuselog create() {
		return new QueryAbuselog();
	}

	private QueryAbuselog() {}

	private @Nullable QueryAbuselogDir dir;
	private @Nullable Instant end;
	private @Nullable List<String> filter;
	private @Nullable Integer limit;
	private @Nullable Long logid;
	private @Nullable List<QueryAbuselogProp> prop;
	private @Nullable Instant start;
	private @Nullable String title;
	private @Nullable String user;
	private @Nullable String wiki;
	private @Nullable Integer limitOverride;

	public QueryAbuselog dir(QueryAbuselogDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryAbuselogDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop enumerating at. */
	public QueryAbuselog end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop enumerating at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/**
	 * Show only entries that were caught by the given filter IDs. Separate with pipes, prefix with
	 * "afl" for global filters.
	 */
	public QueryAbuselog filter(String filter) {
		this.filter = List.of(filter);
		return this;
	}

	/**
	 * Show only entries that were caught by the given filter IDs. Separate with pipes, prefix with
	 * "afl" for global filters.
	 */
	public QueryAbuselog filter(String... filter) {
		this.filter = List.of(filter);
		return this;
	}

	/**
	 * Show only entries that were caught by the given filter IDs. Separate with pipes, prefix with
	 * "afl" for global filters.
	 */
	public @Nullable List<String> getFilter() {
		return this.filter;
	}

	/** The maximum amount of entries to list. */
	public QueryAbuselog limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum amount of entries to list. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Show an entry with the given log ID. */
	public QueryAbuselog logid(Long logid) {
		this.logid = logid;
		return this;
	}

	/** Show an entry with the given log ID. */
	public @Nullable Long getLogid() {
		return this.logid;
	}

	/** Which properties to get. */
	public QueryAbuselog prop(QueryAbuselogProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public QueryAbuselog prop(QueryAbuselogProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public @Nullable List<QueryAbuselogProp> getProp() {
		return this.prop;
	}

	/** The timestamp to start enumerating from. */
	public QueryAbuselog start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Show only entries occurring on a given page. */
	public QueryAbuselog title(String title) {
		this.title = title;
		return this;
	}

	/** Show only entries occurring on a given page. */
	public @Nullable String getTitle() {
		return this.title;
	}

	/** Show only entries done by a given user or IP address. */
	public QueryAbuselog user(String user) {
		this.user = user;
		return this;
	}

	/** Show only entries done by a given user or IP address. */
	public @Nullable String getUser() {
		return this.user;
	}

	/** Wiki to show hits from. */
	public QueryAbuselog wiki(String wiki) {
		this.wiki = wiki;
		return this;
	}

	/** Wiki to show hits from. */
	public @Nullable String getWiki() {
		return this.wiki;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "aflcontinue";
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
		var value = response.path("abuselog");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAbuselog(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("afldir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("aflend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("aflfilter")
						.append("=")
						.append(
								__value_filter.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("afllimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_logid = logid;
			if (__value_logid != null) {
				sb.append("afllogid").append("=").append(__value_logid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("aflprop")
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
				sb.append("aflstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("afltitle").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("afluser").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		{
			var __value_wiki = wiki;
			if (__value_wiki != null) {
				sb.append("aflwiki").append("=").append(__value_wiki);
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
				ctx.addParameter("afldir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"aflend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter(
						"aflfilter",
						__value_filter.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("afllimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("afllimit", "max");
		}
		{
			var __value_logid = logid;
			if (__value_logid != null) {
				ctx.addParameter("afllogid", __value_logid.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("aflprop", __supported);
				});
				ctx.addParameter(
						"aflprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"aflstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("afltitle", __value_title);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("afluser", __value_user);
			}
		}
		{
			var __value_wiki = wiki;
			if (__value_wiki != null) {
				ctx.checkSupported("aflwiki", Site.META);
				ctx.addParameter("aflwiki", __value_wiki);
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
			c.accept(QueryAbuselog.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAbuselog.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

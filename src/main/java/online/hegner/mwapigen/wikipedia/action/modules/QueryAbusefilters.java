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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbusefiltersDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbusefiltersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbusefiltersShow;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Show details of the edit filters. */
public class QueryAbusefilters implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryAbusefilters create() {
		return new QueryAbusefilters();
	}

	private QueryAbusefilters() {}

	private @Nullable QueryAbusefiltersDir dir;
	private @Nullable Long endid;
	private @Nullable Integer limit;
	private @Nullable List<QueryAbusefiltersProp> prop;
	private @Nullable List<QueryAbusefiltersShow> show;
	private @Nullable Long startid;

	public QueryAbusefilters dir(QueryAbusefiltersDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryAbusefiltersDir getDir() {
		return this.dir;
	}

	/** The filter ID to stop enumerating at. */
	public QueryAbusefilters endid(Long endid) {
		this.endid = endid;
		return this;
	}

	/** The filter ID to stop enumerating at. */
	public @Nullable Long getEndid() {
		return this.endid;
	}

	/** The maximum number of filters to list. */
	public QueryAbusefilters limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of filters to list. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which pieces of information to include: */
	public QueryAbusefilters prop(QueryAbusefiltersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryAbusefilters prop(QueryAbusefiltersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryAbusefiltersProp> getProp() {
		return this.prop;
	}

	/** Show only filters which meet these criteria. */
	public QueryAbusefilters show(QueryAbusefiltersShow show) {
		this.show = List.of(show);
		return this;
	}

	/** Show only filters which meet these criteria. */
	public QueryAbusefilters show(QueryAbusefiltersShow... show) {
		this.show = List.of(show);
		return this;
	}

	/** Show only filters which meet these criteria. */
	public @Nullable List<QueryAbusefiltersShow> getShow() {
		return this.show;
	}

	/** The filter ID to start enumerating from. */
	public QueryAbusefilters startid(Long startid) {
		this.startid = startid;
		return this;
	}

	/** The filter ID to start enumerating from. */
	public @Nullable Long getStartid() {
		return this.startid;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("abusefilters");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAbusefilters(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("abfdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_endid = endid;
			if (__value_endid != null) {
				sb.append("abfendid").append("=").append(__value_endid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("abflimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("abfprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				sb.append("abfshow")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_startid = startid;
			if (__value_startid != null) {
				sb.append("abfstartid").append("=").append(__value_startid.toString());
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
				ctx.addParameter("abfdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_endid = endid;
			if (__value_endid != null) {
				ctx.addParameter("abfendid", __value_endid.toString());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("abflimit", __value_limit.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"abfprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				ctx.addParameter(
						"abfshow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_startid = startid;
			if (__value_startid != null) {
				ctx.addParameter("abfstartid", __value_startid.toString());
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
			c.accept(QueryAbusefilters.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAbusefilters.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

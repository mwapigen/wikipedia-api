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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUnreviewedpagesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUnreviewedpagesFilterredir;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/** Zählt die Seiten auf, die nicht nach einer bestimmten Qualitätsstufe geprüft wurden. */
public class QueryUnreviewedpages
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryUnreviewedpages create() {
		return new QueryUnreviewedpages();
	}

	private QueryUnreviewedpages() {}

	private @Nullable QueryUnreviewedpagesDir dir;
	private @Nullable String end;
	private @Nullable Long filterlevel;
	private @Nullable QueryUnreviewedpagesFilterredir filterredir;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable String start;

	/** Sortierrichtung. */
	public QueryUnreviewedpages dir(QueryUnreviewedpagesDir dir) {
		this.dir = dir;
		return this;
	}

	/** Sortierrichtung. */
	public @Nullable QueryUnreviewedpagesDir getDir() {
		return this.dir;
	}

	/** Liste bei diesem Seitentitel beenden. */
	public QueryUnreviewedpages end(String end) {
		this.end = end;
		return this;
	}

	/** Liste bei diesem Seitentitel beenden. */
	public @Nullable String getEnd() {
		return this.end;
	}

	/** Wie nach Qualität gefiltert werden soll (0=geprüft, 1=Qualität). */
	public QueryUnreviewedpages filterlevel(Long filterlevel) {
		this.filterlevel = filterlevel;
		return this;
	}

	/** Wie nach Qualität gefiltert werden soll (0=geprüft, 1=Qualität). */
	public @Nullable Long getFilterlevel() {
		return this.filterlevel;
	}

	/** Wie nach Weiterleitungen gefiltert werden soll. */
	public QueryUnreviewedpages filterredir(QueryUnreviewedpagesFilterredir filterredir) {
		this.filterredir = filterredir;
		return this;
	}

	/** Wie nach Weiterleitungen gefiltert werden soll. */
	public @Nullable QueryUnreviewedpagesFilterredir getFilterredir() {
		return this.filterredir;
	}

	/** Welche Gesamtanzahl an Seiten zurückgegeben werden soll. */
	public QueryUnreviewedpages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Welche Gesamtanzahl an Seiten zurückgegeben werden soll. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Die aufzulistenden Namensräume. */
	public QueryUnreviewedpages namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Die aufzulistenden Namensräume. */
	public QueryUnreviewedpages namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Die aufzulistenden Namensräume. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Liste bei diesem Seitentitel beginnen. */
	public QueryUnreviewedpages start(String start) {
		this.start = start;
		return this;
	}

	/** Liste bei diesem Seitentitel beginnen. */
	public @Nullable String getStart() {
		return this.start;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.DE);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("unreviewedpages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryUnreviewedpages(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("urdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("urend").append("=").append(__value_end);
				sb.append(", ");
			}
		}
		{
			var __value_filterlevel = filterlevel;
			if (__value_filterlevel != null) {
				sb.append("urfilterlevel").append("=").append(__value_filterlevel.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				sb.append("urfilterredir").append("=").append(__value_filterredir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("urlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("urnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("urstart").append("=").append(__value_start);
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
				ctx.addParameter("urdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter("urend", __value_end);
			}
		}
		{
			var __value_filterlevel = filterlevel;
			if (__value_filterlevel != null) {
				ctx.addParameter("urfilterlevel", __value_filterlevel.toString());
			}
		}
		{
			var __value_filterredir = filterredir;
			if (__value_filterredir != null) {
				ctx.addParameter("urfilterredir", __value_filterredir.getJsonValue());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("urlimit", __value_limit.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"urnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter("urstart", __value_start);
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
			c.accept(QueryUnreviewedpages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryUnreviewedpages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

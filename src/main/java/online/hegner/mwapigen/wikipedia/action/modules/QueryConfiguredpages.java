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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryConfiguredpagesAutoreview;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryConfiguredpages_default;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryConfiguredpagesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/** Zählt alle Seiten auf, die benutzerdefinierte Sichtungskonfigurationen haben. */
public class QueryConfiguredpages
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryConfiguredpages create() {
		return new QueryConfiguredpages();
	}

	private QueryConfiguredpages() {}

	private @Nullable QueryConfiguredpagesAutoreview autoreview;
	private @Nullable QueryConfiguredpages_default _default;
	private @Nullable QueryConfiguredpagesDir dir;
	private @Nullable Long end;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable Long start;

	/** Überprüfung/automatische Überprüfung der Beschränkungsstufe. */
	public QueryConfiguredpages autoreview(QueryConfiguredpagesAutoreview autoreview) {
		this.autoreview = autoreview;
		return this;
	}

	/** Überprüfung/automatische Überprüfung der Beschränkungsstufe. */
	public @Nullable QueryConfiguredpagesAutoreview getAutoreview() {
		return this.autoreview;
	}

	/** Die Standard-Seitenansicht-Version. */
	public QueryConfiguredpages _default(QueryConfiguredpages_default _default) {
		this._default = _default;
		return this;
	}

	/** Die Standard-Seitenansicht-Version. */
	public @Nullable QueryConfiguredpages_default get_default() {
		return this._default;
	}

	public QueryConfiguredpages dir(QueryConfiguredpagesDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryConfiguredpagesDir getDir() {
		return this.dir;
	}

	/** Auflistung bei dieser Seitenkennung beenden. */
	public QueryConfiguredpages end(Long end) {
		this.end = end;
		return this;
	}

	/** Auflistung bei dieser Seitenkennung beenden. */
	public @Nullable Long getEnd() {
		return this.end;
	}

	/** Welche Gesamtanzahl an Seiten zurückgegeben werden soll. */
	public QueryConfiguredpages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Welche Gesamtanzahl an Seiten zurückgegeben werden soll. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Die aufzuzählenden Namensräume. */
	public QueryConfiguredpages namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Die aufzuzählenden Namensräume. */
	public QueryConfiguredpages namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Die aufzuzählenden Namensräume. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Auflistung bei dieser Seitenkennung beginnen. */
	public QueryConfiguredpages start(Long start) {
		this.start = start;
		return this;
	}

	/** Auflistung bei dieser Seitenkennung beginnen. */
	public @Nullable Long getStart() {
		return this.start;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.DE);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("configuredpages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryConfiguredpages(");
		{
			var __value_autoreview = autoreview;
			if (__value_autoreview != null) {
				sb.append("cpautoreview").append("=").append(__value_autoreview.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value__default = _default;
			if (__value__default != null) {
				sb.append("cpdefault").append("=").append(__value__default.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("cpdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("cpend").append("=").append(__value_end.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("cplimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("cpnamespace")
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
				sb.append("cpstart").append("=").append(__value_start.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_autoreview = autoreview;
			if (__value_autoreview != null) {
				ctx.addParameter("cpautoreview", __value_autoreview.getJsonValue());
			}
		}
		{
			var __value__default = _default;
			if (__value__default != null) {
				ctx.addParameter("cpdefault", __value__default.getJsonValue());
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("cpdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter("cpend", __value_end.toString());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("cplimit", __value_limit.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"cpnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter("cpstart", __value_start.toString());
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
			c.accept(QueryConfiguredpages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryConfiguredpages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

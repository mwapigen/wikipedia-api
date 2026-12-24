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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryVideoinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Extends imageinfo to include video source (derivatives) information
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Videoinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Videoinfo</a>
 */
public class QueryVideoinfo implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryVideoinfo create() {
		return new QueryVideoinfo();
	}

	private QueryVideoinfo() {}

	private @Nullable String badfilecontexttitle;
	private @Nullable Instant end;
	private @Nullable List<String> extmetadatafilter;
	private @Nullable String extmetadatalanguage;
	private @Nullable Boolean extmetadatamultilang;
	private @Nullable Integer limit;
	private @Nullable Boolean localonly;
	private @Nullable String metadataversion;
	private @Nullable List<QueryVideoinfoProp> prop;
	private @Nullable Instant start;
	private @Nullable Long urlheight;
	private @Nullable String urlparam;
	private @Nullable Long urlwidth;
	private @Nullable Integer limitOverride;

	public QueryVideoinfo badfilecontexttitle(String badfilecontexttitle) {
		this.badfilecontexttitle = badfilecontexttitle;
		return this;
	}

	public @Nullable String getBadfilecontexttitle() {
		return this.badfilecontexttitle;
	}

	public QueryVideoinfo end(Instant end) {
		this.end = end;
		return this;
	}

	public @Nullable Instant getEnd() {
		return this.end;
	}

	public QueryVideoinfo extmetadatafilter(String extmetadatafilter) {
		this.extmetadatafilter = List.of(extmetadatafilter);
		return this;
	}

	public QueryVideoinfo extmetadatafilter(String... extmetadatafilter) {
		this.extmetadatafilter = List.of(extmetadatafilter);
		return this;
	}

	public @Nullable List<String> getExtmetadatafilter() {
		return this.extmetadatafilter;
	}

	public QueryVideoinfo extmetadatalanguage(String extmetadatalanguage) {
		this.extmetadatalanguage = extmetadatalanguage;
		return this;
	}

	public @Nullable String getExtmetadatalanguage() {
		return this.extmetadatalanguage;
	}

	public QueryVideoinfo extmetadatamultilang(Boolean extmetadatamultilang) {
		this.extmetadatamultilang = extmetadatamultilang;
		return this;
	}

	public @Nullable Boolean getExtmetadatamultilang() {
		return this.extmetadatamultilang;
	}

	public QueryVideoinfo limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	public @Nullable Integer getLimit() {
		return this.limit;
	}

	public QueryVideoinfo localonly(Boolean localonly) {
		this.localonly = localonly;
		return this;
	}

	public @Nullable Boolean getLocalonly() {
		return this.localonly;
	}

	public QueryVideoinfo metadataversion(String metadataversion) {
		this.metadataversion = metadataversion;
		return this;
	}

	public @Nullable String getMetadataversion() {
		return this.metadataversion;
	}

	public QueryVideoinfo prop(QueryVideoinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryVideoinfo prop(QueryVideoinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryVideoinfoProp> getProp() {
		return this.prop;
	}

	public QueryVideoinfo start(Instant start) {
		this.start = start;
		return this;
	}

	public @Nullable Instant getStart() {
		return this.start;
	}

	public QueryVideoinfo urlheight(Long urlheight) {
		this.urlheight = urlheight;
		return this;
	}

	public @Nullable Long getUrlheight() {
		return this.urlheight;
	}

	public QueryVideoinfo urlparam(String urlparam) {
		this.urlparam = urlparam;
		return this;
	}

	public @Nullable String getUrlparam() {
		return this.urlparam;
	}

	public QueryVideoinfo urlwidth(Long urlwidth) {
		this.urlwidth = urlwidth;
		return this;
	}

	public @Nullable Long getUrlwidth() {
		return this.urlwidth;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "vicontinue";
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
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("videoinfo");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryVideoinfo(");
		{
			var __value_badfilecontexttitle = badfilecontexttitle;
			if (__value_badfilecontexttitle != null) {
				sb.append("vibadfilecontexttitle").append("=").append(__value_badfilecontexttitle);
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("viend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_extmetadatafilter = extmetadatafilter;
			if (__value_extmetadatafilter != null) {
				sb.append("viextmetadatafilter")
						.append("=")
						.append(
								__value_extmetadatafilter.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_extmetadatalanguage = extmetadatalanguage;
			if (__value_extmetadatalanguage != null) {
				sb.append("viextmetadatalanguage").append("=").append(__value_extmetadatalanguage);
				sb.append(", ");
			}
		}
		{
			var __value_extmetadatamultilang = extmetadatamultilang;
			if (__value_extmetadatamultilang != null) {
				sb.append("viextmetadatamultilang")
						.append("=")
						.append(__value_extmetadatamultilang.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("vilimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_localonly = localonly;
			if (__value_localonly != null) {
				sb.append("vilocalonly").append("=").append(__value_localonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_metadataversion = metadataversion;
			if (__value_metadataversion != null) {
				sb.append("vimetadataversion").append("=").append(__value_metadataversion);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("viprop")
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
				sb.append("vistart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_urlheight = urlheight;
			if (__value_urlheight != null) {
				sb.append("viurlheight").append("=").append(__value_urlheight.toString());
				sb.append(", ");
			}
		}
		{
			var __value_urlparam = urlparam;
			if (__value_urlparam != null) {
				sb.append("viurlparam").append("=").append(__value_urlparam);
				sb.append(", ");
			}
		}
		{
			var __value_urlwidth = urlwidth;
			if (__value_urlwidth != null) {
				sb.append("viurlwidth").append("=").append(__value_urlwidth.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_badfilecontexttitle = badfilecontexttitle;
			if (__value_badfilecontexttitle != null) {
				ctx.addParameter("vibadfilecontexttitle", __value_badfilecontexttitle);
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"viend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_extmetadatafilter = extmetadatafilter;
			if (__value_extmetadatafilter != null) {
				ctx.addParameter(
						"viextmetadatafilter",
						__value_extmetadatafilter.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_extmetadatalanguage = extmetadatalanguage;
			if (__value_extmetadatalanguage != null) {
				ctx.addParameter("viextmetadatalanguage", __value_extmetadatalanguage);
			}
		}
		{
			var __value_extmetadatamultilang = extmetadatamultilang;
			if (__value_extmetadatamultilang != null) {
				ctx.addParameter("viextmetadatamultilang", __value_extmetadatamultilang.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("vilimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("vilimit", "max");
		}
		{
			var __value_localonly = localonly;
			if (__value_localonly != null) {
				ctx.addParameter("vilocalonly", __value_localonly.toString());
			}
		}
		{
			var __value_metadataversion = metadataversion;
			if (__value_metadataversion != null) {
				ctx.addParameter("vimetadataversion", __value_metadataversion);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"viprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"vistart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_urlheight = urlheight;
			if (__value_urlheight != null) {
				ctx.addParameter("viurlheight", __value_urlheight.toString());
			}
		}
		{
			var __value_urlparam = urlparam;
			if (__value_urlparam != null) {
				ctx.addParameter("viurlparam", __value_urlparam);
			}
		}
		{
			var __value_urlwidth = urlwidth;
			if (__value_urlwidth != null) {
				ctx.addParameter("viurlwidth", __value_urlwidth.toString());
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
			c.accept(QueryVideoinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryVideoinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

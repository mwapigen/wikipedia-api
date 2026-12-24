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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryImageinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns file information and upload history.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Imageinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Imageinfo</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryImageInfo.php">includes/Api/ApiQueryImageInfo.php</a>
 */
public class QueryImageinfo implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryImageinfo create() {
		return new QueryImageinfo();
	}

	private QueryImageinfo() {}

	private @Nullable String badfilecontexttitle;
	private @Nullable Instant end;
	private @Nullable List<String> extmetadatafilter;
	private @Nullable String extmetadatalanguage;
	private @Nullable Boolean extmetadatamultilang;
	private @Nullable Integer limit;
	private @Nullable Boolean localonly;
	private @Nullable String metadataversion;
	private @Nullable List<QueryImageinfoProp> prop;
	private @Nullable Instant start;
	private @Nullable Long urlheight;
	private @Nullable String urlparam;
	private @Nullable Long urlwidth;
	private @Nullable Integer limitOverride;

	/**
	 * If <kbd>$2prop=badfile</kbd> is set, this is the page title used when evaluating the
	 * [[MediaWiki:Bad image list]]
	 */
	public QueryImageinfo badfilecontexttitle(String badfilecontexttitle) {
		this.badfilecontexttitle = badfilecontexttitle;
		return this;
	}

	/**
	 * If <kbd>$2prop=badfile</kbd> is set, this is the page title used when evaluating the
	 * [[MediaWiki:Bad image list]]
	 */
	public @Nullable String getBadfilecontexttitle() {
		return this.badfilecontexttitle;
	}

	/** Timestamp to stop listing at. */
	public QueryImageinfo end(Instant end) {
		this.end = end;
		return this;
	}

	/** Timestamp to stop listing at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** If specified and non-empty, only these keys will be returned for iiprop=extmetadata. */
	public QueryImageinfo extmetadatafilter(String extmetadatafilter) {
		this.extmetadatafilter = List.of(extmetadatafilter);
		return this;
	}

	/** If specified and non-empty, only these keys will be returned for iiprop=extmetadata. */
	public QueryImageinfo extmetadatafilter(String... extmetadatafilter) {
		this.extmetadatafilter = List.of(extmetadatafilter);
		return this;
	}

	/** If specified and non-empty, only these keys will be returned for iiprop=extmetadata. */
	public @Nullable List<String> getExtmetadatafilter() {
		return this.extmetadatafilter;
	}

	/**
	 * What language to fetch extmetadata in. This affects both which translation to fetch, if
	 * multiple are available, as well as how things like numbers and various values are formatted.
	 */
	public QueryImageinfo extmetadatalanguage(String extmetadatalanguage) {
		this.extmetadatalanguage = extmetadatalanguage;
		return this;
	}

	/**
	 * What language to fetch extmetadata in. This affects both which translation to fetch, if
	 * multiple are available, as well as how things like numbers and various values are formatted.
	 */
	public @Nullable String getExtmetadatalanguage() {
		return this.extmetadatalanguage;
	}

	/** If translations for extmetadata property are available, fetch all of them. */
	public QueryImageinfo extmetadatamultilang(Boolean extmetadatamultilang) {
		this.extmetadatamultilang = extmetadatamultilang;
		return this;
	}

	/** If translations for extmetadata property are available, fetch all of them. */
	public @Nullable Boolean getExtmetadatamultilang() {
		return this.extmetadatamultilang;
	}

	/** How many file revisions to return per file. */
	public QueryImageinfo limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many file revisions to return per file. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Look only for files in the local repository. */
	public QueryImageinfo localonly(Boolean localonly) {
		this.localonly = localonly;
		return this;
	}

	/** Look only for files in the local repository. */
	public @Nullable Boolean getLocalonly() {
		return this.localonly;
	}

	/**
	 * Version of metadata to use. If <kbd>latest</kbd> is specified, use latest version. Defaults
	 * to <kbd>1</kbd> for backwards compatibility.
	 */
	public QueryImageinfo metadataversion(String metadataversion) {
		this.metadataversion = metadataversion;
		return this;
	}

	/**
	 * Version of metadata to use. If <kbd>latest</kbd> is specified, use latest version. Defaults
	 * to <kbd>1</kbd> for backwards compatibility.
	 */
	public @Nullable String getMetadataversion() {
		return this.metadataversion;
	}

	/** Which file information to get: */
	public QueryImageinfo prop(QueryImageinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which file information to get: */
	public QueryImageinfo prop(QueryImageinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which file information to get: */
	public @Nullable List<QueryImageinfoProp> getProp() {
		return this.prop;
	}

	/** Timestamp to start listing from. */
	public QueryImageinfo start(Instant start) {
		this.start = start;
		return this;
	}

	/** Timestamp to start listing from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Similar to iiurlwidth. */
	public QueryImageinfo urlheight(Long urlheight) {
		this.urlheight = urlheight;
		return this;
	}

	/** Similar to iiurlwidth. */
	public @Nullable Long getUrlheight() {
		return this.urlheight;
	}

	/**
	 * A handler specific parameter string. For example, PDFs might use <kbd>page15-100px</kbd>.
	 * <var>iiurlwidth</var> must be used and be consistent with <var>iiurlparam</var>.
	 */
	public QueryImageinfo urlparam(String urlparam) {
		this.urlparam = urlparam;
		return this;
	}

	/**
	 * A handler specific parameter string. For example, PDFs might use <kbd>page15-100px</kbd>.
	 * <var>iiurlwidth</var> must be used and be consistent with <var>iiurlparam</var>.
	 */
	public @Nullable String getUrlparam() {
		return this.urlparam;
	}

	/**
	 * If $2prop=url is set, a URL to an image scaled to this width will be returned. For
	 * performance reasons if this option is used, no more than ii scaled images will be returned.
	 */
	public QueryImageinfo urlwidth(Long urlwidth) {
		this.urlwidth = urlwidth;
		return this;
	}

	/**
	 * If $2prop=url is set, a URL to an image scaled to this width will be returned. For
	 * performance reasons if this option is used, no more than ii scaled images will be returned.
	 */
	public @Nullable Long getUrlwidth() {
		return this.urlwidth;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "iicontinue";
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
			var value = page.path("imageinfo");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryImageinfo(");
		{
			var __value_badfilecontexttitle = badfilecontexttitle;
			if (__value_badfilecontexttitle != null) {
				sb.append("iibadfilecontexttitle").append("=").append(__value_badfilecontexttitle);
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("iiend")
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
				sb.append("iiextmetadatafilter")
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
				sb.append("iiextmetadatalanguage").append("=").append(__value_extmetadatalanguage);
				sb.append(", ");
			}
		}
		{
			var __value_extmetadatamultilang = extmetadatamultilang;
			if (__value_extmetadatamultilang != null) {
				sb.append("iiextmetadatamultilang")
						.append("=")
						.append(__value_extmetadatamultilang.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("iilimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_localonly = localonly;
			if (__value_localonly != null) {
				sb.append("iilocalonly").append("=").append(__value_localonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_metadataversion = metadataversion;
			if (__value_metadataversion != null) {
				sb.append("iimetadataversion").append("=").append(__value_metadataversion);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("iiprop")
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
				sb.append("iistart")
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
				sb.append("iiurlheight").append("=").append(__value_urlheight.toString());
				sb.append(", ");
			}
		}
		{
			var __value_urlparam = urlparam;
			if (__value_urlparam != null) {
				sb.append("iiurlparam").append("=").append(__value_urlparam);
				sb.append(", ");
			}
		}
		{
			var __value_urlwidth = urlwidth;
			if (__value_urlwidth != null) {
				sb.append("iiurlwidth").append("=").append(__value_urlwidth.toString());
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
				ctx.addParameter("iibadfilecontexttitle", __value_badfilecontexttitle);
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"iiend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_extmetadatafilter = extmetadatafilter;
			if (__value_extmetadatafilter != null) {
				ctx.addParameter(
						"iiextmetadatafilter",
						__value_extmetadatafilter.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_extmetadatalanguage = extmetadatalanguage;
			if (__value_extmetadatalanguage != null) {
				ctx.addParameter("iiextmetadatalanguage", __value_extmetadatalanguage);
			}
		}
		{
			var __value_extmetadatamultilang = extmetadatamultilang;
			if (__value_extmetadatamultilang != null) {
				ctx.addParameter("iiextmetadatamultilang", __value_extmetadatamultilang.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("iilimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("iilimit", "max");
		}
		{
			var __value_localonly = localonly;
			if (__value_localonly != null) {
				ctx.addParameter("iilocalonly", __value_localonly.toString());
			}
		}
		{
			var __value_metadataversion = metadataversion;
			if (__value_metadataversion != null) {
				ctx.addParameter("iimetadataversion", __value_metadataversion);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"iiprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"iistart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_urlheight = urlheight;
			if (__value_urlheight != null) {
				ctx.addParameter("iiurlheight", __value_urlheight.toString());
			}
		}
		{
			var __value_urlparam = urlparam;
			if (__value_urlparam != null) {
				ctx.addParameter("iiurlparam", __value_urlparam);
			}
		}
		{
			var __value_urlwidth = urlwidth;
			if (__value_urlwidth != null) {
				ctx.addParameter("iiurlwidth", __value_urlwidth.toString());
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
			c.accept(QueryImageinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryImageinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

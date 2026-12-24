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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryStashimageinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns file information for stashed files.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Stashimageinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Stashimageinfo</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryStashImageInfo.php">includes/Api/ApiQueryStashImageInfo.php</a>
 */
public class QueryStashimageinfo implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryStashimageinfo create() {
		return new QueryStashimageinfo();
	}

	private QueryStashimageinfo() {}

	private @Nullable List<String> filekey;
	private @Nullable List<QueryStashimageinfoProp> prop;
	private @Nullable Long urlheight;
	private @Nullable String urlparam;
	private @Nullable Long urlwidth;

	/** Key that identifies a previous upload that was stashed temporarily. */
	public QueryStashimageinfo filekey(String filekey) {
		this.filekey = List.of(filekey);
		return this;
	}

	/** Key that identifies a previous upload that was stashed temporarily. */
	public QueryStashimageinfo filekey(String... filekey) {
		this.filekey = List.of(filekey);
		return this;
	}

	/** Key that identifies a previous upload that was stashed temporarily. */
	public @Nullable List<String> getFilekey() {
		return this.filekey;
	}

	public QueryStashimageinfo prop(QueryStashimageinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryStashimageinfo prop(QueryStashimageinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryStashimageinfoProp> getProp() {
		return this.prop;
	}

	public QueryStashimageinfo urlheight(Long urlheight) {
		this.urlheight = urlheight;
		return this;
	}

	public @Nullable Long getUrlheight() {
		return this.urlheight;
	}

	public QueryStashimageinfo urlparam(String urlparam) {
		this.urlparam = urlparam;
		return this;
	}

	public @Nullable String getUrlparam() {
		return this.urlparam;
	}

	public QueryStashimageinfo urlwidth(Long urlwidth) {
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
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("stashimageinfo");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryStashimageinfo(");
		{
			var __value_filekey = filekey;
			if (__value_filekey != null) {
				sb.append("siifilekey")
						.append("=")
						.append(
								__value_filekey.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("siiprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_urlheight = urlheight;
			if (__value_urlheight != null) {
				sb.append("siiurlheight").append("=").append(__value_urlheight.toString());
				sb.append(", ");
			}
		}
		{
			var __value_urlparam = urlparam;
			if (__value_urlparam != null) {
				sb.append("siiurlparam").append("=").append(__value_urlparam);
				sb.append(", ");
			}
		}
		{
			var __value_urlwidth = urlwidth;
			if (__value_urlwidth != null) {
				sb.append("siiurlwidth").append("=").append(__value_urlwidth.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_filekey = filekey;
			if (__value_filekey != null) {
				ctx.addParameter(
						"siifilekey",
						__value_filekey.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"siiprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_urlheight = urlheight;
			if (__value_urlheight != null) {
				ctx.addParameter("siiurlheight", __value_urlheight.toString());
			}
		}
		{
			var __value_urlparam = urlparam;
			if (__value_urlparam != null) {
				ctx.addParameter("siiurlparam", __value_urlparam);
			}
		}
		{
			var __value_urlwidth = urlwidth;
			if (__value_urlwidth != null) {
				ctx.addParameter("siiurlwidth", __value_urlwidth.toString());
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
			c.accept(QueryStashimageinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryStashimageinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPageimagesLicense;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryPageimagesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns information about images on the page, such as thumbnail and presence of photos.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageImages#API">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:PageImages#API</a>
 */
public class QueryPageimages implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryPageimages create() {
		return new QueryPageimages();
	}

	private QueryPageimages() {}

	private @Nullable String langcode;
	private @Nullable QueryPageimagesLicense license;
	private @Nullable Integer limit;
	private @Nullable List<QueryPageimagesProp> prop;
	private @Nullable Long thumbsize;
	private @Nullable Integer limitOverride;

	/**
	 * Code for the language the image is going to be rendered in if multiple languages are
	 * supported
	 */
	public QueryPageimages langcode(String langcode) {
		this.langcode = langcode;
		return this;
	}

	/**
	 * Code for the language the image is going to be rendered in if multiple languages are
	 * supported
	 */
	public @Nullable String getLangcode() {
		return this.langcode;
	}

	/** Limit page images to a certain license type: */
	public QueryPageimages license(QueryPageimagesLicense license) {
		this.license = license;
		return this;
	}

	/** Limit page images to a certain license type: */
	public @Nullable QueryPageimagesLicense getLicense() {
		return this.license;
	}

	/** Properties of how many pages to return. */
	public QueryPageimages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Properties of how many pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which information to return: */
	public QueryPageimages prop(QueryPageimagesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which information to return: */
	public QueryPageimages prop(QueryPageimagesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which information to return: */
	public @Nullable List<QueryPageimagesProp> getProp() {
		return this.prop;
	}

	/** Maximum width in pixels of thumbnail images. */
	public QueryPageimages thumbsize(Long thumbsize) {
		this.thumbsize = thumbsize;
		return this;
	}

	/** Maximum width in pixels of thumbnail images. */
	public @Nullable Long getThumbsize() {
		return this.thumbsize;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "picontinue";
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
			var value = page.path("pageimages");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryPageimages(");
		{
			var __value_langcode = langcode;
			if (__value_langcode != null) {
				sb.append("pilangcode").append("=").append(__value_langcode);
				sb.append(", ");
			}
		}
		{
			var __value_license = license;
			if (__value_license != null) {
				sb.append("pilicense").append("=").append(__value_license.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("pilimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("piprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_thumbsize = thumbsize;
			if (__value_thumbsize != null) {
				sb.append("pithumbsize").append("=").append(__value_thumbsize.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_langcode = langcode;
			if (__value_langcode != null) {
				ctx.addParameter("pilangcode", __value_langcode);
			}
		}
		{
			var __value_license = license;
			if (__value_license != null) {
				ctx.addParameter("pilicense", __value_license.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("pilimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("pilimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"piprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_thumbsize = thumbsize;
			if (__value_thumbsize != null) {
				ctx.addParameter("pithumbsize", __value_thumbsize.toString());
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
			c.accept(QueryPageimages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryPageimages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

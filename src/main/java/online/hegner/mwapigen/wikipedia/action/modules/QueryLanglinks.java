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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLanglinksDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLanglinksProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns all interlanguage links from the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Langlinks">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Langlinks</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryLangLinks.php">includes/Api/ApiQueryLangLinks.php</a>
 */
public class QueryLanglinks implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryLanglinks create() {
		return new QueryLanglinks();
	}

	private QueryLanglinks() {}

	private @Nullable QueryLanglinksDir dir;
	private @Nullable String inlanguagecode;
	private @Nullable String lang;
	private @Nullable Integer limit;
	private @Nullable List<QueryLanglinksProp> prop;
	private @Nullable String title;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryLanglinks dir(QueryLanglinksDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryLanglinksDir getDir() {
		return this.dir;
	}

	/** Language code for localised language names. */
	public QueryLanglinks inlanguagecode(String inlanguagecode) {
		this.inlanguagecode = inlanguagecode;
		return this;
	}

	/** Language code for localised language names. */
	public @Nullable String getInlanguagecode() {
		return this.inlanguagecode;
	}

	/** Only return language links with this language code. */
	public QueryLanglinks lang(String lang) {
		this.lang = lang;
		return this;
	}

	/** Only return language links with this language code. */
	public @Nullable String getLang() {
		return this.lang;
	}

	/** How many langlinks to return. */
	public QueryLanglinks limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many langlinks to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which additional properties to get for each interlanguage link: */
	public QueryLanglinks prop(QueryLanglinksProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get for each interlanguage link: */
	public QueryLanglinks prop(QueryLanglinksProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get for each interlanguage link: */
	public @Nullable List<QueryLanglinksProp> getProp() {
		return this.prop;
	}

	/** Link to search for. Must be used with <var>lllang</var>. */
	public QueryLanglinks title(String title) {
		this.title = title;
		return this;
	}

	/** Link to search for. Must be used with <var>lllang</var>. */
	public @Nullable String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "llcontinue";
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
			var value = page.path("langlinks");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryLanglinks(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("lldir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_inlanguagecode = inlanguagecode;
			if (__value_inlanguagecode != null) {
				sb.append("llinlanguagecode").append("=").append(__value_inlanguagecode);
				sb.append(", ");
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				sb.append("lllang").append("=").append(__value_lang);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("lllimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("llprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("lltitle").append("=").append(__value_title);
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
				ctx.addParameter("lldir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_inlanguagecode = inlanguagecode;
			if (__value_inlanguagecode != null) {
				ctx.addParameter("llinlanguagecode", __value_inlanguagecode);
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				ctx.addParameter("lllang", __value_lang);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("lllimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("lllimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"llprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("lltitle", __value_title);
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
			c.accept(QueryLanglinks.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryLanglinks.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

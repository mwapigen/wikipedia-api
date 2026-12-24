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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryIwlinksDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryIwlinksProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns all interwiki links from the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Iwlinks">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Iwlinks</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryIWLinks.php">includes/Api/ApiQueryIWLinks.php</a>
 */
public class QueryIwlinks implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryIwlinks create() {
		return new QueryIwlinks();
	}

	private QueryIwlinks() {}

	private @Nullable QueryIwlinksDir dir;
	private @Nullable Integer limit;
	private @Nullable String prefix;
	private @Nullable List<QueryIwlinksProp> prop;
	private @Nullable String title;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryIwlinks dir(QueryIwlinksDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryIwlinksDir getDir() {
		return this.dir;
	}

	/** How many interwiki links to return. */
	public QueryIwlinks limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many interwiki links to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only return interwiki links with this prefix. */
	public QueryIwlinks prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Only return interwiki links with this prefix. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which additional properties to get for each interwiki link: */
	public QueryIwlinks prop(QueryIwlinksProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get for each interwiki link: */
	public QueryIwlinks prop(QueryIwlinksProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get for each interwiki link: */
	public @Nullable List<QueryIwlinksProp> getProp() {
		return this.prop;
	}

	/** Interwiki link to search for. Must be used with <var>iwprefix</var>. */
	public QueryIwlinks title(String title) {
		this.title = title;
		return this;
	}

	/** Interwiki link to search for. Must be used with <var>iwprefix</var>. */
	public @Nullable String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "iwcontinue";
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
			var value = page.path("iwlinks");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryIwlinks(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("iwdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("iwlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("iwprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("iwprop")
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
				sb.append("iwtitle").append("=").append(__value_title);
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
				ctx.addParameter("iwdir", __value_dir.getJsonValue());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("iwlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("iwlimit", "max");
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("iwprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"iwprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("iwtitle", __value_title);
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
			c.accept(QueryIwlinks.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryIwlinks.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

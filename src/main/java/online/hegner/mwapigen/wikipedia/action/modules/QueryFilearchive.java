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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryFilearchiveDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryFilearchiveProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Enumerate all deleted files sequentially.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Filearchive">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Filearchive</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryFilearchive.php">includes/Api/ApiQueryFilearchive.php</a>
 */
public class QueryFilearchive implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryFilearchive create() {
		return new QueryFilearchive();
	}

	private QueryFilearchive() {}

	private @Nullable QueryFilearchiveDir dir;
	private @Nullable String from;
	private @Nullable Integer limit;
	private @Nullable String prefix;
	private @Nullable List<QueryFilearchiveProp> prop;
	private @Nullable String sha1;
	private @Nullable String sha1base36;
	private @Nullable String to;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryFilearchive dir(QueryFilearchiveDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryFilearchiveDir getDir() {
		return this.dir;
	}

	/** The image title to start enumerating from. */
	public QueryFilearchive from(String from) {
		this.from = from;
		return this;
	}

	/** The image title to start enumerating from. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/** How many images to return in total. */
	public QueryFilearchive limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many images to return in total. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Search for all image titles that begin with this value. */
	public QueryFilearchive prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all image titles that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which image information to get: */
	public QueryFilearchive prop(QueryFilearchiveProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which image information to get: */
	public QueryFilearchive prop(QueryFilearchiveProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which image information to get: */
	public @Nullable List<QueryFilearchiveProp> getProp() {
		return this.prop;
	}

	/** SHA1 hash of image. Overrides fasha1base36. */
	public QueryFilearchive sha1(String sha1) {
		this.sha1 = sha1;
		return this;
	}

	/** SHA1 hash of image. Overrides fasha1base36. */
	public @Nullable String getSha1() {
		return this.sha1;
	}

	/** SHA1 hash of image in base 36 (used in MediaWiki). */
	public QueryFilearchive sha1base36(String sha1base36) {
		this.sha1base36 = sha1base36;
		return this;
	}

	/** SHA1 hash of image in base 36 (used in MediaWiki). */
	public @Nullable String getSha1base36() {
		return this.sha1base36;
	}

	/** The image title to stop enumerating at. */
	public QueryFilearchive to(String to) {
		this.to = to;
		return this;
	}

	/** The image title to stop enumerating at. */
	public @Nullable String getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "facontinue";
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
		var value = response.path("filearchive");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryFilearchive(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("fadir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("fafrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("falimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("faprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("faprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_sha1 = sha1;
			if (__value_sha1 != null) {
				sb.append("fasha1").append("=").append(__value_sha1);
				sb.append(", ");
			}
		}
		{
			var __value_sha1base36 = sha1base36;
			if (__value_sha1base36 != null) {
				sb.append("fasha1base36").append("=").append(__value_sha1base36);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("fato").append("=").append(__value_to);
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
				ctx.addParameter("fadir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("fafrom", __value_from);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("falimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("falimit", "max");
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("faprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"faprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sha1 = sha1;
			if (__value_sha1 != null) {
				ctx.addParameter("fasha1", __value_sha1);
			}
		}
		{
			var __value_sha1base36 = sha1base36;
			if (__value_sha1base36 != null) {
				ctx.addParameter("fasha1base36", __value_sha1base36);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("fato", __value_to);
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
			c.accept(QueryFilearchive.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryFilearchive.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllimagesDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllimagesFilterbots;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllimagesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllimagesSort;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Enumerate all images sequentially.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allimages">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allimages</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllImages.php">includes/Api/ApiQueryAllImages.php</a>
 */
public class QueryAllimages
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryAllimages create() {
		return new QueryAllimages();
	}

	private QueryAllimages() {}

	private @Nullable QueryAllimagesDir dir;
	private @Nullable Instant end;
	private @Nullable QueryAllimagesFilterbots filterbots;
	private @Nullable String from;
	private @Nullable Integer limit;
	private @Nullable Long maxsize;
	private @Nullable List<String> mime;
	private @Nullable Long minsize;
	private @Nullable String prefix;
	private @Nullable List<QueryAllimagesProp> prop;
	private @Nullable String sha1;
	private @Nullable String sha1base36;
	private @Nullable QueryAllimagesSort sort;
	private @Nullable Instant start;
	private @Nullable String to;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	/** The direction in which to list. */
	public QueryAllimages dir(QueryAllimagesDir dir) {
		this.dir = dir;
		return this;
	}

	/** The direction in which to list. */
	public @Nullable QueryAllimagesDir getDir() {
		return this.dir;
	}

	/** The timestamp to end enumerating. Can only be used with aisort=timestamp. */
	public QueryAllimages end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to end enumerating. Can only be used with aisort=timestamp. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/**
	 * How to filter files uploaded by bots. Can only be used with aisort=timestamp. Cannot be used
	 * together with aiuser.
	 */
	public QueryAllimages filterbots(QueryAllimagesFilterbots filterbots) {
		this.filterbots = filterbots;
		return this;
	}

	/**
	 * How to filter files uploaded by bots. Can only be used with aisort=timestamp. Cannot be used
	 * together with aiuser.
	 */
	public @Nullable QueryAllimagesFilterbots getFilterbots() {
		return this.filterbots;
	}

	/** The image title to start enumerating from. Can only be used with aisort=name. */
	public QueryAllimages from(String from) {
		this.from = from;
		return this;
	}

	/** The image title to start enumerating from. Can only be used with aisort=name. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/** How many images in total to return. */
	public QueryAllimages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many images in total to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Limit to images with at most this many bytes. */
	public QueryAllimages maxsize(Long maxsize) {
		this.maxsize = maxsize;
		return this;
	}

	/** Limit to images with at most this many bytes. */
	public @Nullable Long getMaxsize() {
		return this.maxsize;
	}

	/** What MIME types to search for, e.g. <kbd>image/jpeg</kbd>. */
	public QueryAllimages mime(String mime) {
		this.mime = List.of(mime);
		return this;
	}

	/** What MIME types to search for, e.g. <kbd>image/jpeg</kbd>. */
	public QueryAllimages mime(String... mime) {
		this.mime = List.of(mime);
		return this;
	}

	/** What MIME types to search for, e.g. <kbd>image/jpeg</kbd>. */
	public @Nullable List<String> getMime() {
		return this.mime;
	}

	/** Limit to images with at least this many bytes. */
	public QueryAllimages minsize(Long minsize) {
		this.minsize = minsize;
		return this;
	}

	/** Limit to images with at least this many bytes. */
	public @Nullable Long getMinsize() {
		return this.minsize;
	}

	/**
	 * Search for all image titles that begin with this value. Can only be used with aisort=name.
	 */
	public QueryAllimages prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/**
	 * Search for all image titles that begin with this value. Can only be used with aisort=name.
	 */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	public QueryAllimages prop(QueryAllimagesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryAllimages prop(QueryAllimagesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryAllimagesProp> getProp() {
		return this.prop;
	}

	/** SHA1 hash of image. Overrides aisha1base36. */
	public QueryAllimages sha1(String sha1) {
		this.sha1 = sha1;
		return this;
	}

	/** SHA1 hash of image. Overrides aisha1base36. */
	public @Nullable String getSha1() {
		return this.sha1;
	}

	/** SHA1 hash of image in base 36 (used in MediaWiki). */
	public QueryAllimages sha1base36(String sha1base36) {
		this.sha1base36 = sha1base36;
		return this;
	}

	/** SHA1 hash of image in base 36 (used in MediaWiki). */
	public @Nullable String getSha1base36() {
		return this.sha1base36;
	}

	/** Property to sort by. */
	public QueryAllimages sort(QueryAllimagesSort sort) {
		this.sort = sort;
		return this;
	}

	/** Property to sort by. */
	public @Nullable QueryAllimagesSort getSort() {
		return this.sort;
	}

	/** The timestamp to start enumerating from. Can only be used with aisort=timestamp. */
	public QueryAllimages start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. Can only be used with aisort=timestamp. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** The image title to stop enumerating at. Can only be used with aisort=name. */
	public QueryAllimages to(String to) {
		this.to = to;
		return this;
	}

	/** The image title to stop enumerating at. Can only be used with aisort=name. */
	public @Nullable String getTo() {
		return this.to;
	}

	/**
	 * Only return files where the last version was uploaded by this user. Can only be used with
	 * aisort=timestamp. Cannot be used together with aifilterbots.
	 */
	public QueryAllimages user(String user) {
		this.user = user;
		return this;
	}

	/**
	 * Only return files where the last version was uploaded by this user. Can only be used with
	 * aisort=timestamp. Cannot be used together with aifilterbots.
	 */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "aicontinue";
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
		var value = response.path("allimages");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllimages(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("aidir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("aiend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filterbots = filterbots;
			if (__value_filterbots != null) {
				sb.append("aifilterbots").append("=").append(__value_filterbots.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("aifrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("ailimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				sb.append("aimaxsize").append("=").append(__value_maxsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_mime = mime;
			if (__value_mime != null) {
				sb.append("aimime")
						.append("=")
						.append(__value_mime.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_minsize = minsize;
			if (__value_minsize != null) {
				sb.append("aiminsize").append("=").append(__value_minsize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("aiprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("aiprop")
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
				sb.append("aisha1").append("=").append(__value_sha1);
				sb.append(", ");
			}
		}
		{
			var __value_sha1base36 = sha1base36;
			if (__value_sha1base36 != null) {
				sb.append("aisha1base36").append("=").append(__value_sha1base36);
				sb.append(", ");
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				sb.append("aisort").append("=").append(__value_sort.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("aistart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("aito").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("aiuser").append("=").append(__value_user);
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
				ctx.addParameter("aidir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"aiend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_filterbots = filterbots;
			if (__value_filterbots != null) {
				ctx.addParameter("aifilterbots", __value_filterbots.getJsonValue());
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("aifrom", __value_from);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("ailimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("ailimit", "max");
		}
		{
			var __value_maxsize = maxsize;
			if (__value_maxsize != null) {
				ctx.addParameter("aimaxsize", __value_maxsize.toString());
			}
		}
		{
			var __value_mime = mime;
			if (__value_mime != null) {
				ctx.addParameter(
						"aimime",
						__value_mime.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_minsize = minsize;
			if (__value_minsize != null) {
				ctx.addParameter("aiminsize", __value_minsize.toString());
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("aiprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"aiprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sha1 = sha1;
			if (__value_sha1 != null) {
				ctx.addParameter("aisha1", __value_sha1);
			}
		}
		{
			var __value_sha1base36 = sha1base36;
			if (__value_sha1base36 != null) {
				ctx.addParameter("aisha1base36", __value_sha1base36);
			}
		}
		{
			var __value_sort = sort;
			if (__value_sort != null) {
				ctx.addParameter("aisort", __value_sort.getJsonValue());
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"aistart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("aito", __value_to);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("aiuser", __value_user);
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
			c.accept(QueryAllimages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllimages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

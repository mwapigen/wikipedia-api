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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryBlocksDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryBlocksProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryBlocksShow;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * List all blocked users and IP addresses.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Blocks">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Blocks</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryBlocks.php">includes/Api/ApiQueryBlocks.php</a>
 */
public class QueryBlocks implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryBlocks create() {
		return new QueryBlocks();
	}

	private QueryBlocks() {}

	private @Nullable QueryBlocksDir dir;
	private @Nullable Instant end;
	private @Nullable List<Long> ids;
	private @Nullable String ip;
	private @Nullable Integer limit;
	private @Nullable List<QueryBlocksProp> prop;
	private @Nullable List<QueryBlocksShow> show;
	private @Nullable Instant start;
	private @Nullable List<String> users;
	private @Nullable Integer limitOverride;

	public QueryBlocks dir(QueryBlocksDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryBlocksDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop enumerating at. */
	public QueryBlocks end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop enumerating at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** List of block IDs to list (optional). */
	public QueryBlocks ids(Long ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** List of block IDs to list (optional). */
	public QueryBlocks ids(Long... ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** List of block IDs to list (optional). */
	public @Nullable List<Long> getIds() {
		return this.ids;
	}

	/**
	 * Get all blocks applying to this IP address or CIDR range, including range blocks. Cannot be
	 * used together with <var>$3users</var>. CIDR ranges broader than IPv4/bk or IPv6/$2 are not
	 * accepted.
	 */
	public QueryBlocks ip(String ip) {
		this.ip = ip;
		return this;
	}

	/**
	 * Get all blocks applying to this IP address or CIDR range, including range blocks. Cannot be
	 * used together with <var>$3users</var>. CIDR ranges broader than IPv4/bk or IPv6/$2 are not
	 * accepted.
	 */
	public @Nullable String getIp() {
		return this.ip;
	}

	/** The maximum number of blocks to list. */
	public QueryBlocks limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of blocks to list. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which properties to get: */
	public QueryBlocks prop(QueryBlocksProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryBlocks prop(QueryBlocksProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryBlocksProp> getProp() {
		return this.prop;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only indefinite blocks on IP
	 * addresses, set <kbd>bkshow=ip|!temp</kbd>.
	 */
	public QueryBlocks show(QueryBlocksShow show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only indefinite blocks on IP
	 * addresses, set <kbd>bkshow=ip|!temp</kbd>.
	 */
	public QueryBlocks show(QueryBlocksShow... show) {
		this.show = List.of(show);
		return this;
	}

	/**
	 * Show only items that meet these criteria. For example, to see only indefinite blocks on IP
	 * addresses, set <kbd>bkshow=ip|!temp</kbd>.
	 */
	public @Nullable List<QueryBlocksShow> getShow() {
		return this.show;
	}

	/** The timestamp to start enumerating from. */
	public QueryBlocks start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** List of users to search for (optional). */
	public QueryBlocks users(String users) {
		this.users = List.of(users);
		return this;
	}

	/** List of users to search for (optional). */
	public QueryBlocks users(String... users) {
		this.users = List.of(users);
		return this;
	}

	/** List of users to search for (optional). */
	public @Nullable List<String> getUsers() {
		return this.users;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "bkcontinue";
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
		var value = response.path("blocks");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryBlocks(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("bkdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("bkend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				sb.append("bkids")
						.append("=")
						.append(
								__value_ids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_ip = ip;
			if (__value_ip != null) {
				sb.append("bkip").append("=").append(__value_ip);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("bklimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("bkprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				sb.append("bkshow")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("bkstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_users = users;
			if (__value_users != null) {
				sb.append("bkusers")
						.append("=")
						.append(
								__value_users.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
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
				ctx.addParameter("bkdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"bkend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"bkids",
						__value_ids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_ip = ip;
			if (__value_ip != null) {
				ctx.addParameter("bkip", __value_ip);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("bklimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("bklimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"bkprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				ctx.addParameter(
						"bkshow",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"bkstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_users = users;
			if (__value_users != null) {
				ctx.addParameter(
						"bkusers",
						__value_users.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryBlocks.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryBlocks.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

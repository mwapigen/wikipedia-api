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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalblocksDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalblocksProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** List all globally blocked IP addresses and accounts. */
public class QueryGlobalblocks implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryGlobalblocks create() {
		return new QueryGlobalblocks();
	}

	private QueryGlobalblocks() {}

	private @Nullable QueryGlobalblocksDir dir;
	private @Nullable Instant end;
	private @Nullable List<Long> ids;
	private @Nullable String ip;
	private @Nullable Integer limit;
	private @Nullable List<QueryGlobalblocksProp> prop;
	private @Nullable Instant start;
	private @Nullable List<String> targets;

	public QueryGlobalblocks dir(QueryGlobalblocksDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryGlobalblocksDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop enumerating at. */
	public QueryGlobalblocks end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop enumerating at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Pipe-separated list of block IDs to list. */
	public QueryGlobalblocks ids(Long ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** Pipe-separated list of block IDs to list. */
	public QueryGlobalblocks ids(Long... ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** Pipe-separated list of block IDs to list. */
	public @Nullable List<Long> getIds() {
		return this.ids;
	}

	/**
	 * Get all blocks applying to this IP address or CIDR range, including range blocks. Cannot be
	 * used together with bgaddresses or bgtargets. CIDR ranges broader than /16 are not accepted.
	 */
	public QueryGlobalblocks ip(String ip) {
		this.ip = ip;
		return this;
	}

	/**
	 * Get all blocks applying to this IP address or CIDR range, including range blocks. Cannot be
	 * used together with bgaddresses or bgtargets. CIDR ranges broader than /16 are not accepted.
	 */
	public @Nullable String getIp() {
		return this.ip;
	}

	/** The maximum amount of blocks to list. */
	public QueryGlobalblocks limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum amount of blocks to list. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which properties to get. */
	public QueryGlobalblocks prop(QueryGlobalblocksProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public QueryGlobalblocks prop(QueryGlobalblocksProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public @Nullable List<QueryGlobalblocksProp> getProp() {
		return this.prop;
	}

	/** The timestamp to start enumerating from. */
	public QueryGlobalblocks start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/**
	 * Pipe-separated list of usernames, IP addresses, or IP ranges to search for. To search for IP
	 * blocks inside a given range, use bgip instead.
	 */
	public QueryGlobalblocks targets(String targets) {
		this.targets = List.of(targets);
		return this;
	}

	/**
	 * Pipe-separated list of usernames, IP addresses, or IP ranges to search for. To search for IP
	 * blocks inside a given range, use bgip instead.
	 */
	public QueryGlobalblocks targets(String... targets) {
		this.targets = List.of(targets);
		return this;
	}

	/**
	 * Pipe-separated list of usernames, IP addresses, or IP ranges to search for. To search for IP
	 * blocks inside a given range, use bgip instead.
	 */
	public @Nullable List<String> getTargets() {
		return this.targets;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("globalblocks");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobalblocks(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("bgdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("bgend")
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
				sb.append("bgids")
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
				sb.append("bgip").append("=").append(__value_ip);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("bglimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("bgprop")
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
				sb.append("bgstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_targets = targets;
			if (__value_targets != null) {
				sb.append("bgtargets")
						.append("=")
						.append(
								__value_targets.stream()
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
				ctx.addParameter("bgdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"bgend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"bgids",
						__value_ids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_ip = ip;
			if (__value_ip != null) {
				ctx.addParameter("bgip", __value_ip);
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("bglimit", __value_limit.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"bgprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"bgstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_targets = targets;
			if (__value_targets != null) {
				ctx.addParameter(
						"bgtargets",
						__value_targets.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryGlobalblocks.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobalblocks.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

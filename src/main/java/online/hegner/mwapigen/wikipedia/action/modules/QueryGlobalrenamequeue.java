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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalrenamequeueQueue;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalrenamequeueStatus;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalrenamequeueType;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** List requests in the global rename queue. */
public class QueryGlobalrenamequeue implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	/**
	 * @param queue Which queue to query: <kbd>open</kbd> for pending requests awaiting review, or
	 *	 <kbd>closed</kbd> for requests that have been approved or rejected.
	 */
	public static QueryGlobalrenamequeue create(@NonNull QueryGlobalrenamequeueQueue queue) {
		return new QueryGlobalrenamequeue(queue);
	}

	private QueryGlobalrenamequeue(@NonNull QueryGlobalrenamequeueQueue queue) {
		this.queue = queue;
	}

	private @Nullable Integer limit;
	private @Nullable String newname;
	private @Nullable String performer;
	private QueryGlobalrenamequeueQueue queue;
	private @Nullable QueryGlobalrenamequeueStatus status;
	private @Nullable QueryGlobalrenamequeueType type;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	/** How many requests to return. */
	public QueryGlobalrenamequeue limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many requests to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Filter by the requested new username. */
	public QueryGlobalrenamequeue newname(String newname) {
		this.newname = newname;
		return this;
	}

	/** Filter by the requested new username. */
	public @Nullable String getNewname() {
		return this.newname;
	}

	/** Filter by the name of the steward who processed the request. */
	public QueryGlobalrenamequeue performer(String performer) {
		this.performer = performer;
		return this;
	}

	/** Filter by the name of the steward who processed the request. */
	public @Nullable String getPerformer() {
		return this.performer;
	}

	/**
	 * Which queue to query: <kbd>open</kbd> for pending requests awaiting review, or
	 * <kbd>closed</kbd> for requests that have been approved or rejected.
	 */
	public QueryGlobalrenamequeueQueue getQueue() {
		return this.queue;
	}

	/**
	 * Filter closed requests by status. Only used when <var>grqqueue</var> is <kbd>closed</kbd>.
	 */
	public QueryGlobalrenamequeue status(QueryGlobalrenamequeueStatus status) {
		this.status = status;
		return this;
	}

	/**
	 * Filter closed requests by status. Only used when <var>grqqueue</var> is <kbd>closed</kbd>.
	 */
	public @Nullable QueryGlobalrenamequeueStatus getStatus() {
		return this.status;
	}

	/** Filter by request type. */
	public QueryGlobalrenamequeue type(QueryGlobalrenamequeueType type) {
		this.type = type;
		return this;
	}

	/** Filter by request type. */
	public @Nullable QueryGlobalrenamequeueType getType() {
		return this.type;
	}

	/** Filter by the name of the user who submitted the request. */
	public QueryGlobalrenamequeue user(String user) {
		this.user = user;
		return this;
	}

	/** Filter by the name of the user who submitted the request. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "grqcontinue";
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
		var value = response.path("globalrenamequeue");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobalrenamequeue(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("grqlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_newname = newname;
			if (__value_newname != null) {
				sb.append("grqnewname").append("=").append(__value_newname);
				sb.append(", ");
			}
		}
		{
			var __value_performer = performer;
			if (__value_performer != null) {
				sb.append("grqperformer").append("=").append(__value_performer);
				sb.append(", ");
			}
		}
		{
			var __value_queue = queue;
			if (__value_queue != null) {
				sb.append("grqqueue").append("=").append(__value_queue.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_status = status;
			if (__value_status != null) {
				sb.append("grqstatus").append("=").append(__value_status.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("grqtype").append("=").append(__value_type.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("grquser").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("grqlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("grqlimit", "max");
		}
		{
			var __value_newname = newname;
			if (__value_newname != null) {
				ctx.addParameter("grqnewname", __value_newname);
			}
		}
		{
			var __value_performer = performer;
			if (__value_performer != null) {
				ctx.addParameter("grqperformer", __value_performer);
			}
		}
		{
			var __value_queue = queue;
			if (__value_queue != null) {
				ctx.addParameter("grqqueue", __value_queue.getJsonValue());
			}
		}
		{
			var __value_status = status;
			if (__value_status != null) {
				ctx.addParameter("grqstatus", __value_status.getJsonValue());
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("grqtype", __value_type.getJsonValue());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("grquser", __value_user);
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
			c.accept(QueryGlobalrenamequeue.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobalrenamequeue.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

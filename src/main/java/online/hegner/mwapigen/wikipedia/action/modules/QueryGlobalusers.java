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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobalusersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Get information about a list of global users. */
public class QueryGlobalusers implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryGlobalusers create() {
		return new QueryGlobalusers();
	}

	private QueryGlobalusers() {}

	private @Nullable List<Long> centralids;
	private @Nullable Boolean localgroups;
	private @Nullable List<QueryGlobalusersProp> prop;
	private @Nullable List<String> users;

	/**
	 * A list of central user IDs to obtain information for. Cannot be used together with
	 * <var>gususers</var>.
	 */
	public QueryGlobalusers centralids(Long centralids) {
		this.centralids = List.of(centralids);
		return this;
	}

	/**
	 * A list of central user IDs to obtain information for. Cannot be used together with
	 * <var>gususers</var>.
	 */
	public QueryGlobalusers centralids(Long... centralids) {
		this.centralids = List.of(centralids);
		return this;
	}

	/**
	 * A list of central user IDs to obtain information for. Cannot be used together with
	 * <var>gususers</var>.
	 */
	public @Nullable List<Long> getCentralids() {
		return this.centralids;
	}

	/** When listing groups or rights, only include those that apply to the current wiki. */
	public QueryGlobalusers localgroups(Boolean localgroups) {
		this.localgroups = localgroups;
		return this;
	}

	/** When listing groups or rights, only include those that apply to the current wiki. */
	public @Nullable Boolean getLocalgroups() {
		return this.localgroups;
	}

	/** Which pieces of information to include: */
	public QueryGlobalusers prop(QueryGlobalusersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryGlobalusers prop(QueryGlobalusersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryGlobalusersProp> getProp() {
		return this.prop;
	}

	/**
	 * A list of global users to obtain information for. Cannot be used together with
	 * <var>guscentralids</var>.
	 */
	public QueryGlobalusers users(String users) {
		this.users = List.of(users);
		return this;
	}

	/**
	 * A list of global users to obtain information for. Cannot be used together with
	 * <var>guscentralids</var>.
	 */
	public QueryGlobalusers users(String... users) {
		this.users = List.of(users);
		return this;
	}

	/**
	 * A list of global users to obtain information for. Cannot be used together with
	 * <var>guscentralids</var>.
	 */
	public @Nullable List<String> getUsers() {
		return this.users;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("globalusers");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobalusers(");
		{
			var __value_centralids = centralids;
			if (__value_centralids != null) {
				sb.append("guscentralids")
						.append("=")
						.append(
								__value_centralids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_localgroups = localgroups;
			if (__value_localgroups != null) {
				sb.append("guslocalgroups").append("=").append(__value_localgroups.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("gusprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_users = users;
			if (__value_users != null) {
				sb.append("gususers")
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
			var __value_centralids = centralids;
			if (__value_centralids != null) {
				ctx.addParameter(
						"guscentralids",
						__value_centralids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_localgroups = localgroups;
			if (__value_localgroups != null) {
				ctx.addParameter("guslocalgroups", __value_localgroups.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"gusprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_users = users;
			if (__value_users != null) {
				ctx.addParameter(
						"gususers",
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
			c.accept(QueryGlobalusers.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobalusers.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

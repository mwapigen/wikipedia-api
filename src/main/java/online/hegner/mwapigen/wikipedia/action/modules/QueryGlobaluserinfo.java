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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGlobaluserinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/** Show information about a global user. */
public class QueryGlobaluserinfo implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryGlobaluserinfo create() {
		return new QueryGlobaluserinfo();
	}

	private QueryGlobaluserinfo() {}

	private @Nullable Long id;
	private @Nullable List<QueryGlobaluserinfoProp> prop;
	private @Nullable String user;

	/**
	 * Global user ID to get information about. If <var>guiuser</var> and <var>guiid</var> both are
	 * omitted, it defaults to the current user.
	 */
	public QueryGlobaluserinfo id(Long id) {
		this.id = id;
		return this;
	}

	/**
	 * Global user ID to get information about. If <var>guiuser</var> and <var>guiid</var> both are
	 * omitted, it defaults to the current user.
	 */
	public @Nullable Long getId() {
		return this.id;
	}

	/** Which properties to get: */
	public QueryGlobaluserinfo prop(QueryGlobaluserinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryGlobaluserinfo prop(QueryGlobaluserinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryGlobaluserinfoProp> getProp() {
		return this.prop;
	}

	/**
	 * User to get information about. If <var>guiuser</var> and <var>guiid</var> both are omitted,
	 * it defaults to the current user.
	 */
	public QueryGlobaluserinfo user(String user) {
		this.user = user;
		return this;
	}

	/**
	 * User to get information about. If <var>guiuser</var> and <var>guiid</var> both are omitted,
	 * it defaults to the current user.
	 */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("globaluserinfo");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryGlobaluserinfo(");
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("guiid").append("=").append(__value_id.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("guiprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("guiuser").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("guiid", __value_id.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"guiprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("guiuser", __value_user);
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
			c.accept(QueryGlobaluserinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryGlobaluserinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

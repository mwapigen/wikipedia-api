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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUsersProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Get information about a list of users.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Users">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Users</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryUsers.php">includes/Api/ApiQueryUsers.php</a>
 */
public class QueryUsers implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryUsers create() {
		return new QueryUsers();
	}

	private QueryUsers() {}

	private @Nullable String attachedwiki;
	private @Nullable List<QueryUsersProp> prop;
	private @Nullable List<Long> userids;
	private @Nullable List<String> users;

	/**
	 * With <kbd>usprop=centralids</kbd>, indicate whether the user is attached with the wiki
	 * identified by this ID.
	 */
	public QueryUsers attachedwiki(String attachedwiki) {
		this.attachedwiki = attachedwiki;
		return this;
	}

	/**
	 * With <kbd>usprop=centralids</kbd>, indicate whether the user is attached with the wiki
	 * identified by this ID.
	 */
	public @Nullable String getAttachedwiki() {
		return this.attachedwiki;
	}

	/** Which pieces of information to include: */
	public QueryUsers prop(QueryUsersProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryUsers prop(QueryUsersProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryUsersProp> getProp() {
		return this.prop;
	}

	/** A list of user IDs to obtain information for. */
	public QueryUsers userids(Long userids) {
		this.userids = List.of(userids);
		return this;
	}

	/** A list of user IDs to obtain information for. */
	public QueryUsers userids(Long... userids) {
		this.userids = List.of(userids);
		return this;
	}

	/** A list of user IDs to obtain information for. */
	public @Nullable List<Long> getUserids() {
		return this.userids;
	}

	/** A list of users to obtain information for. */
	public QueryUsers users(String users) {
		this.users = List.of(users);
		return this;
	}

	/** A list of users to obtain information for. */
	public QueryUsers users(String... users) {
		this.users = List.of(users);
		return this;
	}

	/** A list of users to obtain information for. */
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
		var value = response.path("users");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryUsers(");
		{
			var __value_attachedwiki = attachedwiki;
			if (__value_attachedwiki != null) {
				sb.append("usattachedwiki").append("=").append(__value_attachedwiki);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("usprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_userids = userids;
			if (__value_userids != null) {
				sb.append("ususerids")
						.append("=")
						.append(
								__value_userids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_users = users;
			if (__value_users != null) {
				sb.append("ususers")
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
			var __value_attachedwiki = attachedwiki;
			if (__value_attachedwiki != null) {
				ctx.addParameter("usattachedwiki", __value_attachedwiki);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"usprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_userids = userids;
			if (__value_userids != null) {
				ctx.addParameter(
						"ususerids",
						__value_userids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_users = users;
			if (__value_users != null) {
				ctx.addParameter(
						"ususers",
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
			c.accept(QueryUsers.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryUsers.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

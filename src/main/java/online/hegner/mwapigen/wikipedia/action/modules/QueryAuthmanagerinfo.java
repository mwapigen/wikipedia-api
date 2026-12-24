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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAuthmanagerinfoMessageformat;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAuthmanagerinfoRequestsfor;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Retrieve information about the current authentication status.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Authmanagerinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Authmanagerinfo</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAuthManagerInfo.php">includes/Api/ApiQueryAuthManagerInfo.php</a>
 */
public class QueryAuthmanagerinfo implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryAuthmanagerinfo create() {
		return new QueryAuthmanagerinfo();
	}

	private QueryAuthmanagerinfo() {}

	private @Nullable Boolean mergerequestfields;
	private @Nullable QueryAuthmanagerinfoMessageformat messageformat;
	private @Nullable String reauthenticate;
	private @Nullable QueryAuthmanagerinfoRequestsfor requestsfor;
	private @Nullable String securitysensitiveoperation;

	public QueryAuthmanagerinfo mergerequestfields(Boolean mergerequestfields) {
		this.mergerequestfields = mergerequestfields;
		return this;
	}

	public @Nullable Boolean getMergerequestfields() {
		return this.mergerequestfields;
	}

	public QueryAuthmanagerinfo messageformat(QueryAuthmanagerinfoMessageformat messageformat) {
		this.messageformat = messageformat;
		return this;
	}

	public @Nullable QueryAuthmanagerinfoMessageformat getMessageformat() {
		return this.messageformat;
	}

	/**
	 * Add requests needed to reauthenticate for a security-sensitive operation. Must be used with
	 * <kbd>amirequestsfor=login</kbd> and while in a logged-in session. The value of the parameter
	 * is the operation name, which can be found in the <samp>reauthenticate</samp> error returned
	 * when trying the operation that needs reauthentication.
	 */
	public QueryAuthmanagerinfo reauthenticate(String reauthenticate) {
		this.reauthenticate = reauthenticate;
		return this;
	}

	/**
	 * Add requests needed to reauthenticate for a security-sensitive operation. Must be used with
	 * <kbd>amirequestsfor=login</kbd> and while in a logged-in session. The value of the parameter
	 * is the operation name, which can be found in the <samp>reauthenticate</samp> error returned
	 * when trying the operation that needs reauthentication.
	 */
	public @Nullable String getReauthenticate() {
		return this.reauthenticate;
	}

	/**
	 * Fetch information about the authentication requests needed for the specified authentication
	 * action.
	 */
	public QueryAuthmanagerinfo requestsfor(QueryAuthmanagerinfoRequestsfor requestsfor) {
		this.requestsfor = requestsfor;
		return this;
	}

	/**
	 * Fetch information about the authentication requests needed for the specified authentication
	 * action.
	 */
	public @Nullable QueryAuthmanagerinfoRequestsfor getRequestsfor() {
		return this.requestsfor;
	}

	/**
	 * Test whether the user's current authentication status is sufficient for the specified
	 * security-sensitive operation.
	 */
	public QueryAuthmanagerinfo securitysensitiveoperation(String securitysensitiveoperation) {
		this.securitysensitiveoperation = securitysensitiveoperation;
		return this;
	}

	/**
	 * Test whether the user's current authentication status is sufficient for the specified
	 * security-sensitive operation.
	 */
	public @Nullable String getSecuritysensitiveoperation() {
		return this.securitysensitiveoperation;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("authmanagerinfo");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAuthmanagerinfo(");
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				sb.append("amimergerequestfields")
						.append("=")
						.append(__value_mergerequestfields.toString());
				sb.append(", ");
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				sb.append("amimessageformat")
						.append("=")
						.append(__value_messageformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_reauthenticate = reauthenticate;
			if (__value_reauthenticate != null) {
				sb.append("amireauthenticate").append("=").append(__value_reauthenticate);
				sb.append(", ");
			}
		}
		{
			var __value_requestsfor = requestsfor;
			if (__value_requestsfor != null) {
				sb.append("amirequestsfor").append("=").append(__value_requestsfor.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_securitysensitiveoperation = securitysensitiveoperation;
			if (__value_securitysensitiveoperation != null) {
				sb.append("amisecuritysensitiveoperation")
						.append("=")
						.append(__value_securitysensitiveoperation);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				ctx.addParameter("amimergerequestfields", __value_mergerequestfields.toString());
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				ctx.addParameter("amimessageformat", __value_messageformat.getJsonValue());
			}
		}
		{
			var __value_reauthenticate = reauthenticate;
			if (__value_reauthenticate != null) {
				ctx.addParameter("amireauthenticate", __value_reauthenticate);
			}
		}
		{
			var __value_requestsfor = requestsfor;
			if (__value_requestsfor != null) {
				ctx.addParameter("amirequestsfor", __value_requestsfor.getJsonValue());
			}
		}
		{
			var __value_securitysensitiveoperation = securitysensitiveoperation;
			if (__value_securitysensitiveoperation != null) {
				ctx.addParameter(
						"amisecuritysensitiveoperation", __value_securitysensitiveoperation);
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
			c.accept(QueryAuthmanagerinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAuthmanagerinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

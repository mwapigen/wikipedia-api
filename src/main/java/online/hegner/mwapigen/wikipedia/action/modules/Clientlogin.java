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
import online.hegner.mwapigen.wikipedia.action.parameters.ClientloginMessageformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Log in to the wiki using the interactive flow.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Login">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Login</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiClientLogin.php">includes/Api/ApiClientLogin.php</a>
 */
public class Clientlogin
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Clientlogin create() {
		return new Clientlogin();
	}

	private Clientlogin() {}

	private @Nullable Boolean mergerequestfields;
	private @Nullable ClientloginMessageformat messageformat;
	private @Nullable Boolean preservestate;
	private @Nullable String reauthenticate;
	private @Nullable List<String> requests;
	private @Nullable String returnurl;
	private @Nullable String token;

	public Clientlogin mergerequestfields(Boolean mergerequestfields) {
		this.mergerequestfields = mergerequestfields;
		return this;
	}

	public @Nullable Boolean getMergerequestfields() {
		return this.mergerequestfields;
	}

	public Clientlogin messageformat(ClientloginMessageformat messageformat) {
		this.messageformat = messageformat;
		return this;
	}

	public @Nullable ClientloginMessageformat getMessageformat() {
		return this.messageformat;
	}

	public Clientlogin preservestate(Boolean preservestate) {
		this.preservestate = preservestate;
		return this;
	}

	public @Nullable Boolean getPreservestate() {
		return this.preservestate;
	}

	/**
	 * Instead of logging in, reauthenticate for getting temporary access to a security-sensitive
	 * operation. This must be done when already logged in, using the fields suplied by
	 * <kbd>action=query&meta=authmanagerinfo</kbd> when called with the
	 * <var>amireauthenticate</var> parameter. The value of the parameter should be the same as that
	 * of <var>amireauthenticate</var>.
	 */
	public Clientlogin reauthenticate(String reauthenticate) {
		this.reauthenticate = reauthenticate;
		return this;
	}

	/**
	 * Instead of logging in, reauthenticate for getting temporary access to a security-sensitive
	 * operation. This must be done when already logged in, using the fields suplied by
	 * <kbd>action=query&meta=authmanagerinfo</kbd> when called with the
	 * <var>amireauthenticate</var> parameter. The value of the parameter should be the same as that
	 * of <var>amireauthenticate</var>.
	 */
	public @Nullable String getReauthenticate() {
		return this.reauthenticate;
	}

	public Clientlogin requests(String requests) {
		this.requests = List.of(requests);
		return this;
	}

	public Clientlogin requests(String... requests) {
		this.requests = List.of(requests);
		return this;
	}

	public @Nullable List<String> getRequests() {
		return this.requests;
	}

	public Clientlogin returnurl(String returnurl) {
		this.returnurl = returnurl;
		return this;
	}

	public @Nullable String getReturnurl() {
		return this.returnurl;
	}

	public Clientlogin token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Clientlogin(");
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				sb.append("loginmergerequestfields")
						.append("=")
						.append(__value_mergerequestfields.toString());
				sb.append(", ");
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				sb.append("loginmessageformat")
						.append("=")
						.append(__value_messageformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_preservestate = preservestate;
			if (__value_preservestate != null) {
				sb.append("loginpreservestate")
						.append("=")
						.append(__value_preservestate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_reauthenticate = reauthenticate;
			if (__value_reauthenticate != null) {
				sb.append("loginreauthenticate").append("=").append(__value_reauthenticate);
				sb.append(", ");
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				sb.append("loginrequests")
						.append("=")
						.append(
								__value_requests.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_returnurl = returnurl;
			if (__value_returnurl != null) {
				sb.append("loginreturnurl").append("=").append(__value_returnurl);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("logintoken").append("=").append(__value_token);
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
				ctx.addParameter("loginmergerequestfields", __value_mergerequestfields.toString());
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				ctx.addParameter("loginmessageformat", __value_messageformat.getJsonValue());
			}
		}
		{
			var __value_preservestate = preservestate;
			if (__value_preservestate != null) {
				ctx.addParameter("loginpreservestate", __value_preservestate.toString());
			}
		}
		{
			var __value_reauthenticate = reauthenticate;
			if (__value_reauthenticate != null) {
				ctx.addParameter("loginreauthenticate", __value_reauthenticate);
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				ctx.addParameter(
						"loginrequests",
						__value_requests.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_returnurl = returnurl;
			if (__value_returnurl != null) {
				ctx.addParameter("loginreturnurl", __value_returnurl);
			}
		}
		token = ctx.requestToken(QueryTokensType.LOGIN);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("logintoken", __value_token);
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
			c.accept(Clientlogin.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Clientlogin.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

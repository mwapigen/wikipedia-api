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
import online.hegner.mwapigen.wikipedia.action.parameters.CreateaccountMessageformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Create a new user account.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Account_creation">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Account_creation</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiAMCreateAccount.php">includes/Api/ApiAMCreateAccount.php</a>
 */
public class Createaccount
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Createaccount create() {
		return new Createaccount();
	}

	private Createaccount() {}

	private @Nullable Boolean mergerequestfields;
	private @Nullable CreateaccountMessageformat messageformat;
	private @Nullable Boolean preservestate;
	private @Nullable List<String> requests;
	private @Nullable String returnurl;
	private @Nullable String token;

	public Createaccount mergerequestfields(Boolean mergerequestfields) {
		this.mergerequestfields = mergerequestfields;
		return this;
	}

	public @Nullable Boolean getMergerequestfields() {
		return this.mergerequestfields;
	}

	public Createaccount messageformat(CreateaccountMessageformat messageformat) {
		this.messageformat = messageformat;
		return this;
	}

	public @Nullable CreateaccountMessageformat getMessageformat() {
		return this.messageformat;
	}

	/**
	 * If <kbd>[[Special:ApiHelp/query+authmanagerinfo|action=query&meta=authmanagerinfo]]</kbd>
	 * returned true for <samp>hasprimarypreservedstate</samp>, requests marked as
	 * <samp>primary-required</samp> should be omitted. If it returned a non-empty value for
	 * <samp>preservedusername</samp>, that username must be used for the <var>username</var>
	 * parameter.
	 */
	public Createaccount preservestate(Boolean preservestate) {
		this.preservestate = preservestate;
		return this;
	}

	/**
	 * If <kbd>[[Special:ApiHelp/query+authmanagerinfo|action=query&meta=authmanagerinfo]]</kbd>
	 * returned true for <samp>hasprimarypreservedstate</samp>, requests marked as
	 * <samp>primary-required</samp> should be omitted. If it returned a non-empty value for
	 * <samp>preservedusername</samp>, that username must be used for the <var>username</var>
	 * parameter.
	 */
	public @Nullable Boolean getPreservestate() {
		return this.preservestate;
	}

	public Createaccount requests(String requests) {
		this.requests = List.of(requests);
		return this;
	}

	public Createaccount requests(String... requests) {
		this.requests = List.of(requests);
		return this;
	}

	public @Nullable List<String> getRequests() {
		return this.requests;
	}

	public Createaccount returnurl(String returnurl) {
		this.returnurl = returnurl;
		return this;
	}

	public @Nullable String getReturnurl() {
		return this.returnurl;
	}

	public Createaccount token(String token) {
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
		var sb = new StringBuilder().append("Createaccount(");
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				sb.append("createmergerequestfields")
						.append("=")
						.append(__value_mergerequestfields.toString());
				sb.append(", ");
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				sb.append("createmessageformat")
						.append("=")
						.append(__value_messageformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_preservestate = preservestate;
			if (__value_preservestate != null) {
				sb.append("createpreservestate")
						.append("=")
						.append(__value_preservestate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				sb.append("createrequests")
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
				sb.append("createreturnurl").append("=").append(__value_returnurl);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("createtoken").append("=").append(__value_token);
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
				ctx.addParameter("createmergerequestfields", __value_mergerequestfields.toString());
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				ctx.addParameter("createmessageformat", __value_messageformat.getJsonValue());
			}
		}
		{
			var __value_preservestate = preservestate;
			if (__value_preservestate != null) {
				ctx.addParameter("createpreservestate", __value_preservestate.toString());
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				ctx.addParameter(
						"createrequests",
						__value_requests.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_returnurl = returnurl;
			if (__value_returnurl != null) {
				ctx.addParameter("createreturnurl", __value_returnurl);
			}
		}
		token = ctx.requestToken(QueryTokensType.CREATEACCOUNT);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("createtoken", __value_token);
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
			c.accept(Createaccount.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Createaccount.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.LinkaccountMessageformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Link an account from a third-party provider to the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Linkaccount">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Linkaccount</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiLinkAccount.php">includes/Api/ApiLinkAccount.php</a>
 */
public class Linkaccount
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Linkaccount create() {
		return new Linkaccount();
	}

	private Linkaccount() {}

	private @Nullable Boolean mergerequestfields;
	private @Nullable LinkaccountMessageformat messageformat;
	private @Nullable List<String> requests;
	private @Nullable String returnurl;
	private @Nullable String token;

	public Linkaccount mergerequestfields(Boolean mergerequestfields) {
		this.mergerequestfields = mergerequestfields;
		return this;
	}

	public @Nullable Boolean getMergerequestfields() {
		return this.mergerequestfields;
	}

	public Linkaccount messageformat(LinkaccountMessageformat messageformat) {
		this.messageformat = messageformat;
		return this;
	}

	public @Nullable LinkaccountMessageformat getMessageformat() {
		return this.messageformat;
	}

	public Linkaccount requests(String requests) {
		this.requests = List.of(requests);
		return this;
	}

	public Linkaccount requests(String... requests) {
		this.requests = List.of(requests);
		return this;
	}

	public @Nullable List<String> getRequests() {
		return this.requests;
	}

	public Linkaccount returnurl(String returnurl) {
		this.returnurl = returnurl;
		return this;
	}

	public @Nullable String getReturnurl() {
		return this.returnurl;
	}

	public Linkaccount token(String token) {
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
		var sb = new StringBuilder().append("Linkaccount(");
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				sb.append("linkmergerequestfields")
						.append("=")
						.append(__value_mergerequestfields.toString());
				sb.append(", ");
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				sb.append("linkmessageformat")
						.append("=")
						.append(__value_messageformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				sb.append("linkrequests")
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
				sb.append("linkreturnurl").append("=").append(__value_returnurl);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("linktoken").append("=").append(__value_token);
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
				ctx.addParameter("linkmergerequestfields", __value_mergerequestfields.toString());
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				ctx.addParameter("linkmessageformat", __value_messageformat.getJsonValue());
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				ctx.addParameter(
						"linkrequests",
						__value_requests.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_returnurl = returnurl;
			if (__value_returnurl != null) {
				ctx.addParameter("linkreturnurl", __value_returnurl);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("linktoken", __value_token);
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
			c.accept(Linkaccount.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Linkaccount.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

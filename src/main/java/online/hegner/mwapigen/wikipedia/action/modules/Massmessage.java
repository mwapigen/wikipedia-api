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
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Send a message to a list of pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:MassMessage/API">https://www.mediawiki.org/wiki/Extension:MassMessage/API</a>
 */
public class Massmessage
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param spamlist Page containing list of pages to leave a message on.
	 * @param subject Subject line of the message.
	 */
	public static Massmessage create(@NonNull String spamlist, @NonNull String subject) {
		return new Massmessage(spamlist, subject);
	}

	private Massmessage(@NonNull String spamlist, @NonNull String subject) {
		this.spamlist = spamlist;
		this.subject = subject;
	}

	private @Nullable String message;
	private @Nullable String pageMessage;
	private String spamlist;
	private String subject;
	private @Nullable String token;

	/** Message body text. */
	public Massmessage message(String message) {
		this.message = message;
		return this;
	}

	/** Message body text. */
	public @Nullable String getMessage() {
		return this.message;
	}

	/** Page to be sent along with the message body. */
	public Massmessage pageMessage(String pageMessage) {
		this.pageMessage = pageMessage;
		return this;
	}

	/** Page to be sent along with the message body. */
	public @Nullable String getPageMessage() {
		return this.pageMessage;
	}

	/** Page containing list of pages to leave a message on. */
	public String getSpamlist() {
		return this.spamlist;
	}

	/** Subject line of the message. */
	public String getSubject() {
		return this.subject;
	}

	public Massmessage token(String token) {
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
		var sb = new StringBuilder().append("Massmessage(");
		{
			var __value_message = message;
			if (__value_message != null) {
				sb.append("message").append("=").append(__value_message);
				sb.append(", ");
			}
		}
		{
			var __value_pageMessage = pageMessage;
			if (__value_pageMessage != null) {
				sb.append("page-message").append("=").append(__value_pageMessage);
				sb.append(", ");
			}
		}
		{
			var __value_spamlist = spamlist;
			if (__value_spamlist != null) {
				sb.append("spamlist").append("=").append(__value_spamlist);
				sb.append(", ");
			}
		}
		{
			var __value_subject = subject;
			if (__value_subject != null) {
				sb.append("subject").append("=").append(__value_subject);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_message = message;
			if (__value_message != null) {
				ctx.addParameter("message", __value_message);
			}
		}
		{
			var __value_pageMessage = pageMessage;
			if (__value_pageMessage != null) {
				ctx.addParameter("page-message", __value_pageMessage);
			}
		}
		{
			var __value_spamlist = spamlist;
			if (__value_spamlist != null) {
				ctx.addParameter("spamlist", __value_spamlist);
			}
		}
		{
			var __value_subject = subject;
			if (__value_subject != null) {
				ctx.addParameter("subject", __value_subject);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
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
			c.accept(Massmessage.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Massmessage.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

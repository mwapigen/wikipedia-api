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
 * Email a user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Email">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Email</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiEmailUser.php">includes/Api/ApiEmailUser.php</a>
 */
public class Emailuser implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param subject Subject header.
	 * @param target User to send the email to.
	 * @param text Email body.
	 */
	public static Emailuser create(
			@NonNull String subject, @NonNull String target, @NonNull String text) {
		return new Emailuser(subject, target, text);
	}

	private Emailuser(@NonNull String subject, @NonNull String target, @NonNull String text) {
		this.subject = subject;
		this.target = target;
		this.text = text;
	}

	private @Nullable Boolean ccme;
	private String subject;
	private String target;
	private String text;
	private @Nullable String token;

	/** Send a copy of this mail to me. */
	public Emailuser ccme(Boolean ccme) {
		this.ccme = ccme;
		return this;
	}

	/** Send a copy of this mail to me. */
	public @Nullable Boolean getCcme() {
		return this.ccme;
	}

	/** Subject header. */
	public String getSubject() {
		return this.subject;
	}

	/** User to send the email to. */
	public String getTarget() {
		return this.target;
	}

	/** Email body. */
	public String getText() {
		return this.text;
	}

	public Emailuser token(String token) {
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
		var sb = new StringBuilder().append("Emailuser(");
		{
			var __value_ccme = ccme;
			if (__value_ccme != null) {
				sb.append("ccme").append("=").append(__value_ccme.toString());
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
			var __value_target = target;
			if (__value_target != null) {
				sb.append("target").append("=").append(__value_target);
				sb.append(", ");
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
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
			var __value_ccme = ccme;
			if (__value_ccme != null) {
				ctx.addParameter("ccme", __value_ccme.toString());
			}
		}
		{
			var __value_subject = subject;
			if (__value_subject != null) {
				ctx.addParameter("subject", __value_subject);
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("target", __value_target);
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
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
			c.accept(Emailuser.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Emailuser.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

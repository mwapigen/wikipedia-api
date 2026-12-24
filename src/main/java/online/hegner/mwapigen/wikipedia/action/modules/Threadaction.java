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
import online.hegner.mwapigen.wikipedia.action.parameters.ThreadactionDiscussiontoolsautosubscribe;
import online.hegner.mwapigen.wikipedia.action.parameters.ThreadactionThreadaction;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Allows actions to be taken on threads and posts in threaded discussions.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Threadaction">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Threadaction</a>
 */
public class Threadaction
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param threadaction The action to take.
	 */
	public static Threadaction create(@NonNull ThreadactionThreadaction threadaction) {
		return new Threadaction(threadaction);
	}

	private Threadaction(@NonNull ThreadactionThreadaction threadaction) {
		this.threadaction = threadaction;
	}

	private @Nullable String bump;
	private @Nullable String captchaid;
	private @Nullable String captchaword;
	private @Nullable String checkuserclienthints;
	private @Nullable ThreadactionDiscussiontoolsautosubscribe discussiontoolsautosubscribe;
	private @Nullable String editorinterface;
	private @Nullable String method;
	private @Nullable String newparent;
	private @Nullable String operand;
	private @Nullable String reason;
	private @Nullable String render;
	private @Nullable String signature;
	private @Nullable String sortkey;
	private @Nullable String subject;
	private @Nullable String talkpage;
	private @Nullable String text;
	private @Nullable List<String> thread;
	private ThreadactionThreadaction threadaction;
	private @Nullable String token;
	private @Nullable Boolean wgConfirmEditForceShowCaptcha;

	/** Overrides default behavior as to whether or not to. */
	public Threadaction bump(String bump) {
		this.bump = bump;
		return this;
	}

	/** Overrides default behavior as to whether or not to. */
	public @Nullable String getBump() {
		return this.bump;
	}

	/** CAPTCHA ID from previous request. */
	public Threadaction captchaid(String captchaid) {
		this.captchaid = captchaid;
		return this;
	}

	/** CAPTCHA ID from previous request. */
	public @Nullable String getCaptchaid() {
		return this.captchaid;
	}

	/** Answer to the CAPTCHA. */
	public Threadaction captchaword(String captchaword) {
		this.captchaword = captchaword;
		return this;
	}

	/** Answer to the CAPTCHA. */
	public @Nullable String getCaptchaword() {
		return this.captchaword;
	}

	public Threadaction checkuserclienthints(String checkuserclienthints) {
		this.checkuserclienthints = checkuserclienthints;
		return this;
	}

	public @Nullable String getCheckuserclienthints() {
		return this.checkuserclienthints;
	}

	public Threadaction discussiontoolsautosubscribe(
			ThreadactionDiscussiontoolsautosubscribe discussiontoolsautosubscribe) {
		this.discussiontoolsautosubscribe = discussiontoolsautosubscribe;
		return this;
	}

	public @Nullable ThreadactionDiscussiontoolsautosubscribe getDiscussiontoolsautosubscribe() {
		return this.discussiontoolsautosubscribe;
	}

	public Threadaction editorinterface(String editorinterface) {
		this.editorinterface = editorinterface;
		return this;
	}

	public @Nullable String getEditorinterface() {
		return this.editorinterface;
	}

	/** For getting inline edit forms, the method to get a form for. */
	public Threadaction method(String method) {
		this.method = method;
		return this;
	}

	/** For getting inline edit forms, the method to get a form for. */
	public @Nullable String getMethod() {
		return this.method;
	}

	/** If merging a thread, the ID or title for its new parent. */
	public Threadaction newparent(String newparent) {
		this.newparent = newparent;
		return this;
	}

	/** If merging a thread, the ID or title for its new parent. */
	public @Nullable String getNewparent() {
		return this.newparent;
	}

	public Threadaction operand(String operand) {
		this.operand = operand;
		return this;
	}

	public @Nullable String getOperand() {
		return this.operand;
	}

	/** If applicable, the reason/summary for the action. */
	public Threadaction reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** If applicable, the reason/summary for the action. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * On post and reply methods, the top-level thread after the change will be rendered and
	 * returned in the result.
	 */
	public Threadaction render(String render) {
		this.render = render;
		return this;
	}

	/**
	 * On post and reply methods, the top-level thread after the change will be rendered and
	 * returned in the result.
	 */
	public @Nullable String getRender() {
		return this.render;
	}

	/** Specifies the signature to use for that post, instead of the default. */
	public Threadaction signature(String signature) {
		this.signature = signature;
		return this;
	}

	/** Specifies the signature to use for that post, instead of the default. */
	public @Nullable String getSignature() {
		return this.signature;
	}

	/** Specifies the timestamp to which to set a thread's sort key. May be "now". */
	public Threadaction sortkey(String sortkey) {
		this.sortkey = sortkey;
		return this;
	}

	/** Specifies the timestamp to which to set a thread's sort key. May be "now". */
	public @Nullable String getSortkey() {
		return this.sortkey;
	}

	/** The subject to set for the new or split thread. */
	public Threadaction subject(String subject) {
		this.subject = subject;
		return this;
	}

	/** The subject to set for the new or split thread. */
	public @Nullable String getSubject() {
		return this.subject;
	}

	/** The talkpage to act on (if applicable). */
	public Threadaction talkpage(String talkpage) {
		this.talkpage = talkpage;
		return this;
	}

	/** The talkpage to act on (if applicable). */
	public @Nullable String getTalkpage() {
		return this.talkpage;
	}

	/** The text of the post to create. */
	public Threadaction text(String text) {
		this.text = text;
		return this;
	}

	/** The text of the post to create. */
	public @Nullable String getText() {
		return this.text;
	}

	/** Thread IDs or titles to act on. */
	public Threadaction thread(String thread) {
		this.thread = List.of(thread);
		return this;
	}

	/** Thread IDs or titles to act on. */
	public Threadaction thread(String... thread) {
		this.thread = List.of(thread);
		return this;
	}

	/** Thread IDs or titles to act on. */
	public @Nullable List<String> getThread() {
		return this.thread;
	}

	/** The action to take. */
	public ThreadactionThreadaction getThreadaction() {
		return this.threadaction;
	}

	public Threadaction token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	public Threadaction wgConfirmEditForceShowCaptcha(Boolean wgConfirmEditForceShowCaptcha) {
		this.wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
		return this;
	}

	public @Nullable Boolean getWgConfirmEditForceShowCaptcha() {
		return this.wgConfirmEditForceShowCaptcha;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Threadaction(");
		{
			var __value_bump = bump;
			if (__value_bump != null) {
				sb.append("bump").append("=").append(__value_bump);
				sb.append(", ");
			}
		}
		{
			var __value_captchaid = captchaid;
			if (__value_captchaid != null) {
				sb.append("captchaid").append("=").append(__value_captchaid);
				sb.append(", ");
			}
		}
		{
			var __value_captchaword = captchaword;
			if (__value_captchaword != null) {
				sb.append("captchaword").append("=").append(__value_captchaword);
				sb.append(", ");
			}
		}
		{
			var __value_checkuserclienthints = checkuserclienthints;
			if (__value_checkuserclienthints != null) {
				sb.append("checkuserclienthints").append("=").append(__value_checkuserclienthints);
				sb.append(", ");
			}
		}
		{
			var __value_discussiontoolsautosubscribe = discussiontoolsautosubscribe;
			if (__value_discussiontoolsautosubscribe != null) {
				sb.append("discussiontoolsautosubscribe")
						.append("=")
						.append(__value_discussiontoolsautosubscribe.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_editorinterface = editorinterface;
			if (__value_editorinterface != null) {
				sb.append("editorinterface").append("=").append(__value_editorinterface);
				sb.append(", ");
			}
		}
		{
			var __value_method = method;
			if (__value_method != null) {
				sb.append("method").append("=").append(__value_method);
				sb.append(", ");
			}
		}
		{
			var __value_newparent = newparent;
			if (__value_newparent != null) {
				sb.append("newparent").append("=").append(__value_newparent);
				sb.append(", ");
			}
		}
		{
			var __value_operand = operand;
			if (__value_operand != null) {
				sb.append("operand").append("=").append(__value_operand);
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_render = render;
			if (__value_render != null) {
				sb.append("render").append("=").append(__value_render);
				sb.append(", ");
			}
		}
		{
			var __value_signature = signature;
			if (__value_signature != null) {
				sb.append("signature").append("=").append(__value_signature);
				sb.append(", ");
			}
		}
		{
			var __value_sortkey = sortkey;
			if (__value_sortkey != null) {
				sb.append("sortkey").append("=").append(__value_sortkey);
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
			var __value_talkpage = talkpage;
			if (__value_talkpage != null) {
				sb.append("talkpage").append("=").append(__value_talkpage);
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
			var __value_thread = thread;
			if (__value_thread != null) {
				sb.append("thread")
						.append("=")
						.append(
								__value_thread.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_threadaction = threadaction;
			if (__value_threadaction != null) {
				sb.append("threadaction").append("=").append(__value_threadaction.getJsonValue());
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
		{
			var __value_wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
			if (__value_wgConfirmEditForceShowCaptcha != null) {
				sb.append("wgConfirmEditForceShowCaptcha")
						.append("=")
						.append(__value_wgConfirmEditForceShowCaptcha.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_bump = bump;
			if (__value_bump != null) {
				ctx.addParameter("bump", __value_bump);
			}
		}
		{
			var __value_captchaid = captchaid;
			if (__value_captchaid != null) {
				ctx.addParameter("captchaid", __value_captchaid);
			}
		}
		{
			var __value_captchaword = captchaword;
			if (__value_captchaword != null) {
				ctx.addParameter("captchaword", __value_captchaword);
			}
		}
		{
			var __value_checkuserclienthints = checkuserclienthints;
			if (__value_checkuserclienthints != null) {
				ctx.addParameter("checkuserclienthints", __value_checkuserclienthints);
			}
		}
		{
			var __value_discussiontoolsautosubscribe = discussiontoolsautosubscribe;
			if (__value_discussiontoolsautosubscribe != null) {
				ctx.addParameter(
						"discussiontoolsautosubscribe",
						__value_discussiontoolsautosubscribe.getJsonValue());
			}
		}
		{
			var __value_editorinterface = editorinterface;
			if (__value_editorinterface != null) {
				ctx.addParameter("editorinterface", __value_editorinterface);
			}
		}
		{
			var __value_method = method;
			if (__value_method != null) {
				ctx.addParameter("method", __value_method);
			}
		}
		{
			var __value_newparent = newparent;
			if (__value_newparent != null) {
				ctx.addParameter("newparent", __value_newparent);
			}
		}
		{
			var __value_operand = operand;
			if (__value_operand != null) {
				ctx.addParameter("operand", __value_operand);
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_render = render;
			if (__value_render != null) {
				ctx.addParameter("render", __value_render);
			}
		}
		{
			var __value_signature = signature;
			if (__value_signature != null) {
				ctx.addParameter("signature", __value_signature);
			}
		}
		{
			var __value_sortkey = sortkey;
			if (__value_sortkey != null) {
				ctx.addParameter("sortkey", __value_sortkey);
			}
		}
		{
			var __value_subject = subject;
			if (__value_subject != null) {
				ctx.addParameter("subject", __value_subject);
			}
		}
		{
			var __value_talkpage = talkpage;
			if (__value_talkpage != null) {
				ctx.addParameter("talkpage", __value_talkpage);
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
			}
		}
		{
			var __value_thread = thread;
			if (__value_thread != null) {
				ctx.addParameter(
						"thread",
						__value_thread.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_threadaction = threadaction;
			if (__value_threadaction != null) {
				ctx.addParameter("threadaction", __value_threadaction.getJsonValue());
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
			if (__value_wgConfirmEditForceShowCaptcha != null) {
				ctx.addParameter(
						"wgConfirmEditForceShowCaptcha",
						__value_wgConfirmEditForceShowCaptcha.toString());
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
			c.accept(Threadaction.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Threadaction.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

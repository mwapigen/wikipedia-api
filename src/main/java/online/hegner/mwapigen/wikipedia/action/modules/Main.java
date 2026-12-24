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
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.Main_assert;
import online.hegner.mwapigen.wikipedia.action.parameters.MainErrorformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainFormat.MainFormatModule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainFormat.MainFormatSubmodule;

/**
 * Specify the action to perform, the format of the response, and options that apply to all API
 * modules.
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiMain.php">includes/Api/ApiMain.php</a>
 */
public class Main implements Module<ApiResponse> {
	public static Main create() {
		return new Main();
	}

	private Main() {}

	private @Nullable MainActionSubmodule action;
	private @Nullable Main_assert _assert;
	private @Nullable String assertuser;
	private @Nullable String centralauthtoken;
	private @Nullable Boolean crossorigin;
	private @Nullable Boolean curtimestamp;
	private @Nullable MainErrorformat errorformat;
	private @Nullable String errorlang;
	private @Nullable Boolean errorsuselocal;
	private @Nullable MainFormatSubmodule format;
	private @Nullable Long maxage;
	private @Nullable Long maxlag;
	private @Nullable String origin;
	private @Nullable String requestid;
	private @Nullable Boolean responselanginfo;
	private @Nullable Boolean servedby;
	private @Nullable Long smaxage;
	private @Nullable String uselang;
	private @Nullable String variant;

	/**
	 * Which action to perform. This parameter should be sent as part of the request URL (not the
	 * POST body) for ease of use in debugging, analytics, and request routing or filtering.
	 */
	public Main action(MainActionModule<?> action) {
		this.action = MainAction.createSubmodule(action);
		return this;
	}

	/**
	 * Which action to perform. This parameter should be sent as part of the request URL (not the
	 * POST body) for ease of use in debugging, analytics, and request routing or filtering.
	 */
	public @Nullable MainActionSubmodule getAction() {
		return this.action;
	}

	/**
	 * Verify that the user is logged in (including possibly as a temporary user) if set to
	 * <kbd>user</kbd>, <em>not</em> logged in if set to <kbd>anon</kbd>, or has the bot user right
	 * if <kbd>bot</kbd>.
	 */
	public Main _assert(Main_assert _assert) {
		this._assert = _assert;
		return this;
	}

	/**
	 * Verify that the user is logged in (including possibly as a temporary user) if set to
	 * <kbd>user</kbd>, <em>not</em> logged in if set to <kbd>anon</kbd>, or has the bot user right
	 * if <kbd>bot</kbd>.
	 */
	public @Nullable Main_assert get_assert() {
		return this._assert;
	}

	/** Verify the current user is the named user. */
	public Main assertuser(String assertuser) {
		this.assertuser = assertuser;
		return this;
	}

	/** Verify the current user is the named user. */
	public @Nullable String getAssertuser() {
		return this.assertuser;
	}

	/**
	 * When accessing the API using a cross-domain AJAX request (CORS), use this to authenticate as
	 * the current SUL user. Use
	 * <kbd>[[Special:ApiHelp/centralauthtoken|action=centralauthtoken]]</kbd> on this wiki to
	 * retrieve the token, before making the CORS request. Each token may only be used once, and
	 * expires after {{PLURAL:|second|seconds}}. This should be included in any pre-flight request,
	 * and therefore should be included in the request URI (not the POST body).
	 */
	public Main centralauthtoken(String centralauthtoken) {
		this.centralauthtoken = centralauthtoken;
		return this;
	}

	/**
	 * When accessing the API using a cross-domain AJAX request (CORS), use this to authenticate as
	 * the current SUL user. Use
	 * <kbd>[[Special:ApiHelp/centralauthtoken|action=centralauthtoken]]</kbd> on this wiki to
	 * retrieve the token, before making the CORS request. Each token may only be used once, and
	 * expires after {{PLURAL:|second|seconds}}. This should be included in any pre-flight request,
	 * and therefore should be included in the request URI (not the POST body).
	 */
	public @Nullable String getCentralauthtoken() {
		return this.centralauthtoken;
	}

	/**
	 * When accessing the API using a cross-domain AJAX request (CORS) and using a session provider
	 * that is safe against cross-site request forgery (CSRF) attacks (such as OAuth), use this
	 * instead of <code>origin=*</code> to make the request authenticated (i.e., not logged out).
	 * This must be included in any pre-flight request, and therefore must be part of the request
	 * URL (not the POST body). Note that most session providers, including standard cookie-based
	 * sessions, do not support authenticated CORS and cannot be used with this parameter.
	 */
	public Main crossorigin(Boolean crossorigin) {
		this.crossorigin = crossorigin;
		return this;
	}

	/**
	 * When accessing the API using a cross-domain AJAX request (CORS) and using a session provider
	 * that is safe against cross-site request forgery (CSRF) attacks (such as OAuth), use this
	 * instead of <code>origin=*</code> to make the request authenticated (i.e., not logged out).
	 * This must be included in any pre-flight request, and therefore must be part of the request
	 * URL (not the POST body). Note that most session providers, including standard cookie-based
	 * sessions, do not support authenticated CORS and cannot be used with this parameter.
	 */
	public @Nullable Boolean getCrossorigin() {
		return this.crossorigin;
	}

	/** Include the current timestamp in the result. */
	public Main curtimestamp(Boolean curtimestamp) {
		this.curtimestamp = curtimestamp;
		return this;
	}

	/** Include the current timestamp in the result. */
	public @Nullable Boolean getCurtimestamp() {
		return this.curtimestamp;
	}

	/** Format to use for warning and error text output */
	public Main errorformat(MainErrorformat errorformat) {
		this.errorformat = errorformat;
		return this;
	}

	/** Format to use for warning and error text output */
	public @Nullable MainErrorformat getErrorformat() {
		return this.errorformat;
	}

	/**
	 * Language to use for warnings and errors.
	 * <kbd>[[Special:ApiHelp/query+siteinfo|action=query&meta=siteinfo&siprop=languages]]</kbd>
	 * returns a list of language codes. Specify <kbd>content</kbd> to use this wiki's content
	 * language or <kbd>uselang</kbd> to use the same value as the <var>uselang</var> parameter.
	 */
	public Main errorlang(String errorlang) {
		this.errorlang = errorlang;
		return this;
	}

	/**
	 * Language to use for warnings and errors.
	 * <kbd>[[Special:ApiHelp/query+siteinfo|action=query&meta=siteinfo&siprop=languages]]</kbd>
	 * returns a list of language codes. Specify <kbd>content</kbd> to use this wiki's content
	 * language or <kbd>uselang</kbd> to use the same value as the <var>uselang</var> parameter.
	 */
	public @Nullable String getErrorlang() {
		return this.errorlang;
	}

	/**
	 * If given, error texts will use locally-customized messages from the {{ns:MediaWiki}}
	 * namespace.
	 */
	public Main errorsuselocal(Boolean errorsuselocal) {
		this.errorsuselocal = errorsuselocal;
		return this;
	}

	/**
	 * If given, error texts will use locally-customized messages from the {{ns:MediaWiki}}
	 * namespace.
	 */
	public @Nullable Boolean getErrorsuselocal() {
		return this.errorsuselocal;
	}

	/** The format of the output. */
	public Main format(MainFormatModule<?> format) {
		this.format = MainFormat.createSubmodule(format);
		return this;
	}

	/** The format of the output. */
	public @Nullable MainFormatSubmodule getFormat() {
		return this.format;
	}

	/**
	 * Set the <code>max-age</code> HTTP cache control header to this many seconds. Errors are never
	 * cached.
	 */
	public Main maxage(Long maxage) {
		this.maxage = maxage;
		return this;
	}

	/**
	 * Set the <code>max-age</code> HTTP cache control header to this many seconds. Errors are never
	 * cached.
	 */
	public @Nullable Long getMaxage() {
		return this.maxage;
	}

	/**
	 * Maximum lag can be used when MediaWiki is installed on a database replicated cluster. To save
	 * actions causing any more site replication lag, this parameter can make the client wait until
	 * the replication lag is less than the specified value. In case of excessive lag, error code
	 * <samp>maxlag</samp> is returned with a message like <samp>Waiting for $host: $lag seconds
	 * lagged</samp>.<br>
	 * See [[mw:Special:MyLanguage/Manual:Maxlag_parameter|Manual: Maxlag parameter]] for more
	 * information.
	 */
	public Main maxlag(Long maxlag) {
		this.maxlag = maxlag;
		return this;
	}

	/**
	 * Maximum lag can be used when MediaWiki is installed on a database replicated cluster. To save
	 * actions causing any more site replication lag, this parameter can make the client wait until
	 * the replication lag is less than the specified value. In case of excessive lag, error code
	 * <samp>maxlag</samp> is returned with a message like <samp>Waiting for $host: $lag seconds
	 * lagged</samp>.<br>
	 * See [[mw:Special:MyLanguage/Manual:Maxlag_parameter|Manual: Maxlag parameter]] for more
	 * information.
	 */
	public @Nullable Long getMaxlag() {
		return this.maxlag;
	}

	/**
	 * When accessing the API using a cross-domain AJAX request (CORS), set this to the originating
	 * domain. This must be included in any pre-flight request, and therefore must be part of the
	 * request URL (not the POST body). For authenticated requests, this must match one of the
	 * origins in the <code>Origin</code> header exactly, so it has to be set to something like
	 * <kbd>https://en.wikipedia.org</kbd> or <kbd>https://meta.wikimedia.org</kbd>. If this
	 * parameter does not match the <code>Origin</code> header, a 403 response will be returned. If
	 * this parameter matches the <code>Origin</code> header and the origin is allowed, the <code>
	 * Access-Control-Allow-Origin</code> and <code>Access-Control-Allow-Credentials</code> headers
	 * will be set. For non-authenticated requests, specify the value <kbd>*</kbd>. This will cause
	 * the <code>Access-Control-Allow-Origin</code> header to be set, but <code>
	 * Access-Control-Allow-Credentials</code> will be <code>false</code> and all user-specific data
	 * will be restricted.
	 */
	public Main origin(String origin) {
		this.origin = origin;
		return this;
	}

	/**
	 * When accessing the API using a cross-domain AJAX request (CORS), set this to the originating
	 * domain. This must be included in any pre-flight request, and therefore must be part of the
	 * request URL (not the POST body). For authenticated requests, this must match one of the
	 * origins in the <code>Origin</code> header exactly, so it has to be set to something like
	 * <kbd>https://en.wikipedia.org</kbd> or <kbd>https://meta.wikimedia.org</kbd>. If this
	 * parameter does not match the <code>Origin</code> header, a 403 response will be returned. If
	 * this parameter matches the <code>Origin</code> header and the origin is allowed, the <code>
	 * Access-Control-Allow-Origin</code> and <code>Access-Control-Allow-Credentials</code> headers
	 * will be set. For non-authenticated requests, specify the value <kbd>*</kbd>. This will cause
	 * the <code>Access-Control-Allow-Origin</code> header to be set, but <code>
	 * Access-Control-Allow-Credentials</code> will be <code>false</code> and all user-specific data
	 * will be restricted.
	 */
	public @Nullable String getOrigin() {
		return this.origin;
	}

	/**
	 * Any value given here will be included in the response. May be used to distinguish requests.
	 */
	public Main requestid(String requestid) {
		this.requestid = requestid;
		return this;
	}

	/**
	 * Any value given here will be included in the response. May be used to distinguish requests.
	 */
	public @Nullable String getRequestid() {
		return this.requestid;
	}

	/** Include the languages used for <var>uselang</var> and <var>errorlang</var> in the result. */
	public Main responselanginfo(Boolean responselanginfo) {
		this.responselanginfo = responselanginfo;
		return this;
	}

	/** Include the languages used for <var>uselang</var> and <var>errorlang</var> in the result. */
	public @Nullable Boolean getResponselanginfo() {
		return this.responselanginfo;
	}

	/** Include the hostname that served the request in the results. */
	public Main servedby(Boolean servedby) {
		this.servedby = servedby;
		return this;
	}

	/** Include the hostname that served the request in the results. */
	public @Nullable Boolean getServedby() {
		return this.servedby;
	}

	/**
	 * Set the <code>s-maxage</code> HTTP cache control header to this many seconds. Errors are
	 * never cached.
	 */
	public Main smaxage(Long smaxage) {
		this.smaxage = smaxage;
		return this;
	}

	/**
	 * Set the <code>s-maxage</code> HTTP cache control header to this many seconds. Errors are
	 * never cached.
	 */
	public @Nullable Long getSmaxage() {
		return this.smaxage;
	}

	/**
	 * Language to use for message translations.
	 * <kbd>[[Special:ApiHelp/query+siteinfo|action=query&meta=siteinfo&siprop=languages]]</kbd>
	 * returns a list of language codes. You can specify <kbd>user</kbd> to use the current user's
	 * language preference or <kbd>content</kbd> to use this wiki's content language.
	 */
	public Main uselang(String uselang) {
		this.uselang = uselang;
		return this;
	}

	/**
	 * Language to use for message translations.
	 * <kbd>[[Special:ApiHelp/query+siteinfo|action=query&meta=siteinfo&siprop=languages]]</kbd>
	 * returns a list of language codes. You can specify <kbd>user</kbd> to use the current user's
	 * language preference or <kbd>content</kbd> to use this wiki's content language.
	 */
	public @Nullable String getUselang() {
		return this.uselang;
	}

	/** Variant of the language. Only works if the base language supports variant conversion. */
	public Main variant(String variant) {
		this.variant = variant;
		return this;
	}

	/** Variant of the language. Only works if the base language supports variant conversion. */
	public @Nullable String getVariant() {
		return this.variant;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Main(");
		{
			var __value_action = action;
			if (__value_action != null) {
				sb.append("action").append("=").append(__value_action.getValue().toString());
				sb.append(", ");
			}
		}
		{
			var __value__assert = _assert;
			if (__value__assert != null) {
				sb.append("assert").append("=").append(__value__assert.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_assertuser = assertuser;
			if (__value_assertuser != null) {
				sb.append("assertuser").append("=").append(__value_assertuser);
				sb.append(", ");
			}
		}
		{
			var __value_centralauthtoken = centralauthtoken;
			if (__value_centralauthtoken != null) {
				sb.append("centralauthtoken").append("=").append(__value_centralauthtoken);
				sb.append(", ");
			}
		}
		{
			var __value_crossorigin = crossorigin;
			if (__value_crossorigin != null) {
				sb.append("crossorigin").append("=").append(__value_crossorigin.toString());
				sb.append(", ");
			}
		}
		{
			var __value_curtimestamp = curtimestamp;
			if (__value_curtimestamp != null) {
				sb.append("curtimestamp").append("=").append(__value_curtimestamp.toString());
				sb.append(", ");
			}
		}
		{
			var __value_errorformat = errorformat;
			if (__value_errorformat != null) {
				sb.append("errorformat").append("=").append(__value_errorformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_errorlang = errorlang;
			if (__value_errorlang != null) {
				sb.append("errorlang").append("=").append(__value_errorlang);
				sb.append(", ");
			}
		}
		{
			var __value_errorsuselocal = errorsuselocal;
			if (__value_errorsuselocal != null) {
				sb.append("errorsuselocal").append("=").append(__value_errorsuselocal.toString());
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("format").append("=").append(__value_format.getValue().toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxage = maxage;
			if (__value_maxage != null) {
				sb.append("maxage").append("=").append(__value_maxage.toString());
				sb.append(", ");
			}
		}
		{
			var __value_maxlag = maxlag;
			if (__value_maxlag != null) {
				sb.append("maxlag").append("=").append(__value_maxlag.toString());
				sb.append(", ");
			}
		}
		{
			var __value_origin = origin;
			if (__value_origin != null) {
				sb.append("origin").append("=").append(__value_origin);
				sb.append(", ");
			}
		}
		{
			var __value_requestid = requestid;
			if (__value_requestid != null) {
				sb.append("requestid").append("=").append(__value_requestid);
				sb.append(", ");
			}
		}
		{
			var __value_responselanginfo = responselanginfo;
			if (__value_responselanginfo != null) {
				sb.append("responselanginfo")
						.append("=")
						.append(__value_responselanginfo.toString());
				sb.append(", ");
			}
		}
		{
			var __value_servedby = servedby;
			if (__value_servedby != null) {
				sb.append("servedby").append("=").append(__value_servedby.toString());
				sb.append(", ");
			}
		}
		{
			var __value_smaxage = smaxage;
			if (__value_smaxage != null) {
				sb.append("smaxage").append("=").append(__value_smaxage.toString());
				sb.append(", ");
			}
		}
		{
			var __value_uselang = uselang;
			if (__value_uselang != null) {
				sb.append("uselang").append("=").append(__value_uselang);
				sb.append(", ");
			}
		}
		{
			var __value_variant = variant;
			if (__value_variant != null) {
				sb.append("variant").append("=").append(__value_variant);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_action = action;
			if (__value_action != null) {
				var __supported = __value_action.getKey().getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("action", __supported);
				ctx.addParameter("action", __value_action.getKey().getJsonValue());
				var subCtx = ctx;
				__value_action.getValue().buildRequest(subCtx);
			}
		}
		{
			var __value__assert = _assert;
			if (__value__assert != null) {
				ctx.addParameter("assert", __value__assert.getJsonValue());
			}
		}
		{
			var __value_assertuser = assertuser;
			if (__value_assertuser != null) {
				ctx.addParameter("assertuser", __value_assertuser);
			}
		}
		{
			var __value_centralauthtoken = centralauthtoken;
			if (__value_centralauthtoken != null) {
				ctx.addParameter("centralauthtoken", __value_centralauthtoken);
			}
		}
		{
			var __value_crossorigin = crossorigin;
			if (__value_crossorigin != null) {
				ctx.addParameter("crossorigin", __value_crossorigin.toString());
			}
		}
		{
			var __value_curtimestamp = curtimestamp;
			if (__value_curtimestamp != null) {
				ctx.addParameter("curtimestamp", __value_curtimestamp.toString());
			}
		}
		{
			var __value_errorformat = errorformat;
			if (__value_errorformat != null) {
				ctx.addParameter("errorformat", __value_errorformat.getJsonValue());
			}
		}
		{
			var __value_errorlang = errorlang;
			if (__value_errorlang != null) {
				ctx.addParameter("errorlang", __value_errorlang);
			}
		}
		{
			var __value_errorsuselocal = errorsuselocal;
			if (__value_errorsuselocal != null) {
				ctx.addParameter("errorsuselocal", __value_errorsuselocal.toString());
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("format", __value_format.getKey().getJsonValue());
				var subCtx = ctx;
				__value_format.getValue().buildRequest(subCtx);
			}
		}
		{
			var __value_maxage = maxage;
			if (__value_maxage != null) {
				ctx.addParameter("maxage", __value_maxage.toString());
			}
		}
		{
			var __value_maxlag = maxlag;
			if (__value_maxlag != null) {
				ctx.addParameter("maxlag", __value_maxlag.toString());
			}
		}
		{
			var __value_origin = origin;
			if (__value_origin != null) {
				ctx.addParameter("origin", __value_origin);
			}
		}
		{
			var __value_requestid = requestid;
			if (__value_requestid != null) {
				ctx.addParameter("requestid", __value_requestid);
			}
		}
		{
			var __value_responselanginfo = responselanginfo;
			if (__value_responselanginfo != null) {
				ctx.addParameter("responselanginfo", __value_responselanginfo.toString());
			}
		}
		{
			var __value_servedby = servedby;
			if (__value_servedby != null) {
				ctx.addParameter("servedby", __value_servedby.toString());
			}
		}
		{
			var __value_smaxage = smaxage;
			if (__value_smaxage != null) {
				ctx.addParameter("smaxage", __value_smaxage.toString());
			}
		}
		{
			var __value_uselang = uselang;
			if (__value_uselang != null) {
				ctx.addParameter("uselang", __value_uselang);
			}
		}
		{
			var __value_variant = variant;
			if (__value_variant != null) {
				ctx.addParameter("variant", __value_variant);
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
			c.accept(Main.this);
			if (action != null) {
				action.getValue().builder().forEachModule(c);
			}
			if (format != null) {
				format.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Main.this);
			if (action != null) {
				value = reduce.apply(value, action.getValue().builder().mapReduce(map, reduce));
			}
			if (format != null) {
				value = reduce.apply(value, format.getValue().builder().mapReduce(map, reduce));
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

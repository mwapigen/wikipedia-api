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
 * Send a thank-you notification to an editor.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Thanks#API_Documentation">https://www.mediawiki.org/wiki/Extension:Thanks#API_Documentation</a>
 */
public class Thank implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Thank create() {
		return new Thank();
	}

	private Thank() {}

	private @Nullable Long log;
	private @Nullable Long rev;
	private @Nullable String source;
	private @Nullable String token;

	/** Log ID to thank someone for. This or 'rev' must be provided. */
	public Thank log(Long log) {
		this.log = log;
		return this;
	}

	/** Log ID to thank someone for. This or 'rev' must be provided. */
	public @Nullable Long getLog() {
		return this.log;
	}

	/** Revision ID to thank someone for. This or 'log' must be provided. */
	public Thank rev(Long rev) {
		this.rev = rev;
		return this;
	}

	/** Revision ID to thank someone for. This or 'log' must be provided. */
	public @Nullable Long getRev() {
		return this.rev;
	}

	/**
	 * A short string describing the source of the request, for example <kbd>diff</kbd> or
	 * <kbd>history</kbd>.
	 */
	public Thank source(String source) {
		this.source = source;
		return this;
	}

	/**
	 * A short string describing the source of the request, for example <kbd>diff</kbd> or
	 * <kbd>history</kbd>.
	 */
	public @Nullable String getSource() {
		return this.source;
	}

	public Thank token(String token) {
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
		var sb = new StringBuilder().append("Thank(");
		{
			var __value_log = log;
			if (__value_log != null) {
				sb.append("log").append("=").append(__value_log.toString());
				sb.append(", ");
			}
		}
		{
			var __value_rev = rev;
			if (__value_rev != null) {
				sb.append("rev").append("=").append(__value_rev.toString());
				sb.append(", ");
			}
		}
		{
			var __value_source = source;
			if (__value_source != null) {
				sb.append("source").append("=").append(__value_source);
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
			var __value_log = log;
			if (__value_log != null) {
				ctx.addParameter("log", __value_log.toString());
			}
		}
		{
			var __value_rev = rev;
			if (__value_rev != null) {
				ctx.addParameter("rev", __value_rev.toString());
			}
		}
		{
			var __value_source = source;
			if (__value_source != null) {
				ctx.addParameter("source", __value_source);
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
			c.accept(Thank.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Thank.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

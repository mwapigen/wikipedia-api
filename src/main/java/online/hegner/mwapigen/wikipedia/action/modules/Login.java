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
 * Log in and get authentication cookies.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Login">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Login</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiLogin.php">includes/Api/ApiLogin.php</a>
 */
public class Login implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Login create() {
		return new Login();
	}

	private Login() {}

	private @Nullable String domain;
	private @Nullable String name;
	private @Nullable String password;
	private @Nullable String token;

	/** Domain (optional). */
	public Login domain(String domain) {
		this.domain = domain;
		return this;
	}

	/** Domain (optional). */
	public @Nullable String getDomain() {
		return this.domain;
	}

	/** Username. */
	public Login name(String name) {
		this.name = name;
		return this;
	}

	/** Username. */
	public @Nullable String getName() {
		return this.name;
	}

	/** Password. */
	public Login password(String password) {
		this.password = password;
		return this;
	}

	/** Password. */
	public @Nullable String getPassword() {
		return this.password;
	}

	/** Login token obtained in first request. */
	public Login token(String token) {
		this.token = token;
		return this;
	}

	/** Login token obtained in first request. */
	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Login(");
		{
			var __value_domain = domain;
			if (__value_domain != null) {
				sb.append("lgdomain").append("=").append(__value_domain);
				sb.append(", ");
			}
		}
		{
			var __value_name = name;
			if (__value_name != null) {
				sb.append("lgname").append("=").append(__value_name);
				sb.append(", ");
			}
		}
		{
			var __value_password = password;
			if (__value_password != null) {
				sb.append("lgpassword").append("=").append(__value_password);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("lgtoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_domain = domain;
			if (__value_domain != null) {
				ctx.addParameter("lgdomain", __value_domain);
			}
		}
		{
			var __value_name = name;
			if (__value_name != null) {
				ctx.addParameter("lgname", __value_name);
			}
		}
		{
			var __value_password = password;
			if (__value_password != null) {
				ctx.addParameter("lgpassword", __value_password);
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("lgtoken", __value_token);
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
			c.accept(Login.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Login.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

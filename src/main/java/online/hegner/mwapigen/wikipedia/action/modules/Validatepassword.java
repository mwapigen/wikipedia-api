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
 * Validate a password against the wiki's password policies.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Validatepassword">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Validatepassword</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiValidatePassword.php">includes/Api/ApiValidatePassword.php</a>
 */
public class Validatepassword implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param password Password to validate.
	 */
	public static Validatepassword create(@NonNull String password) {
		return new Validatepassword(password);
	}

	private Validatepassword(@NonNull String password) {
		this.password = password;
	}

	private @Nullable String email;
	private String password;
	private @Nullable String realname;
	private @Nullable String user;

	/** Email address, for use when testing account creation. */
	public Validatepassword email(String email) {
		this.email = email;
		return this;
	}

	/** Email address, for use when testing account creation. */
	public @Nullable String getEmail() {
		return this.email;
	}

	/** Password to validate. */
	public String getPassword() {
		return this.password;
	}

	/** Real name, for use when testing account creation. */
	public Validatepassword realname(String realname) {
		this.realname = realname;
		return this;
	}

	/** Real name, for use when testing account creation. */
	public @Nullable String getRealname() {
		return this.realname;
	}

	/** Username, for use when testing account creation. The named user must not exist. */
	public Validatepassword user(String user) {
		this.user = user;
		return this;
	}

	/** Username, for use when testing account creation. The named user must not exist. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Validatepassword(");
		{
			var __value_email = email;
			if (__value_email != null) {
				sb.append("email").append("=").append(__value_email);
				sb.append(", ");
			}
		}
		{
			var __value_password = password;
			if (__value_password != null) {
				sb.append("password").append("=").append(__value_password);
				sb.append(", ");
			}
		}
		{
			var __value_realname = realname;
			if (__value_realname != null) {
				sb.append("realname").append("=").append(__value_realname);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("user").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_email = email;
			if (__value_email != null) {
				ctx.addParameter("email", __value_email);
			}
		}
		{
			var __value_password = password;
			if (__value_password != null) {
				ctx.addParameter("password", __value_password);
			}
		}
		{
			var __value_realname = realname;
			if (__value_realname != null) {
				ctx.addParameter("realname", __value_realname);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("user", __value_user);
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
			c.accept(Validatepassword.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Validatepassword.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

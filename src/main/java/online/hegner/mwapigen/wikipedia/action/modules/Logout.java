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
 * Log out and clear session data.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Logout">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Logout</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiLogout.php">includes/Api/ApiLogout.php</a>
 */
public class Logout implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Logout create() {
		return new Logout();
	}

	private Logout() {}

	private @Nullable String checkuserclienthints;
	private @Nullable Boolean global;
	private @Nullable String token;

	public Logout checkuserclienthints(String checkuserclienthints) {
		this.checkuserclienthints = checkuserclienthints;
		return this;
	}

	public @Nullable String getCheckuserclienthints() {
		return this.checkuserclienthints;
	}

	/** Log the user out from all their devices (rather than their current device only). */
	public Logout global(Boolean global) {
		this.global = global;
		return this;
	}

	/** Log the user out from all their devices (rather than their current device only). */
	public @Nullable Boolean getGlobal() {
		return this.global;
	}

	public Logout token(String token) {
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
		var sb = new StringBuilder().append("Logout(");
		{
			var __value_checkuserclienthints = checkuserclienthints;
			if (__value_checkuserclienthints != null) {
				sb.append("checkuserclienthints").append("=").append(__value_checkuserclienthints);
				sb.append(", ");
			}
		}
		{
			var __value_global = global;
			if (__value_global != null) {
				sb.append("global").append("=").append(__value_global.toString());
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
			var __value_checkuserclienthints = checkuserclienthints;
			if (__value_checkuserclienthints != null) {
				ctx.addParameter("checkuserclienthints", __value_checkuserclienthints);
			}
		}
		{
			var __value_global = global;
			if (__value_global != null) {
				ctx.addParameter("global", __value_global.toString());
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
			c.accept(Logout.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Logout.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

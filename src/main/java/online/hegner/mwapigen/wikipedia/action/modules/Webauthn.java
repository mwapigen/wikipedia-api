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
import online.hegner.mwapigen.wikipedia.action.parameters.WebauthnFunc;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

public class Webauthn implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Webauthn create(@NonNull WebauthnFunc func) {
		return new Webauthn(func);
	}

	private Webauthn(@NonNull WebauthnFunc func) {
		this.func = func;
	}

	private @Nullable String credential;
	private @Nullable String friendlyname;
	private WebauthnFunc func;
	private @Nullable Boolean passkeyMode;

	public Webauthn credential(String credential) {
		this.credential = credential;
		return this;
	}

	public @Nullable String getCredential() {
		return this.credential;
	}

	public Webauthn friendlyname(String friendlyname) {
		this.friendlyname = friendlyname;
		return this;
	}

	public @Nullable String getFriendlyname() {
		return this.friendlyname;
	}

	public WebauthnFunc getFunc() {
		return this.func;
	}

	public Webauthn passkeyMode(Boolean passkeyMode) {
		this.passkeyMode = passkeyMode;
		return this;
	}

	public @Nullable Boolean getPasskeyMode() {
		return this.passkeyMode;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Webauthn(");
		{
			var __value_credential = credential;
			if (__value_credential != null) {
				sb.append("credential").append("=").append(__value_credential);
				sb.append(", ");
			}
		}
		{
			var __value_friendlyname = friendlyname;
			if (__value_friendlyname != null) {
				sb.append("friendlyname").append("=").append(__value_friendlyname);
				sb.append(", ");
			}
		}
		{
			var __value_func = func;
			if (__value_func != null) {
				sb.append("func").append("=").append(__value_func.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_passkeyMode = passkeyMode;
			if (__value_passkeyMode != null) {
				sb.append("passkeyMode").append("=").append(__value_passkeyMode.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_credential = credential;
			if (__value_credential != null) {
				ctx.addParameter("credential", __value_credential);
			}
		}
		{
			var __value_friendlyname = friendlyname;
			if (__value_friendlyname != null) {
				ctx.addParameter("friendlyname", __value_friendlyname);
			}
		}
		{
			var __value_func = func;
			if (__value_func != null) {
				ctx.addParameter("func", __value_func.getJsonValue());
			}
		}
		{
			var __value_passkeyMode = passkeyMode;
			if (__value_passkeyMode != null) {
				ctx.addParameter("passkeyMode", __value_passkeyMode.toString());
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
			c.accept(Webauthn.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Webauthn.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

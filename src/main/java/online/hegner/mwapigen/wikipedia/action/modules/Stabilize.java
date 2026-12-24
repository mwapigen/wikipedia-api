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
import online.hegner.mwapigen.wikipedia.action.parameters.StabilizeAutoreview;
import online.hegner.mwapigen.wikipedia.action.parameters.Stabilize_default;
import online.hegner.mwapigen.wikipedia.action.parameters.StabilizeProtectlevel;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

public class Stabilize implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param _default Anzuzeigende Standardversion.
	 */
	public static Stabilize create(@NonNull Stabilize_default _default, @NonNull String title) {
		return new Stabilize(_default, title);
	}

	private Stabilize(@NonNull Stabilize_default _default, @NonNull String title) {
		this._default = _default;
		this.title = title;
	}

	private @Nullable StabilizeAutoreview autoreview;
	private Stabilize_default _default;
	private @Nullable String expiry;
	private @Nullable StabilizeProtectlevel protectlevel;
	private @Nullable String reason;
	private @Nullable Boolean review;
	private String title;
	private @Nullable String token;

	/** Beschränkung für die automatische Sichtung. */
	public Stabilize autoreview(StabilizeAutoreview autoreview) {
		this.autoreview = autoreview;
		return this;
	}

	/** Beschränkung für die automatische Sichtung. */
	public @Nullable StabilizeAutoreview getAutoreview() {
		return this.autoreview;
	}

	/** Anzuzeigende Standardversion. */
	public Stabilize_default get_default() {
		return this._default;
	}

	public Stabilize expiry(String expiry) {
		this.expiry = expiry;
		return this;
	}

	public @Nullable String getExpiry() {
		return this.expiry;
	}

	/** The review-protection level. */
	public Stabilize protectlevel(StabilizeProtectlevel protectlevel) {
		this.protectlevel = protectlevel;
		return this;
	}

	/** The review-protection level. */
	public @Nullable StabilizeProtectlevel getProtectlevel() {
		return this.protectlevel;
	}

	/** Reason. */
	public Stabilize reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Überprüft diese Seite. */
	public Stabilize review(Boolean review) {
		this.review = review;
		return this;
	}

	/** Überprüft diese Seite. */
	public @Nullable Boolean getReview() {
		return this.review;
	}

	public String getTitle() {
		return this.title;
	}

	public Stabilize token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE);
	}

	public String toString() {
		var sb = new StringBuilder().append("Stabilize(");
		{
			var __value_autoreview = autoreview;
			if (__value_autoreview != null) {
				sb.append("autoreview").append("=").append(__value_autoreview.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value__default = _default;
			if (__value__default != null) {
				sb.append("default").append("=").append(__value__default.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				sb.append("expiry").append("=").append(__value_expiry);
				sb.append(", ");
			}
		}
		{
			var __value_protectlevel = protectlevel;
			if (__value_protectlevel != null) {
				sb.append("protectlevel").append("=").append(__value_protectlevel.getJsonValue());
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
			var __value_review = review;
			if (__value_review != null) {
				sb.append("review").append("=").append(__value_review.toString());
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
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
			var __value_autoreview = autoreview;
			if (__value_autoreview != null) {
				var __supported = __value_autoreview.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("autoreview", __supported);
				ctx.addParameter("autoreview", __value_autoreview.getJsonValue());
			}
		}
		{
			var __value__default = _default;
			if (__value__default != null) {
				var __supported = __value__default.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("default", __supported);
				ctx.addParameter("default", __value__default.getJsonValue());
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				ctx.addParameter("expiry", __value_expiry);
			}
		}
		{
			var __value_protectlevel = protectlevel;
			if (__value_protectlevel != null) {
				var __supported = __value_protectlevel.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("protectlevel", __supported);
				ctx.addParameter("protectlevel", __value_protectlevel.getJsonValue());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_review = review;
			if (__value_review != null) {
				ctx.checkSupported("review", Site.DE);
				ctx.addParameter("review", __value_review.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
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
			c.accept(Stabilize.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Stabilize.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

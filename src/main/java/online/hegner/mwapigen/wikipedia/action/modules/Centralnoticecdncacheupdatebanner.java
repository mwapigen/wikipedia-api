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
 * Request the purge of banner content stored in the CDN (front-end) cache for anonymous users, for
 * the requested banner and language
 */
public class Centralnoticecdncacheupdatebanner
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param banner Name of the banner whose content should be purged
	 * @param language Language of the banner content to purge
	 */
	public static Centralnoticecdncacheupdatebanner create(
			@NonNull String banner, @NonNull String language) {
		return new Centralnoticecdncacheupdatebanner(banner, language);
	}

	private Centralnoticecdncacheupdatebanner(@NonNull String banner, @NonNull String language) {
		this.banner = banner;
		this.language = language;
	}

	private String banner;
	private String language;
	private @Nullable String token;

	/** Name of the banner whose content should be purged */
	public String getBanner() {
		return this.banner;
	}

	/** Language of the banner content to purge */
	public String getLanguage() {
		return this.language;
	}

	public Centralnoticecdncacheupdatebanner token(String token) {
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
		var sb = new StringBuilder().append("Centralnoticecdncacheupdatebanner(");
		{
			var __value_banner = banner;
			if (__value_banner != null) {
				sb.append("banner").append("=").append(__value_banner);
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language);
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
			var __value_banner = banner;
			if (__value_banner != null) {
				ctx.addParameter("banner", __value_banner);
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language);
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
			c.accept(Centralnoticecdncacheupdatebanner.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Centralnoticecdncacheupdatebanner.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

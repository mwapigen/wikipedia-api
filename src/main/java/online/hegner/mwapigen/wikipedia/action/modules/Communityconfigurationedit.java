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
import online.hegner.mwapigen.wikipedia.action.parameters.CommunityconfigurationeditProvider;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Change the content of a configuration provider in Community configuration */
public class Communityconfigurationedit
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param content The current content of the provider will be replaced with this one. Use JSON
	 *	 to serialize the new content.
	 * @param provider Provider key
	 */
	public static Communityconfigurationedit create(
			@NonNull String content, @NonNull CommunityconfigurationeditProvider provider) {
		return new Communityconfigurationedit(content, provider);
	}

	private Communityconfigurationedit(
			@NonNull String content, @NonNull CommunityconfigurationeditProvider provider) {
		this.content = content;
		this.provider = provider;
	}

	private String content;
	private CommunityconfigurationeditProvider provider;
	private @Nullable String summary;
	private @Nullable String token;

	/**
	 * The current content of the provider will be replaced with this one. Use JSON to serialize the
	 * new content.
	 */
	public String getContent() {
		return this.content;
	}

	/** Provider key */
	public CommunityconfigurationeditProvider getProvider() {
		return this.provider;
	}

	/** Edit summary */
	public Communityconfigurationedit summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Edit summary */
	public @Nullable String getSummary() {
		return this.summary;
	}

	public Communityconfigurationedit token(String token) {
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
		var sb = new StringBuilder().append("Communityconfigurationedit(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("content").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_provider = provider;
			if (__value_provider != null) {
				sb.append("provider").append("=").append(__value_provider.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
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
			var __value_content = content;
			if (__value_content != null) {
				ctx.addParameter("content", __value_content);
			}
		}
		{
			var __value_provider = provider;
			if (__value_provider != null) {
				var __supported = __value_provider.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("provider", __supported);
				ctx.addParameter("provider", __value_provider.getJsonValue());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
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
			c.accept(Communityconfigurationedit.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Communityconfigurationedit.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

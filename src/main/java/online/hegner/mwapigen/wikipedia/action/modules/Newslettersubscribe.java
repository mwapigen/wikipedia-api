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
import online.hegner.mwapigen.wikipedia.action.parameters.Newslettersubscribe_do;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Subscribe to or unsubscribe from a newsletter. */
public class Newslettersubscribe
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param _do Action to do. Should be either <kbd>subscribe</kbd> or <kbd>unsubscribe</kbd>.
	 * @param id ID of the newsletter for which the subscription should be changed.
	 */
	public static Newslettersubscribe create(
			@NonNull Newslettersubscribe_do _do, @NonNull Long id) {
		return new Newslettersubscribe(_do, id);
	}

	private Newslettersubscribe(@NonNull Newslettersubscribe_do _do, @NonNull Long id) {
		this._do = _do;
		this.id = id;
	}

	private Newslettersubscribe_do _do;
	private Long id;
	private @Nullable String token;

	/** Action to do. Should be either <kbd>subscribe</kbd> or <kbd>unsubscribe</kbd>. */
	public Newslettersubscribe_do get_do() {
		return this._do;
	}

	/** ID of the newsletter for which the subscription should be changed. */
	public Long getId() {
		return this.id;
	}

	public Newslettersubscribe token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Newslettersubscribe(");
		{
			var __value__do = _do;
			if (__value__do != null) {
				sb.append("do").append("=").append(__value__do.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("id").append("=").append(__value_id.toString());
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
			var __value__do = _do;
			if (__value__do != null) {
				ctx.addParameter("do", __value__do.getJsonValue());
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id.toString());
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
			c.accept(Newslettersubscribe.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Newslettersubscribe.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

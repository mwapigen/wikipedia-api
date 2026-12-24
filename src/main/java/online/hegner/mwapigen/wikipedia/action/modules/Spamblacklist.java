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
 * Validate one or more URLs against the spam block list.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:SpamBlacklist/API">https://www.mediawiki.org/wiki/Extension:SpamBlacklist/API</a>
 */
public class Spamblacklist implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param url URLs to validate against the block list.
	 */
	public static Spamblacklist create(@NonNull String url) {
		return new Spamblacklist(url);
	}

	private Spamblacklist(@NonNull String url) {
		this.url = List.of(url);
	}

	private List<String> url;

	/** URLs to validate against the block list. */
	public List<String> getUrl() {
		return this.url;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Spamblacklist(");
		{
			var __value_url = url;
			if (__value_url != null) {
				sb.append("url")
						.append("=")
						.append(__value_url.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_url = url;
			if (__value_url != null) {
				ctx.addParameter(
						"url", __value_url.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Spamblacklist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Spamblacklist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

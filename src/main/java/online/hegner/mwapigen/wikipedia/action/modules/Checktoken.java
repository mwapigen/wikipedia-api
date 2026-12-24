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
import online.hegner.mwapigen.wikipedia.action.parameters.ChecktokenType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Check the validity of a token from
 * <kbd>[[Special:ApiHelp/query+tokens|action=query&meta=tokens]]</kbd>.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Checktoken">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Checktoken</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiCheckToken.php">includes/Api/ApiCheckToken.php</a>
 */
public class Checktoken implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param token Token to test.
	 * @param type Type of token being tested.
	 */
	public static Checktoken create(@NonNull String token, @NonNull ChecktokenType type) {
		return new Checktoken(token, type);
	}

	private Checktoken(@NonNull String token, @NonNull ChecktokenType type) {
		this.token = token;
		this.type = type;
	}

	private @Nullable Long maxtokenage;
	private String token;
	private ChecktokenType type;

	/** Maximum allowed age of the token, in seconds. */
	public Checktoken maxtokenage(Long maxtokenage) {
		this.maxtokenage = maxtokenage;
		return this;
	}

	/** Maximum allowed age of the token, in seconds. */
	public @Nullable Long getMaxtokenage() {
		return this.maxtokenage;
	}

	/** Token to test. */
	public String getToken() {
		return this.token;
	}

	/** Type of token being tested. */
	public ChecktokenType getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Checktoken(");
		{
			var __value_maxtokenage = maxtokenage;
			if (__value_maxtokenage != null) {
				sb.append("maxtokenage").append("=").append(__value_maxtokenage.toString());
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
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type").append("=").append(__value_type.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_maxtokenage = maxtokenage;
			if (__value_maxtokenage != null) {
				ctx.addParameter("maxtokenage", __value_maxtokenage.toString());
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("type", __value_type.getJsonValue());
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
			c.accept(Checktoken.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Checktoken.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

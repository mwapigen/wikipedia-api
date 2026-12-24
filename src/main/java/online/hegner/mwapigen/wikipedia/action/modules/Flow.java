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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Allows actions to be taken on Structured Discussions pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API">https://www.mediawiki.org/wiki/Extension:Flow/API</a>
 */
public class Flow implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param submodule The Structured Discussions submodule to invoke.
	 */
	public static Flow create(@NonNull FlowSubmoduleModule<?> submodule) {
		return new Flow(submodule);
	}

	private Flow(@NonNull FlowSubmoduleModule<?> submodule) {
		this.submodule = FlowSubmodule.createSubmodule(submodule);
	}

	private @Nullable String page;
	private FlowSubmoduleSubmodule submodule;
	private @Nullable String token;

	/** The page to take the action on. */
	public Flow page(String page) {
		this.page = page;
		return this;
	}

	/** The page to take the action on. */
	public @Nullable String getPage() {
		return this.page;
	}

	/** The Structured Discussions submodule to invoke. */
	public FlowSubmoduleSubmodule getSubmodule() {
		return this.submodule;
	}

	/** A token retrieved from [[Special:ApiHelp/query+tokens|action=query&meta=tokens]] */
	public Flow token(String token) {
		this.token = token;
		return this;
	}

	/** A token retrieved from [[Special:ApiHelp/query+tokens|action=query&meta=tokens]] */
	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Flow(");
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("page").append("=").append(__value_page);
				sb.append(", ");
			}
		}
		{
			var __value_submodule = submodule;
			if (__value_submodule != null) {
				sb.append("submodule").append("=").append(__value_submodule.getValue().toString());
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
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("page", __value_page);
			}
		}
		{
			var __value_submodule = submodule;
			if (__value_submodule != null) {
				ctx.addParameter("submodule", __value_submodule.getKey().getJsonValue());
				var subCtx = ctx;
				__value_submodule.getValue().buildRequest(subCtx);
			}
		}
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
			c.accept(Flow.this);
			if (submodule != null) {
				submodule.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Flow.this);
			if (submodule != null) {
				value = reduce.apply(value, submodule.getValue().builder().mapReduce(map, reduce));
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

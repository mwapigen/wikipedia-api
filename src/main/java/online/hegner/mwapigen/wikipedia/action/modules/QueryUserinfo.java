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
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUserinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Get information about the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Userinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Userinfo</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryUserInfo.php">includes/Api/ApiQueryUserInfo.php</a>
 */
public class QueryUserinfo implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryUserinfo create() {
		return new QueryUserinfo();
	}

	private QueryUserinfo() {}

	private @Nullable String attachedwiki;
	private @Nullable List<QueryUserinfoProp> prop;

	/**
	 * With <kbd>uiprop=centralids</kbd>, indicate whether the user is attached with the wiki
	 * identified by this ID.
	 */
	public QueryUserinfo attachedwiki(String attachedwiki) {
		this.attachedwiki = attachedwiki;
		return this;
	}

	/**
	 * With <kbd>uiprop=centralids</kbd>, indicate whether the user is attached with the wiki
	 * identified by this ID.
	 */
	public @Nullable String getAttachedwiki() {
		return this.attachedwiki;
	}

	/** Which pieces of information to include: */
	public QueryUserinfo prop(QueryUserinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public QueryUserinfo prop(QueryUserinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to include: */
	public @Nullable List<QueryUserinfoProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("userinfo");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryUserinfo(");
		{
			var __value_attachedwiki = attachedwiki;
			if (__value_attachedwiki != null) {
				sb.append("uiattachedwiki").append("=").append(__value_attachedwiki);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("uiprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_attachedwiki = attachedwiki;
			if (__value_attachedwiki != null) {
				ctx.addParameter("uiattachedwiki", __value_attachedwiki);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"uiprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(QueryUserinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryUserinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

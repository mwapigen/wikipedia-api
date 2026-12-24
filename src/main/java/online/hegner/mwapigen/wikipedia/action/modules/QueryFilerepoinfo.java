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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryFilerepoinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Return meta information about image repositories configured on the wiki.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Filerepoinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Filerepoinfo</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryFileRepoInfo.php">includes/Api/ApiQueryFileRepoInfo.php</a>
 */
public class QueryFilerepoinfo implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryFilerepoinfo create() {
		return new QueryFilerepoinfo();
	}

	private QueryFilerepoinfo() {}

	private @Nullable List<QueryFilerepoinfoProp> prop;

	/** Which repository properties to get (properties available may vary on other wikis). */
	public QueryFilerepoinfo prop(QueryFilerepoinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which repository properties to get (properties available may vary on other wikis). */
	public QueryFilerepoinfo prop(QueryFilerepoinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which repository properties to get (properties available may vary on other wikis). */
	public @Nullable List<QueryFilerepoinfoProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("filerepoinfo");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryFilerepoinfo(");
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("friprop")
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
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("friprop", __supported);
				});
				ctx.addParameter(
						"friprop",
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
			c.accept(QueryFilerepoinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryFilerepoinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

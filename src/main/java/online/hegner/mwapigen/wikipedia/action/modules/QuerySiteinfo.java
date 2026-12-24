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
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySiteinfoFilteriw;
import online.hegner.mwapigen.wikipedia.action.parameters.QuerySiteinfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Return general information about the site.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Siteinfo">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Siteinfo</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQuerySiteinfo.php">includes/Api/ApiQuerySiteinfo.php</a>
 */
public class QuerySiteinfo implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QuerySiteinfo create() {
		return new QuerySiteinfo();
	}

	private QuerySiteinfo() {}

	private @Nullable QuerySiteinfoFilteriw filteriw;
	private @Nullable String inlanguagecode;
	private @Nullable Boolean numberingroup;
	private @Nullable List<QuerySiteinfoProp> prop;
	private @Nullable Boolean showalldb;

	/** Return only local or only nonlocal entries of the interwiki map. */
	public QuerySiteinfo filteriw(QuerySiteinfoFilteriw filteriw) {
		this.filteriw = filteriw;
		return this;
	}

	/** Return only local or only nonlocal entries of the interwiki map. */
	public @Nullable QuerySiteinfoFilteriw getFilteriw() {
		return this.filteriw;
	}

	/** Language code for localised language names (best effort) and skin names. */
	public QuerySiteinfo inlanguagecode(String inlanguagecode) {
		this.inlanguagecode = inlanguagecode;
		return this;
	}

	/** Language code for localised language names (best effort) and skin names. */
	public @Nullable String getInlanguagecode() {
		return this.inlanguagecode;
	}

	/** Lists the number of users in user groups. */
	public QuerySiteinfo numberingroup(Boolean numberingroup) {
		this.numberingroup = numberingroup;
		return this;
	}

	/** Lists the number of users in user groups. */
	public @Nullable Boolean getNumberingroup() {
		return this.numberingroup;
	}

	/** Which information to get: */
	public QuerySiteinfo prop(QuerySiteinfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which information to get: */
	public QuerySiteinfo prop(QuerySiteinfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which information to get: */
	public @Nullable List<QuerySiteinfoProp> getProp() {
		return this.prop;
	}

	/** List all database servers, not just the one lagging the most. */
	public QuerySiteinfo showalldb(Boolean showalldb) {
		this.showalldb = showalldb;
		return this;
	}

	/** List all database servers, not just the one lagging the most. */
	public @Nullable Boolean getShowalldb() {
		return this.showalldb;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("siteinfo");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QuerySiteinfo(");
		{
			var __value_filteriw = filteriw;
			if (__value_filteriw != null) {
				sb.append("sifilteriw").append("=").append(__value_filteriw.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_inlanguagecode = inlanguagecode;
			if (__value_inlanguagecode != null) {
				sb.append("siinlanguagecode").append("=").append(__value_inlanguagecode);
				sb.append(", ");
			}
		}
		{
			var __value_numberingroup = numberingroup;
			if (__value_numberingroup != null) {
				sb.append("sinumberingroup").append("=").append(__value_numberingroup.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("siprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_showalldb = showalldb;
			if (__value_showalldb != null) {
				sb.append("sishowalldb").append("=").append(__value_showalldb.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_filteriw = filteriw;
			if (__value_filteriw != null) {
				ctx.addParameter("sifilteriw", __value_filteriw.getJsonValue());
			}
		}
		{
			var __value_inlanguagecode = inlanguagecode;
			if (__value_inlanguagecode != null) {
				ctx.addParameter("siinlanguagecode", __value_inlanguagecode);
			}
		}
		{
			var __value_numberingroup = numberingroup;
			if (__value_numberingroup != null) {
				ctx.addParameter("sinumberingroup", __value_numberingroup.toString());
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"siprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_showalldb = showalldb;
			if (__value_showalldb != null) {
				ctx.addParameter("sishowalldb", __value_showalldb.toString());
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
			c.accept(QuerySiteinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QuerySiteinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

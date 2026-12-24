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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryUnreadnotificationpagesWikis;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Get pages for which there are unread notifications for the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API">https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API</a>
 */
public class QueryUnreadnotificationpages
		implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryUnreadnotificationpages create() {
		return new QueryUnreadnotificationpages();
	}

	private QueryUnreadnotificationpages() {}

	private @Nullable Boolean grouppages;
	private @Nullable Integer limit;
	private @Nullable List<QueryUnreadnotificationpagesWikis> wikis;

	/**
	 * Group talk pages together with their subject page, and group notifications not associated
	 * with a page together with the current user's user page.
	 */
	public QueryUnreadnotificationpages grouppages(Boolean grouppages) {
		this.grouppages = grouppages;
		return this;
	}

	/**
	 * Group talk pages together with their subject page, and group notifications not associated
	 * with a page together with the current user's user page.
	 */
	public @Nullable Boolean getGrouppages() {
		return this.grouppages;
	}

	/** The maximum number of pages to return. */
	public QueryUnreadnotificationpages limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of pages to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/**
	 * List of wikis to fetch pages with unread notifications from (defaults to only current wiki).
	 */
	public QueryUnreadnotificationpages wikis(QueryUnreadnotificationpagesWikis wikis) {
		this.wikis = List.of(wikis);
		return this;
	}

	/**
	 * List of wikis to fetch pages with unread notifications from (defaults to only current wiki).
	 */
	public QueryUnreadnotificationpages wikis(QueryUnreadnotificationpagesWikis... wikis) {
		this.wikis = List.of(wikis);
		return this;
	}

	/**
	 * List of wikis to fetch pages with unread notifications from (defaults to only current wiki).
	 */
	public @Nullable List<QueryUnreadnotificationpagesWikis> getWikis() {
		return this.wikis;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("unreadnotificationpages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryUnreadnotificationpages(");
		{
			var __value_grouppages = grouppages;
			if (__value_grouppages != null) {
				sb.append("unpgrouppages").append("=").append(__value_grouppages.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("unplimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_wikis = wikis;
			if (__value_wikis != null) {
				sb.append("unpwikis")
						.append("=")
						.append(
								__value_wikis.stream()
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
			var __value_grouppages = grouppages;
			if (__value_grouppages != null) {
				ctx.addParameter("unpgrouppages", __value_grouppages.toString());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("unplimit", __value_limit.toString());
			}
		}
		{
			var __value_wikis = wikis;
			if (__value_wikis != null) {
				ctx.addParameter(
						"unpwikis",
						__value_wikis.stream()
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
			c.accept(QueryUnreadnotificationpages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryUnreadnotificationpages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/** Query message group stats. */
public class QueryMessagegroupstats implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	/**
	 * @param group Message group ID. See
	 *	 <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public static QueryMessagegroupstats create(@NonNull String group) {
		return new QueryMessagegroupstats(group);
	}

	private QueryMessagegroupstats(@NonNull String group) {
		this.group = group;
	}

	private String group;
	private @Nullable String offset;
	private @Nullable Boolean suppresscomplete;
	private @Nullable Boolean suppressempty;

	/**
	 * Message group ID. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public String getGroup() {
		return this.group;
	}

	public QueryMessagegroupstats offset(String offset) {
		this.offset = offset;
		return this;
	}

	public @Nullable String getOffset() {
		return this.offset;
	}

	/** Do not display languages which have completed translation */
	public QueryMessagegroupstats suppresscomplete(Boolean suppresscomplete) {
		this.suppresscomplete = suppresscomplete;
		return this;
	}

	/** Do not display languages which have completed translation */
	public @Nullable Boolean getSuppresscomplete() {
		return this.suppresscomplete;
	}

	/** Do not display languages which do not have any translations */
	public QueryMessagegroupstats suppressempty(Boolean suppressempty) {
		this.suppressempty = suppressempty;
		return this;
	}

	/** Do not display languages which do not have any translations */
	public @Nullable Boolean getSuppressempty() {
		return this.suppressempty;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("messagegroupstats");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryMessagegroupstats(");
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("mgsgroup").append("=").append(__value_group);
				sb.append(", ");
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				sb.append("mgsoffset").append("=").append(__value_offset);
				sb.append(", ");
			}
		}
		{
			var __value_suppresscomplete = suppresscomplete;
			if (__value_suppresscomplete != null) {
				sb.append("mgssuppresscomplete")
						.append("=")
						.append(__value_suppresscomplete.toString());
				sb.append(", ");
			}
		}
		{
			var __value_suppressempty = suppressempty;
			if (__value_suppressempty != null) {
				sb.append("mgssuppressempty").append("=").append(__value_suppressempty.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter("mgsgroup", __value_group);
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				ctx.addParameter("mgsoffset", __value_offset);
			}
		}
		{
			var __value_suppresscomplete = suppresscomplete;
			if (__value_suppresscomplete != null) {
				ctx.addParameter("mgssuppresscomplete", __value_suppresscomplete.toString());
			}
		}
		{
			var __value_suppressempty = suppressempty;
			if (__value_suppressempty != null) {
				ctx.addParameter("mgssuppressempty", __value_suppressempty.toString());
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
			c.accept(QueryMessagegroupstats.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryMessagegroupstats.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

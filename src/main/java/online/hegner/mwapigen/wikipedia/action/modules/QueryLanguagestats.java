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

/** Query language stats. */
public class QueryLanguagestats implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	/**
	 * @param language Language code.
	 */
	public static QueryLanguagestats create(@NonNull String language) {
		return new QueryLanguagestats(language);
	}

	private QueryLanguagestats(@NonNull String language) {
		this.language = language;
	}

	private @Nullable String group;
	private String language;
	private @Nullable String offset;
	private @Nullable Boolean suppresscomplete;
	private @Nullable Boolean suppressempty;

	/**
	 * Message group ID. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public QueryLanguagestats group(String group) {
		this.group = group;
		return this;
	}

	/**
	 * Message group ID. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public @Nullable String getGroup() {
		return this.group;
	}

	/** Language code. */
	public String getLanguage() {
		return this.language;
	}

	public QueryLanguagestats offset(String offset) {
		this.offset = offset;
		return this;
	}

	public @Nullable String getOffset() {
		return this.offset;
	}

	/** Do not include groups with complete translations. */
	public QueryLanguagestats suppresscomplete(Boolean suppresscomplete) {
		this.suppresscomplete = suppresscomplete;
		return this;
	}

	/** Do not include groups with complete translations. */
	public @Nullable Boolean getSuppresscomplete() {
		return this.suppresscomplete;
	}

	/** Do not include groups with no translations. */
	public QueryLanguagestats suppressempty(Boolean suppressempty) {
		this.suppressempty = suppressempty;
		return this;
	}

	/** Do not include groups with no translations. */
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
		var value = response.path("languagestats");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryLanguagestats(");
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("lsgroup").append("=").append(__value_group);
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("lslanguage").append("=").append(__value_language);
				sb.append(", ");
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				sb.append("lsoffset").append("=").append(__value_offset);
				sb.append(", ");
			}
		}
		{
			var __value_suppresscomplete = suppresscomplete;
			if (__value_suppresscomplete != null) {
				sb.append("lssuppresscomplete")
						.append("=")
						.append(__value_suppresscomplete.toString());
				sb.append(", ");
			}
		}
		{
			var __value_suppressempty = suppressempty;
			if (__value_suppressempty != null) {
				sb.append("lssuppressempty").append("=").append(__value_suppressempty.toString());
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
				ctx.addParameter("lsgroup", __value_group);
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("lslanguage", __value_language);
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				ctx.addParameter("lsoffset", __value_offset);
			}
		}
		{
			var __value_suppresscomplete = suppresscomplete;
			if (__value_suppresscomplete != null) {
				ctx.addParameter("lssuppresscomplete", __value_suppresscomplete.toString());
			}
		}
		{
			var __value_suppressempty = suppressempty;
			if (__value_suppressempty != null) {
				ctx.addParameter("lssuppressempty", __value_suppressempty.toString());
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
			c.accept(QueryLanguagestats.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryLanguagestats.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

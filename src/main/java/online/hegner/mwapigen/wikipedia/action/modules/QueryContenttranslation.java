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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryContenttranslationType;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryContenttranslationUsecase;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Query Content Translation database for translations. */
public class QueryContenttranslation implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryContenttranslation create() {
		return new QueryContenttranslation();
	}

	private QueryContenttranslation() {}

	private @Nullable Integer limit;
	private @Nullable String offset;
	private @Nullable String sourcesectiontitle;
	private @Nullable String sourcetitle;
	private @Nullable String to;
	private @Nullable String translationid;
	private @Nullable QueryContenttranslationType type;
	private @Nullable QueryContenttranslationUsecase usecase;
	private @Nullable Integer limitOverride;

	/** The maximum number of translations to fetch. */
	public QueryContenttranslation limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of translations to fetch. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Offset into result set (optional). */
	public QueryContenttranslation offset(String offset) {
		this.offset = offset;
		return this;
	}

	/** Offset into result set (optional). */
	public @Nullable String getOffset() {
		return this.offset;
	}

	/** The title of the source section (optional). */
	public QueryContenttranslation sourcesectiontitle(String sourcesectiontitle) {
		this.sourcesectiontitle = sourcesectiontitle;
		return this;
	}

	/** The title of the source section (optional). */
	public @Nullable String getSourcesectiontitle() {
		return this.sourcesectiontitle;
	}

	/** The title of the source page. */
	public QueryContenttranslation sourcetitle(String sourcetitle) {
		this.sourcetitle = sourcetitle;
		return this;
	}

	/** The title of the source page. */
	public @Nullable String getSourcetitle() {
		return this.sourcetitle;
	}

	/** The target language code. */
	public QueryContenttranslation to(String to) {
		this.to = to;
		return this;
	}

	/** The target language code. */
	public @Nullable String getTo() {
		return this.to;
	}

	/** Translation ID. */
	public QueryContenttranslation translationid(String translationid) {
		this.translationid = translationid;
		return this;
	}

	/** Translation ID. */
	public @Nullable String getTranslationid() {
		return this.translationid;
	}

	/** State of the translation. */
	public QueryContenttranslation type(QueryContenttranslationType type) {
		this.type = type;
		return this;
	}

	/** State of the translation. */
	public @Nullable QueryContenttranslationType getType() {
		return this.type;
	}

	/** The usecase for which the translations are being fetched (optional). */
	public QueryContenttranslation usecase(QueryContenttranslationUsecase usecase) {
		this.usecase = usecase;
		return this;
	}

	/** The usecase for which the translations are being fetched (optional). */
	public @Nullable QueryContenttranslationUsecase getUsecase() {
		return this.usecase;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	@Override
	public String continuationKey() {
		return "from";
	}

	@Override
	public @Nullable Long requestedLimit() {
		return limit == null ? null : limit.longValue();
	}

	@Override
	public void applyLimitOverride(@Nullable Integer limit) {
		this.limitOverride = limit;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("contenttranslation");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryContenttranslation(");
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				sb.append("offset").append("=").append(__value_offset);
				sb.append(", ");
			}
		}
		{
			var __value_sourcesectiontitle = sourcesectiontitle;
			if (__value_sourcesectiontitle != null) {
				sb.append("sourcesectiontitle").append("=").append(__value_sourcesectiontitle);
				sb.append(", ");
			}
		}
		{
			var __value_sourcetitle = sourcetitle;
			if (__value_sourcetitle != null) {
				sb.append("sourcetitle").append("=").append(__value_sourcetitle);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("to").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_translationid = translationid;
			if (__value_translationid != null) {
				sb.append("translationid").append("=").append(__value_translationid);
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
		{
			var __value_usecase = usecase;
			if (__value_usecase != null) {
				sb.append("usecase").append("=").append(__value_usecase.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("limit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("limit", "max");
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				ctx.addParameter("offset", __value_offset);
			}
		}
		{
			var __value_sourcesectiontitle = sourcesectiontitle;
			if (__value_sourcesectiontitle != null) {
				ctx.addParameter("sourcesectiontitle", __value_sourcesectiontitle);
			}
		}
		{
			var __value_sourcetitle = sourcetitle;
			if (__value_sourcetitle != null) {
				ctx.addParameter("sourcetitle", __value_sourcetitle);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("to", __value_to);
			}
		}
		{
			var __value_translationid = translationid;
			if (__value_translationid != null) {
				ctx.addParameter("translationid", __value_translationid);
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("type", __value_type.getJsonValue());
			}
		}
		{
			var __value_usecase = usecase;
			if (__value_usecase != null) {
				ctx.addParameter("usecase", __value_usecase.getJsonValue());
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
			c.accept(QueryContenttranslation.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryContenttranslation.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

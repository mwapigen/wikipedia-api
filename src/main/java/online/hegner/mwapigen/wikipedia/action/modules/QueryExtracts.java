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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryExtractsSectionformat;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Returns plain-text or limited HTML extracts of the given pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:TextExtracts#API">https://www.mediawiki.org/wiki/Special:MyLanguage/Extension:TextExtracts#API</a>
 */
public class QueryExtracts implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryExtracts create() {
		return new QueryExtracts();
	}

	private QueryExtracts() {}

	private @Nullable Long chars;
	private @Nullable Boolean intro;
	private @Nullable Integer limit;
	private @Nullable Boolean plaintext;
	private @Nullable QueryExtractsSectionformat sectionformat;
	private @Nullable Long sentences;
	private @Nullable Integer limitOverride;

	/** How many characters to return. Actual text returned might be slightly longer. */
	public QueryExtracts chars(Long chars) {
		this.chars = chars;
		return this;
	}

	/** How many characters to return. Actual text returned might be slightly longer. */
	public @Nullable Long getChars() {
		return this.chars;
	}

	/** Return only content before the first section. */
	public QueryExtracts intro(Boolean intro) {
		this.intro = intro;
		return this;
	}

	/** Return only content before the first section. */
	public @Nullable Boolean getIntro() {
		return this.intro;
	}

	/**
	 * How many extracts to return. (Multiple extracts can only be returned if exintro is set to
	 * true.)
	 */
	public QueryExtracts limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/**
	 * How many extracts to return. (Multiple extracts can only be returned if exintro is set to
	 * true.)
	 */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Return extracts as plain text instead of limited HTML. */
	public QueryExtracts plaintext(Boolean plaintext) {
		this.plaintext = plaintext;
		return this;
	}

	/** Return extracts as plain text instead of limited HTML. */
	public @Nullable Boolean getPlaintext() {
		return this.plaintext;
	}

	/** How to format sections in plaintext mode: */
	public QueryExtracts sectionformat(QueryExtractsSectionformat sectionformat) {
		this.sectionformat = sectionformat;
		return this;
	}

	/** How to format sections in plaintext mode: */
	public @Nullable QueryExtractsSectionformat getSectionformat() {
		return this.sectionformat;
	}

	/** How many sentences to return. */
	public QueryExtracts sentences(Long sentences) {
		this.sentences = sentences;
		return this;
	}

	/** How many sentences to return. */
	public @Nullable Long getSentences() {
		return this.sentences;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "excontinue";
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
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("extracts");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryExtracts(");
		{
			var __value_chars = chars;
			if (__value_chars != null) {
				sb.append("exchars").append("=").append(__value_chars.toString());
				sb.append(", ");
			}
		}
		{
			var __value_intro = intro;
			if (__value_intro != null) {
				sb.append("exintro").append("=").append(__value_intro.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("exlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_plaintext = plaintext;
			if (__value_plaintext != null) {
				sb.append("explaintext").append("=").append(__value_plaintext.toString());
				sb.append(", ");
			}
		}
		{
			var __value_sectionformat = sectionformat;
			if (__value_sectionformat != null) {
				sb.append("exsectionformat")
						.append("=")
						.append(__value_sectionformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_sentences = sentences;
			if (__value_sentences != null) {
				sb.append("exsentences").append("=").append(__value_sentences.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_chars = chars;
			if (__value_chars != null) {
				ctx.addParameter("exchars", __value_chars.toString());
			}
		}
		{
			var __value_intro = intro;
			if (__value_intro != null) {
				ctx.addParameter("exintro", __value_intro.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("exlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("exlimit", "max");
		}
		{
			var __value_plaintext = plaintext;
			if (__value_plaintext != null) {
				ctx.addParameter("explaintext", __value_plaintext.toString());
			}
		}
		{
			var __value_sectionformat = sectionformat;
			if (__value_sectionformat != null) {
				ctx.addParameter("exsectionformat", __value_sectionformat.getJsonValue());
			}
		}
		{
			var __value_sentences = sentences;
			if (__value_sentences != null) {
				ctx.addParameter("exsentences", __value_sentences.toString());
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
			c.accept(QueryExtracts.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryExtracts.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

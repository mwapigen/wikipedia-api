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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetclaimTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Creates or updates an entire Statement or Claim. */
public class Wbsetclaim implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param claim Statement or Claim serialization
	 */
	public static Wbsetclaim create(@NonNull String claim) {
		return new Wbsetclaim(claim);
	}

	private Wbsetclaim(@NonNull String claim) {
		this.claim = claim;
	}

	private @Nullable Long baserevid;
	private @Nullable Boolean bot;
	private String claim;
	private @Nullable Boolean ignoreduplicatemainsnak;
	private @Nullable Long index;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private @Nullable String summary;
	private @Nullable List<WbsetclaimTags> tags;
	private @Nullable String token;

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public Wbsetclaim baserevid(Long baserevid) {
		this.baserevid = baserevid;
		return this;
	}

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public @Nullable Long getBaserevid() {
		return this.baserevid;
	}

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "{{int:group-bot}}".
	 */
	public Wbsetclaim bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "{{int:group-bot}}".
	 */
	public @Nullable Boolean getBot() {
		return this.bot;
	}

	/** Statement or Claim serialization */
	public String getClaim() {
		return this.claim;
	}

	/**
	 * If this is true, and the entity already has a claim with the same main snak as the claim
	 * being sent in the request, then the request is ignored
	 */
	public Wbsetclaim ignoreduplicatemainsnak(Boolean ignoreduplicatemainsnak) {
		this.ignoreduplicatemainsnak = ignoreduplicatemainsnak;
		return this;
	}

	/**
	 * If this is true, and the entity already has a claim with the same main snak as the claim
	 * being sent in the request, then the request is ignored
	 */
	public @Nullable Boolean getIgnoreduplicatemainsnak() {
		return this.ignoreduplicatemainsnak;
	}

	/**
	 * The index within the entity's list of statements to move the statement to. Optional. Be aware
	 * that when setting an index that specifies a position not next to a statement whose main snak
	 * does not feature the same property, the whole group of statements whose main snaks feature
	 * the same property is moved. When not provided, an existing statement will stay in place while
	 * a new statement will be appended to the last one whose main snak features the same property.
	 */
	public Wbsetclaim index(Long index) {
		this.index = index;
		return this;
	}

	/**
	 * The index within the entity's list of statements to move the statement to. Optional. Be aware
	 * that when setting an index that specifies a position not next to a statement whose main snak
	 * does not feature the same property, the whole group of statements whose main snaks feature
	 * the same property is moved. When not provided, an existing statement will stay in place while
	 * a new statement will be appended to the last one whose main snak features the same property.
	 */
	public @Nullable Long getIndex() {
		return this.index;
	}

	public Wbsetclaim returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbsetclaim returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbsetclaim returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbsetclaim summary(String summary) {
		this.summary = summary;
		return this;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public @Nullable String getSummary() {
		return this.summary;
	}

	/** Change tags to apply to the revision. */
	public Wbsetclaim tags(WbsetclaimTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wbsetclaim tags(WbsetclaimTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WbsetclaimTags> getTags() {
		return this.tags;
	}

	public Wbsetclaim token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbsetclaim(");
		{
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				sb.append("baserevid").append("=").append(__value_baserevid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_claim = claim;
			if (__value_claim != null) {
				sb.append("claim").append("=").append(__value_claim);
				sb.append(", ");
			}
		}
		{
			var __value_ignoreduplicatemainsnak = ignoreduplicatemainsnak;
			if (__value_ignoreduplicatemainsnak != null) {
				sb.append("ignoreduplicatemainsnak")
						.append("=")
						.append(__value_ignoreduplicatemainsnak.toString());
				sb.append(", ");
			}
		}
		{
			var __value_index = index;
			if (__value_index != null) {
				sb.append("index").append("=").append(__value_index.toString());
				sb.append(", ");
			}
		}
		{
			var __value_returnto = returnto;
			if (__value_returnto != null) {
				sb.append("returnto").append("=").append(__value_returnto);
				sb.append(", ");
			}
		}
		{
			var __value_returntoanchor = returntoanchor;
			if (__value_returntoanchor != null) {
				sb.append("returntoanchor").append("=").append(__value_returntoanchor);
				sb.append(", ");
			}
		}
		{
			var __value_returntoquery = returntoquery;
			if (__value_returntoquery != null) {
				sb.append("returntoquery").append("=").append(__value_returntoquery);
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(
								__value_tags.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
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
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				ctx.addParameter("baserevid", __value_baserevid.toString());
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				ctx.addParameter("bot", __value_bot.toString());
			}
		}
		{
			var __value_claim = claim;
			if (__value_claim != null) {
				ctx.addParameter("claim", __value_claim);
			}
		}
		{
			var __value_ignoreduplicatemainsnak = ignoreduplicatemainsnak;
			if (__value_ignoreduplicatemainsnak != null) {
				ctx.addParameter(
						"ignoreduplicatemainsnak", __value_ignoreduplicatemainsnak.toString());
			}
		}
		{
			var __value_index = index;
			if (__value_index != null) {
				ctx.addParameter("index", __value_index.toString());
			}
		}
		{
			var __value_returnto = returnto;
			if (__value_returnto != null) {
				ctx.addParameter("returnto", __value_returnto);
			}
		}
		{
			var __value_returntoanchor = returntoanchor;
			if (__value_returntoanchor != null) {
				ctx.addParameter("returntoanchor", __value_returntoanchor);
			}
		}
		{
			var __value_returntoquery = returntoquery;
			if (__value_returntoquery != null) {
				ctx.addParameter("returntoquery", __value_returntoquery);
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				__value_tags.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("tags", __supported);
				});
				ctx.addParameter(
						"tags",
						__value_tags.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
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
			c.accept(Wbsetclaim.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsetclaim.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

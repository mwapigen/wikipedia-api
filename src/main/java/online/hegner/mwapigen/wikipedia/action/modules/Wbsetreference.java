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
import online.hegner.mwapigen.wikipedia.action.parameters.WbsetreferenceTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Creates a reference or sets the value of an existing one. */
public class Wbsetreference
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param snaks The snaks to set the reference to. JSON object with property IDs pointing to
	 *	 arrays containing the snaks for that property
	 * @param statement A GUID identifying the statement for which a reference is being set
	 */
	public static Wbsetreference create(@NonNull String snaks, @NonNull String statement) {
		return new Wbsetreference(snaks, statement);
	}

	private Wbsetreference(@NonNull String snaks, @NonNull String statement) {
		this.snaks = snaks;
		this.statement = statement;
	}

	private @Nullable Long baserevid;
	private @Nullable Boolean bot;
	private @Nullable Long index;
	private @Nullable String reference;
	private @Nullable String returnto;
	private @Nullable String returntoanchor;
	private @Nullable String returntoquery;
	private String snaks;
	private @Nullable String snaksOrder;
	private String statement;
	private @Nullable String summary;
	private @Nullable List<WbsetreferenceTags> tags;
	private @Nullable String token;

	/**
	 * The numeric identifier for the revision to base the modification on. This is used for
	 * detecting conflicts during save.
	 */
	public Wbsetreference baserevid(Long baserevid) {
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
	 * "bot".
	 */
	public Wbsetreference bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/**
	 * Mark this edit as bot. This URL flag will only be respected if the user belongs to the group
	 * "bot".
	 */
	public @Nullable Boolean getBot() {
		return this.bot;
	}

	/**
	 * The index within the statement's list of references where to move the reference to. Optional.
	 * When not provided, an existing reference will stay in place while a new reference will be
	 * appended.
	 */
	public Wbsetreference index(Long index) {
		this.index = index;
		return this;
	}

	/**
	 * The index within the statement's list of references where to move the reference to. Optional.
	 * When not provided, an existing reference will stay in place while a new reference will be
	 * appended.
	 */
	public @Nullable Long getIndex() {
		return this.index;
	}

	/**
	 * A hash of the reference that should be updated. Optional. When not provided, a new reference
	 * is created
	 */
	public Wbsetreference reference(String reference) {
		this.reference = reference;
		return this;
	}

	/**
	 * A hash of the reference that should be updated. Optional. When not provided, a new reference
	 * is created
	 */
	public @Nullable String getReference() {
		return this.reference;
	}

	public Wbsetreference returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	public @Nullable String getReturnto() {
		return this.returnto;
	}

	public Wbsetreference returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	public @Nullable String getReturntoanchor() {
		return this.returntoanchor;
	}

	public Wbsetreference returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	public @Nullable String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * The snaks to set the reference to. JSON object with property IDs pointing to arrays
	 * containing the snaks for that property
	 */
	public String getSnaks() {
		return this.snaks;
	}

	/** The order of the snaks. JSON array of property ID strings */
	public Wbsetreference snaksOrder(String snaksOrder) {
		this.snaksOrder = snaksOrder;
		return this;
	}

	/** The order of the snaks. JSON array of property ID strings */
	public @Nullable String getSnaksOrder() {
		return this.snaksOrder;
	}

	/** A GUID identifying the statement for which a reference is being set */
	public String getStatement() {
		return this.statement;
	}

	/**
	 * Summary for the edit. Will be prepended by an automatically generated comment. The length
	 * limit of the autocomment together with the summary is 260 characters. Be aware that
	 * everything above that limit will be cut off.
	 */
	public Wbsetreference summary(String summary) {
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
	public Wbsetreference tags(WbsetreferenceTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wbsetreference tags(WbsetreferenceTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WbsetreferenceTags> getTags() {
		return this.tags;
	}

	public Wbsetreference token(String token) {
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
		var sb = new StringBuilder().append("Wbsetreference(");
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
			var __value_index = index;
			if (__value_index != null) {
				sb.append("index").append("=").append(__value_index.toString());
				sb.append(", ");
			}
		}
		{
			var __value_reference = reference;
			if (__value_reference != null) {
				sb.append("reference").append("=").append(__value_reference);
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
			var __value_snaks = snaks;
			if (__value_snaks != null) {
				sb.append("snaks").append("=").append(__value_snaks);
				sb.append(", ");
			}
		}
		{
			var __value_snaksOrder = snaksOrder;
			if (__value_snaksOrder != null) {
				sb.append("snaks-order").append("=").append(__value_snaksOrder);
				sb.append(", ");
			}
		}
		{
			var __value_statement = statement;
			if (__value_statement != null) {
				sb.append("statement").append("=").append(__value_statement);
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
			var __value_index = index;
			if (__value_index != null) {
				ctx.addParameter("index", __value_index.toString());
			}
		}
		{
			var __value_reference = reference;
			if (__value_reference != null) {
				ctx.addParameter("reference", __value_reference);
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
			var __value_snaks = snaks;
			if (__value_snaks != null) {
				ctx.addParameter("snaks", __value_snaks);
			}
		}
		{
			var __value_snaksOrder = snaksOrder;
			if (__value_snaksOrder != null) {
				ctx.addParameter("snaks-order", __value_snaksOrder);
			}
		}
		{
			var __value_statement = statement;
			if (__value_statement != null) {
				ctx.addParameter("statement", __value_statement);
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
			c.accept(Wbsetreference.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbsetreference.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

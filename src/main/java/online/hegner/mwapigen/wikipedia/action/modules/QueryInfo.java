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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryInfoEditintrostyle;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryInfoProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryInfoTestactionsdetail;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;

/**
 * Get basic page information.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Info">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Info</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryInfo.php">includes/Api/ApiQueryInfo.php</a>
 */
public class QueryInfo implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryInfo create() {
		return new QueryInfo();
	}

	private QueryInfo() {}

	private @Nullable Boolean defaultlinkcaption;
	private @Nullable String editintrocustom;
	private @Nullable List<String> editintroskip;
	private @Nullable QueryInfoEditintrostyle editintrostyle;
	private @Nullable String linkcontext;
	private @Nullable String preloadcustom;
	private @Nullable Boolean preloadnewsection;
	private @Nullable List<String> preloadparams;
	private @Nullable List<QueryInfoProp> prop;
	private @Nullable List<String> testactions;
	private @Nullable Boolean testactionsautocreate;
	private @Nullable QueryInfoTestactionsdetail testactionsdetail;

	/**
	 * Whether to consider the links as having a default caption (caption is a suffix of link target
	 * and preceded by slash, colon or start-of-string). It can have impact on the returned link
	 * classes.
	 */
	public QueryInfo defaultlinkcaption(Boolean defaultlinkcaption) {
		this.defaultlinkcaption = defaultlinkcaption;
		return this;
	}

	/**
	 * Whether to consider the links as having a default caption (caption is a suffix of link target
	 * and preceded by slash, colon or start-of-string). It can have impact on the returned link
	 * classes.
	 */
	public @Nullable Boolean getDefaultlinkcaption() {
		return this.defaultlinkcaption;
	}

	/** Title of a custom page to use as an additional intro message. */
	public QueryInfo editintrocustom(String editintrocustom) {
		this.editintrocustom = editintrocustom;
		return this;
	}

	/** Title of a custom page to use as an additional intro message. */
	public @Nullable String getEditintrocustom() {
		return this.editintrocustom;
	}

	/**
	 * List of intro messages to remove from the response. Use this if a specific message is not
	 * relevant to your tool, or if the information is conveyed in a different way.
	 */
	public QueryInfo editintroskip(String editintroskip) {
		this.editintroskip = List.of(editintroskip);
		return this;
	}

	/**
	 * List of intro messages to remove from the response. Use this if a specific message is not
	 * relevant to your tool, or if the information is conveyed in a different way.
	 */
	public QueryInfo editintroskip(String... editintroskip) {
		this.editintroskip = List.of(editintroskip);
		return this;
	}

	/**
	 * List of intro messages to remove from the response. Use this if a specific message is not
	 * relevant to your tool, or if the information is conveyed in a different way.
	 */
	public @Nullable List<String> getEditintroskip() {
		return this.editintroskip;
	}

	/**
	 * Some intro messages come with optional wrapper frames. Use <kbd>moreframes</kbd> to include
	 * them or <kbd>lessframes</kbd> to omit them.
	 */
	public QueryInfo editintrostyle(QueryInfoEditintrostyle editintrostyle) {
		this.editintrostyle = editintrostyle;
		return this;
	}

	/**
	 * Some intro messages come with optional wrapper frames. Use <kbd>moreframes</kbd> to include
	 * them or <kbd>lessframes</kbd> to omit them.
	 */
	public @Nullable QueryInfoEditintrostyle getEditintrostyle() {
		return this.editintrostyle;
	}

	/**
	 * The context title to use when determining extra CSS classes (e.g. link colors) when
	 * <var>inprop</var> contains <var>linkclasses</var>.
	 */
	public QueryInfo linkcontext(String linkcontext) {
		this.linkcontext = linkcontext;
		return this;
	}

	/**
	 * The context title to use when determining extra CSS classes (e.g. link colors) when
	 * <var>inprop</var> contains <var>linkclasses</var>.
	 */
	public @Nullable String getLinkcontext() {
		return this.linkcontext;
	}

	/** Title of a custom page to use as preloaded content. */
	public QueryInfo preloadcustom(String preloadcustom) {
		this.preloadcustom = preloadcustom;
		return this;
	}

	/** Title of a custom page to use as preloaded content. */
	public @Nullable String getPreloadcustom() {
		return this.preloadcustom;
	}

	/** Return preloaded content for a new section on the page, rather than a new page. */
	public QueryInfo preloadnewsection(Boolean preloadnewsection) {
		this.preloadnewsection = preloadnewsection;
		return this;
	}

	/** Return preloaded content for a new section on the page, rather than a new page. */
	public @Nullable Boolean getPreloadnewsection() {
		return this.preloadnewsection;
	}

	/** Parameters for the custom page being used as preloaded content. */
	public QueryInfo preloadparams(String preloadparams) {
		this.preloadparams = List.of(preloadparams);
		return this;
	}

	/** Parameters for the custom page being used as preloaded content. */
	public QueryInfo preloadparams(String... preloadparams) {
		this.preloadparams = List.of(preloadparams);
		return this;
	}

	/** Parameters for the custom page being used as preloaded content. */
	public @Nullable List<String> getPreloadparams() {
		return this.preloadparams;
	}

	/** Which additional properties to get: */
	public QueryInfo prop(QueryInfoProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get: */
	public QueryInfo prop(QueryInfoProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which additional properties to get: */
	public @Nullable List<QueryInfoProp> getProp() {
		return this.prop;
	}

	/** Test whether the current user can perform certain actions on the page. */
	public QueryInfo testactions(String testactions) {
		this.testactions = List.of(testactions);
		return this;
	}

	/** Test whether the current user can perform certain actions on the page. */
	public QueryInfo testactions(String... testactions) {
		this.testactions = List.of(testactions);
		return this;
	}

	/** Test whether the current user can perform certain actions on the page. */
	public @Nullable List<String> getTestactions() {
		return this.testactions;
	}

	/**
	 * Test whether performing <var>intestactions</var> would automatically create a temporary
	 * account.
	 */
	public QueryInfo testactionsautocreate(Boolean testactionsautocreate) {
		this.testactionsautocreate = testactionsautocreate;
		return this;
	}

	/**
	 * Test whether performing <var>intestactions</var> would automatically create a temporary
	 * account.
	 */
	public @Nullable Boolean getTestactionsautocreate() {
		return this.testactionsautocreate;
	}

	/**
	 * Detail level for <var>intestactions</var>. Use the [[Special:ApiHelp/main|main module]]'s
	 * <var>errorformat</var> and <var>errorlang</var> parameters to control the format of the
	 * messages returned.
	 */
	public QueryInfo testactionsdetail(QueryInfoTestactionsdetail testactionsdetail) {
		this.testactionsdetail = testactionsdetail;
		return this;
	}

	/**
	 * Detail level for <var>intestactions</var>. Use the [[Special:ApiHelp/main|main module]]'s
	 * <var>errorformat</var> and <var>errorlang</var> parameters to control the format of the
	 * messages returned.
	 */
	public @Nullable QueryInfoTestactionsdetail getTestactionsdetail() {
		return this.testactionsdetail;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "incontinue";
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("info");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryInfo(");
		{
			var __value_defaultlinkcaption = defaultlinkcaption;
			if (__value_defaultlinkcaption != null) {
				sb.append("indefaultlinkcaption")
						.append("=")
						.append(__value_defaultlinkcaption.toString());
				sb.append(", ");
			}
		}
		{
			var __value_editintrocustom = editintrocustom;
			if (__value_editintrocustom != null) {
				sb.append("ineditintrocustom").append("=").append(__value_editintrocustom);
				sb.append(", ");
			}
		}
		{
			var __value_editintroskip = editintroskip;
			if (__value_editintroskip != null) {
				sb.append("ineditintroskip")
						.append("=")
						.append(
								__value_editintroskip.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_editintrostyle = editintrostyle;
			if (__value_editintrostyle != null) {
				sb.append("ineditintrostyle")
						.append("=")
						.append(__value_editintrostyle.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_linkcontext = linkcontext;
			if (__value_linkcontext != null) {
				sb.append("inlinkcontext").append("=").append(__value_linkcontext);
				sb.append(", ");
			}
		}
		{
			var __value_preloadcustom = preloadcustom;
			if (__value_preloadcustom != null) {
				sb.append("inpreloadcustom").append("=").append(__value_preloadcustom);
				sb.append(", ");
			}
		}
		{
			var __value_preloadnewsection = preloadnewsection;
			if (__value_preloadnewsection != null) {
				sb.append("inpreloadnewsection")
						.append("=")
						.append(__value_preloadnewsection.toString());
				sb.append(", ");
			}
		}
		{
			var __value_preloadparams = preloadparams;
			if (__value_preloadparams != null) {
				sb.append("inpreloadparams")
						.append("=")
						.append(
								__value_preloadparams.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("inprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_testactions = testactions;
			if (__value_testactions != null) {
				sb.append("intestactions")
						.append("=")
						.append(
								__value_testactions.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_testactionsautocreate = testactionsautocreate;
			if (__value_testactionsautocreate != null) {
				sb.append("intestactionsautocreate")
						.append("=")
						.append(__value_testactionsautocreate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_testactionsdetail = testactionsdetail;
			if (__value_testactionsdetail != null) {
				sb.append("intestactionsdetail")
						.append("=")
						.append(__value_testactionsdetail.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_defaultlinkcaption = defaultlinkcaption;
			if (__value_defaultlinkcaption != null) {
				ctx.addParameter("indefaultlinkcaption", __value_defaultlinkcaption.toString());
			}
		}
		{
			var __value_editintrocustom = editintrocustom;
			if (__value_editintrocustom != null) {
				ctx.addParameter("ineditintrocustom", __value_editintrocustom);
			}
		}
		{
			var __value_editintroskip = editintroskip;
			if (__value_editintroskip != null) {
				ctx.addParameter(
						"ineditintroskip",
						__value_editintroskip.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_editintrostyle = editintrostyle;
			if (__value_editintrostyle != null) {
				ctx.addParameter("ineditintrostyle", __value_editintrostyle.getJsonValue());
			}
		}
		{
			var __value_linkcontext = linkcontext;
			if (__value_linkcontext != null) {
				ctx.addParameter("inlinkcontext", __value_linkcontext);
			}
		}
		{
			var __value_preloadcustom = preloadcustom;
			if (__value_preloadcustom != null) {
				ctx.addParameter("inpreloadcustom", __value_preloadcustom);
			}
		}
		{
			var __value_preloadnewsection = preloadnewsection;
			if (__value_preloadnewsection != null) {
				ctx.addParameter("inpreloadnewsection", __value_preloadnewsection.toString());
			}
		}
		{
			var __value_preloadparams = preloadparams;
			if (__value_preloadparams != null) {
				ctx.addParameter(
						"inpreloadparams",
						__value_preloadparams.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"inprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_testactions = testactions;
			if (__value_testactions != null) {
				ctx.addParameter(
						"intestactions",
						__value_testactions.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_testactionsautocreate = testactionsautocreate;
			if (__value_testactionsautocreate != null) {
				ctx.addParameter(
						"intestactionsautocreate", __value_testactionsautocreate.toString());
			}
		}
		{
			var __value_testactionsdetail = testactionsdetail;
			if (__value_testactionsdetail != null) {
				ctx.addParameter("intestactionsdetail", __value_testactionsdetail.getJsonValue());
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
			c.accept(QueryInfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryInfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryThreadsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryThreadsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/** Show details of LiquidThreads threads. */
public class QueryThreads implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryThreads create() {
		return new QueryThreads();
	}

	private QueryThreads() {}

	private @Nullable List<String> author;
	private @Nullable QueryThreadsDir dir;
	private @Nullable Long endid;
	private @Nullable List<String> id;
	private @Nullable Integer limit;
	private @Nullable List<String> page;
	private @Nullable List<QueryThreadsProp> prop;
	private @Nullable Boolean render;
	private @Nullable Long renderlevel;
	private @Nullable String rendermaxdepth;
	private @Nullable String rendermaxthreadcount;
	private @Nullable String renderstartrepliesat;
	private @Nullable Long renderthreadcount;
	private @Nullable Long renderthreadpos;
	private @Nullable List<String> root;
	private @Nullable Boolean showdeleted;
	private @Nullable Long startid;
	private @Nullable List<String> summary;

	/** Limit results to threads by particular authors. */
	public QueryThreads author(String author) {
		this.author = List.of(author);
		return this;
	}

	/** Limit results to threads by particular authors. */
	public QueryThreads author(String... author) {
		this.author = List.of(author);
		return this;
	}

	/** Limit results to threads by particular authors. */
	public @Nullable List<String> getAuthor() {
		return this.author;
	}

	public QueryThreads dir(QueryThreadsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryThreadsDir getDir() {
		return this.dir;
	}

	/** The thread ID to stop enumerating at. */
	public QueryThreads endid(Long endid) {
		this.endid = endid;
		return this;
	}

	/** The thread ID to stop enumerating at. */
	public @Nullable Long getEndid() {
		return this.endid;
	}

	/** Get threads with the given IDs. */
	public QueryThreads id(String id) {
		this.id = List.of(id);
		return this;
	}

	/** Get threads with the given IDs. */
	public QueryThreads id(String... id) {
		this.id = List.of(id);
		return this;
	}

	/** Get threads with the given IDs. */
	public @Nullable List<String> getId() {
		return this.id;
	}

	/** The maximum number of threads to list. */
	public QueryThreads limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of threads to list. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Limit results to threads on these pages. */
	public QueryThreads page(String page) {
		this.page = List.of(page);
		return this;
	}

	/** Limit results to threads on these pages. */
	public QueryThreads page(String... page) {
		this.page = List.of(page);
		return this;
	}

	/** Limit results to threads on these pages. */
	public @Nullable List<String> getPage() {
		return this.page;
	}

	/** Which properties to get. */
	public QueryThreads prop(QueryThreadsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public QueryThreads prop(QueryThreadsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public @Nullable List<QueryThreadsProp> getProp() {
		return this.prop;
	}

	/** Whether to include the rendered thread in the results. */
	public QueryThreads render(Boolean render) {
		this.render = render;
		return this;
	}

	/** Whether to include the rendered thread in the results. */
	public @Nullable Boolean getRender() {
		return this.render;
	}

	/** When rendering, the level at which to start (for the sake of depth limits, etc.). */
	public QueryThreads renderlevel(Long renderlevel) {
		this.renderlevel = renderlevel;
		return this;
	}

	/** When rendering, the level at which to start (for the sake of depth limits, etc.). */
	public @Nullable Long getRenderlevel() {
		return this.renderlevel;
	}

	/**
	 * When rendering, the maximum depth of replies to show before showing a "Show X replies" link
	 * instead of replies.
	 */
	public QueryThreads rendermaxdepth(String rendermaxdepth) {
		this.rendermaxdepth = rendermaxdepth;
		return this;
	}

	/**
	 * When rendering, the maximum depth of replies to show before showing a "Show X replies" link
	 * instead of replies.
	 */
	public @Nullable String getRendermaxdepth() {
		return this.rendermaxdepth;
	}

	/**
	 * When rendering, the maximum number of replies to show before adding a
	 * "{{int:lqt-thread-show-more}}" link.
	 */
	public QueryThreads rendermaxthreadcount(String rendermaxthreadcount) {
		this.rendermaxthreadcount = rendermaxthreadcount;
		return this;
	}

	/**
	 * When rendering, the maximum number of replies to show before adding a
	 * "{{int:lqt-thread-show-more}}" link.
	 */
	public @Nullable String getRendermaxthreadcount() {
		return this.rendermaxthreadcount;
	}

	/**
	 * When rendering, the point at which to start showing replies (used internally to load extra
	 * replies).
	 */
	public QueryThreads renderstartrepliesat(String renderstartrepliesat) {
		this.renderstartrepliesat = renderstartrepliesat;
		return this;
	}

	/**
	 * When rendering, the point at which to start showing replies (used internally to load extra
	 * replies).
	 */
	public @Nullable String getRenderstartrepliesat() {
		return this.renderstartrepliesat;
	}

	/** When rendering, the number of threads in that level group. */
	public QueryThreads renderthreadcount(Long renderthreadcount) {
		this.renderthreadcount = renderthreadcount;
		return this;
	}

	/** When rendering, the number of threads in that level group. */
	public @Nullable Long getRenderthreadcount() {
		return this.renderthreadcount;
	}

	/**
	 * When rendering, the position of the thread in the group of threads being rendered at that
	 * level (affects display somewhat).
	 */
	public QueryThreads renderthreadpos(Long renderthreadpos) {
		this.renderthreadpos = renderthreadpos;
		return this;
	}

	/**
	 * When rendering, the position of the thread in the group of threads being rendered at that
	 * level (affects display somewhat).
	 */
	public @Nullable Long getRenderthreadpos() {
		return this.renderthreadpos;
	}

	/** Limit results to threads with the given roots. */
	public QueryThreads root(String root) {
		this.root = List.of(root);
		return this;
	}

	/** Limit results to threads with the given roots. */
	public QueryThreads root(String... root) {
		this.root = List.of(root);
		return this;
	}

	/** Limit results to threads with the given roots. */
	public @Nullable List<String> getRoot() {
		return this.root;
	}

	/** Whether or not to show deleted threads. */
	public QueryThreads showdeleted(Boolean showdeleted) {
		this.showdeleted = showdeleted;
		return this;
	}

	/** Whether or not to show deleted threads. */
	public @Nullable Boolean getShowdeleted() {
		return this.showdeleted;
	}

	/** The thread ID to start enumerating from. */
	public QueryThreads startid(Long startid) {
		this.startid = startid;
		return this;
	}

	/** The thread ID to start enumerating from. */
	public @Nullable Long getStartid() {
		return this.startid;
	}

	/** Limit results to threads corresponding to the given summary pages. */
	public QueryThreads summary(String summary) {
		this.summary = List.of(summary);
		return this;
	}

	/** Limit results to threads corresponding to the given summary pages. */
	public QueryThreads summary(String... summary) {
		this.summary = List.of(summary);
		return this;
	}

	/** Limit results to threads corresponding to the given summary pages. */
	public @Nullable List<String> getSummary() {
		return this.summary;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("threads");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryThreads(");
		{
			var __value_author = author;
			if (__value_author != null) {
				sb.append("thauthor")
						.append("=")
						.append(
								__value_author.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("thdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_endid = endid;
			if (__value_endid != null) {
				sb.append("thendid").append("=").append(__value_endid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("thid")
						.append("=")
						.append(__value_id.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("thlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("thpage")
						.append("=")
						.append(__value_page.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("thprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_render = render;
			if (__value_render != null) {
				sb.append("thrender").append("=").append(__value_render.toString());
				sb.append(", ");
			}
		}
		{
			var __value_renderlevel = renderlevel;
			if (__value_renderlevel != null) {
				sb.append("threnderlevel").append("=").append(__value_renderlevel.toString());
				sb.append(", ");
			}
		}
		{
			var __value_rendermaxdepth = rendermaxdepth;
			if (__value_rendermaxdepth != null) {
				sb.append("threndermaxdepth").append("=").append(__value_rendermaxdepth);
				sb.append(", ");
			}
		}
		{
			var __value_rendermaxthreadcount = rendermaxthreadcount;
			if (__value_rendermaxthreadcount != null) {
				sb.append("threndermaxthreadcount")
						.append("=")
						.append(__value_rendermaxthreadcount);
				sb.append(", ");
			}
		}
		{
			var __value_renderstartrepliesat = renderstartrepliesat;
			if (__value_renderstartrepliesat != null) {
				sb.append("threnderstartrepliesat")
						.append("=")
						.append(__value_renderstartrepliesat);
				sb.append(", ");
			}
		}
		{
			var __value_renderthreadcount = renderthreadcount;
			if (__value_renderthreadcount != null) {
				sb.append("threnderthreadcount")
						.append("=")
						.append(__value_renderthreadcount.toString());
				sb.append(", ");
			}
		}
		{
			var __value_renderthreadpos = renderthreadpos;
			if (__value_renderthreadpos != null) {
				sb.append("threnderthreadpos")
						.append("=")
						.append(__value_renderthreadpos.toString());
				sb.append(", ");
			}
		}
		{
			var __value_root = root;
			if (__value_root != null) {
				sb.append("throot")
						.append("=")
						.append(__value_root.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_showdeleted = showdeleted;
			if (__value_showdeleted != null) {
				sb.append("thshowdeleted").append("=").append(__value_showdeleted.toString());
				sb.append(", ");
			}
		}
		{
			var __value_startid = startid;
			if (__value_startid != null) {
				sb.append("thstartid").append("=").append(__value_startid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("thsummary")
						.append("=")
						.append(
								__value_summary.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_author = author;
			if (__value_author != null) {
				ctx.addParameter(
						"thauthor",
						__value_author.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("thdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_endid = endid;
			if (__value_endid != null) {
				ctx.addParameter("thendid", __value_endid.toString());
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter(
						"thid", __value_id.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("thlimit", __value_limit.toString());
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter(
						"thpage",
						__value_page.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"thprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_render = render;
			if (__value_render != null) {
				ctx.addParameter("thrender", __value_render.toString());
			}
		}
		{
			var __value_renderlevel = renderlevel;
			if (__value_renderlevel != null) {
				ctx.addParameter("threnderlevel", __value_renderlevel.toString());
			}
		}
		{
			var __value_rendermaxdepth = rendermaxdepth;
			if (__value_rendermaxdepth != null) {
				ctx.addParameter("threndermaxdepth", __value_rendermaxdepth);
			}
		}
		{
			var __value_rendermaxthreadcount = rendermaxthreadcount;
			if (__value_rendermaxthreadcount != null) {
				ctx.addParameter("threndermaxthreadcount", __value_rendermaxthreadcount);
			}
		}
		{
			var __value_renderstartrepliesat = renderstartrepliesat;
			if (__value_renderstartrepliesat != null) {
				ctx.addParameter("threnderstartrepliesat", __value_renderstartrepliesat);
			}
		}
		{
			var __value_renderthreadcount = renderthreadcount;
			if (__value_renderthreadcount != null) {
				ctx.addParameter("threnderthreadcount", __value_renderthreadcount.toString());
			}
		}
		{
			var __value_renderthreadpos = renderthreadpos;
			if (__value_renderthreadpos != null) {
				ctx.addParameter("threnderthreadpos", __value_renderthreadpos.toString());
			}
		}
		{
			var __value_root = root;
			if (__value_root != null) {
				ctx.addParameter(
						"throot",
						__value_root.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_showdeleted = showdeleted;
			if (__value_showdeleted != null) {
				ctx.addParameter("thshowdeleted", __value_showdeleted.toString());
			}
		}
		{
			var __value_startid = startid;
			if (__value_startid != null) {
				ctx.addParameter("thstartid", __value_startid.toString());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter(
						"thsummary",
						__value_summary.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryThreads.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryThreads.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

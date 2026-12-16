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
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.action.responses.QueryResponse;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryExportschema;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Fetch data from and about MediaWiki.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Query">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Query</a>
 * | <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Meta">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Meta</a>
 * | <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Properties">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Properties</a>
 * | <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Lists">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Lists</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQuery.php">includes/Api/ApiQuery.php</a>
 */
public class Query implements Module, MainActionModule, ResponseAction<QueryResponse> {
	public static Query create() {
		return new Query();
	}

	private Query() {}

	private @Nullable Boolean converttitles;
	private @Nullable Boolean export;
	private @Nullable Boolean exportnowrap;
	private @Nullable QueryExportschema exportschema;
	private @Nullable QueryGeneratorSubmodule generator;
	private @Nullable Boolean indexpageids;
	private @Nullable Boolean iwurl;
	private @Nullable List<QueryListSubmodule> list;
	private @Nullable List<QueryMetaSubmodule> meta;
	private @Nullable List<QueryPropSubmodule> prop;
	private @Nullable Boolean rawcontinue;
	private @Nullable Boolean redirects;
	private @Nullable List<Long> revids;
	private @Nullable List<ContainsPageRef> titles;

	public Query converttitles(Boolean converttitles) {
		this.converttitles = converttitles;
		return this;
	}

	public @Nullable Boolean getConverttitles() {
		return this.converttitles;
	}

	/** Export the current revisions of all given or generated pages. */
	public Query export(Boolean export) {
		this.export = export;
		return this;
	}

	/** Export the current revisions of all given or generated pages. */
	public @Nullable Boolean getExport() {
		return this.export;
	}

	/**
	 * Return the export XML without wrapping it in an XML result (same format as
	 * [[Special:Export]]). Can only be used with export.
	 */
	public Query exportnowrap(Boolean exportnowrap) {
		this.exportnowrap = exportnowrap;
		return this;
	}

	/**
	 * Return the export XML without wrapping it in an XML result (same format as
	 * [[Special:Export]]). Can only be used with export.
	 */
	public @Nullable Boolean getExportnowrap() {
		return this.exportnowrap;
	}

	/**
	 * Target the given version of the XML dump format when exporting. Can only be used with
	 * <var>export</var>.
	 */
	public Query exportschema(QueryExportschema exportschema) {
		this.exportschema = exportschema;
		return this;
	}

	/**
	 * Target the given version of the XML dump format when exporting. Can only be used with
	 * <var>export</var>.
	 */
	public @Nullable QueryExportschema getExportschema() {
		return this.exportschema;
	}

	public Query generator(QueryGeneratorModule generator) {
		this.generator = QueryGenerator.createSubmodule(generator);
		return this;
	}

	public @Nullable QueryGeneratorSubmodule getGenerator() {
		return this.generator;
	}

	/** Include an additional pageids section listing all returned page IDs. */
	public Query indexpageids(Boolean indexpageids) {
		this.indexpageids = indexpageids;
		return this;
	}

	/** Include an additional pageids section listing all returned page IDs. */
	public @Nullable Boolean getIndexpageids() {
		return this.indexpageids;
	}

	/** Whether to get the full URL if the title is an interwiki link. */
	public Query iwurl(Boolean iwurl) {
		this.iwurl = iwurl;
		return this;
	}

	/** Whether to get the full URL if the title is an interwiki link. */
	public @Nullable Boolean getIwurl() {
		return this.iwurl;
	}

	/** Which lists to get. */
	public Query list(QueryListModule list) {
		this.list = List.of(QueryList.createSubmodule(list));
		return this;
	}

	/** Which lists to get. */
	public Query list(QueryListModule... list) {
		this.list = QueryList.createSubmodule(list);
		return this;
	}

	/** Which lists to get. */
	public @Nullable List<QueryListSubmodule> getList() {
		return this.list;
	}

	/** Which metadata to get. */
	public Query meta(QueryMetaModule meta) {
		this.meta = List.of(QueryMeta.createSubmodule(meta));
		return this;
	}

	/** Which metadata to get. */
	public Query meta(QueryMetaModule... meta) {
		this.meta = QueryMeta.createSubmodule(meta);
		return this;
	}

	/** Which metadata to get. */
	public @Nullable List<QueryMetaSubmodule> getMeta() {
		return this.meta;
	}

	/** Which properties to get for the queried pages. */
	public Query prop(QueryPropModule prop) {
		this.prop = List.of(QueryProp.createSubmodule(prop));
		return this;
	}

	/** Which properties to get for the queried pages. */
	public Query prop(QueryPropModule... prop) {
		this.prop = QueryProp.createSubmodule(prop);
		return this;
	}

	/** Which properties to get for the queried pages. */
	public @Nullable List<QueryPropSubmodule> getProp() {
		return this.prop;
	}

	/** Return raw <samp>query-continue</samp> data for continuation. */
	public Query rawcontinue(Boolean rawcontinue) {
		this.rawcontinue = rawcontinue;
		return this;
	}

	/** Return raw <samp>query-continue</samp> data for continuation. */
	public @Nullable Boolean getRawcontinue() {
		return this.rawcontinue;
	}

	public Query redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	public Query revids(Long revids) {
		this.revids = List.of(revids);
		return this;
	}

	public Query revids(Long... revids) {
		this.revids = List.of(revids);
		return this;
	}

	public @Nullable List<Long> getRevids() {
		return this.revids;
	}

	public Query titles(ContainsPageRef titles) {
		this.titles = List.of(titles);
		return this;
	}

	public Query titles(ContainsPageRef... titles) {
		this.titles = List.of(titles);
		return this;
	}

	public @Nullable List<ContainsPageRef> getTitles() {
		return this.titles;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<QueryResponse> responseType() {
		return QueryResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Query(");
		{
			var __page_titles = titles;
			if (__page_titles != null) {
				sb.append("titles=").append(__page_titles).append(", ");
			}
		}
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				sb.append("converttitles").append("=").append(__value_converttitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_export = export;
			if (__value_export != null) {
				sb.append("export").append("=").append(__value_export.toString());
				sb.append(", ");
			}
		}
		{
			var __value_exportnowrap = exportnowrap;
			if (__value_exportnowrap != null) {
				sb.append("exportnowrap").append("=").append(__value_exportnowrap.toString());
				sb.append(", ");
			}
		}
		{
			var __value_exportschema = exportschema;
			if (__value_exportschema != null) {
				sb.append("exportschema").append("=").append(__value_exportschema.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				sb.append("generator").append("=").append(__value_generator.getValue().toString());
				sb.append(", ");
			}
		}
		{
			var __value_indexpageids = indexpageids;
			if (__value_indexpageids != null) {
				sb.append("indexpageids").append("=").append(__value_indexpageids.toString());
				sb.append(", ");
			}
		}
		{
			var __value_iwurl = iwurl;
			if (__value_iwurl != null) {
				sb.append("iwurl").append("=").append(__value_iwurl.toString());
				sb.append(", ");
			}
		}
		{
			var __value_list = list;
			if (__value_list != null) {
				sb.append("list")
						.append("=")
						.append(
								__value_list.stream()
										.map(v -> v.getValue().toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_meta = meta;
			if (__value_meta != null) {
				sb.append("meta")
						.append("=")
						.append(
								__value_meta.stream()
										.map(v -> v.getValue().toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("prop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getValue().toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_rawcontinue = rawcontinue;
			if (__value_rawcontinue != null) {
				sb.append("rawcontinue").append("=").append(__value_rawcontinue.toString());
				sb.append(", ");
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.toString());
				sb.append(", ");
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				sb.append("revids")
						.append("=")
						.append(
								__value_revids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __page_titles = titles;
			if (__page_titles != null) {
				if (__page_titles.stream().allMatch(cpr -> cpr.requirePageRef().hasId())) {
					String val =
							__page_titles.stream()
									.map(p -> Integer.toString(p.requirePageRef().getId()))
									.collect(Collectors.joining("|"));
					ctx.addParameter("pageids", val);
				} else {
					String val =
							__page_titles.stream()
									.map(p -> p.requirePageTitle().toFullTitle())
									.collect(Collectors.joining("|"));
					ctx.addParameter("titles", val);
				}
			}
		}
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				ctx.addParameter("converttitles", __value_converttitles.toString());
			}
		}
		{
			var __value_export = export;
			if (__value_export != null) {
				ctx.addParameter("export", __value_export.toString());
			}
		}
		{
			var __value_exportnowrap = exportnowrap;
			if (__value_exportnowrap != null) {
				ctx.addParameter("exportnowrap", __value_exportnowrap.toString());
			}
		}
		{
			var __value_exportschema = exportschema;
			if (__value_exportschema != null) {
				ctx.addParameter("exportschema", __value_exportschema.getJsonValue());
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				var __supported = __value_generator.getKey().getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("generator", __supported);
				ctx.addParameter("generator", __value_generator.getKey().getJsonValue());
				var subCtx = ctx.appendParamPrefix("g");
				__value_generator.getValue().buildRequest(subCtx);
			}
		}
		{
			var __value_indexpageids = indexpageids;
			if (__value_indexpageids != null) {
				ctx.addParameter("indexpageids", __value_indexpageids.toString());
			}
		}
		{
			var __value_iwurl = iwurl;
			if (__value_iwurl != null) {
				ctx.addParameter("iwurl", __value_iwurl.toString());
			}
		}
		{
			var __value_list = list;
			if (__value_list != null) {
				__value_list.forEach(v -> {
					var __supported = v.getKey().getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("list", __supported);
				});
				ctx.addParameter(
						"list",
						__value_list.stream()
								.map(v -> v.getKey().getJsonValue())
								.collect(Collectors.joining("|")));
				var subCtx = ctx;
				__value_list.forEach(v -> v.getValue().buildRequest(subCtx));
			}
		}
		{
			var __value_meta = meta;
			if (__value_meta != null) {
				__value_meta.forEach(v -> {
					var __supported = v.getKey().getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("meta", __supported);
				});
				ctx.addParameter(
						"meta",
						__value_meta.stream()
								.map(v -> v.getKey().getJsonValue())
								.collect(Collectors.joining("|")));
				var subCtx = ctx;
				__value_meta.forEach(v -> v.getValue().buildRequest(subCtx));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getKey().getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("prop", __supported);
				});
				ctx.addParameter(
						"prop",
						__value_prop.stream()
								.map(v -> v.getKey().getJsonValue())
								.collect(Collectors.joining("|")));
				var subCtx = ctx;
				__value_prop.forEach(v -> v.getValue().buildRequest(subCtx));
			}
		}
		{
			var __value_rawcontinue = rawcontinue;
			if (__value_rawcontinue != null) {
				ctx.addParameter("rawcontinue", __value_rawcontinue.toString());
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.toString());
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				ctx.addParameter(
						"revids",
						__value_revids.stream()
								.map(v -> v.toString())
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
		public void forEachModule(Consumer<Module> c) {
			c.accept(Query.this);
			if (generator != null) {
				generator.getValue().builder().forEachModule(c);
			}
			if (list != null) {
				list.forEach(v -> v.getValue().builder().forEachModule(c));
			}
			if (meta != null) {
				meta.forEach(v -> v.getValue().builder().forEachModule(c));
			}
			if (prop != null) {
				prop.forEach(v -> v.getValue().builder().forEachModule(c));
			}
		}

		@Override
		public <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Query.this);
			if (generator != null) {
				value = reduce.apply(value, generator.getValue().builder().mapReduce(map, reduce));
			}
			if (list != null) {
				if (!list.isEmpty()) {
					value =
							reduce.apply(
									value,
									list.stream()
											.map(e -> e.getValue())
											.map(map)
											.reduce(reduce)
											.get());
				}
			}
			if (meta != null) {
				if (!meta.isEmpty()) {
					value =
							reduce.apply(
									value,
									meta.stream()
											.map(e -> e.getValue())
											.map(map)
											.reduce(reduce)
											.get());
				}
			}
			if (prop != null) {
				if (!prop.isEmpty()) {
					value =
							reduce.apply(
									value,
									prop.stream()
											.map(e -> e.getValue())
											.map(map)
											.reduce(reduce)
											.get());
				}
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

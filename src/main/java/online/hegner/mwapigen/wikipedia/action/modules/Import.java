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
import online.hegner.mwapigen.wikipedia.action.parameters.ImportInterwikisource;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Import a page from another wiki, or from an XML file.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Import">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Import</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiImport.php">includes/Api/ApiImport.php</a>
 */
public class Import implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Import create() {
		return new Import();
	}

	private Import() {}

	private @Nullable Boolean assignknownusers;
	private @Nullable Boolean fullhistory;
	private @Nullable String interwikipage;
	private @Nullable String interwikiprefix;
	private @Nullable ImportInterwikisource interwikisource;
	private @Nullable NS namespace;
	private @Nullable String rootpage;
	private @Nullable String summary;
	private @Nullable List<String> tags;
	private @Nullable Boolean templates;
	private @Nullable String token;
	private byte @Nullable [] xml;

	/** Assign edits to local users where the named user exists locally. */
	public Import assignknownusers(Boolean assignknownusers) {
		this.assignknownusers = assignknownusers;
		return this;
	}

	/** Assign edits to local users where the named user exists locally. */
	public @Nullable Boolean getAssignknownusers() {
		return this.assignknownusers;
	}

	/** For interwiki imports: import the full history, not just the current version. */
	public Import fullhistory(Boolean fullhistory) {
		this.fullhistory = fullhistory;
		return this;
	}

	/** For interwiki imports: import the full history, not just the current version. */
	public @Nullable Boolean getFullhistory() {
		return this.fullhistory;
	}

	/** For interwiki imports: page to import. */
	public Import interwikipage(String interwikipage) {
		this.interwikipage = interwikipage;
		return this;
	}

	/** For interwiki imports: page to import. */
	public @Nullable String getInterwikipage() {
		return this.interwikipage;
	}

	/**
	 * For uploaded imports: interwiki prefix to apply to unknown usernames (and known users if
	 * <var>assignknownusers</var> is set).
	 */
	public Import interwikiprefix(String interwikiprefix) {
		this.interwikiprefix = interwikiprefix;
		return this;
	}

	/**
	 * For uploaded imports: interwiki prefix to apply to unknown usernames (and known users if
	 * <var>assignknownusers</var> is set).
	 */
	public @Nullable String getInterwikiprefix() {
		return this.interwikiprefix;
	}

	/** For interwiki imports: wiki to import from. */
	public Import interwikisource(ImportInterwikisource interwikisource) {
		this.interwikisource = interwikisource;
		return this;
	}

	/** For interwiki imports: wiki to import from. */
	public @Nullable ImportInterwikisource getInterwikisource() {
		return this.interwikisource;
	}

	/** Import to this namespace. Cannot be used together with <var>rootpage</var>. */
	public Import namespace(NS namespace) {
		this.namespace = namespace;
		return this;
	}

	/** Import to this namespace. Cannot be used together with <var>rootpage</var>. */
	public @Nullable NS getNamespace() {
		return this.namespace;
	}

	/** Import as subpage of this page. Cannot be used together with <var>namespace</var>. */
	public Import rootpage(String rootpage) {
		this.rootpage = rootpage;
		return this;
	}

	/** Import as subpage of this page. Cannot be used together with <var>namespace</var>. */
	public @Nullable String getRootpage() {
		return this.rootpage;
	}

	/** Log entry import summary. */
	public Import summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Log entry import summary. */
	public @Nullable String getSummary() {
		return this.summary;
	}

	/**
	 * Change tags to apply to the entry in the import log and to the dummy revision on the imported
	 * pages.
	 */
	public Import tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/**
	 * Change tags to apply to the entry in the import log and to the dummy revision on the imported
	 * pages.
	 */
	public Import tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/**
	 * Change tags to apply to the entry in the import log and to the dummy revision on the imported
	 * pages.
	 */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/** For interwiki imports: import all included templates as well. */
	public Import templates(Boolean templates) {
		this.templates = templates;
		return this;
	}

	/** For interwiki imports: import all included templates as well. */
	public @Nullable Boolean getTemplates() {
		return this.templates;
	}

	public Import token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Uploaded XML file. */
	public Import xml(byte[] xml) {
		this.xml = xml;
		return this;
	}

	/** Uploaded XML file. */
	public byte @Nullable [] getXml() {
		return this.xml;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Import(");
		{
			var __value_assignknownusers = assignknownusers;
			if (__value_assignknownusers != null) {
				sb.append("assignknownusers")
						.append("=")
						.append(__value_assignknownusers.toString());
				sb.append(", ");
			}
		}
		{
			var __value_fullhistory = fullhistory;
			if (__value_fullhistory != null) {
				sb.append("fullhistory").append("=").append(__value_fullhistory.toString());
				sb.append(", ");
			}
		}
		{
			var __value_interwikipage = interwikipage;
			if (__value_interwikipage != null) {
				sb.append("interwikipage").append("=").append(__value_interwikipage);
				sb.append(", ");
			}
		}
		{
			var __value_interwikiprefix = interwikiprefix;
			if (__value_interwikiprefix != null) {
				sb.append("interwikiprefix").append("=").append(__value_interwikiprefix);
				sb.append(", ");
			}
		}
		{
			var __value_interwikisource = interwikisource;
			if (__value_interwikisource != null) {
				sb.append("interwikisource")
						.append("=")
						.append(__value_interwikisource.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("namespace")
						.append("=")
						.append(Integer.toString(__value_namespace.getId()));
				sb.append(", ");
			}
		}
		{
			var __value_rootpage = rootpage;
			if (__value_rootpage != null) {
				sb.append("rootpage").append("=").append(__value_rootpage);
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
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_templates = templates;
			if (__value_templates != null) {
				sb.append("templates").append("=").append(__value_templates.toString());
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
		{
			var __value_xml = xml;
			if (__value_xml != null) {
				sb.append("xml").append("=<").append(__value_xml.length).append(" bytes>");
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_assignknownusers = assignknownusers;
			if (__value_assignknownusers != null) {
				ctx.addParameter("assignknownusers", __value_assignknownusers.toString());
			}
		}
		{
			var __value_fullhistory = fullhistory;
			if (__value_fullhistory != null) {
				ctx.addParameter("fullhistory", __value_fullhistory.toString());
			}
		}
		{
			var __value_interwikipage = interwikipage;
			if (__value_interwikipage != null) {
				ctx.addParameter("interwikipage", __value_interwikipage);
			}
		}
		{
			var __value_interwikiprefix = interwikiprefix;
			if (__value_interwikiprefix != null) {
				ctx.addParameter("interwikiprefix", __value_interwikiprefix);
			}
		}
		{
			var __value_interwikisource = interwikisource;
			if (__value_interwikisource != null) {
				var __supported = __value_interwikisource.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("interwikisource", __supported);
				ctx.addParameter("interwikisource", __value_interwikisource.getJsonValue());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("namespace", Integer.toString(__value_namespace.getId()));
			}
		}
		{
			var __value_rootpage = rootpage;
			if (__value_rootpage != null) {
				ctx.addParameter("rootpage", __value_rootpage);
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
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_templates = templates;
			if (__value_templates != null) {
				ctx.addParameter("templates", __value_templates.toString());
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_xml = xml;
			if (__value_xml != null) {
				ctx.addFileParameter("xml", __value_xml, "xml");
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
			c.accept(Import.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Import.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

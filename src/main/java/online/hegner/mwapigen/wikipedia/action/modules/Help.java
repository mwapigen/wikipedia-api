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
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Display help for the specified modules.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Main_page">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Main_page</a>
 * | <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:FAQ">https://www.mediawiki.org/wiki/Special:MyLanguage/API:FAQ</a>
 * | <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Quick_start_guide">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Quick_start_guide</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiHelp.php">includes/Api/ApiHelp.php</a>
 */
public class Help implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Help create() {
		return new Help();
	}

	private Help() {}

	private @Nullable List<String> modules;
	private @Nullable Boolean recursivesubmodules;
	private @Nullable Boolean submodules;
	private @Nullable Boolean toc;
	private @Nullable Boolean wrap;

	/**
	 * Modules to display help for (values of the <var>action</var> and <var>format</var>
	 * parameters, or <kbd>main</kbd>). Can specify submodules with a <kbd>+</kbd>.
	 */
	public Help modules(String modules) {
		this.modules = List.of(modules);
		return this;
	}

	/**
	 * Modules to display help for (values of the <var>action</var> and <var>format</var>
	 * parameters, or <kbd>main</kbd>). Can specify submodules with a <kbd>+</kbd>.
	 */
	public Help modules(String... modules) {
		this.modules = List.of(modules);
		return this;
	}

	/**
	 * Modules to display help for (values of the <var>action</var> and <var>format</var>
	 * parameters, or <kbd>main</kbd>). Can specify submodules with a <kbd>+</kbd>.
	 */
	public @Nullable List<String> getModules() {
		return this.modules;
	}

	/** Include help for submodules recursively. */
	public Help recursivesubmodules(Boolean recursivesubmodules) {
		this.recursivesubmodules = recursivesubmodules;
		return this;
	}

	/** Include help for submodules recursively. */
	public @Nullable Boolean getRecursivesubmodules() {
		return this.recursivesubmodules;
	}

	/** Include help for submodules of the named module. */
	public Help submodules(Boolean submodules) {
		this.submodules = submodules;
		return this;
	}

	/** Include help for submodules of the named module. */
	public @Nullable Boolean getSubmodules() {
		return this.submodules;
	}

	/** Include a table of contents in the HTML output. */
	public Help toc(Boolean toc) {
		this.toc = toc;
		return this;
	}

	/** Include a table of contents in the HTML output. */
	public @Nullable Boolean getToc() {
		return this.toc;
	}

	/** Wrap the output in a standard API response structure. */
	public Help wrap(Boolean wrap) {
		this.wrap = wrap;
		return this;
	}

	/** Wrap the output in a standard API response structure. */
	public @Nullable Boolean getWrap() {
		return this.wrap;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Help(");
		{
			var __value_modules = modules;
			if (__value_modules != null) {
				sb.append("modules")
						.append("=")
						.append(
								__value_modules.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_recursivesubmodules = recursivesubmodules;
			if (__value_recursivesubmodules != null) {
				sb.append("recursivesubmodules")
						.append("=")
						.append(__value_recursivesubmodules.toString());
				sb.append(", ");
			}
		}
		{
			var __value_submodules = submodules;
			if (__value_submodules != null) {
				sb.append("submodules").append("=").append(__value_submodules.toString());
				sb.append(", ");
			}
		}
		{
			var __value_toc = toc;
			if (__value_toc != null) {
				sb.append("toc").append("=").append(__value_toc.toString());
				sb.append(", ");
			}
		}
		{
			var __value_wrap = wrap;
			if (__value_wrap != null) {
				sb.append("wrap").append("=").append(__value_wrap.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_modules = modules;
			if (__value_modules != null) {
				ctx.addParameter(
						"modules",
						__value_modules.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_recursivesubmodules = recursivesubmodules;
			if (__value_recursivesubmodules != null) {
				ctx.addParameter("recursivesubmodules", __value_recursivesubmodules.toString());
			}
		}
		{
			var __value_submodules = submodules;
			if (__value_submodules != null) {
				ctx.addParameter("submodules", __value_submodules.toString());
			}
		}
		{
			var __value_toc = toc;
			if (__value_toc != null) {
				ctx.addParameter("toc", __value_toc.toString());
			}
		}
		{
			var __value_wrap = wrap;
			if (__value_wrap != null) {
				ctx.addParameter("wrap", __value_wrap.toString());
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
			c.accept(Help.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Help.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

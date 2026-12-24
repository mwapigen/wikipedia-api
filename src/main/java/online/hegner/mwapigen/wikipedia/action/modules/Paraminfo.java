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
import online.hegner.mwapigen.wikipedia.action.parameters.ParaminfoHelpformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Obtain information about API modules.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Parameter_information">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Parameter_information</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiParamInfo.php">includes/Api/ApiParamInfo.php</a>
 */
public class Paraminfo implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Paraminfo create() {
		return new Paraminfo();
	}

	private Paraminfo() {}

	private @Nullable ParaminfoHelpformat helpformat;
	private @Nullable List<String> modules;

	/** Format of help strings. */
	public Paraminfo helpformat(ParaminfoHelpformat helpformat) {
		this.helpformat = helpformat;
		return this;
	}

	/** Format of help strings. */
	public @Nullable ParaminfoHelpformat getHelpformat() {
		return this.helpformat;
	}

	/**
	 * List of module names (values of the <var>action</var> and <var>format</var> parameters, or
	 * <kbd>main</kbd>). Can specify submodules with a <kbd>+</kbd>, or all submodules with
	 * <kbd>+*</kbd>, or all submodules recursively with <kbd>+**</kbd>.
	 */
	public Paraminfo modules(String modules) {
		this.modules = List.of(modules);
		return this;
	}

	/**
	 * List of module names (values of the <var>action</var> and <var>format</var> parameters, or
	 * <kbd>main</kbd>). Can specify submodules with a <kbd>+</kbd>, or all submodules with
	 * <kbd>+*</kbd>, or all submodules recursively with <kbd>+**</kbd>.
	 */
	public Paraminfo modules(String... modules) {
		this.modules = List.of(modules);
		return this;
	}

	/**
	 * List of module names (values of the <var>action</var> and <var>format</var> parameters, or
	 * <kbd>main</kbd>). Can specify submodules with a <kbd>+</kbd>, or all submodules with
	 * <kbd>+*</kbd>, or all submodules recursively with <kbd>+**</kbd>.
	 */
	public @Nullable List<String> getModules() {
		return this.modules;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Paraminfo(");
		{
			var __value_helpformat = helpformat;
			if (__value_helpformat != null) {
				sb.append("helpformat").append("=").append(__value_helpformat.getJsonValue());
				sb.append(", ");
			}
		}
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_helpformat = helpformat;
			if (__value_helpformat != null) {
				ctx.addParameter("helpformat", __value_helpformat.getJsonValue());
			}
		}
		{
			var __value_modules = modules;
			if (__value_modules != null) {
				ctx.addParameter(
						"modules",
						__value_modules.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Paraminfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Paraminfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

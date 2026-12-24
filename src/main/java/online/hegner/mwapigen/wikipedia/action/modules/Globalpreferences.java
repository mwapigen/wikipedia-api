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
import online.hegner.mwapigen.wikipedia.action.parameters.GlobalpreferencesResetkinds;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Change global preferences of the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Globalpreferences">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Globalpreferences</a>
 */
public class Globalpreferences
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Globalpreferences create() {
		return new Globalpreferences();
	}

	private Globalpreferences() {}

	private @Nullable List<String> change;
	private @Nullable String optionname;
	private @Nullable String optionvalue;
	private @Nullable Boolean reset;
	private @Nullable List<GlobalpreferencesResetkinds> resetkinds;
	private @Nullable String token;

	/**
	 * List of changes, formatted name=value (e.g. skin=vector). If no value is given (not even an
	 * equals sign), e.g., preferencename|otherpreference|..., the preference will be made
	 * non-global. If any value passed contains the pipe character (<kbd>|</kbd>), use the
	 * [[Special:ApiHelp/main#main/datatypes|alternative multiple-value separator]] for correct
	 * operation.
	 */
	public Globalpreferences change(String change) {
		this.change = List.of(change);
		return this;
	}

	/**
	 * List of changes, formatted name=value (e.g. skin=vector). If no value is given (not even an
	 * equals sign), e.g., preferencename|otherpreference|..., the preference will be made
	 * non-global. If any value passed contains the pipe character (<kbd>|</kbd>), use the
	 * [[Special:ApiHelp/main#main/datatypes|alternative multiple-value separator]] for correct
	 * operation.
	 */
	public Globalpreferences change(String... change) {
		this.change = List.of(change);
		return this;
	}

	/**
	 * List of changes, formatted name=value (e.g. skin=vector). If no value is given (not even an
	 * equals sign), e.g., preferencename|otherpreference|..., the preference will be made
	 * non-global. If any value passed contains the pipe character (<kbd>|</kbd>), use the
	 * [[Special:ApiHelp/main#main/datatypes|alternative multiple-value separator]] for correct
	 * operation.
	 */
	public @Nullable List<String> getChange() {
		return this.change;
	}

	/**
	 * The name of the preference that should be set to the value given by <var>optionvalue</var>.
	 */
	public Globalpreferences optionname(String optionname) {
		this.optionname = optionname;
		return this;
	}

	/**
	 * The name of the preference that should be set to the value given by <var>optionvalue</var>.
	 */
	public @Nullable String getOptionname() {
		return this.optionname;
	}

	/** The value for the preference specified by <var>optionname</var>. */
	public Globalpreferences optionvalue(String optionvalue) {
		this.optionvalue = optionvalue;
		return this;
	}

	/** The value for the preference specified by <var>optionname</var>. */
	public @Nullable String getOptionvalue() {
		return this.optionvalue;
	}

	/**
	 * Reset global preferences. Removes all, or, depending on the value of the <code>resetkinds
	 * </code> parameter, some types of global preferences and make them not global anymore.
	 */
	public Globalpreferences reset(Boolean reset) {
		this.reset = reset;
		return this;
	}

	/**
	 * Reset global preferences. Removes all, or, depending on the value of the <code>resetkinds
	 * </code> parameter, some types of global preferences and make them not global anymore.
	 */
	public @Nullable Boolean getReset() {
		return this.reset;
	}

	/** List of types of preferences to reset when the <var>reset</var> option is set. */
	public Globalpreferences resetkinds(GlobalpreferencesResetkinds resetkinds) {
		this.resetkinds = List.of(resetkinds);
		return this;
	}

	/** List of types of preferences to reset when the <var>reset</var> option is set. */
	public Globalpreferences resetkinds(GlobalpreferencesResetkinds... resetkinds) {
		this.resetkinds = List.of(resetkinds);
		return this;
	}

	/** List of types of preferences to reset when the <var>reset</var> option is set. */
	public @Nullable List<GlobalpreferencesResetkinds> getResetkinds() {
		return this.resetkinds;
	}

	public Globalpreferences token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Globalpreferences(");
		{
			var __value_change = change;
			if (__value_change != null) {
				sb.append("change")
						.append("=")
						.append(
								__value_change.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_optionname = optionname;
			if (__value_optionname != null) {
				sb.append("optionname").append("=").append(__value_optionname);
				sb.append(", ");
			}
		}
		{
			var __value_optionvalue = optionvalue;
			if (__value_optionvalue != null) {
				sb.append("optionvalue").append("=").append(__value_optionvalue);
				sb.append(", ");
			}
		}
		{
			var __value_reset = reset;
			if (__value_reset != null) {
				sb.append("reset").append("=").append(__value_reset.toString());
				sb.append(", ");
			}
		}
		{
			var __value_resetkinds = resetkinds;
			if (__value_resetkinds != null) {
				sb.append("resetkinds")
						.append("=")
						.append(
								__value_resetkinds.stream()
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
			var __value_change = change;
			if (__value_change != null) {
				ctx.addParameter(
						"change",
						__value_change.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_optionname = optionname;
			if (__value_optionname != null) {
				ctx.addParameter("optionname", __value_optionname);
			}
		}
		{
			var __value_optionvalue = optionvalue;
			if (__value_optionvalue != null) {
				ctx.addParameter("optionvalue", __value_optionvalue);
			}
		}
		{
			var __value_reset = reset;
			if (__value_reset != null) {
				ctx.addParameter("reset", __value_reset.toString());
			}
		}
		{
			var __value_resetkinds = resetkinds;
			if (__value_resetkinds != null) {
				ctx.addParameter(
						"resetkinds",
						__value_resetkinds.stream()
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
			c.accept(Globalpreferences.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Globalpreferences.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

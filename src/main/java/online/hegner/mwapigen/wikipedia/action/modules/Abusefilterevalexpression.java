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

/** Evaluates an AbuseFilter expression. */
public class Abusefilterevalexpression
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param expression The expression to evaluate.
	 */
	public static Abusefilterevalexpression create(@NonNull String expression) {
		return new Abusefilterevalexpression(expression);
	}

	private Abusefilterevalexpression(@NonNull String expression) {
		this.expression = expression;
	}

	private String expression;
	private @Nullable Boolean prettyprint;

	/** The expression to evaluate. */
	public String getExpression() {
		return this.expression;
	}

	/** Whether the result should be pretty-printed. */
	public Abusefilterevalexpression prettyprint(Boolean prettyprint) {
		this.prettyprint = prettyprint;
		return this;
	}

	/** Whether the result should be pretty-printed. */
	public @Nullable Boolean getPrettyprint() {
		return this.prettyprint;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Abusefilterevalexpression(");
		{
			var __value_expression = expression;
			if (__value_expression != null) {
				sb.append("expression").append("=").append(__value_expression);
				sb.append(", ");
			}
		}
		{
			var __value_prettyprint = prettyprint;
			if (__value_prettyprint != null) {
				sb.append("prettyprint").append("=").append(__value_prettyprint.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_expression = expression;
			if (__value_expression != null) {
				ctx.addParameter("expression", __value_expression);
			}
		}
		{
			var __value_prettyprint = prettyprint;
			if (__value_prettyprint != null) {
				ctx.addParameter("prettyprint", __value_prettyprint.toString());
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
			c.accept(Abusefilterevalexpression.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Abusefilterevalexpression.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

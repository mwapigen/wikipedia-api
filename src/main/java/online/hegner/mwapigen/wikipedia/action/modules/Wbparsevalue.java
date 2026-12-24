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
import online.hegner.mwapigen.wikipedia.action.parameters.WbparsevalueDatatype;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Parses values using a <code>ValueParser</code>. */
public class Wbparsevalue implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param values The values to parse
	 */
	public static Wbparsevalue create(@NonNull String values) {
		return new Wbparsevalue(values);
	}

	private Wbparsevalue(@NonNull String values) {
		this.values = List.of(values);
	}

	private @Nullable WbparsevalueDatatype datatype;
	private @Nullable String options;
	private @Nullable String property;
	private @Nullable Boolean validate;
	private List<String> values;

	/** Datatype of the value to parse. Determines the parser to use. */
	public Wbparsevalue datatype(WbparsevalueDatatype datatype) {
		this.datatype = datatype;
		return this;
	}

	/** Datatype of the value to parse. Determines the parser to use. */
	public @Nullable WbparsevalueDatatype getDatatype() {
		return this.datatype;
	}

	/** The options the parser should use. Provided as a JSON object. */
	public Wbparsevalue options(String options) {
		this.options = options;
		return this;
	}

	/** The options the parser should use. Provided as a JSON object. */
	public @Nullable String getOptions() {
		return this.options;
	}

	/** Property ID the value to parse belongs to. Determines the parser to use. */
	public Wbparsevalue property(String property) {
		this.property = property;
		return this;
	}

	/** Property ID the value to parse belongs to. Determines the parser to use. */
	public @Nullable String getProperty() {
		return this.property;
	}

	/** Whether to additionally verify the data passed in. */
	public Wbparsevalue validate(Boolean validate) {
		this.validate = validate;
		return this;
	}

	/** Whether to additionally verify the data passed in. */
	public @Nullable Boolean getValidate() {
		return this.validate;
	}

	/** The values to parse */
	public List<String> getValues() {
		return this.values;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbparsevalue(");
		{
			var __value_datatype = datatype;
			if (__value_datatype != null) {
				sb.append("datatype").append("=").append(__value_datatype.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_options = options;
			if (__value_options != null) {
				sb.append("options").append("=").append(__value_options);
				sb.append(", ");
			}
		}
		{
			var __value_property = property;
			if (__value_property != null) {
				sb.append("property").append("=").append(__value_property);
				sb.append(", ");
			}
		}
		{
			var __value_validate = validate;
			if (__value_validate != null) {
				sb.append("validate").append("=").append(__value_validate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_values = values;
			if (__value_values != null) {
				sb.append("values")
						.append("=")
						.append(
								__value_values.stream()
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
			var __value_datatype = datatype;
			if (__value_datatype != null) {
				var __supported = __value_datatype.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("datatype", __supported);
				ctx.addParameter("datatype", __value_datatype.getJsonValue());
			}
		}
		{
			var __value_options = options;
			if (__value_options != null) {
				ctx.addParameter("options", __value_options);
			}
		}
		{
			var __value_property = property;
			if (__value_property != null) {
				ctx.addParameter("property", __value_property);
			}
		}
		{
			var __value_validate = validate;
			if (__value_validate != null) {
				ctx.addParameter("validate", __value_validate.toString());
			}
		}
		{
			var __value_values = values;
			if (__value_values != null) {
				ctx.addParameter(
						"values",
						__value_values.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Wbparsevalue.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbparsevalue.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

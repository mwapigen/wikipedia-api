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
import online.hegner.mwapigen.wikipedia.action.parameters.WbformatvalueDatatype;
import online.hegner.mwapigen.wikipedia.action.parameters.WbformatvalueGenerate;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Formats DataValues. */
public class Wbformatvalue implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param datavalue The data to format. This has to be the JSON serialization of a DataValue
	 *	 object.
	 */
	public static Wbformatvalue create(@NonNull String datavalue) {
		return new Wbformatvalue(datavalue);
	}

	private Wbformatvalue(@NonNull String datavalue) {
		this.datavalue = datavalue;
	}

	private @Nullable WbformatvalueDatatype datatype;
	private String datavalue;
	private @Nullable WbformatvalueGenerate generate;
	private @Nullable String options;
	private @Nullable String property;

	/** The value's data type. This is distinct from the value's type */
	public Wbformatvalue datatype(WbformatvalueDatatype datatype) {
		this.datatype = datatype;
		return this;
	}

	/** The value's data type. This is distinct from the value's type */
	public @Nullable WbformatvalueDatatype getDatatype() {
		return this.datatype;
	}

	/** The data to format. This has to be the JSON serialization of a DataValue object. */
	public String getDatavalue() {
		return this.datavalue;
	}

	/** The desired output format to generate. */
	public Wbformatvalue generate(WbformatvalueGenerate generate) {
		this.generate = generate;
		return this;
	}

	/** The desired output format to generate. */
	public @Nullable WbformatvalueGenerate getGenerate() {
		return this.generate;
	}

	/**
	 * The options the formatter should use. Provided as a JSON object. The supported options are: ;
	 * : The language in which the value should be formatted (a MediaWiki language code). ; $2:
	 * Whether to apply rounding to the number. Can be a boolean (automatic / no rounding) or an
	 * integer (exponent of the last significant decimal digits). Only useful for quantity values. ;
	 * $3: Whether to include the unit in the output (a boolean). Only useful for quantity values. ;
	 * $4: Whether to show the calendar model. Can be a boolean (always / never show) or the string
	 * <code>"auto"</code> (automatically determine whether to show). Only useful for time values.
	 */
	public Wbformatvalue options(String options) {
		this.options = options;
		return this;
	}

	/**
	 * The options the formatter should use. Provided as a JSON object. The supported options are: ;
	 * : The language in which the value should be formatted (a MediaWiki language code). ; $2:
	 * Whether to apply rounding to the number. Can be a boolean (automatic / no rounding) or an
	 * integer (exponent of the last significant decimal digits). Only useful for quantity values. ;
	 * $3: Whether to include the unit in the output (a boolean). Only useful for quantity values. ;
	 * $4: Whether to show the calendar model. Can be a boolean (always / never show) or the string
	 * <code>"auto"</code> (automatically determine whether to show). Only useful for time values.
	 */
	public @Nullable String getOptions() {
		return this.options;
	}

	/**
	 * Property ID the data value belongs to, should be used instead of the <var>datatype</var>
	 * parameter.
	 */
	public Wbformatvalue property(String property) {
		this.property = property;
		return this;
	}

	/**
	 * Property ID the data value belongs to, should be used instead of the <var>datatype</var>
	 * parameter.
	 */
	public @Nullable String getProperty() {
		return this.property;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbformatvalue(");
		{
			var __value_datatype = datatype;
			if (__value_datatype != null) {
				sb.append("datatype").append("=").append(__value_datatype.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_datavalue = datavalue;
			if (__value_datavalue != null) {
				sb.append("datavalue").append("=").append(__value_datavalue);
				sb.append(", ");
			}
		}
		{
			var __value_generate = generate;
			if (__value_generate != null) {
				sb.append("generate").append("=").append(__value_generate.getJsonValue());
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
			var __value_datavalue = datavalue;
			if (__value_datavalue != null) {
				ctx.addParameter("datavalue", __value_datavalue);
			}
		}
		{
			var __value_generate = generate;
			if (__value_generate != null) {
				ctx.addParameter("generate", __value_generate.getJsonValue());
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
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Wbformatvalue.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbformatvalue.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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

/** Checks the constraint parameters of constraint statements. */
public class Wbcheckconstraintparameters
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Wbcheckconstraintparameters create() {
		return new Wbcheckconstraintparameters();
	}

	private Wbcheckconstraintparameters() {}

	private @Nullable List<String> constraintid;
	private @Nullable List<String> propertyid;

	/**
	 * List of constraint IDs (constraint statement GUIDs) to check. If this parameter is specified,
	 * it must be nonempty.
	 */
	public Wbcheckconstraintparameters constraintid(String constraintid) {
		this.constraintid = List.of(constraintid);
		return this;
	}

	/**
	 * List of constraint IDs (constraint statement GUIDs) to check. If this parameter is specified,
	 * it must be nonempty.
	 */
	public Wbcheckconstraintparameters constraintid(String... constraintid) {
		this.constraintid = List.of(constraintid);
		return this;
	}

	/**
	 * List of constraint IDs (constraint statement GUIDs) to check. If this parameter is specified,
	 * it must be nonempty.
	 */
	public @Nullable List<String> getConstraintid() {
		return this.constraintid;
	}

	/**
	 * List of property IDs to check. All constraint statements of these properties will be checked.
	 * If this parameter is specified, it must be nonempty.
	 */
	public Wbcheckconstraintparameters propertyid(String propertyid) {
		this.propertyid = List.of(propertyid);
		return this;
	}

	/**
	 * List of property IDs to check. All constraint statements of these properties will be checked.
	 * If this parameter is specified, it must be nonempty.
	 */
	public Wbcheckconstraintparameters propertyid(String... propertyid) {
		this.propertyid = List.of(propertyid);
		return this;
	}

	/**
	 * List of property IDs to check. All constraint statements of these properties will be checked.
	 * If this parameter is specified, it must be nonempty.
	 */
	public @Nullable List<String> getPropertyid() {
		return this.propertyid;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbcheckconstraintparameters(");
		{
			var __value_constraintid = constraintid;
			if (__value_constraintid != null) {
				sb.append("constraintid")
						.append("=")
						.append(
								__value_constraintid.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_propertyid = propertyid;
			if (__value_propertyid != null) {
				sb.append("propertyid")
						.append("=")
						.append(
								__value_propertyid.stream()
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
			var __value_constraintid = constraintid;
			if (__value_constraintid != null) {
				ctx.addParameter(
						"constraintid",
						__value_constraintid.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_propertyid = propertyid;
			if (__value_propertyid != null) {
				ctx.addParameter(
						"propertyid",
						__value_propertyid.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Wbcheckconstraintparameters.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbcheckconstraintparameters.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

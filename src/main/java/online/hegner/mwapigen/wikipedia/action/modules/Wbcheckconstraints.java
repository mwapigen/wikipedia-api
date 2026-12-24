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
import online.hegner.mwapigen.wikipedia.action.parameters.WbcheckconstraintsStatus;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Performs constraint checks on any entity you want and returns the result. */
public class Wbcheckconstraints implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Wbcheckconstraints create() {
		return new Wbcheckconstraints();
	}

	private Wbcheckconstraints() {}

	private @Nullable List<String> claimid;
	private @Nullable List<String> constraintid;
	private @Nullable List<String> id;
	private @Nullable List<WbcheckconstraintsStatus> status;

	/** GUID list identifying a claim to check a constraint report. Separate values with '|'. */
	public Wbcheckconstraints claimid(String claimid) {
		this.claimid = List.of(claimid);
		return this;
	}

	/** GUID list identifying a claim to check a constraint report. Separate values with '|'. */
	public Wbcheckconstraints claimid(String... claimid) {
		this.claimid = List.of(claimid);
		return this;
	}

	/** GUID list identifying a claim to check a constraint report. Separate values with '|'. */
	public @Nullable List<String> getClaimid() {
		return this.claimid;
	}

	/** Optional filter to return only the constraints that have the specified constraint ID. */
	public Wbcheckconstraints constraintid(String constraintid) {
		this.constraintid = List.of(constraintid);
		return this;
	}

	/** Optional filter to return only the constraints that have the specified constraint ID. */
	public Wbcheckconstraints constraintid(String... constraintid) {
		this.constraintid = List.of(constraintid);
		return this;
	}

	/** Optional filter to return only the constraints that have the specified constraint ID. */
	public @Nullable List<String> getConstraintid() {
		return this.constraintid;
	}

	/** ID list of the entities to get the data from. Separate values with '|' or alternative. */
	public Wbcheckconstraints id(String id) {
		this.id = List.of(id);
		return this;
	}

	/** ID list of the entities to get the data from. Separate values with '|' or alternative. */
	public Wbcheckconstraints id(String... id) {
		this.id = List.of(id);
		return this;
	}

	/** ID list of the entities to get the data from. Separate values with '|' or alternative. */
	public @Nullable List<String> getId() {
		return this.id;
	}

	/**
	 * Optional filter to return only check results with the selected statuses. Note that only
	 * results for the 'violation', 'warning', 'suggestion' and 'bad-parameters' statuses are
	 * cached, so requests that select any statuses beyond those four do not benefit from caching.
	 */
	public Wbcheckconstraints status(WbcheckconstraintsStatus status) {
		this.status = List.of(status);
		return this;
	}

	/**
	 * Optional filter to return only check results with the selected statuses. Note that only
	 * results for the 'violation', 'warning', 'suggestion' and 'bad-parameters' statuses are
	 * cached, so requests that select any statuses beyond those four do not benefit from caching.
	 */
	public Wbcheckconstraints status(WbcheckconstraintsStatus... status) {
		this.status = List.of(status);
		return this;
	}

	/**
	 * Optional filter to return only check results with the selected statuses. Note that only
	 * results for the 'violation', 'warning', 'suggestion' and 'bad-parameters' statuses are
	 * cached, so requests that select any statuses beyond those four do not benefit from caching.
	 */
	public @Nullable List<WbcheckconstraintsStatus> getStatus() {
		return this.status;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbcheckconstraints(");
		{
			var __value_claimid = claimid;
			if (__value_claimid != null) {
				sb.append("claimid")
						.append("=")
						.append(
								__value_claimid.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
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
			var __value_id = id;
			if (__value_id != null) {
				sb.append("id")
						.append("=")
						.append(__value_id.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_status = status;
			if (__value_status != null) {
				sb.append("status")
						.append("=")
						.append(
								__value_status.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_claimid = claimid;
			if (__value_claimid != null) {
				ctx.addParameter(
						"claimid",
						__value_claimid.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_constraintid = constraintid;
			if (__value_constraintid != null) {
				ctx.addParameter(
						"constraintid",
						__value_constraintid.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter(
						"id", __value_id.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_status = status;
			if (__value_status != null) {
				ctx.addParameter(
						"status",
						__value_status.stream()
								.map(v -> v.getJsonValue())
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
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Wbcheckconstraints.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbcheckconstraints.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

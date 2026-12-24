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
 * Exposes event stream config. Returns only format=json with formatversion=2.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:EventStreamConfig">https://www.mediawiki.org/wiki/Extension:EventStreamConfig</a>
 */
public class Streamconfigs implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Streamconfigs create() {
		return new Streamconfigs();
	}

	private Streamconfigs() {}

	private @Nullable List<String> any_constraints;
	private @Nullable List<String> constraints;
	private @Nullable List<String> streams;

	/**
	 * Filter results for stream config entries that have one or more of these settings. Can be used
	 * together with <var>constraints</var>.
	 */
	public Streamconfigs any_constraints(String any_constraints) {
		this.any_constraints = List.of(any_constraints);
		return this;
	}

	/**
	 * Filter results for stream config entries that have one or more of these settings. Can be used
	 * together with <var>constraints</var>.
	 */
	public Streamconfigs any_constraints(String... any_constraints) {
		this.any_constraints = List.of(any_constraints);
		return this;
	}

	/**
	 * Filter results for stream config entries that have one or more of these settings. Can be used
	 * together with <var>constraints</var>.
	 */
	public @Nullable List<String> getAny_constraints() {
		return this.any_constraints;
	}

	/** Filter results for stream config entries that have these settings */
	public Streamconfigs constraints(String constraints) {
		this.constraints = List.of(constraints);
		return this;
	}

	/** Filter results for stream config entries that have these settings */
	public Streamconfigs constraints(String... constraints) {
		this.constraints = List.of(constraints);
		return this;
	}

	/** Filter results for stream config entries that have these settings */
	public @Nullable List<String> getConstraints() {
		return this.constraints;
	}

	/** List of streams to get config for */
	public Streamconfigs streams(String streams) {
		this.streams = List.of(streams);
		return this;
	}

	/** List of streams to get config for */
	public Streamconfigs streams(String... streams) {
		this.streams = List.of(streams);
		return this;
	}

	/** List of streams to get config for */
	public @Nullable List<String> getStreams() {
		return this.streams;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Streamconfigs(");
		{
			var __value_any_constraints = any_constraints;
			if (__value_any_constraints != null) {
				sb.append("any_constraints")
						.append("=")
						.append(
								__value_any_constraints.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_constraints = constraints;
			if (__value_constraints != null) {
				sb.append("constraints")
						.append("=")
						.append(
								__value_constraints.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_streams = streams;
			if (__value_streams != null) {
				sb.append("streams")
						.append("=")
						.append(
								__value_streams.stream()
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
			var __value_any_constraints = any_constraints;
			if (__value_any_constraints != null) {
				ctx.addParameter(
						"any_constraints",
						__value_any_constraints.stream()
								.map(v -> v)
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_constraints = constraints;
			if (__value_constraints != null) {
				ctx.addParameter(
						"constraints",
						__value_constraints.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_streams = streams;
			if (__value_streams != null) {
				ctx.addParameter(
						"streams",
						__value_streams.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Streamconfigs.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Streamconfigs.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

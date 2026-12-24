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
import online.hegner.mwapigen.wikipedia.action.parameters.SitematrixLangprop;
import online.hegner.mwapigen.wikipedia.action.parameters.SitematrixSiteprop;
import online.hegner.mwapigen.wikipedia.action.parameters.SitematrixState;
import online.hegner.mwapigen.wikipedia.action.parameters.SitematrixType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Get Wikimedia sites list.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Sitematrix">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Sitematrix</a>
 */
public class Sitematrix implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Sitematrix create() {
		return new Sitematrix();
	}

	private Sitematrix() {}

	private @Nullable List<SitematrixLangprop> langprop;
	private @Nullable Integer limit;
	private @Nullable List<SitematrixSiteprop> siteprop;
	private @Nullable List<SitematrixState> state;
	private @Nullable List<SitematrixType> type;
	private @Nullable Integer limitOverride;

	/** Which information about a language to return. */
	public Sitematrix langprop(SitematrixLangprop langprop) {
		this.langprop = List.of(langprop);
		return this;
	}

	/** Which information about a language to return. */
	public Sitematrix langprop(SitematrixLangprop... langprop) {
		this.langprop = List.of(langprop);
		return this;
	}

	/** Which information about a language to return. */
	public @Nullable List<SitematrixLangprop> getLangprop() {
		return this.langprop;
	}

	/** Maximum number of results. */
	public Sitematrix limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of results. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Which information about a site to return. */
	public Sitematrix siteprop(SitematrixSiteprop siteprop) {
		this.siteprop = List.of(siteprop);
		return this;
	}

	/** Which information about a site to return. */
	public Sitematrix siteprop(SitematrixSiteprop... siteprop) {
		this.siteprop = List.of(siteprop);
		return this;
	}

	/** Which information about a site to return. */
	public @Nullable List<SitematrixSiteprop> getSiteprop() {
		return this.siteprop;
	}

	/** Filter the Site Matrix by wiki state. */
	public Sitematrix state(SitematrixState state) {
		this.state = List.of(state);
		return this;
	}

	/** Filter the Site Matrix by wiki state. */
	public Sitematrix state(SitematrixState... state) {
		this.state = List.of(state);
		return this;
	}

	/** Filter the Site Matrix by wiki state. */
	public @Nullable List<SitematrixState> getState() {
		return this.state;
	}

	/** Filter the Site Matrix by type: */
	public Sitematrix type(SitematrixType type) {
		this.type = List.of(type);
		return this;
	}

	/** Filter the Site Matrix by type: */
	public Sitematrix type(SitematrixType... type) {
		this.type = List.of(type);
		return this;
	}

	/** Filter the Site Matrix by type: */
	public @Nullable List<SitematrixType> getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Sitematrix(");
		{
			var __value_langprop = langprop;
			if (__value_langprop != null) {
				sb.append("smlangprop")
						.append("=")
						.append(
								__value_langprop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("smlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_siteprop = siteprop;
			if (__value_siteprop != null) {
				sb.append("smsiteprop")
						.append("=")
						.append(
								__value_siteprop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_state = state;
			if (__value_state != null) {
				sb.append("smstate")
						.append("=")
						.append(
								__value_state.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("smtype")
						.append("=")
						.append(
								__value_type.stream()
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
			var __value_langprop = langprop;
			if (__value_langprop != null) {
				ctx.addParameter(
						"smlangprop",
						__value_langprop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("smlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("smlimit", "max");
		}
		{
			var __value_siteprop = siteprop;
			if (__value_siteprop != null) {
				ctx.addParameter(
						"smsiteprop",
						__value_siteprop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_state = state;
			if (__value_state != null) {
				ctx.addParameter(
						"smstate",
						__value_state.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter(
						"smtype",
						__value_type.stream()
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
			c.accept(Sitematrix.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Sitematrix.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

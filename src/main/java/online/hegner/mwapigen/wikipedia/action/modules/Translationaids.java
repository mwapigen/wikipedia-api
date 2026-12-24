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
import online.hegner.mwapigen.wikipedia.action.parameters.TranslationaidsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Query all translations aids. */
public class Translationaids implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param title Page title of a known message, with namespace and language code.
	 */
	public static Translationaids create(@NonNull String title) {
		return new Translationaids(title);
	}

	private Translationaids(@NonNull String title) {
		this.title = title;
	}

	private @Nullable String group;
	private @Nullable List<TranslationaidsProp> prop;
	private String title;

	/** Message group the message belongs to. If empty then primary group is used. */
	public Translationaids group(String group) {
		this.group = group;
		return this;
	}

	/** Message group the message belongs to. If empty then primary group is used. */
	public @Nullable String getGroup() {
		return this.group;
	}

	/** Which translation helpers to include. */
	public Translationaids prop(TranslationaidsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which translation helpers to include. */
	public Translationaids prop(TranslationaidsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which translation helpers to include. */
	public @Nullable List<TranslationaidsProp> getProp() {
		return this.prop;
	}

	/** Page title of a known message, with namespace and language code. */
	public String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Translationaids(");
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("group").append("=").append(__value_group);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("prop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter("group", __value_group);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"prop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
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
			c.accept(Translationaids.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Translationaids.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

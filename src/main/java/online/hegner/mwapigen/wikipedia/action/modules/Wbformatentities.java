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
import online.hegner.mwapigen.wikipedia.action.parameters.WbformatentitiesGenerate;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Formats entity IDs to HTML or plain text. */
public class Wbformatentities implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param ids The entity IDs to format.
	 */
	public static Wbformatentities create(@NonNull String ids) {
		return new Wbformatentities(ids);
	}

	private Wbformatentities(@NonNull String ids) {
		this.ids = List.of(ids);
	}

	private @Nullable WbformatentitiesGenerate generate;
	private List<String> ids;

	/** The desired output format to generate. */
	public Wbformatentities generate(WbformatentitiesGenerate generate) {
		this.generate = generate;
		return this;
	}

	/** The desired output format to generate. */
	public @Nullable WbformatentitiesGenerate getGenerate() {
		return this.generate;
	}

	/** The entity IDs to format. */
	public List<String> getIds() {
		return this.ids;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbformatentities(");
		{
			var __value_generate = generate;
			if (__value_generate != null) {
				sb.append("generate").append("=").append(__value_generate.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				sb.append("ids")
						.append("=")
						.append(__value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_generate = generate;
			if (__value_generate != null) {
				ctx.addParameter("generate", __value_generate.getJsonValue());
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"ids", __value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Wbformatentities.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbformatentities.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

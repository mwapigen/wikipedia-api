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

/** Query suggestions from translation memories. */
public class Ttmserver implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param sourcelanguage The language code of the source text.
	 * @param targetlanguage The language code of the suggestion.
	 * @param text The text to find suggestions for.
	 */
	public static Ttmserver create(
			@NonNull String sourcelanguage, @NonNull String targetlanguage, @NonNull String text) {
		return new Ttmserver(sourcelanguage, targetlanguage, text);
	}

	private Ttmserver(
			@NonNull String sourcelanguage, @NonNull String targetlanguage, @NonNull String text) {
		this.sourcelanguage = sourcelanguage;
		this.targetlanguage = targetlanguage;
		this.text = text;
	}

	private @Nullable String service;
	private String sourcelanguage;
	private String targetlanguage;
	private String text;

	/** Which of the available translation services to use. */
	public Ttmserver service(String service) {
		this.service = service;
		return this;
	}

	/** Which of the available translation services to use. */
	public @Nullable String getService() {
		return this.service;
	}

	/** The language code of the source text. */
	public String getSourcelanguage() {
		return this.sourcelanguage;
	}

	/** The language code of the suggestion. */
	public String getTargetlanguage() {
		return this.targetlanguage;
	}

	/** The text to find suggestions for. */
	public String getText() {
		return this.text;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Ttmserver(");
		{
			var __value_service = service;
			if (__value_service != null) {
				sb.append("service").append("=").append(__value_service);
				sb.append(", ");
			}
		}
		{
			var __value_sourcelanguage = sourcelanguage;
			if (__value_sourcelanguage != null) {
				sb.append("sourcelanguage").append("=").append(__value_sourcelanguage);
				sb.append(", ");
			}
		}
		{
			var __value_targetlanguage = targetlanguage;
			if (__value_targetlanguage != null) {
				sb.append("targetlanguage").append("=").append(__value_targetlanguage);
				sb.append(", ");
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_service = service;
			if (__value_service != null) {
				ctx.addParameter("service", __value_service);
			}
		}
		{
			var __value_sourcelanguage = sourcelanguage;
			if (__value_sourcelanguage != null) {
				ctx.addParameter("sourcelanguage", __value_sourcelanguage);
			}
		}
		{
			var __value_targetlanguage = targetlanguage;
			if (__value_targetlanguage != null) {
				ctx.addParameter("targetlanguage", __value_targetlanguage);
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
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
			c.accept(Ttmserver.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Ttmserver.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

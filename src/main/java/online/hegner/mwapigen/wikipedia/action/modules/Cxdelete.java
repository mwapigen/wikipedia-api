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

/** Delete a draft translation created using the Content Translation extension. */
public class Cxdelete implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param from The source language code.
	 * @param sourcetitle The title of the source page.
	 * @param to The target language code.
	 */
	public static Cxdelete create(
			@NonNull String from, @NonNull String sourcetitle, @NonNull String to) {
		return new Cxdelete(from, sourcetitle, to);
	}

	private Cxdelete(@NonNull String from, @NonNull String sourcetitle, @NonNull String to) {
		this.from = from;
		this.sourcetitle = sourcetitle;
		this.to = to;
	}

	private String from;
	private String sourcetitle;
	private String to;
	private @Nullable String token;

	/** The source language code. */
	public String getFrom() {
		return this.from;
	}

	/** The title of the source page. */
	public String getSourcetitle() {
		return this.sourcetitle;
	}

	/** The target language code. */
	public String getTo() {
		return this.to;
	}

	public Cxdelete token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	public String toString() {
		var sb = new StringBuilder().append("Cxdelete(");
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("from").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_sourcetitle = sourcetitle;
			if (__value_sourcetitle != null) {
				sb.append("sourcetitle").append("=").append(__value_sourcetitle);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("to").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("from", __value_from);
			}
		}
		{
			var __value_sourcetitle = sourcetitle;
			if (__value_sourcetitle != null) {
				ctx.addParameter("sourcetitle", __value_sourcetitle);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("to", __value_to);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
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
			c.accept(Cxdelete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Cxdelete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

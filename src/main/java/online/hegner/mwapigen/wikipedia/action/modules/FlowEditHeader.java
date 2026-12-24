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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowEditHeaderFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Edits a board description.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#edit-header">https://www.mediawiki.org/wiki/Extension:Flow/API#edit-header</a>
 */
public class FlowEditHeader
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param content Content for description.
	 */
	public static FlowEditHeader create(@NonNull String content) {
		return new FlowEditHeader(content);
	}

	private FlowEditHeader(@NonNull String content) {
		this.content = content;
	}

	private String content;
	private @Nullable FlowEditHeaderFormat format;
	private @Nullable String prev_revision;
	private @Nullable String token;

	/** Content for description. */
	public String getContent() {
		return this.content;
	}

	/** Format of the description (wikitext|html) */
	public FlowEditHeader format(FlowEditHeaderFormat format) {
		this.format = format;
		return this;
	}

	/** Format of the description (wikitext|html) */
	public @Nullable FlowEditHeaderFormat getFormat() {
		return this.format;
	}

	/** Revision ID of the current description revision, to check for edit conflicts. */
	public FlowEditHeader prev_revision(String prev_revision) {
		this.prev_revision = prev_revision;
		return this;
	}

	/** Revision ID of the current description revision, to check for edit conflicts. */
	public @Nullable String getPrev_revision() {
		return this.prev_revision;
	}

	public FlowEditHeader token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowEditHeader(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("ehcontent").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("ehformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				sb.append("ehprev_revision").append("=").append(__value_prev_revision);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("ehtoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_content = content;
			if (__value_content != null) {
				ctx.addParameter("ehcontent", __value_content);
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("ehformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				ctx.addParameter("ehprev_revision", __value_prev_revision);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("ehtoken", __value_token);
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
			c.accept(FlowEditHeader.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowEditHeader.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

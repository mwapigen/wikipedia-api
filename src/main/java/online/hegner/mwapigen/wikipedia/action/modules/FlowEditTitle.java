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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Edits a topic's title.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#edit-title">https://www.mediawiki.org/wiki/Extension:Flow/API#edit-title</a>
 */
public class FlowEditTitle
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param content Content for title, in the same format allowed for edit summaries
	 *	 (topic-title-wikitext).
	 * @param prev_revision Revision ID of the current title revision, to check for edit conflicts.
	 */
	public static FlowEditTitle create(@NonNull String content, @NonNull String prev_revision) {
		return new FlowEditTitle(content, prev_revision);
	}

	private FlowEditTitle(@NonNull String content, @NonNull String prev_revision) {
		this.content = content;
		this.prev_revision = prev_revision;
	}

	private String content;
	private String prev_revision;
	private @Nullable String token;

	/** Content for title, in the same format allowed for edit summaries (topic-title-wikitext). */
	public String getContent() {
		return this.content;
	}

	/** Revision ID of the current title revision, to check for edit conflicts. */
	public String getPrev_revision() {
		return this.prev_revision;
	}

	public FlowEditTitle token(String token) {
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
		var sb = new StringBuilder().append("FlowEditTitle(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("etcontent").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				sb.append("etprev_revision").append("=").append(__value_prev_revision);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("ettoken").append("=").append(__value_token);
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
				ctx.addParameter("etcontent", __value_content);
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				ctx.addParameter("etprev_revision", __value_prev_revision);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("ettoken", __value_token);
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
			c.accept(FlowEditTitle.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowEditTitle.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

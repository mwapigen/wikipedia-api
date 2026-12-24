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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowEditPostFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Edits a post's content.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#edit-post">https://www.mediawiki.org/wiki/Extension:Flow/API#edit-post</a>
 */
public class FlowEditPost
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param content Content for post.
	 * @param postId Post ID.
	 * @param prev_revision Revision ID of the current post revision, to check for edit conflicts.
	 */
	public static FlowEditPost create(
			@NonNull String content, @NonNull String postId, @NonNull String prev_revision) {
		return new FlowEditPost(content, postId, prev_revision);
	}

	private FlowEditPost(
			@NonNull String content, @NonNull String postId, @NonNull String prev_revision) {
		this.content = content;
		this.postId = postId;
		this.prev_revision = prev_revision;
	}

	private String content;
	private @Nullable FlowEditPostFormat format;
	private String postId;
	private String prev_revision;
	private @Nullable String token;

	/** Content for post. */
	public String getContent() {
		return this.content;
	}

	/** Format of the post content (wikitext|html) */
	public FlowEditPost format(FlowEditPostFormat format) {
		this.format = format;
		return this;
	}

	/** Format of the post content (wikitext|html) */
	public @Nullable FlowEditPostFormat getFormat() {
		return this.format;
	}

	/** Post ID. */
	public String getPostId() {
		return this.postId;
	}

	/** Revision ID of the current post revision, to check for edit conflicts. */
	public String getPrev_revision() {
		return this.prev_revision;
	}

	public FlowEditPost token(String token) {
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
		var sb = new StringBuilder().append("FlowEditPost(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("epcontent").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("epformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_postId = postId;
			if (__value_postId != null) {
				sb.append("eppostId").append("=").append(__value_postId);
				sb.append(", ");
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				sb.append("epprev_revision").append("=").append(__value_prev_revision);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("eptoken").append("=").append(__value_token);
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
				ctx.addParameter("epcontent", __value_content);
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("epformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_postId = postId;
			if (__value_postId != null) {
				ctx.addParameter("eppostId", __value_postId);
			}
		}
		{
			var __value_prev_revision = prev_revision;
			if (__value_prev_revision != null) {
				ctx.addParameter("epprev_revision", __value_prev_revision);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("eptoken", __value_token);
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
			c.accept(FlowEditPost.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowEditPost.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

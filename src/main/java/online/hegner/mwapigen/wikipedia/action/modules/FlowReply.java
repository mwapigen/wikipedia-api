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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowReplyFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Replies to a post.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#reply">https://www.mediawiki.org/wiki/Extension:Flow/API#reply</a>
 */
public class FlowReply
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param content Content for new post.
	 * @param replyTo Post ID to reply to.
	 */
	public static FlowReply create(@NonNull String content, @NonNull String replyTo) {
		return new FlowReply(content, replyTo);
	}

	private FlowReply(@NonNull String content, @NonNull String replyTo) {
		this.content = content;
		this.replyTo = replyTo;
	}

	private String content;
	private @Nullable FlowReplyFormat format;
	private String replyTo;
	private @Nullable String token;

	/** Content for new post. */
	public String getContent() {
		return this.content;
	}

	/** Format of the new post (wikitext|html) */
	public FlowReply format(FlowReplyFormat format) {
		this.format = format;
		return this;
	}

	/** Format of the new post (wikitext|html) */
	public @Nullable FlowReplyFormat getFormat() {
		return this.format;
	}

	/** Post ID to reply to. */
	public String getReplyTo() {
		return this.replyTo;
	}

	public FlowReply token(String token) {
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
		var sb = new StringBuilder().append("FlowReply(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("repcontent").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("repformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_replyTo = replyTo;
			if (__value_replyTo != null) {
				sb.append("repreplyTo").append("=").append(__value_replyTo);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("reptoken").append("=").append(__value_token);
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
				ctx.addParameter("repcontent", __value_content);
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("repformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_replyTo = replyTo;
			if (__value_replyTo != null) {
				ctx.addParameter("repreplyTo", __value_replyTo);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("reptoken", __value_token);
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
			c.accept(FlowReply.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowReply.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

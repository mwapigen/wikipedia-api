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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowNewTopicFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * Creates a new Structured Discussions topic on the given workflow.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#new-topic">https://www.mediawiki.org/wiki/Extension:Flow/API#new-topic</a>
 */
public class FlowNewTopic
		implements Module<ApiResponse>, TokenModule, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param content Content for the topic's initial reply.
	 * @param topic Text for new topic title.
	 */
	public static FlowNewTopic create(@NonNull String content, @NonNull String topic) {
		return new FlowNewTopic(content, topic);
	}

	private FlowNewTopic(@NonNull String content, @NonNull String topic) {
		this.content = content;
		this.topic = topic;
	}

	private String content;
	private @Nullable FlowNewTopicFormat format;
	private @Nullable String token;
	private String topic;

	/** Content for the topic's initial reply. */
	public String getContent() {
		return this.content;
	}

	/** Format of the new topic's initial reply (wikitext|html) */
	public FlowNewTopic format(FlowNewTopicFormat format) {
		this.format = format;
		return this;
	}

	/** Format of the new topic's initial reply (wikitext|html) */
	public @Nullable FlowNewTopicFormat getFormat() {
		return this.format;
	}

	public FlowNewTopic token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Text for new topic title. */
	public String getTopic() {
		return this.topic;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowNewTopic(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("ntcontent").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("ntformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("nttoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_topic = topic;
			if (__value_topic != null) {
				sb.append("nttopic").append("=").append(__value_topic);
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
				ctx.addParameter("ntcontent", __value_content);
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("ntformat", __value_format.getJsonValue());
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("nttoken", __value_token);
			}
		}
		{
			var __value_topic = topic;
			if (__value_topic != null) {
				ctx.addParameter("nttopic", __value_topic);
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
			c.accept(FlowNewTopic.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowNewTopic.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

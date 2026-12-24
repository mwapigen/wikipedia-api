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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowViewPostHistoryFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * View the revision history of a post.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#view-post-history">https://www.mediawiki.org/wiki/Extension:Flow/API#view-post-history</a>
 */
public class FlowViewPostHistory implements Module<ApiResponse>, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param postId ID of the post for which to view revision history.
	 */
	public static FlowViewPostHistory create(@NonNull String postId) {
		return new FlowViewPostHistory(postId);
	}

	private FlowViewPostHistory(@NonNull String postId) {
		this.postId = postId;
	}

	private @Nullable FlowViewPostHistoryFormat format;
	private String postId;

	/** Format to return the content in. */
	public FlowViewPostHistory format(FlowViewPostHistoryFormat format) {
		this.format = format;
		return this;
	}

	/** Format to return the content in. */
	public @Nullable FlowViewPostHistoryFormat getFormat() {
		return this.format;
	}

	/** ID of the post for which to view revision history. */
	public String getPostId() {
		return this.postId;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowViewPostHistory(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("vphformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_postId = postId;
			if (__value_postId != null) {
				sb.append("vphpostId").append("=").append(__value_postId);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("vphformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_postId = postId;
			if (__value_postId != null) {
				ctx.addParameter("vphpostId", __value_postId);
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
			c.accept(FlowViewPostHistory.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowViewPostHistory.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

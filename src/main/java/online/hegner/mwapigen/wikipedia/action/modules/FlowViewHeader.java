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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowViewHeaderFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowSubmodule.FlowSubmoduleModule;

/**
 * View a board description.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#view-header">https://www.mediawiki.org/wiki/Extension:Flow/API#view-header</a>
 */
public class FlowViewHeader implements Module<ApiResponse>, FlowSubmoduleModule<ApiResponse> {
	public static FlowViewHeader create() {
		return new FlowViewHeader();
	}

	private FlowViewHeader() {}

	private @Nullable FlowViewHeaderFormat format;
	private @Nullable String revId;

	/** Format to return the content in. */
	public FlowViewHeader format(FlowViewHeaderFormat format) {
		this.format = format;
		return this;
	}

	/** Format to return the content in. */
	public @Nullable FlowViewHeaderFormat getFormat() {
		return this.format;
	}

	/** Load this revision, instead of the most recent. */
	public FlowViewHeader revId(String revId) {
		this.revId = revId;
		return this;
	}

	/** Load this revision, instead of the most recent. */
	public @Nullable String getRevId() {
		return this.revId;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowViewHeader(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("vhformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_revId = revId;
			if (__value_revId != null) {
				sb.append("vhrevId").append("=").append(__value_revId);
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
				ctx.addParameter("vhformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_revId = revId;
			if (__value_revId != null) {
				ctx.addParameter("vhrevId", __value_revId);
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
			c.accept(FlowViewHeader.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowViewHeader.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

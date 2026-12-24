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
 * Retrieve information necessary to undo description edits.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Extension:Flow/API#undo-edit-header">https://www.mediawiki.org/wiki/Extension:Flow/API#undo-edit-header</a>
 */
public class FlowUndoEditHeader implements Module<ApiResponse>, FlowSubmoduleModule<ApiResponse> {
	/**
	 * @param endId Revision ID to end undo at.
	 * @param startId Revision ID to start undo at.
	 */
	public static FlowUndoEditHeader create(@NonNull String endId, @NonNull String startId) {
		return new FlowUndoEditHeader(endId, startId);
	}

	private FlowUndoEditHeader(@NonNull String endId, @NonNull String startId) {
		this.endId = endId;
		this.startId = startId;
	}

	private String endId;
	private String startId;

	/** Revision ID to end undo at. */
	public String getEndId() {
		return this.endId;
	}

	/** Revision ID to start undo at. */
	public String getStartId() {
		return this.startId;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowUndoEditHeader(");
		{
			var __value_endId = endId;
			if (__value_endId != null) {
				sb.append("uehendId").append("=").append(__value_endId);
				sb.append(", ");
			}
		}
		{
			var __value_startId = startId;
			if (__value_startId != null) {
				sb.append("uehstartId").append("=").append(__value_startId);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_endId = endId;
			if (__value_endId != null) {
				ctx.addParameter("uehendId", __value_endId);
			}
		}
		{
			var __value_startId = startId;
			if (__value_startId != null) {
				ctx.addParameter("uehstartId", __value_startId);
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
			c.accept(FlowUndoEditHeader.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowUndoEditHeader.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

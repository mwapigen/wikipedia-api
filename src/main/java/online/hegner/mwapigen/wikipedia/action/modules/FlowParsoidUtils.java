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
import online.hegner.mwapigen.wikipedia.action.parameters.FlowParsoidUtilsFrom;
import online.hegner.mwapigen.wikipedia.action.parameters.FlowParsoidUtilsTo;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Convert text between wikitext and HTML. */
public class FlowParsoidUtils implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param content Content to be converted.
	 * @param from Format to convert content from.
	 * @param to Format to convert content to.
	 */
	public static FlowParsoidUtils create(
			@NonNull String content,
			@NonNull FlowParsoidUtilsFrom from,
			@NonNull FlowParsoidUtilsTo to) {
		return new FlowParsoidUtils(content, from, to);
	}

	private FlowParsoidUtils(
			@NonNull String content,
			@NonNull FlowParsoidUtilsFrom from,
			@NonNull FlowParsoidUtilsTo to) {
		this.content = content;
		this.from = from;
		this.to = to;
	}

	private String content;
	private FlowParsoidUtilsFrom from;
	private @Nullable Long pageid;
	private @Nullable String title;
	private FlowParsoidUtilsTo to;

	/** Content to be converted. */
	public String getContent() {
		return this.content;
	}

	/** Format to convert content from. */
	public FlowParsoidUtilsFrom getFrom() {
		return this.from;
	}

	/** ID of the page. Cannot be used together with title. */
	public FlowParsoidUtils pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/** ID of the page. Cannot be used together with title. */
	public @Nullable Long getPageid() {
		return this.pageid;
	}

	/** Title of the page. Cannot be used together with pageid. */
	public FlowParsoidUtils title(String title) {
		this.title = title;
		return this;
	}

	/** Title of the page. Cannot be used together with pageid. */
	public @Nullable String getTitle() {
		return this.title;
	}

	/** Format to convert content to. */
	public FlowParsoidUtilsTo getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(
				Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("FlowParsoidUtils(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("content").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("from").append("=").append(__value_from.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				sb.append("pageid").append("=").append(__value_pageid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("to").append("=").append(__value_to.getJsonValue());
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
				ctx.addParameter("content", __value_content);
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("from", __value_from.getJsonValue());
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("to", __value_to.getJsonValue());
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
			c.accept(FlowParsoidUtils.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(FlowParsoidUtils.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

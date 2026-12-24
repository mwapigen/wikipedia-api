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
import online.hegner.mwapigen.wikipedia.action.parameters.PagetriageactionReviewed;
import online.hegner.mwapigen.wikipedia.action.parameters.PagetriageactionTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Mark an article as reviewed or unreviewed. */
public class Pagetriageaction
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param pageid ID for the page that the action is performed on.
	 */
	public static Pagetriageaction create(@NonNull Long pageid) {
		return new Pagetriageaction(pageid);
	}

	private Pagetriageaction(@NonNull Long pageid) {
		this.pageid = pageid;
	}

	private @Nullable Boolean enqueue;
	private @Nullable String note;
	private Long pageid;
	private @Nullable PagetriageactionReviewed reviewed;
	private @Nullable Boolean skipnotif;
	private @Nullable List<PagetriageactionTags> tags;
	private @Nullable String token;

	/** Whether the page should be added to PageTriage queue. */
	public Pagetriageaction enqueue(Boolean enqueue) {
		this.enqueue = enqueue;
		return this;
	}

	/** Whether the page should be added to PageTriage queue. */
	public @Nullable Boolean getEnqueue() {
		return this.enqueue;
	}

	/** Personal note to page creators from reviewers. */
	public Pagetriageaction note(String note) {
		this.note = note;
		return this;
	}

	/** Personal note to page creators from reviewers. */
	public @Nullable String getNote() {
		return this.note;
	}

	/** ID for the page that the action is performed on. */
	public Long getPageid() {
		return this.pageid;
	}

	/** Whether the page should be marked as reviewed */
	public Pagetriageaction reviewed(PagetriageactionReviewed reviewed) {
		this.reviewed = reviewed;
		return this;
	}

	/** Whether the page should be marked as reviewed */
	public @Nullable PagetriageactionReviewed getReviewed() {
		return this.reviewed;
	}

	/** Whether to skip notification. */
	public Pagetriageaction skipnotif(Boolean skipnotif) {
		this.skipnotif = skipnotif;
		return this;
	}

	/** Whether to skip notification. */
	public @Nullable Boolean getSkipnotif() {
		return this.skipnotif;
	}

	/** Change tags to apply to the log entries generated for this action. */
	public Pagetriageaction tags(PagetriageactionTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entries generated for this action. */
	public Pagetriageaction tags(PagetriageactionTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entries generated for this action. */
	public @Nullable List<PagetriageactionTags> getTags() {
		return this.tags;
	}

	public Pagetriageaction token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN);
	}

	public String toString() {
		var sb = new StringBuilder().append("Pagetriageaction(");
		{
			var __value_enqueue = enqueue;
			if (__value_enqueue != null) {
				sb.append("enqueue").append("=").append(__value_enqueue.toString());
				sb.append(", ");
			}
		}
		{
			var __value_note = note;
			if (__value_note != null) {
				sb.append("note").append("=").append(__value_note);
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
			var __value_reviewed = reviewed;
			if (__value_reviewed != null) {
				sb.append("reviewed").append("=").append(__value_reviewed.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_skipnotif = skipnotif;
			if (__value_skipnotif != null) {
				sb.append("skipnotif").append("=").append(__value_skipnotif.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(
								__value_tags.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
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
			var __value_enqueue = enqueue;
			if (__value_enqueue != null) {
				ctx.addParameter("enqueue", __value_enqueue.toString());
			}
		}
		{
			var __value_note = note;
			if (__value_note != null) {
				ctx.addParameter("note", __value_note);
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_reviewed = reviewed;
			if (__value_reviewed != null) {
				ctx.addParameter("reviewed", __value_reviewed.getJsonValue());
			}
		}
		{
			var __value_skipnotif = skipnotif;
			if (__value_skipnotif != null) {
				ctx.addParameter("skipnotif", __value_skipnotif.toString());
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags",
						__value_tags.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(Pagetriageaction.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Pagetriageaction.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

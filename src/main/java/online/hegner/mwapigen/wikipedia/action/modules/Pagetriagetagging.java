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
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Add tags to an article. */
public class Pagetriagetagging
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param pageid The article for which to be tagged.
	 * @param taglist Pipe-separated list of tags.
	 * @param wikitext The wikitext containing the tag added to the article.
	 */
	public static Pagetriagetagging create(
			@NonNull Long pageid, @NonNull String taglist, @NonNull String wikitext) {
		return new Pagetriagetagging(pageid, taglist, wikitext);
	}

	private Pagetriagetagging(
			@NonNull Long pageid, @NonNull String taglist, @NonNull String wikitext) {
		this.pageid = pageid;
		this.taglist = List.of(taglist);
		this.wikitext = wikitext;
	}

	private @Nullable Boolean deletion;
	private @Nullable String note;
	private Long pageid;
	private List<String> taglist;
	private @Nullable String token;
	private String wikitext;

	/** Whether or not the tagging is for a deletion nomination. */
	public Pagetriagetagging deletion(Boolean deletion) {
		this.deletion = deletion;
		return this;
	}

	/** Whether or not the tagging is for a deletion nomination. */
	public @Nullable Boolean getDeletion() {
		return this.deletion;
	}

	/** Personal note to page creators from reviewers. */
	public Pagetriagetagging note(String note) {
		this.note = note;
		return this;
	}

	/** Personal note to page creators from reviewers. */
	public @Nullable String getNote() {
		return this.note;
	}

	/** The article for which to be tagged. */
	public Long getPageid() {
		return this.pageid;
	}

	/** Pipe-separated list of tags. */
	public List<String> getTaglist() {
		return this.taglist;
	}

	public Pagetriagetagging token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** The wikitext containing the tag added to the article. */
	public String getWikitext() {
		return this.wikitext;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN);
	}

	public String toString() {
		var sb = new StringBuilder().append("Pagetriagetagging(");
		{
			var __value_deletion = deletion;
			if (__value_deletion != null) {
				sb.append("deletion").append("=").append(__value_deletion.toString());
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
			var __value_taglist = taglist;
			if (__value_taglist != null) {
				sb.append("taglist")
						.append("=")
						.append(
								__value_taglist.stream()
										.map(v -> v)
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
		{
			var __value_wikitext = wikitext;
			if (__value_wikitext != null) {
				sb.append("wikitext").append("=").append(__value_wikitext);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_deletion = deletion;
			if (__value_deletion != null) {
				ctx.addParameter("deletion", __value_deletion.toString());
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
			var __value_taglist = taglist;
			if (__value_taglist != null) {
				ctx.addParameter(
						"taglist",
						__value_taglist.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_wikitext = wikitext;
			if (__value_wikitext != null) {
				ctx.addParameter("wikitext", __value_wikitext);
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
			c.accept(Pagetriagetagging.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Pagetriagetagging.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

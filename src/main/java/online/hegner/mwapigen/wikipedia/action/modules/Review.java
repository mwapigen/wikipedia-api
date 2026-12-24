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

/** Review a revision by approving or de-approving it. */
public class Review implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Review create() {
		return new Review();
	}

	private Review() {}

	private @Nullable String comment;
	private @Nullable String revid;
	private @Nullable String token;
	private @Nullable Boolean unapprove;

	/** Comment for the review. */
	public Review comment(String comment) {
		this.comment = comment;
		return this;
	}

	/** Comment for the review. */
	public @Nullable String getComment() {
		return this.comment;
	}

	/** The revision ID for which to set the flags. */
	public Review revid(String revid) {
		this.revid = revid;
		return this;
	}

	/** The revision ID for which to set the flags. */
	public @Nullable String getRevid() {
		return this.revid;
	}

	public Review token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** If set, revision will be unapproved rather than approved. */
	public Review unapprove(Boolean unapprove) {
		this.unapprove = unapprove;
		return this;
	}

	/** If set, revision will be unapproved rather than approved. */
	public @Nullable Boolean getUnapprove() {
		return this.unapprove;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE);
	}

	public String toString() {
		var sb = new StringBuilder().append("Review(");
		{
			var __value_comment = comment;
			if (__value_comment != null) {
				sb.append("comment").append("=").append(__value_comment);
				sb.append(", ");
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				sb.append("revid").append("=").append(__value_revid);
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
			var __value_unapprove = unapprove;
			if (__value_unapprove != null) {
				sb.append("unapprove").append("=").append(__value_unapprove.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_comment = comment;
			if (__value_comment != null) {
				ctx.addParameter("comment", __value_comment);
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter("revid", __value_revid);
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
			var __value_unapprove = unapprove;
			if (__value_unapprove != null) {
				ctx.addParameter("unapprove", __value_unapprove.toString());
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
			c.accept(Review.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Review.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

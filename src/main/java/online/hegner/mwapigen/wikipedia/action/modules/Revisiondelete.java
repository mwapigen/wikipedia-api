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
import online.hegner.mwapigen.wikipedia.action.parameters.RevisiondeleteHide;
import online.hegner.mwapigen.wikipedia.action.parameters.RevisiondeleteShow;
import online.hegner.mwapigen.wikipedia.action.parameters.RevisiondeleteSuppress;
import online.hegner.mwapigen.wikipedia.action.parameters.RevisiondeleteType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Delete and undelete revisions.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Revisiondelete">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Revisiondelete</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiRevisionDelete.php">includes/Api/ApiRevisionDelete.php</a>
 */
public class Revisiondelete
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param ids Identifiers for the revisions to be deleted.
	 * @param type Type of revision deletion being performed.
	 */
	public static Revisiondelete create(@NonNull String ids, @NonNull RevisiondeleteType type) {
		return new Revisiondelete(ids, type);
	}

	private Revisiondelete(@NonNull String ids, @NonNull RevisiondeleteType type) {
		this.ids = List.of(ids);
		this.type = type;
	}

	private @Nullable List<RevisiondeleteHide> hide;
	private List<String> ids;
	private @Nullable String reason;
	private @Nullable List<RevisiondeleteShow> show;
	private @Nullable RevisiondeleteSuppress suppress;
	private @Nullable List<String> tags;
	private @Nullable String target;
	private @Nullable String token;
	private RevisiondeleteType type;

	/** What to hide for each revision. */
	public Revisiondelete hide(RevisiondeleteHide hide) {
		this.hide = List.of(hide);
		return this;
	}

	/** What to hide for each revision. */
	public Revisiondelete hide(RevisiondeleteHide... hide) {
		this.hide = List.of(hide);
		return this;
	}

	/** What to hide for each revision. */
	public @Nullable List<RevisiondeleteHide> getHide() {
		return this.hide;
	}

	/** Identifiers for the revisions to be deleted. */
	public List<String> getIds() {
		return this.ids;
	}

	/** Reason for the deletion or undeletion. */
	public Revisiondelete reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the deletion or undeletion. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** What to unhide for each revision. */
	public Revisiondelete show(RevisiondeleteShow show) {
		this.show = List.of(show);
		return this;
	}

	/** What to unhide for each revision. */
	public Revisiondelete show(RevisiondeleteShow... show) {
		this.show = List.of(show);
		return this;
	}

	/** What to unhide for each revision. */
	public @Nullable List<RevisiondeleteShow> getShow() {
		return this.show;
	}

	/** Whether to suppress data from administrators as well as others. */
	public Revisiondelete suppress(RevisiondeleteSuppress suppress) {
		this.suppress = suppress;
		return this;
	}

	/** Whether to suppress data from administrators as well as others. */
	public @Nullable RevisiondeleteSuppress getSuppress() {
		return this.suppress;
	}

	/** Tags to apply to the entry in the deletion log. */
	public Revisiondelete tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the entry in the deletion log. */
	public Revisiondelete tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the entry in the deletion log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/** Page title for the revision deletion, if required for the type. */
	public Revisiondelete target(String target) {
		this.target = target;
		return this;
	}

	/** Page title for the revision deletion, if required for the type. */
	public @Nullable String getTarget() {
		return this.target;
	}

	public Revisiondelete token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Type of revision deletion being performed. */
	public RevisiondeleteType getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Revisiondelete(");
		{
			var __value_hide = hide;
			if (__value_hide != null) {
				sb.append("hide")
						.append("=")
						.append(
								__value_hide.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				sb.append("ids")
						.append("=")
						.append(__value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				sb.append("show")
						.append("=")
						.append(
								__value_show.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_suppress = suppress;
			if (__value_suppress != null) {
				sb.append("suppress").append("=").append(__value_suppress.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				sb.append("target").append("=").append(__value_target);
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
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type").append("=").append(__value_type.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_hide = hide;
			if (__value_hide != null) {
				ctx.addParameter(
						"hide",
						__value_hide.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"ids", __value_ids.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_show = show;
			if (__value_show != null) {
				ctx.addParameter(
						"show",
						__value_show.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_suppress = suppress;
			if (__value_suppress != null) {
				ctx.addParameter("suppress", __value_suppress.getJsonValue());
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("target", __value_target);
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
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("type", __value_type.getJsonValue());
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
			c.accept(Revisiondelete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Revisiondelete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

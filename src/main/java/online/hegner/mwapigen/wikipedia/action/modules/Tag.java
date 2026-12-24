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

/**
 * Add or remove change tags from individual revisions or log entries.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Tag">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Tag</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiTag.php">includes/Api/ApiTag.php</a>
 */
public class Tag implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Tag create() {
		return new Tag();
	}

	private Tag() {}

	private @Nullable List<String> add;
	private @Nullable List<Long> logid;
	private @Nullable List<Long> rcid;
	private @Nullable String reason;
	private @Nullable List<String> remove;
	private @Nullable List<Long> revid;
	private @Nullable List<String> tags;
	private @Nullable String token;

	/** Tags to add. Only manually defined tags can be added. */
	public Tag add(String add) {
		this.add = List.of(add);
		return this;
	}

	/** Tags to add. Only manually defined tags can be added. */
	public Tag add(String... add) {
		this.add = List.of(add);
		return this;
	}

	/** Tags to add. Only manually defined tags can be added. */
	public @Nullable List<String> getAdd() {
		return this.add;
	}

	/** One or more log entry IDs from which to add or remove the tag. */
	public Tag logid(Long logid) {
		this.logid = List.of(logid);
		return this;
	}

	/** One or more log entry IDs from which to add or remove the tag. */
	public Tag logid(Long... logid) {
		this.logid = List.of(logid);
		return this;
	}

	/** One or more log entry IDs from which to add or remove the tag. */
	public @Nullable List<Long> getLogid() {
		return this.logid;
	}

	/** One or more recent changes IDs from which to add or remove the tag. */
	public Tag rcid(Long rcid) {
		this.rcid = List.of(rcid);
		return this;
	}

	/** One or more recent changes IDs from which to add or remove the tag. */
	public Tag rcid(Long... rcid) {
		this.rcid = List.of(rcid);
		return this;
	}

	/** One or more recent changes IDs from which to add or remove the tag. */
	public @Nullable List<Long> getRcid() {
		return this.rcid;
	}

	/** Reason for the change. */
	public Tag reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the change. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * Tags to remove. Only tags that are either manually defined or completely undefined can be
	 * removed.
	 */
	public Tag remove(String remove) {
		this.remove = List.of(remove);
		return this;
	}

	/**
	 * Tags to remove. Only tags that are either manually defined or completely undefined can be
	 * removed.
	 */
	public Tag remove(String... remove) {
		this.remove = List.of(remove);
		return this;
	}

	/**
	 * Tags to remove. Only tags that are either manually defined or completely undefined can be
	 * removed.
	 */
	public @Nullable List<String> getRemove() {
		return this.remove;
	}

	/** One or more revision IDs from which to add or remove the tag. */
	public Tag revid(Long revid) {
		this.revid = List.of(revid);
		return this;
	}

	/** One or more revision IDs from which to add or remove the tag. */
	public Tag revid(Long... revid) {
		this.revid = List.of(revid);
		return this;
	}

	/** One or more revision IDs from which to add or remove the tag. */
	public @Nullable List<Long> getRevid() {
		return this.revid;
	}

	/** Tags to apply to the log entry that will be created as a result of this action. */
	public Tag tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the log entry that will be created as a result of this action. */
	public Tag tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the log entry that will be created as a result of this action. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Tag token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Tag(");
		{
			var __value_add = add;
			if (__value_add != null) {
				sb.append("add")
						.append("=")
						.append(__value_add.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_logid = logid;
			if (__value_logid != null) {
				sb.append("logid")
						.append("=")
						.append(
								__value_logid.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_rcid = rcid;
			if (__value_rcid != null) {
				sb.append("rcid")
						.append("=")
						.append(
								__value_rcid.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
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
			var __value_remove = remove;
			if (__value_remove != null) {
				sb.append("remove")
						.append("=")
						.append(
								__value_remove.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				sb.append("revid")
						.append("=")
						.append(
								__value_revid.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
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
			var __value_add = add;
			if (__value_add != null) {
				ctx.addParameter(
						"add", __value_add.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_logid = logid;
			if (__value_logid != null) {
				ctx.addParameter(
						"logid",
						__value_logid.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_rcid = rcid;
			if (__value_rcid != null) {
				ctx.addParameter(
						"rcid",
						__value_rcid.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_remove = remove;
			if (__value_remove != null) {
				ctx.addParameter(
						"remove",
						__value_remove.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter(
						"revid",
						__value_revid.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Tag.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Tag.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

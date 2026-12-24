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
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbusereviewDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAbusereviewProp;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/** List the edits that wait for review on [[{{#special:AbuseReview}}]]. */
public class QueryAbusereview
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	/**
	 * @param queue Which tab of [[{{#special:AbuseReview}}]] to list.
	 */
	public static QueryAbusereview create(@NonNull String queue) {
		return new QueryAbusereview(queue);
	}

	private QueryAbusereview(@NonNull String queue) {
		this.queue = queue;
	}

	private @Nullable QueryAbusereviewDir dir;
	private @Nullable Instant end;
	private @Nullable Integer limit;
	private @Nullable List<String> page;
	private @Nullable List<QueryAbusereviewProp> prop;
	private String queue;
	private @Nullable List<Long> revid;
	private @Nullable Boolean showfalsepositives;
	private @Nullable Boolean showhandled;
	private @Nullable Boolean showrecent;
	private @Nullable Instant start;
	private @Nullable List<String> user;
	private @Nullable Integer limitOverride;

	public QueryAbusereview dir(QueryAbusereviewDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryAbusereviewDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop listing at. */
	public QueryAbusereview end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop listing at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** How many edits to list. */
	public QueryAbusereview limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many edits to list. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only list edits to these pages. */
	public QueryAbusereview page(String page) {
		this.page = List.of(page);
		return this;
	}

	/** Only list edits to these pages. */
	public QueryAbusereview page(String... page) {
		this.page = List.of(page);
		return this;
	}

	/** Only list edits to these pages. */
	public @Nullable List<String> getPage() {
		return this.page;
	}

	/** Which properties to get: */
	public QueryAbusereview prop(QueryAbusereviewProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryAbusereview prop(QueryAbusereviewProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryAbusereviewProp> getProp() {
		return this.prop;
	}

	/** Which tab of [[{{#special:AbuseReview}}]] to list. */
	public String getQueue() {
		return this.queue;
	}

	/** Only list these revisions. */
	public QueryAbusereview revid(Long revid) {
		this.revid = List.of(revid);
		return this;
	}

	/** Only list these revisions. */
	public QueryAbusereview revid(Long... revid) {
		this.revid = List.of(revid);
		return this;
	}

	/** Only list these revisions. */
	public @Nullable List<Long> getRevid() {
		return this.revid;
	}

	/**
	 * Also list edits marked as false positives. Same as
	 * "{{int:wikimediaantiabuse-special-abuse-review-show-false-positives}}" on
	 * [[{{#special:AbuseReview}}]].
	 */
	public QueryAbusereview showfalsepositives(Boolean showfalsepositives) {
		this.showfalsepositives = showfalsepositives;
		return this;
	}

	/**
	 * Also list edits marked as false positives. Same as
	 * "{{int:wikimediaantiabuse-special-abuse-review-show-false-positives}}" on
	 * [[{{#special:AbuseReview}}]].
	 */
	public @Nullable Boolean getShowfalsepositives() {
		return this.showfalsepositives;
	}

	/**
	 * Also list edits that no longer need a review: edits marked "no further action", and edits
	 * that were reverted, deleted or suppressed. Same as
	 * "{{int:wikimediaantiabuse-special-abuse-review-show-handled-revisions}}" on
	 * [[{{#special:AbuseReview}}]].
	 */
	public QueryAbusereview showhandled(Boolean showhandled) {
		this.showhandled = showhandled;
		return this;
	}

	/**
	 * Also list edits that no longer need a review: edits marked "no further action", and edits
	 * that were reverted, deleted or suppressed. Same as
	 * "{{int:wikimediaantiabuse-special-abuse-review-show-handled-revisions}}" on
	 * [[{{#special:AbuseReview}}]].
	 */
	public @Nullable Boolean getShowhandled() {
		return this.showhandled;
	}

	/**
	 * Also list edits from the last few minutes, which some tabs hide for a while. Same as the
	 * "{{int:wikimediaantiabuse-special-abuse-review-filter-recent-edits-header}}" filter on
	 * [[{{#special:AbuseReview}}]]. The delay never applies to edits asked for with
	 * <var>abrrevid</var>.
	 */
	public QueryAbusereview showrecent(Boolean showrecent) {
		this.showrecent = showrecent;
		return this;
	}

	/**
	 * Also list edits from the last few minutes, which some tabs hide for a while. Same as the
	 * "{{int:wikimediaantiabuse-special-abuse-review-filter-recent-edits-header}}" filter on
	 * [[{{#special:AbuseReview}}]]. The delay never applies to edits asked for with
	 * <var>abrrevid</var>.
	 */
	public @Nullable Boolean getShowrecent() {
		return this.showrecent;
	}

	/** The timestamp to start listing from. */
	public QueryAbusereview start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start listing from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list edits by these users. */
	public QueryAbusereview user(String user) {
		this.user = List.of(user);
		return this;
	}

	/** Only list edits by these users. */
	public QueryAbusereview user(String... user) {
		this.user = List.of(user);
		return this;
	}

	/** Only list edits by these users. */
	public @Nullable List<String> getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "abrcontinue";
	}

	@Override
	public @Nullable Long requestedLimit() {
		return limit == null ? null : limit.longValue();
	}

	@Override
	public void applyLimitOverride(@Nullable Integer limit) {
		this.limitOverride = limit;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("abusereview");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAbusereview(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("abrdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("abrend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("abrlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("abrpage")
						.append("=")
						.append(__value_page.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("abrprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_queue = queue;
			if (__value_queue != null) {
				sb.append("abrqueue").append("=").append(__value_queue);
				sb.append(", ");
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				sb.append("abrrevid")
						.append("=")
						.append(
								__value_revid.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_showfalsepositives = showfalsepositives;
			if (__value_showfalsepositives != null) {
				sb.append("abrshowfalsepositives")
						.append("=")
						.append(__value_showfalsepositives.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showhandled = showhandled;
			if (__value_showhandled != null) {
				sb.append("abrshowhandled").append("=").append(__value_showhandled.toString());
				sb.append(", ");
			}
		}
		{
			var __value_showrecent = showrecent;
			if (__value_showrecent != null) {
				sb.append("abrshowrecent").append("=").append(__value_showrecent.toString());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("abrstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("abruser")
						.append("=")
						.append(__value_user.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("abrdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"abrend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("abrlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("abrlimit", "max");
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter(
						"abrpage",
						__value_page.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"abrprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_queue = queue;
			if (__value_queue != null) {
				ctx.addParameter("abrqueue", __value_queue);
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter(
						"abrrevid",
						__value_revid.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_showfalsepositives = showfalsepositives;
			if (__value_showfalsepositives != null) {
				ctx.addParameter("abrshowfalsepositives", __value_showfalsepositives.toString());
			}
		}
		{
			var __value_showhandled = showhandled;
			if (__value_showhandled != null) {
				ctx.addParameter("abrshowhandled", __value_showhandled.toString());
			}
		}
		{
			var __value_showrecent = showrecent;
			if (__value_showrecent != null) {
				ctx.addParameter("abrshowrecent", __value_showrecent.toString());
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"abrstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter(
						"abruser",
						__value_user.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryAbusereview.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAbusereview.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.FeedthreadsFeedformat;
import online.hegner.mwapigen.wikipedia.action.parameters.FeedthreadsType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Return a feed of discussion threads. */
public class Feedthreads implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Feedthreads create() {
		return new Feedthreads();
	}

	private Feedthreads() {}

	private @Nullable Long days;
	private @Nullable FeedthreadsFeedformat feedformat;
	private @Nullable List<String> talkpage;
	private @Nullable List<String> thread;
	private @Nullable List<FeedthreadsType> type;

	/** Number of days of threads to show. */
	public Feedthreads days(Long days) {
		this.days = days;
		return this;
	}

	/** Number of days of threads to show. */
	public @Nullable Long getDays() {
		return this.days;
	}

	/** The format of the feed. */
	public Feedthreads feedformat(FeedthreadsFeedformat feedformat) {
		this.feedformat = feedformat;
		return this;
	}

	/** The format of the feed. */
	public @Nullable FeedthreadsFeedformat getFeedformat() {
		return this.feedformat;
	}

	/** Limit results to threads on these talk pages. */
	public Feedthreads talkpage(String talkpage) {
		this.talkpage = List.of(talkpage);
		return this;
	}

	/** Limit results to threads on these talk pages. */
	public Feedthreads talkpage(String... talkpage) {
		this.talkpage = List.of(talkpage);
		return this;
	}

	/** Limit results to threads on these talk pages. */
	public @Nullable List<String> getTalkpage() {
		return this.talkpage;
	}

	/** Limit results to these threads and their descendants. */
	public Feedthreads thread(String thread) {
		this.thread = List.of(thread);
		return this;
	}

	/** Limit results to these threads and their descendants. */
	public Feedthreads thread(String... thread) {
		this.thread = List.of(thread);
		return this;
	}

	/** Limit results to these threads and their descendants. */
	public @Nullable List<String> getThread() {
		return this.thread;
	}

	/** Types of posts to show. */
	public Feedthreads type(FeedthreadsType type) {
		this.type = List.of(type);
		return this;
	}

	/** Types of posts to show. */
	public Feedthreads type(FeedthreadsType... type) {
		this.type = List.of(type);
		return this;
	}

	/** Types of posts to show. */
	public @Nullable List<FeedthreadsType> getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN_WIKTIONARY, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Feedthreads(");
		{
			var __value_days = days;
			if (__value_days != null) {
				sb.append("days").append("=").append(__value_days.toString());
				sb.append(", ");
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				sb.append("feedformat").append("=").append(__value_feedformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_talkpage = talkpage;
			if (__value_talkpage != null) {
				sb.append("talkpage")
						.append("=")
						.append(
								__value_talkpage.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_thread = thread;
			if (__value_thread != null) {
				sb.append("thread")
						.append("=")
						.append(
								__value_thread.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type")
						.append("=")
						.append(
								__value_type.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_days = days;
			if (__value_days != null) {
				ctx.addParameter("days", __value_days.toString());
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				ctx.addParameter("feedformat", __value_feedformat.getJsonValue());
			}
		}
		{
			var __value_talkpage = talkpage;
			if (__value_talkpage != null) {
				ctx.addParameter(
						"talkpage",
						__value_talkpage.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_thread = thread;
			if (__value_thread != null) {
				ctx.addParameter(
						"thread",
						__value_thread.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter(
						"type",
						__value_type.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(Feedthreads.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Feedthreads.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

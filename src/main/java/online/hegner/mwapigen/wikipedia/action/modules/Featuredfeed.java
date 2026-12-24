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
import online.hegner.mwapigen.wikipedia.action.parameters.FeaturedfeedFeedformat;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Returns a featured content feed. */
public class Featuredfeed implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param feed Feed name.
	 */
	public static Featuredfeed create(@NonNull String feed) {
		return new Featuredfeed(feed);
	}

	private Featuredfeed(@NonNull String feed) {
		this.feed = feed;
	}

	private String feed;
	private @Nullable FeaturedfeedFeedformat feedformat;
	private @Nullable String language;

	/** Feed name. */
	public String getFeed() {
		return this.feed;
	}

	/** The format of the feed. */
	public Featuredfeed feedformat(FeaturedfeedFeedformat feedformat) {
		this.feedformat = feedformat;
		return this;
	}

	/** The format of the feed. */
	public @Nullable FeaturedfeedFeedformat getFeedformat() {
		return this.feedformat;
	}

	/** Feed language code. Ignored by some feeds. */
	public Featuredfeed language(String language) {
		this.language = language;
		return this;
	}

	/** Feed language code. Ignored by some feeds. */
	public @Nullable String getLanguage() {
		return this.language;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Featuredfeed(");
		{
			var __value_feed = feed;
			if (__value_feed != null) {
				sb.append("feed").append("=").append(__value_feed);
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
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_feed = feed;
			if (__value_feed != null) {
				ctx.addParameter("feed", __value_feed);
			}
		}
		{
			var __value_feedformat = feedformat;
			if (__value_feedformat != null) {
				ctx.addParameter("feedformat", __value_feedformat.getJsonValue());
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language);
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
			c.accept(Featuredfeed.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Featuredfeed.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

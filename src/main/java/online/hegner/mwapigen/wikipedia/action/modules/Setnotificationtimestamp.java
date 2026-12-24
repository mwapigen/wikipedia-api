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
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorSubmodule;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Update the notification timestamp for watched pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:SetNotificationTimestamp">https://www.mediawiki.org/wiki/Special:MyLanguage/API:SetNotificationTimestamp</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiSetNotificationTimestamp.php">includes/Api/ApiSetNotificationTimestamp.php</a>
 */
public class Setnotificationtimestamp
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Setnotificationtimestamp create() {
		return new Setnotificationtimestamp();
	}

	private Setnotificationtimestamp() {}

	private @Nullable Boolean converttitles;
	private @Nullable Boolean entirewatchlist;
	private @Nullable SetnotificationtimestampGeneratorSubmodule generator;
	private @Nullable Long newerthanrevid;
	private @Nullable List<Long> pageids;
	private @Nullable Boolean redirects;
	private @Nullable List<Long> revids;
	private @Nullable Instant timestamp;
	private @Nullable List<String> titles;
	private @Nullable String token;
	private @Nullable Long torevid;

	public Setnotificationtimestamp converttitles(Boolean converttitles) {
		this.converttitles = converttitles;
		return this;
	}

	public @Nullable Boolean getConverttitles() {
		return this.converttitles;
	}

	/** Work on all watched pages. */
	public Setnotificationtimestamp entirewatchlist(Boolean entirewatchlist) {
		this.entirewatchlist = entirewatchlist;
		return this;
	}

	/** Work on all watched pages. */
	public @Nullable Boolean getEntirewatchlist() {
		return this.entirewatchlist;
	}

	public Setnotificationtimestamp generator(
			SetnotificationtimestampGeneratorModule<?> generator) {
		this.generator = SetnotificationtimestampGenerator.createSubmodule(generator);
		return this;
	}

	public @Nullable SetnotificationtimestampGeneratorSubmodule getGenerator() {
		return this.generator;
	}

	/** Revision to set the notification timestamp newer than (one page only). */
	public Setnotificationtimestamp newerthanrevid(Long newerthanrevid) {
		this.newerthanrevid = newerthanrevid;
		return this;
	}

	/** Revision to set the notification timestamp newer than (one page only). */
	public @Nullable Long getNewerthanrevid() {
		return this.newerthanrevid;
	}

	public Setnotificationtimestamp pageids(Long pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public Setnotificationtimestamp pageids(Long... pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public @Nullable List<Long> getPageids() {
		return this.pageids;
	}

	public Setnotificationtimestamp redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	public Setnotificationtimestamp revids(Long revids) {
		this.revids = List.of(revids);
		return this;
	}

	public Setnotificationtimestamp revids(Long... revids) {
		this.revids = List.of(revids);
		return this;
	}

	public @Nullable List<Long> getRevids() {
		return this.revids;
	}

	/** Timestamp to which to set the notification timestamp. */
	public Setnotificationtimestamp timestamp(Instant timestamp) {
		this.timestamp = timestamp;
		return this;
	}

	/** Timestamp to which to set the notification timestamp. */
	public @Nullable Instant getTimestamp() {
		return this.timestamp;
	}

	public Setnotificationtimestamp titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	public Setnotificationtimestamp titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	public Setnotificationtimestamp token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Revision to set the notification timestamp to (one page only). */
	public Setnotificationtimestamp torevid(Long torevid) {
		this.torevid = torevid;
		return this;
	}

	/** Revision to set the notification timestamp to (one page only). */
	public @Nullable Long getTorevid() {
		return this.torevid;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Setnotificationtimestamp(");
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				sb.append("converttitles").append("=").append(__value_converttitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_entirewatchlist = entirewatchlist;
			if (__value_entirewatchlist != null) {
				sb.append("entirewatchlist").append("=").append(__value_entirewatchlist.toString());
				sb.append(", ");
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				sb.append("generator").append("=").append(__value_generator.getValue().toString());
				sb.append(", ");
			}
		}
		{
			var __value_newerthanrevid = newerthanrevid;
			if (__value_newerthanrevid != null) {
				sb.append("newerthanrevid").append("=").append(__value_newerthanrevid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_pageids = pageids;
			if (__value_pageids != null) {
				sb.append("pageids")
						.append("=")
						.append(
								__value_pageids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.toString());
				sb.append(", ");
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				sb.append("revids")
						.append("=")
						.append(
								__value_revids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_timestamp = timestamp;
			if (__value_timestamp != null) {
				sb.append("timestamp")
						.append("=")
						.append(
								__value_timestamp
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				sb.append("titles")
						.append("=")
						.append(
								__value_titles.stream()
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
			var __value_torevid = torevid;
			if (__value_torevid != null) {
				sb.append("torevid").append("=").append(__value_torevid.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				ctx.addParameter("converttitles", __value_converttitles.toString());
			}
		}
		{
			var __value_entirewatchlist = entirewatchlist;
			if (__value_entirewatchlist != null) {
				ctx.addParameter("entirewatchlist", __value_entirewatchlist.toString());
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				var __supported = __value_generator.getKey().getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("generator", __supported);
				ctx.addParameter("generator", __value_generator.getKey().getJsonValue());
				var subCtx = ctx.appendParamPrefix("g");
				__value_generator.getValue().buildRequest(subCtx);
			}
		}
		{
			var __value_newerthanrevid = newerthanrevid;
			if (__value_newerthanrevid != null) {
				ctx.addParameter("newerthanrevid", __value_newerthanrevid.toString());
			}
		}
		{
			var __value_pageids = pageids;
			if (__value_pageids != null) {
				ctx.addParameter(
						"pageids",
						__value_pageids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.toString());
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				ctx.addParameter(
						"revids",
						__value_revids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_timestamp = timestamp;
			if (__value_timestamp != null) {
				ctx.addParameter(
						"timestamp",
						__value_timestamp
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				ctx.addParameter(
						"titles",
						__value_titles.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_torevid = torevid;
			if (__value_torevid != null) {
				ctx.addParameter("torevid", __value_torevid.toString());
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
			c.accept(Setnotificationtimestamp.this);
			if (generator != null) {
				generator.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Setnotificationtimestamp.this);
			if (generator != null) {
				value = reduce.apply(value, generator.getValue().builder().mapReduce(map, reduce));
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

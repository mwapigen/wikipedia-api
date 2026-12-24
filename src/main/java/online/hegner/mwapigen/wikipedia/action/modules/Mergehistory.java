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
 * Merge page histories.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Mergehistory">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Mergehistory</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiMergeHistory.php">includes/Api/ApiMergeHistory.php</a>
 */
public class Mergehistory
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Mergehistory create() {
		return new Mergehistory();
	}

	private Mergehistory() {}

	private @Nullable String from;
	private @Nullable Long fromid;
	private @Nullable String reason;
	private @Nullable String starttimestamp;
	private @Nullable String timestamp;
	private @Nullable String to;
	private @Nullable Long toid;
	private @Nullable String token;

	/**
	 * Title of the page from which history will be merged. Cannot be used together with
	 * <var>fromid</var>.
	 */
	public Mergehistory from(String from) {
		this.from = from;
		return this;
	}

	/**
	 * Title of the page from which history will be merged. Cannot be used together with
	 * <var>fromid</var>.
	 */
	public @Nullable String getFrom() {
		return this.from;
	}

	/**
	 * Page ID of the page from which history will be merged. Cannot be used together with
	 * <var>from</var>.
	 */
	public Mergehistory fromid(Long fromid) {
		this.fromid = fromid;
		return this;
	}

	/**
	 * Page ID of the page from which history will be merged. Cannot be used together with
	 * <var>from</var>.
	 */
	public @Nullable Long getFromid() {
		return this.fromid;
	}

	/** Reason for the history merge. */
	public Mergehistory reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the history merge. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * Timestamp from which revisions will be moved from the source page's history to the
	 * destination page's history. If omitted, all revisions before the timestamp parameter (or the
	 * entire history if neither are specified) will be merged into the destination page. May
	 * specify "timestamp|revid" to split two revisions with the same timestamp.
	 */
	public Mergehistory starttimestamp(String starttimestamp) {
		this.starttimestamp = starttimestamp;
		return this;
	}

	/**
	 * Timestamp from which revisions will be moved from the source page's history to the
	 * destination page's history. If omitted, all revisions before the timestamp parameter (or the
	 * entire history if neither are specified) will be merged into the destination page. May
	 * specify "timestamp|revid" to split two revisions with the same timestamp.
	 */
	public @Nullable String getStarttimestamp() {
		return this.starttimestamp;
	}

	/**
	 * Timestamp up to which revisions will be moved from the source page's history to the
	 * destination page's history. If omitted, the entire page history of the source page will be
	 * merged into the destination page. May specify "timestamp|revid" to split two revisions with
	 * the same timestamp.
	 */
	public Mergehistory timestamp(String timestamp) {
		this.timestamp = timestamp;
		return this;
	}

	/**
	 * Timestamp up to which revisions will be moved from the source page's history to the
	 * destination page's history. If omitted, the entire page history of the source page will be
	 * merged into the destination page. May specify "timestamp|revid" to split two revisions with
	 * the same timestamp.
	 */
	public @Nullable String getTimestamp() {
		return this.timestamp;
	}

	/**
	 * Title of the page to which history will be merged. Cannot be used together with
	 * <var>toid</var>.
	 */
	public Mergehistory to(String to) {
		this.to = to;
		return this;
	}

	/**
	 * Title of the page to which history will be merged. Cannot be used together with
	 * <var>toid</var>.
	 */
	public @Nullable String getTo() {
		return this.to;
	}

	/**
	 * Page ID of the page to which history will be merged. Cannot be used together with
	 * <var>to</var>.
	 */
	public Mergehistory toid(Long toid) {
		this.toid = toid;
		return this;
	}

	/**
	 * Page ID of the page to which history will be merged. Cannot be used together with
	 * <var>to</var>.
	 */
	public @Nullable Long getToid() {
		return this.toid;
	}

	public Mergehistory token(String token) {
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
		var sb = new StringBuilder().append("Mergehistory(");
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("from").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				sb.append("fromid").append("=").append(__value_fromid.toString());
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
			var __value_starttimestamp = starttimestamp;
			if (__value_starttimestamp != null) {
				sb.append("starttimestamp").append("=").append(__value_starttimestamp);
				sb.append(", ");
			}
		}
		{
			var __value_timestamp = timestamp;
			if (__value_timestamp != null) {
				sb.append("timestamp").append("=").append(__value_timestamp);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("to").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_toid = toid;
			if (__value_toid != null) {
				sb.append("toid").append("=").append(__value_toid.toString());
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
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("from", __value_from);
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				ctx.addParameter("fromid", __value_fromid.toString());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_starttimestamp = starttimestamp;
			if (__value_starttimestamp != null) {
				ctx.addParameter("starttimestamp", __value_starttimestamp);
			}
		}
		{
			var __value_timestamp = timestamp;
			if (__value_timestamp != null) {
				ctx.addParameter("timestamp", __value_timestamp);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("to", __value_to);
			}
		}
		{
			var __value_toid = toid;
			if (__value_toid != null) {
				ctx.addParameter("toid", __value_toid.toString());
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
			c.accept(Mergehistory.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Mergehistory.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

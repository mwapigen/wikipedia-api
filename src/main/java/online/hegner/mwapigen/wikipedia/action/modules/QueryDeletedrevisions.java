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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryDeletedrevisionsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryDeletedrevisionsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryDeletedrevisionsSlots;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Get deleted revision information.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Deletedrevisions">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Deletedrevisions</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryDeletedRevisions.php">includes/Api/ApiQueryDeletedRevisions.php</a>
 */
public class QueryDeletedrevisions
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryPropModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryDeletedrevisions create() {
		return new QueryDeletedrevisions();
	}

	private QueryDeletedrevisions() {}

	private @Nullable QueryDeletedrevisionsDir dir;
	private @Nullable Instant end;
	private @Nullable String excludeuser;
	private @Nullable Integer limit;
	private @Nullable List<QueryDeletedrevisionsProp> prop;
	private @Nullable String section;
	private @Nullable List<QueryDeletedrevisionsSlots> slots;
	private @Nullable Instant start;
	private @Nullable String tag;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	public QueryDeletedrevisions dir(QueryDeletedrevisionsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryDeletedrevisionsDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop enumerating at. Ignored when processing a list of revision IDs. */
	public QueryDeletedrevisions end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop enumerating at. Ignored when processing a list of revision IDs. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Don't list revisions by this user. */
	public QueryDeletedrevisions excludeuser(String excludeuser) {
		this.excludeuser = excludeuser;
		return this;
	}

	/** Don't list revisions by this user. */
	public @Nullable String getExcludeuser() {
		return this.excludeuser;
	}

	public QueryDeletedrevisions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	public @Nullable Integer getLimit() {
		return this.limit;
	}

	public QueryDeletedrevisions prop(QueryDeletedrevisionsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryDeletedrevisions prop(QueryDeletedrevisionsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryDeletedrevisionsProp> getProp() {
		return this.prop;
	}

	public QueryDeletedrevisions section(String section) {
		this.section = section;
		return this;
	}

	public @Nullable String getSection() {
		return this.section;
	}

	public QueryDeletedrevisions slots(QueryDeletedrevisionsSlots slots) {
		this.slots = List.of(slots);
		return this;
	}

	public QueryDeletedrevisions slots(QueryDeletedrevisionsSlots... slots) {
		this.slots = List.of(slots);
		return this;
	}

	public @Nullable List<QueryDeletedrevisionsSlots> getSlots() {
		return this.slots;
	}

	/** The timestamp to start enumerating from. Ignored when processing a list of revision IDs. */
	public QueryDeletedrevisions start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. Ignored when processing a list of revision IDs. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list revisions tagged with this tag. */
	public QueryDeletedrevisions tag(String tag) {
		this.tag = tag;
		return this;
	}

	/** Only list revisions tagged with this tag. */
	public @Nullable String getTag() {
		return this.tag;
	}

	/** Only list revisions by this user. */
	public QueryDeletedrevisions user(String user) {
		this.user = user;
		return this;
	}

	/** Only list revisions by this user. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "drvcontinue";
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
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("deletedrevisions");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryDeletedrevisions(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("drvdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("drvend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				sb.append("drvexcludeuser").append("=").append(__value_excludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("drvlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("drvprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				sb.append("drvsection").append("=").append(__value_section);
				sb.append(", ");
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				sb.append("drvslots")
						.append("=")
						.append(
								__value_slots.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("drvstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				sb.append("drvtag").append("=").append(__value_tag);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("drvuser").append("=").append(__value_user);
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
				ctx.addParameter("drvdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"drvend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				ctx.addParameter("drvexcludeuser", __value_excludeuser);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("drvlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("drvlimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"drvprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("drvsection", __value_section);
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				__value_slots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("drvslots", __supported);
				});
				ctx.addParameter(
						"drvslots",
						__value_slots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"drvstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("drvtag", __value_tag);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("drvuser", __value_user);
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
			c.accept(QueryDeletedrevisions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryDeletedrevisions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

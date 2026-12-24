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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRevisionsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRevisionsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryRevisionsSlots;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * Get revision information.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Revisions">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Revisions</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryRevisions.php">includes/Api/ApiQueryRevisions.php</a>
 */
public class QueryRevisions
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryPropModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryRevisions create() {
		return new QueryRevisions();
	}

	private QueryRevisions() {}

	private @Nullable QueryRevisionsDir dir;
	private @Nullable Instant end;
	private @Nullable Long endid;
	private @Nullable String excludeuser;
	private @Nullable Integer limit;
	private @Nullable List<QueryRevisionsProp> prop;
	private @Nullable String section;
	private @Nullable List<QueryRevisionsSlots> slots;
	private @Nullable Instant start;
	private @Nullable Long startid;
	private @Nullable String tag;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	public QueryRevisions dir(QueryRevisionsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryRevisionsDir getDir() {
		return this.dir;
	}

	/** Enumerate up to this timestamp. */
	public QueryRevisions end(Instant end) {
		this.end = end;
		return this;
	}

	/** Enumerate up to this timestamp. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/**
	 * Stop enumeration at the timestamp of the revision with this ID. The revision must exist, but
	 * need not belong to this page.
	 */
	public QueryRevisions endid(Long endid) {
		this.endid = endid;
		return this;
	}

	/**
	 * Stop enumeration at the timestamp of the revision with this ID. The revision must exist, but
	 * need not belong to this page.
	 */
	public @Nullable Long getEndid() {
		return this.endid;
	}

	/** Exclude revisions made by user. */
	public QueryRevisions excludeuser(String excludeuser) {
		this.excludeuser = excludeuser;
		return this;
	}

	/** Exclude revisions made by user. */
	public @Nullable String getExcludeuser() {
		return this.excludeuser;
	}

	public QueryRevisions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	public @Nullable Integer getLimit() {
		return this.limit;
	}

	public QueryRevisions prop(QueryRevisionsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryRevisions prop(QueryRevisionsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryRevisionsProp> getProp() {
		return this.prop;
	}

	public QueryRevisions section(String section) {
		this.section = section;
		return this;
	}

	public @Nullable String getSection() {
		return this.section;
	}

	public QueryRevisions slots(QueryRevisionsSlots slots) {
		this.slots = List.of(slots);
		return this;
	}

	public QueryRevisions slots(QueryRevisionsSlots... slots) {
		this.slots = List.of(slots);
		return this;
	}

	public @Nullable List<QueryRevisionsSlots> getSlots() {
		return this.slots;
	}

	/** From which revision timestamp to start enumeration. */
	public QueryRevisions start(Instant start) {
		this.start = start;
		return this;
	}

	/** From which revision timestamp to start enumeration. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/**
	 * Start enumeration from the timestamp of the revision with this ID. The revision must exist,
	 * but need not belong to this page.
	 */
	public QueryRevisions startid(Long startid) {
		this.startid = startid;
		return this;
	}

	/**
	 * Start enumeration from the timestamp of the revision with this ID. The revision must exist,
	 * but need not belong to this page.
	 */
	public @Nullable Long getStartid() {
		return this.startid;
	}

	/** Only list revisions tagged with this tag. */
	public QueryRevisions tag(String tag) {
		this.tag = tag;
		return this;
	}

	/** Only list revisions tagged with this tag. */
	public @Nullable String getTag() {
		return this.tag;
	}

	/** Only include revisions made by user. */
	public QueryRevisions user(String user) {
		this.user = user;
		return this;
	}

	/** Only include revisions made by user. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "rvcontinue";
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
			var value = page.path("revisions");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryRevisions(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("rvdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("rvend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_endid = endid;
			if (__value_endid != null) {
				sb.append("rvendid").append("=").append(__value_endid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				sb.append("rvexcludeuser").append("=").append(__value_excludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("rvlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("rvprop")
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
				sb.append("rvsection").append("=").append(__value_section);
				sb.append(", ");
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				sb.append("rvslots")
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
				sb.append("rvstart")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_startid = startid;
			if (__value_startid != null) {
				sb.append("rvstartid").append("=").append(__value_startid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				sb.append("rvtag").append("=").append(__value_tag);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("rvuser").append("=").append(__value_user);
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
				ctx.addParameter("rvdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"rvend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_endid = endid;
			if (__value_endid != null) {
				ctx.addParameter("rvendid", __value_endid.toString());
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				ctx.addParameter("rvexcludeuser", __value_excludeuser);
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("rvlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("rvlimit", "max");
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("rvprop", __supported);
				});
				ctx.addParameter(
						"rvprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("rvsection", __value_section);
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				__value_slots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("rvslots", __supported);
				});
				ctx.addParameter(
						"rvslots",
						__value_slots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"rvstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_startid = startid;
			if (__value_startid != null) {
				ctx.addParameter("rvstartid", __value_startid.toString());
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("rvtag", __value_tag);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("rvuser", __value_user);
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
			c.accept(QueryRevisions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryRevisions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

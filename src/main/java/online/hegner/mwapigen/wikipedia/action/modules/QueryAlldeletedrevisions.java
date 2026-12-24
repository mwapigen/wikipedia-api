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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAlldeletedrevisionsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAlldeletedrevisionsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAlldeletedrevisionsSlots;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all deleted revisions by a user or in a namespace.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Alldeletedrevisions">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Alldeletedrevisions</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllDeletedRevisions.php">includes/Api/ApiQueryAllDeletedRevisions.php</a>
 */
public class QueryAlldeletedrevisions
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryAlldeletedrevisions create() {
		return new QueryAlldeletedrevisions();
	}

	private QueryAlldeletedrevisions() {}

	private @Nullable QueryAlldeletedrevisionsDir dir;
	private @Nullable Instant end;
	private @Nullable String excludeuser;
	private @Nullable String from;
	private @Nullable Boolean generatetitles;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable String prefix;
	private @Nullable List<QueryAlldeletedrevisionsProp> prop;
	private @Nullable String section;
	private @Nullable List<QueryAlldeletedrevisionsSlots> slots;
	private @Nullable Instant start;
	private @Nullable String tag;
	private @Nullable String to;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	public QueryAlldeletedrevisions dir(QueryAlldeletedrevisionsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryAlldeletedrevisionsDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop enumerating at. */
	public QueryAlldeletedrevisions end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop enumerating at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Don't list revisions by this user. */
	public QueryAlldeletedrevisions excludeuser(String excludeuser) {
		this.excludeuser = excludeuser;
		return this;
	}

	/** Don't list revisions by this user. */
	public @Nullable String getExcludeuser() {
		return this.excludeuser;
	}

	/** Start listing at this title. */
	public QueryAlldeletedrevisions from(String from) {
		this.from = from;
		return this;
	}

	/** Start listing at this title. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/** When being used as a generator, generate titles rather than revision IDs. */
	public QueryAlldeletedrevisions generatetitles(Boolean generatetitles) {
		this.generatetitles = generatetitles;
		return this;
	}

	/** When being used as a generator, generate titles rather than revision IDs. */
	public @Nullable Boolean getGeneratetitles() {
		return this.generatetitles;
	}

	public QueryAlldeletedrevisions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only list pages in this namespace. */
	public QueryAlldeletedrevisions namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list pages in this namespace. */
	public QueryAlldeletedrevisions namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list pages in this namespace. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	/** Search for all page titles that begin with this value. */
	public QueryAlldeletedrevisions prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Search for all page titles that begin with this value. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	public QueryAlldeletedrevisions prop(QueryAlldeletedrevisionsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryAlldeletedrevisions prop(QueryAlldeletedrevisionsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryAlldeletedrevisionsProp> getProp() {
		return this.prop;
	}

	public QueryAlldeletedrevisions section(String section) {
		this.section = section;
		return this;
	}

	public @Nullable String getSection() {
		return this.section;
	}

	public QueryAlldeletedrevisions slots(QueryAlldeletedrevisionsSlots slots) {
		this.slots = List.of(slots);
		return this;
	}

	public QueryAlldeletedrevisions slots(QueryAlldeletedrevisionsSlots... slots) {
		this.slots = List.of(slots);
		return this;
	}

	public @Nullable List<QueryAlldeletedrevisionsSlots> getSlots() {
		return this.slots;
	}

	/** The timestamp to start enumerating from. */
	public QueryAlldeletedrevisions start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list revisions tagged with this tag. */
	public QueryAlldeletedrevisions tag(String tag) {
		this.tag = tag;
		return this;
	}

	/** Only list revisions tagged with this tag. */
	public @Nullable String getTag() {
		return this.tag;
	}

	/** Stop listing at this title. */
	public QueryAlldeletedrevisions to(String to) {
		this.to = to;
		return this;
	}

	/** Stop listing at this title. */
	public @Nullable String getTo() {
		return this.to;
	}

	/** Only list revisions by this user. */
	public QueryAlldeletedrevisions user(String user) {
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
		return "adrcontinue";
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
		var value = response.path("alldeletedrevisions");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAlldeletedrevisions(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("adrdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("adrend")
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
				sb.append("adrexcludeuser").append("=").append(__value_excludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("adrfrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_generatetitles = generatetitles;
			if (__value_generatetitles != null) {
				sb.append("adrgeneratetitles")
						.append("=")
						.append(__value_generatetitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("adrlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("adrnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("adrprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("adrprop")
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
				sb.append("adrsection").append("=").append(__value_section);
				sb.append(", ");
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				sb.append("adrslots")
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
				sb.append("adrstart")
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
				sb.append("adrtag").append("=").append(__value_tag);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("adrto").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("adruser").append("=").append(__value_user);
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
				ctx.addParameter("adrdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"adrend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				ctx.addParameter("adrexcludeuser", __value_excludeuser);
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("adrfrom", __value_from);
			}
		}
		{
			var __value_generatetitles = generatetitles;
			if (__value_generatetitles != null) {
				ctx.addParameter("adrgeneratetitles", __value_generatetitles.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("adrlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("adrlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"adrnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("adrprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"adrprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("adrsection", __value_section);
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				__value_slots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("adrslots", __supported);
				});
				ctx.addParameter(
						"adrslots",
						__value_slots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"adrstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("adrtag", __value_tag);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("adrto", __value_to);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("adruser", __value_user);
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
			c.accept(QueryAlldeletedrevisions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAlldeletedrevisions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

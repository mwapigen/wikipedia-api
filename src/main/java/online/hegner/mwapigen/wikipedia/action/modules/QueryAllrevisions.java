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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllrevisionsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllrevisionsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllrevisionsSlots;
import online.hegner.mwapigen.wikipedia.action.parameters.PurgeGenerator.PurgeGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryGenerator.QueryGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;
import online.hegner.mwapigen.wikipedia.action.parameters.SetnotificationtimestampGenerator.SetnotificationtimestampGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.TemplatedataGenerator.TemplatedataGeneratorModule;
import online.hegner.mwapigen.wikipedia.action.parameters.WatchGenerator.WatchGeneratorModule;

/**
 * List all revisions.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allrevisions">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allrevisions</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllRevisions.php">includes/Api/ApiQueryAllRevisions.php</a>
 */
public class QueryAllrevisions
		implements Module<ApiResponse>,
				PurgeGeneratorModule<ApiResponse>,
				QueryGeneratorModule<ApiResponse>,
				QueryListModule<ApiResponse>,
				SetnotificationtimestampGeneratorModule<ApiResponse>,
				TemplatedataGeneratorModule<ApiResponse>,
				WatchGeneratorModule<ApiResponse> {
	public static QueryAllrevisions create() {
		return new QueryAllrevisions();
	}

	private QueryAllrevisions() {}

	private @Nullable QueryAllrevisionsDir dir;
	private @Nullable Instant end;
	private @Nullable String excludeuser;
	private @Nullable Boolean generatetitles;
	private @Nullable Integer limit;
	private @Nullable List<NS> namespace;
	private @Nullable List<QueryAllrevisionsProp> prop;
	private @Nullable String section;
	private @Nullable List<QueryAllrevisionsSlots> slots;
	private @Nullable Instant start;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	public QueryAllrevisions dir(QueryAllrevisionsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryAllrevisionsDir getDir() {
		return this.dir;
	}

	/** The timestamp to stop enumerating at. */
	public QueryAllrevisions end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to stop enumerating at. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Don't list revisions by this user. */
	public QueryAllrevisions excludeuser(String excludeuser) {
		this.excludeuser = excludeuser;
		return this;
	}

	/** Don't list revisions by this user. */
	public @Nullable String getExcludeuser() {
		return this.excludeuser;
	}

	/** When being used as a generator, generate titles rather than revision IDs. */
	public QueryAllrevisions generatetitles(Boolean generatetitles) {
		this.generatetitles = generatetitles;
		return this;
	}

	/** When being used as a generator, generate titles rather than revision IDs. */
	public @Nullable Boolean getGeneratetitles() {
		return this.generatetitles;
	}

	public QueryAllrevisions limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Only list pages in this namespace. */
	public QueryAllrevisions namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list pages in this namespace. */
	public QueryAllrevisions namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list pages in this namespace. */
	public @Nullable List<NS> getNamespace() {
		return this.namespace;
	}

	public QueryAllrevisions prop(QueryAllrevisionsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	public QueryAllrevisions prop(QueryAllrevisionsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	public @Nullable List<QueryAllrevisionsProp> getProp() {
		return this.prop;
	}

	public QueryAllrevisions section(String section) {
		this.section = section;
		return this;
	}

	public @Nullable String getSection() {
		return this.section;
	}

	public QueryAllrevisions slots(QueryAllrevisionsSlots slots) {
		this.slots = List.of(slots);
		return this;
	}

	public QueryAllrevisions slots(QueryAllrevisionsSlots... slots) {
		this.slots = List.of(slots);
		return this;
	}

	public @Nullable List<QueryAllrevisionsSlots> getSlots() {
		return this.slots;
	}

	/** The timestamp to start enumerating from. */
	public QueryAllrevisions start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list revisions by this user. */
	public QueryAllrevisions user(String user) {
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
		return "arvcontinue";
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
		var value = response.path("allrevisions");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllrevisions(");
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("arvdir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("arvend")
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
				sb.append("arvexcludeuser").append("=").append(__value_excludeuser);
				sb.append(", ");
			}
		}
		{
			var __value_generatetitles = generatetitles;
			if (__value_generatetitles != null) {
				sb.append("arvgeneratetitles")
						.append("=")
						.append(__value_generatetitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("arvlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("arvnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("arvprop")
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
				sb.append("arvsection").append("=").append(__value_section);
				sb.append(", ");
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				sb.append("arvslots")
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
				sb.append("arvstart")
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
				sb.append("arvuser").append("=").append(__value_user);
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
				ctx.addParameter("arvdir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"arvend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_excludeuser = excludeuser;
			if (__value_excludeuser != null) {
				ctx.addParameter("arvexcludeuser", __value_excludeuser);
			}
		}
		{
			var __value_generatetitles = generatetitles;
			if (__value_generatetitles != null) {
				ctx.addParameter("arvgeneratetitles", __value_generatetitles.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("arvlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("arvlimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"arvnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				__value_prop.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("arvprop", __supported);
				});
				ctx.addParameter(
						"arvprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("arvsection", __value_section);
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				__value_slots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("arvslots", __supported);
				});
				ctx.addParameter(
						"arvslots",
						__value_slots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"arvstart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("arvuser", __value_user);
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
			c.accept(QueryAllrevisions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllrevisions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

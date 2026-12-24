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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLogeventsAction;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLogeventsDir;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLogeventsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryLogeventsType;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryList.QueryListModule;

/**
 * Get events from logs.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Logevents">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Logevents</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryLogEvents.php">includes/Api/ApiQueryLogEvents.php</a>
 */
public class QueryLogevents implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	public static QueryLogevents create() {
		return new QueryLogevents();
	}

	private QueryLogevents() {}

	private @Nullable QueryLogeventsAction action;
	private @Nullable QueryLogeventsDir dir;
	private @Nullable Instant end;
	private @Nullable List<Long> ids;
	private @Nullable Integer limit;
	private @Nullable NS namespace;
	private @Nullable String prefix;
	private @Nullable List<QueryLogeventsProp> prop;
	private @Nullable Instant start;
	private @Nullable String tag;
	private @Nullable String title;
	private @Nullable QueryLogeventsType type;
	private @Nullable String user;
	private @Nullable Integer limitOverride;

	/**
	 * Filter log actions to only this action. Overrides <var>letype</var>. In the list of possible
	 * values, values with the asterisk wildcard such as <kbd>action/*</kbd> can have different
	 * strings after the slash (/).
	 */
	public QueryLogevents action(QueryLogeventsAction action) {
		this.action = action;
		return this;
	}

	/**
	 * Filter log actions to only this action. Overrides <var>letype</var>. In the list of possible
	 * values, values with the asterisk wildcard such as <kbd>action/*</kbd> can have different
	 * strings after the slash (/).
	 */
	public @Nullable QueryLogeventsAction getAction() {
		return this.action;
	}

	public QueryLogevents dir(QueryLogeventsDir dir) {
		this.dir = dir;
		return this;
	}

	public @Nullable QueryLogeventsDir getDir() {
		return this.dir;
	}

	/** The timestamp to end enumerating. */
	public QueryLogevents end(Instant end) {
		this.end = end;
		return this;
	}

	/** The timestamp to end enumerating. */
	public @Nullable Instant getEnd() {
		return this.end;
	}

	/** Filter entries to those matching the given log ID(s). */
	public QueryLogevents ids(Long ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** Filter entries to those matching the given log ID(s). */
	public QueryLogevents ids(Long... ids) {
		this.ids = List.of(ids);
		return this;
	}

	/** Filter entries to those matching the given log ID(s). */
	public @Nullable List<Long> getIds() {
		return this.ids;
	}

	/** How many total event entries to return. */
	public QueryLogevents limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** How many total event entries to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** Filter entries to those in the given namespace. */
	public QueryLogevents namespace(NS namespace) {
		this.namespace = namespace;
		return this;
	}

	/** Filter entries to those in the given namespace. */
	public @Nullable NS getNamespace() {
		return this.namespace;
	}

	/** Filter entries that start with this prefix. */
	public QueryLogevents prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Filter entries that start with this prefix. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which properties to get: */
	public QueryLogevents prop(QueryLogeventsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public QueryLogevents prop(QueryLogeventsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get: */
	public @Nullable List<QueryLogeventsProp> getProp() {
		return this.prop;
	}

	/** The timestamp to start enumerating from. */
	public QueryLogevents start(Instant start) {
		this.start = start;
		return this;
	}

	/** The timestamp to start enumerating from. */
	public @Nullable Instant getStart() {
		return this.start;
	}

	/** Only list event entries tagged with this tag. */
	public QueryLogevents tag(String tag) {
		this.tag = tag;
		return this;
	}

	/** Only list event entries tagged with this tag. */
	public @Nullable String getTag() {
		return this.tag;
	}

	/** Filter entries to those related to a page. */
	public QueryLogevents title(String title) {
		this.title = title;
		return this;
	}

	/** Filter entries to those related to a page. */
	public @Nullable String getTitle() {
		return this.title;
	}

	/** Filter log entries to only this type. */
	public QueryLogevents type(QueryLogeventsType type) {
		this.type = type;
		return this;
	}

	/** Filter log entries to only this type. */
	public @Nullable QueryLogeventsType getType() {
		return this.type;
	}

	/** Filter entries to those made by the given user. */
	public QueryLogevents user(String user) {
		this.user = user;
		return this;
	}

	/** Filter entries to those made by the given user. */
	public @Nullable String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "lecontinue";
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
		var value = response.path("logevents");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryLogevents(");
		{
			var __value_action = action;
			if (__value_action != null) {
				sb.append("leaction").append("=").append(__value_action.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				sb.append("ledir").append("=").append(__value_dir.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				sb.append("leend")
						.append("=")
						.append(
								__value_end
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				sb.append("leids")
						.append("=")
						.append(
								__value_ids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("lelimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("lenamespace")
						.append("=")
						.append(Integer.toString(__value_namespace.getId()));
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("leprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("leprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("lestart")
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
				sb.append("letag").append("=").append(__value_tag);
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("letitle").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("letype").append("=").append(__value_type.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("leuser").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_action = action;
			if (__value_action != null) {
				var __supported = __value_action.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("leaction", __supported);
				ctx.addParameter("leaction", __value_action.getJsonValue());
			}
		}
		{
			var __value_dir = dir;
			if (__value_dir != null) {
				ctx.addParameter("ledir", __value_dir.getJsonValue());
			}
		}
		{
			var __value_end = end;
			if (__value_end != null) {
				ctx.addParameter(
						"leend",
						__value_end.truncatedTo(java.time.temporal.ChronoUnit.SECONDS).toString());
			}
		}
		{
			var __value_ids = ids;
			if (__value_ids != null) {
				ctx.addParameter(
						"leids",
						__value_ids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("lelimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("lelimit", "max");
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("lenamespace", Integer.toString(__value_namespace.getId()));
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("leprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"leprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"lestart",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("letag", __value_tag);
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("letitle", __value_title);
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				var __supported = __value_type.getSupportedSites();
				if (__supported != Site.SET_ALL) ctx.checkSupported("letype", __supported);
				ctx.addParameter("letype", __value_type.getJsonValue());
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("leuser", __value_user);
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
			c.accept(QueryLogevents.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryLogevents.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

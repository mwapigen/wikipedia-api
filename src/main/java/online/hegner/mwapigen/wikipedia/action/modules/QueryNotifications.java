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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryNotificationsFilter;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryNotificationsFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryNotificationsNotifiertypes;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryNotificationsProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryNotificationsSections;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryNotificationsWikis;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Get notifications waiting for the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API">https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API</a>
 */
public class QueryNotifications implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryNotifications create() {
		return new QueryNotifications();
	}

	private QueryNotifications() {}

	private @Nullable String alertcontinue;
	private @Nullable Boolean alertunreadfirst;
	private @Nullable Boolean bundle;
	private @Nullable Boolean crosswikisummary;
	private @Nullable List<QueryNotificationsFilter> filter;
	private @Nullable QueryNotificationsFormat format;
	private @Nullable Boolean groupbysection;
	private @Nullable Integer limit;
	private @Nullable String messagecontinue;
	private @Nullable Boolean messageunreadfirst;
	private @Nullable List<QueryNotificationsNotifiertypes> notifiertypes;
	private @Nullable List<QueryNotificationsProp> prop;
	private @Nullable List<QueryNotificationsSections> sections;
	private @Nullable List<String> titles;
	private @Nullable Boolean unreadfirst;
	private @Nullable List<QueryNotificationsWikis> wikis;
	private @Nullable Integer limitOverride;

	/** When more alert results are available, use this to continue. */
	public QueryNotifications alertcontinue(String alertcontinue) {
		this.alertcontinue = alertcontinue;
		return this;
	}

	/** When more alert results are available, use this to continue. */
	public @Nullable String getAlertcontinue() {
		return this.alertcontinue;
	}

	/** Whether to show unread message notifications first (only used if groupbysection is set). */
	public QueryNotifications alertunreadfirst(Boolean alertunreadfirst) {
		this.alertunreadfirst = alertunreadfirst;
		return this;
	}

	/** Whether to show unread message notifications first (only used if groupbysection is set). */
	public @Nullable Boolean getAlertunreadfirst() {
		return this.alertunreadfirst;
	}

	/**
	 * Whether to show bundle compatible unread notifications according to notification types
	 * bundling rules.
	 */
	public QueryNotifications bundle(Boolean bundle) {
		this.bundle = bundle;
		return this;
	}

	/**
	 * Whether to show bundle compatible unread notifications according to notification types
	 * bundling rules.
	 */
	public @Nullable Boolean getBundle() {
		return this.bundle;
	}

	/** True to opt in to a summary notification of notifications on foreign wikis. */
	public QueryNotifications crosswikisummary(Boolean crosswikisummary) {
		this.crosswikisummary = crosswikisummary;
		return this;
	}

	/** True to opt in to a summary notification of notifications on foreign wikis. */
	public @Nullable Boolean getCrosswikisummary() {
		return this.crosswikisummary;
	}

	/** Filter notifications returned. */
	public QueryNotifications filter(QueryNotificationsFilter filter) {
		this.filter = List.of(filter);
		return this;
	}

	/** Filter notifications returned. */
	public QueryNotifications filter(QueryNotificationsFilter... filter) {
		this.filter = List.of(filter);
		return this;
	}

	/** Filter notifications returned. */
	public @Nullable List<QueryNotificationsFilter> getFilter() {
		return this.filter;
	}

	/** If specified, notifications will be returned formatted this way. */
	public QueryNotifications format(QueryNotificationsFormat format) {
		this.format = format;
		return this;
	}

	/** If specified, notifications will be returned formatted this way. */
	public @Nullable QueryNotificationsFormat getFormat() {
		return this.format;
	}

	/** Whether to group the result by section. Each section is fetched separately if set. */
	public QueryNotifications groupbysection(Boolean groupbysection) {
		this.groupbysection = groupbysection;
		return this;
	}

	/** Whether to group the result by section. Each section is fetched separately if set. */
	public @Nullable Boolean getGroupbysection() {
		return this.groupbysection;
	}

	/** The maximum number of notifications to return. */
	public QueryNotifications limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** The maximum number of notifications to return. */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** When more message results are available, use this to continue. */
	public QueryNotifications messagecontinue(String messagecontinue) {
		this.messagecontinue = messagecontinue;
		return this;
	}

	/** When more message results are available, use this to continue. */
	public @Nullable String getMessagecontinue() {
		return this.messagecontinue;
	}

	/** Whether to show unread alert notifications first (only used if groupbysection is set). */
	public QueryNotifications messageunreadfirst(Boolean messageunreadfirst) {
		this.messageunreadfirst = messageunreadfirst;
		return this;
	}

	/** Whether to show unread alert notifications first (only used if groupbysection is set). */
	public @Nullable Boolean getMessageunreadfirst() {
		return this.messageunreadfirst;
	}

	/** Notifier types for which to return notifications. */
	public QueryNotifications notifiertypes(QueryNotificationsNotifiertypes notifiertypes) {
		this.notifiertypes = List.of(notifiertypes);
		return this;
	}

	/** Notifier types for which to return notifications. */
	public QueryNotifications notifiertypes(QueryNotificationsNotifiertypes... notifiertypes) {
		this.notifiertypes = List.of(notifiertypes);
		return this;
	}

	/** Notifier types for which to return notifications. */
	public @Nullable List<QueryNotificationsNotifiertypes> getNotifiertypes() {
		return this.notifiertypes;
	}

	/** Details to request. */
	public QueryNotifications prop(QueryNotificationsProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Details to request. */
	public QueryNotifications prop(QueryNotificationsProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Details to request. */
	public @Nullable List<QueryNotificationsProp> getProp() {
		return this.prop;
	}

	/** The notification sections to query (i.e. some combination of 'alert' and 'message'). */
	public QueryNotifications sections(QueryNotificationsSections sections) {
		this.sections = List.of(sections);
		return this;
	}

	/** The notification sections to query (i.e. some combination of 'alert' and 'message'). */
	public QueryNotifications sections(QueryNotificationsSections... sections) {
		this.sections = List.of(sections);
		return this;
	}

	/** The notification sections to query (i.e. some combination of 'alert' and 'message'). */
	public @Nullable List<QueryNotificationsSections> getSections() {
		return this.sections;
	}

	/**
	 * Only return notifications for these pages. To get notifications not associated with any page,
	 * use [] as a title.
	 */
	public QueryNotifications titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	/**
	 * Only return notifications for these pages. To get notifications not associated with any page,
	 * use [] as a title.
	 */
	public QueryNotifications titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	/**
	 * Only return notifications for these pages. To get notifications not associated with any page,
	 * use [] as a title.
	 */
	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	/** Whether to show unread notifications first (only used if groupbysection is not set). */
	public QueryNotifications unreadfirst(Boolean unreadfirst) {
		this.unreadfirst = unreadfirst;
		return this;
	}

	/** Whether to show unread notifications first (only used if groupbysection is not set). */
	public @Nullable Boolean getUnreadfirst() {
		return this.unreadfirst;
	}

	/** List of wikis to fetch notifications from (defaults to only current wiki). */
	public QueryNotifications wikis(QueryNotificationsWikis wikis) {
		this.wikis = List.of(wikis);
		return this;
	}

	/** List of wikis to fetch notifications from (defaults to only current wiki). */
	public QueryNotifications wikis(QueryNotificationsWikis... wikis) {
		this.wikis = List.of(wikis);
		return this;
	}

	/** List of wikis to fetch notifications from (defaults to only current wiki). */
	public @Nullable List<QueryNotificationsWikis> getWikis() {
		return this.wikis;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public String continuationKey() {
		return "notcontinue";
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
		var value = response.path("notifications");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryNotifications(");
		{
			var __value_alertcontinue = alertcontinue;
			if (__value_alertcontinue != null) {
				sb.append("notalertcontinue").append("=").append(__value_alertcontinue);
				sb.append(", ");
			}
		}
		{
			var __value_alertunreadfirst = alertunreadfirst;
			if (__value_alertunreadfirst != null) {
				sb.append("notalertunreadfirst")
						.append("=")
						.append(__value_alertunreadfirst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_bundle = bundle;
			if (__value_bundle != null) {
				sb.append("notbundle").append("=").append(__value_bundle.toString());
				sb.append(", ");
			}
		}
		{
			var __value_crosswikisummary = crosswikisummary;
			if (__value_crosswikisummary != null) {
				sb.append("notcrosswikisummary")
						.append("=")
						.append(__value_crosswikisummary.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("notfilter")
						.append("=")
						.append(
								__value_filter.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("notformat").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_groupbysection = groupbysection;
			if (__value_groupbysection != null) {
				sb.append("notgroupbysection")
						.append("=")
						.append(__value_groupbysection.toString());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("notlimit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_messagecontinue = messagecontinue;
			if (__value_messagecontinue != null) {
				sb.append("notmessagecontinue").append("=").append(__value_messagecontinue);
				sb.append(", ");
			}
		}
		{
			var __value_messageunreadfirst = messageunreadfirst;
			if (__value_messageunreadfirst != null) {
				sb.append("notmessageunreadfirst")
						.append("=")
						.append(__value_messageunreadfirst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_notifiertypes = notifiertypes;
			if (__value_notifiertypes != null) {
				sb.append("notnotifiertypes")
						.append("=")
						.append(
								__value_notifiertypes.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("notprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_sections = sections;
			if (__value_sections != null) {
				sb.append("notsections")
						.append("=")
						.append(
								__value_sections.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				sb.append("nottitles")
						.append("=")
						.append(
								__value_titles.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_unreadfirst = unreadfirst;
			if (__value_unreadfirst != null) {
				sb.append("notunreadfirst").append("=").append(__value_unreadfirst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_wikis = wikis;
			if (__value_wikis != null) {
				sb.append("notwikis")
						.append("=")
						.append(
								__value_wikis.stream()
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
			var __value_alertcontinue = alertcontinue;
			if (__value_alertcontinue != null) {
				ctx.addParameter("notalertcontinue", __value_alertcontinue);
			}
		}
		{
			var __value_alertunreadfirst = alertunreadfirst;
			if (__value_alertunreadfirst != null) {
				ctx.addParameter("notalertunreadfirst", __value_alertunreadfirst.toString());
			}
		}
		{
			var __value_bundle = bundle;
			if (__value_bundle != null) {
				ctx.addParameter("notbundle", __value_bundle.toString());
			}
		}
		{
			var __value_crosswikisummary = crosswikisummary;
			if (__value_crosswikisummary != null) {
				ctx.addParameter("notcrosswikisummary", __value_crosswikisummary.toString());
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter(
						"notfilter",
						__value_filter.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("notformat", __value_format.getJsonValue());
			}
		}
		{
			var __value_groupbysection = groupbysection;
			if (__value_groupbysection != null) {
				ctx.addParameter("notgroupbysection", __value_groupbysection.toString());
			}
		}
		Number effectiveLimit = limitOverride;
		if (effectiveLimit == null) effectiveLimit = limit;
		if (effectiveLimit != null) {
			ctx.addParameter("notlimit", effectiveLimit);
		}
		if (effectiveLimit == null) {
			ctx.addParameter("notlimit", "max");
		}
		{
			var __value_messagecontinue = messagecontinue;
			if (__value_messagecontinue != null) {
				ctx.addParameter("notmessagecontinue", __value_messagecontinue);
			}
		}
		{
			var __value_messageunreadfirst = messageunreadfirst;
			if (__value_messageunreadfirst != null) {
				ctx.addParameter("notmessageunreadfirst", __value_messageunreadfirst.toString());
			}
		}
		{
			var __value_notifiertypes = notifiertypes;
			if (__value_notifiertypes != null) {
				__value_notifiertypes.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL)
						ctx.checkSupported("notnotifiertypes", __supported);
				});
				ctx.addParameter(
						"notnotifiertypes",
						__value_notifiertypes.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"notprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sections = sections;
			if (__value_sections != null) {
				ctx.addParameter(
						"notsections",
						__value_sections.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				ctx.addParameter(
						"nottitles",
						__value_titles.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_unreadfirst = unreadfirst;
			if (__value_unreadfirst != null) {
				ctx.addParameter("notunreadfirst", __value_unreadfirst.toString());
			}
		}
		{
			var __value_wikis = wikis;
			if (__value_wikis != null) {
				ctx.addParameter(
						"notwikis",
						__value_wikis.stream()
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
			c.accept(QueryNotifications.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryNotifications.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

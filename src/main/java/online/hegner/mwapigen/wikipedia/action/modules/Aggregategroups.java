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
import online.hegner.mwapigen.wikipedia.action.parameters.Aggregategroups_do;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Manage aggregate message groups. */
public class Aggregategroups
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param _do What to do with aggregate message group.
	 */
	public static Aggregategroups create(@NonNull Aggregategroups_do _do) {
		return new Aggregategroups(_do);
	}

	private Aggregategroups(@NonNull Aggregategroups_do _do) {
		this._do = _do;
	}

	private @Nullable String aggregategroup;
	private Aggregategroups_do _do;
	private @Nullable String groupdescription;
	private @Nullable String groupname;
	private @Nullable List<String> groups;
	private @Nullable String groupsourcelanguagecode;
	private @Nullable String token;

	/** Aggregate message group ID. */
	public Aggregategroups aggregategroup(String aggregategroup) {
		this.aggregategroup = aggregategroup;
		return this;
	}

	/** Aggregate message group ID. */
	public @Nullable String getAggregategroup() {
		return this.aggregategroup;
	}

	/** What to do with aggregate message group. */
	public Aggregategroups_do get_do() {
		return this._do;
	}

	/** Aggregate message group description. */
	public Aggregategroups groupdescription(String groupdescription) {
		this.groupdescription = groupdescription;
		return this;
	}

	/** Aggregate message group description. */
	public @Nullable String getGroupdescription() {
		return this.groupdescription;
	}

	/** Aggregate message group name. */
	public Aggregategroups groupname(String groupname) {
		this.groupname = groupname;
		return this;
	}

	/** Aggregate message group name. */
	public @Nullable String getGroupname() {
		return this.groupname;
	}

	/**
	 * List of message group IDs. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public Aggregategroups groups(String groups) {
		this.groups = List.of(groups);
		return this;
	}

	/**
	 * List of message group IDs. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public Aggregategroups groups(String... groups) {
		this.groups = List.of(groups);
		return this;
	}

	/**
	 * List of message group IDs. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public @Nullable List<String> getGroups() {
		return this.groups;
	}

	/**
	 * Aggregate message group source language code, or <kbd>-</kbd> to not set a source language or
	 * remove the existing one.
	 */
	public Aggregategroups groupsourcelanguagecode(String groupsourcelanguagecode) {
		this.groupsourcelanguagecode = groupsourcelanguagecode;
		return this;
	}

	/**
	 * Aggregate message group source language code, or <kbd>-</kbd> to not set a source language or
	 * remove the existing one.
	 */
	public @Nullable String getGroupsourcelanguagecode() {
		return this.groupsourcelanguagecode;
	}

	public Aggregategroups token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Aggregategroups(");
		{
			var __value_aggregategroup = aggregategroup;
			if (__value_aggregategroup != null) {
				sb.append("aggregategroup").append("=").append(__value_aggregategroup);
				sb.append(", ");
			}
		}
		{
			var __value__do = _do;
			if (__value__do != null) {
				sb.append("do").append("=").append(__value__do.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_groupdescription = groupdescription;
			if (__value_groupdescription != null) {
				sb.append("groupdescription").append("=").append(__value_groupdescription);
				sb.append(", ");
			}
		}
		{
			var __value_groupname = groupname;
			if (__value_groupname != null) {
				sb.append("groupname").append("=").append(__value_groupname);
				sb.append(", ");
			}
		}
		{
			var __value_groups = groups;
			if (__value_groups != null) {
				sb.append("groups")
						.append("=")
						.append(
								__value_groups.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_groupsourcelanguagecode = groupsourcelanguagecode;
			if (__value_groupsourcelanguagecode != null) {
				sb.append("groupsourcelanguagecode")
						.append("=")
						.append(__value_groupsourcelanguagecode);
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
			var __value_aggregategroup = aggregategroup;
			if (__value_aggregategroup != null) {
				ctx.addParameter("aggregategroup", __value_aggregategroup);
			}
		}
		{
			var __value__do = _do;
			if (__value__do != null) {
				ctx.addParameter("do", __value__do.getJsonValue());
			}
		}
		{
			var __value_groupdescription = groupdescription;
			if (__value_groupdescription != null) {
				ctx.addParameter("groupdescription", __value_groupdescription);
			}
		}
		{
			var __value_groupname = groupname;
			if (__value_groupname != null) {
				ctx.addParameter("groupname", __value_groupname);
			}
		}
		{
			var __value_groups = groups;
			if (__value_groups != null) {
				ctx.addParameter(
						"groups",
						__value_groups.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_groupsourcelanguagecode = groupsourcelanguagecode;
			if (__value_groupsourcelanguagecode != null) {
				ctx.addParameter("groupsourcelanguagecode", __value_groupsourcelanguagecode);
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
			c.accept(Aggregategroups.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Aggregategroups.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

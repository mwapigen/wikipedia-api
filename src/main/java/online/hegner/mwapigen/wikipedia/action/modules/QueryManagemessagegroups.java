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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/** Fetch possible renames for a message in a group during imports */
public class QueryManagemessagegroups implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	/**
	 * @param groupId Group Id. See
	 *	 <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 * @param messageKey Message key
	 */
	public static QueryManagemessagegroups create(
			@NonNull String groupId, @NonNull String messageKey) {
		return new QueryManagemessagegroups(groupId, messageKey);
	}

	private QueryManagemessagegroups(@NonNull String groupId, @NonNull String messageKey) {
		this.groupId = groupId;
		this.messageKey = messageKey;
	}

	private @Nullable String changesetName;
	private String groupId;
	private String messageKey;

	/** Changeset name - Default / Unattended / MediaWiki etc. */
	public QueryManagemessagegroups changesetName(String changesetName) {
		this.changesetName = changesetName;
		return this;
	}

	/** Changeset name - Default / Unattended / MediaWiki etc. */
	public @Nullable String getChangesetName() {
		return this.changesetName;
	}

	/**
	 * Group Id. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public String getGroupId() {
		return this.groupId;
	}

	/** Message key */
	public String getMessageKey() {
		return this.messageKey;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("managemessagegroups");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryManagemessagegroups(");
		{
			var __value_changesetName = changesetName;
			if (__value_changesetName != null) {
				sb.append("mmgchangesetName").append("=").append(__value_changesetName);
				sb.append(", ");
			}
		}
		{
			var __value_groupId = groupId;
			if (__value_groupId != null) {
				sb.append("mmggroupId").append("=").append(__value_groupId);
				sb.append(", ");
			}
		}
		{
			var __value_messageKey = messageKey;
			if (__value_messageKey != null) {
				sb.append("mmgmessageKey").append("=").append(__value_messageKey);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_changesetName = changesetName;
			if (__value_changesetName != null) {
				ctx.addParameter("mmgchangesetName", __value_changesetName);
			}
		}
		{
			var __value_groupId = groupId;
			if (__value_groupId != null) {
				ctx.addParameter("mmggroupId", __value_groupId);
			}
		}
		{
			var __value_messageKey = messageKey;
			if (__value_messageKey != null) {
				ctx.addParameter("mmgmessageKey", __value_messageKey);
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
			c.accept(QueryManagemessagegroups.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryManagemessagegroups.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

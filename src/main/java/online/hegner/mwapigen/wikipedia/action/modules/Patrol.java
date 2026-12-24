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
 * Patrol a page or revision.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Patrol">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Patrol</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiPatrol.php">includes/Api/ApiPatrol.php</a>
 */
public class Patrol implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Patrol create() {
		return new Patrol();
	}

	private Patrol() {}

	private @Nullable Long rcid;
	private @Nullable Long revid;
	private @Nullable List<String> tags;
	private @Nullable String token;

	/** Recentchanges ID to patrol. */
	public Patrol rcid(Long rcid) {
		this.rcid = rcid;
		return this;
	}

	/** Recentchanges ID to patrol. */
	public @Nullable Long getRcid() {
		return this.rcid;
	}

	/** Revision ID to patrol. */
	public Patrol revid(Long revid) {
		this.revid = revid;
		return this;
	}

	/** Revision ID to patrol. */
	public @Nullable Long getRevid() {
		return this.revid;
	}

	/** Change tags to apply to the entry in the patrol log. */
	public Patrol tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the patrol log. */
	public Patrol tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the patrol log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Patrol token(String token) {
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
		var sb = new StringBuilder().append("Patrol(");
		{
			var __value_rcid = rcid;
			if (__value_rcid != null) {
				sb.append("rcid").append("=").append(__value_rcid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				sb.append("revid").append("=").append(__value_revid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			var __value_rcid = rcid;
			if (__value_rcid != null) {
				ctx.addParameter("rcid", __value_rcid.toString());
			}
		}
		{
			var __value_revid = revid;
			if (__value_revid != null) {
				ctx.addParameter("revid", __value_revid.toString());
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.PATROL);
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
			c.accept(Patrol.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Patrol.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

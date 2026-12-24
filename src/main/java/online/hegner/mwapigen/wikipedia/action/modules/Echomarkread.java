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
import online.hegner.mwapigen.wikipedia.action.parameters.EchomarkreadSections;
import online.hegner.mwapigen.wikipedia.action.parameters.EchomarkreadWikis;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Mark notifications as read for the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API">https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API</a>
 */
public class Echomarkread
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Echomarkread create() {
		return new Echomarkread();
	}

	private Echomarkread() {}

	private @Nullable Boolean all;
	private @Nullable List<String> list;
	private @Nullable List<EchomarkreadSections> sections;
	private @Nullable String token;
	private @Nullable List<String> unreadlist;
	private @Nullable List<EchomarkreadWikis> wikis;

	/** If set, marks all of a user's notifications as read. */
	public Echomarkread all(Boolean all) {
		this.all = all;
		return this;
	}

	/** If set, marks all of a user's notifications as read. */
	public @Nullable Boolean getAll() {
		return this.all;
	}

	/** A list of notification IDs to mark as read. */
	public Echomarkread list(String list) {
		this.list = List.of(list);
		return this;
	}

	/** A list of notification IDs to mark as read. */
	public Echomarkread list(String... list) {
		this.list = List.of(list);
		return this;
	}

	/** A list of notification IDs to mark as read. */
	public @Nullable List<String> getList() {
		return this.list;
	}

	/** A list of sections to mark as read. */
	public Echomarkread sections(EchomarkreadSections sections) {
		this.sections = List.of(sections);
		return this;
	}

	/** A list of sections to mark as read. */
	public Echomarkread sections(EchomarkreadSections... sections) {
		this.sections = List.of(sections);
		return this;
	}

	/** A list of sections to mark as read. */
	public @Nullable List<EchomarkreadSections> getSections() {
		return this.sections;
	}

	public Echomarkread token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** A list of notification IDs to mark as unread. */
	public Echomarkread unreadlist(String unreadlist) {
		this.unreadlist = List.of(unreadlist);
		return this;
	}

	/** A list of notification IDs to mark as unread. */
	public Echomarkread unreadlist(String... unreadlist) {
		this.unreadlist = List.of(unreadlist);
		return this;
	}

	/** A list of notification IDs to mark as unread. */
	public @Nullable List<String> getUnreadlist() {
		return this.unreadlist;
	}

	/** List of wikis to mark notification as read (defaults to only current wiki). */
	public Echomarkread wikis(EchomarkreadWikis wikis) {
		this.wikis = List.of(wikis);
		return this;
	}

	/** List of wikis to mark notification as read (defaults to only current wiki). */
	public Echomarkread wikis(EchomarkreadWikis... wikis) {
		this.wikis = List.of(wikis);
		return this;
	}

	/** List of wikis to mark notification as read (defaults to only current wiki). */
	public @Nullable List<EchomarkreadWikis> getWikis() {
		return this.wikis;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Echomarkread(");
		{
			var __value_all = all;
			if (__value_all != null) {
				sb.append("all").append("=").append(__value_all.toString());
				sb.append(", ");
			}
		}
		{
			var __value_list = list;
			if (__value_list != null) {
				sb.append("list")
						.append("=")
						.append(__value_list.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_sections = sections;
			if (__value_sections != null) {
				sb.append("sections")
						.append("=")
						.append(
								__value_sections.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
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
		{
			var __value_unreadlist = unreadlist;
			if (__value_unreadlist != null) {
				sb.append("unreadlist")
						.append("=")
						.append(
								__value_unreadlist.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_wikis = wikis;
			if (__value_wikis != null) {
				sb.append("wikis")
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
			var __value_all = all;
			if (__value_all != null) {
				ctx.addParameter("all", __value_all.toString());
			}
		}
		{
			var __value_list = list;
			if (__value_list != null) {
				ctx.addParameter(
						"list", __value_list.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_sections = sections;
			if (__value_sections != null) {
				ctx.addParameter(
						"sections",
						__value_sections.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_unreadlist = unreadlist;
			if (__value_unreadlist != null) {
				ctx.addParameter(
						"unreadlist",
						__value_unreadlist.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_wikis = wikis;
			if (__value_wikis != null) {
				ctx.addParameter(
						"wikis",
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
			c.accept(Echomarkread.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Echomarkread.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

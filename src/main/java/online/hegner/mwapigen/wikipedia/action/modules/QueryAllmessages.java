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
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllmessagesCustomised;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryAllmessagesProp;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryMeta.QueryMetaModule;

/**
 * Return messages from this site.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allmessages">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Allmessages</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllMessages.php">includes/Api/ApiQueryAllMessages.php</a>
 */
public class QueryAllmessages implements Module<ApiResponse>, QueryMetaModule<ApiResponse> {
	public static QueryAllmessages create() {
		return new QueryAllmessages();
	}

	private QueryAllmessages() {}

	private @Nullable List<String> args;
	private @Nullable QueryAllmessagesCustomised customised;
	private @Nullable Boolean enableparser;
	private @Nullable String filter;
	private @Nullable String from;
	private @Nullable Boolean includelocal;
	private @Nullable String lang;
	private @Nullable List<String> messages;
	private @Nullable Boolean nocontent;
	private @Nullable String prefix;
	private @Nullable List<QueryAllmessagesProp> prop;
	private @Nullable String title;
	private @Nullable String to;

	/** Arguments to be substituted into message. */
	public QueryAllmessages args(String args) {
		this.args = List.of(args);
		return this;
	}

	/** Arguments to be substituted into message. */
	public QueryAllmessages args(String... args) {
		this.args = List.of(args);
		return this;
	}

	/** Arguments to be substituted into message. */
	public @Nullable List<String> getArgs() {
		return this.args;
	}

	/** Return only messages in this customisation state. */
	public QueryAllmessages customised(QueryAllmessagesCustomised customised) {
		this.customised = customised;
		return this;
	}

	/** Return only messages in this customisation state. */
	public @Nullable QueryAllmessagesCustomised getCustomised() {
		return this.customised;
	}

	/**
	 * Set to enable parser, will preprocess the wikitext of message (substitute magic words, handle
	 * templates, etc.).
	 */
	public QueryAllmessages enableparser(Boolean enableparser) {
		this.enableparser = enableparser;
		return this;
	}

	/**
	 * Set to enable parser, will preprocess the wikitext of message (substitute magic words, handle
	 * templates, etc.).
	 */
	public @Nullable Boolean getEnableparser() {
		return this.enableparser;
	}

	/** Return only messages with names that contain this string. */
	public QueryAllmessages filter(String filter) {
		this.filter = filter;
		return this;
	}

	/** Return only messages with names that contain this string. */
	public @Nullable String getFilter() {
		return this.filter;
	}

	/** Return messages starting at this message. */
	public QueryAllmessages from(String from) {
		this.from = from;
		return this;
	}

	/** Return messages starting at this message. */
	public @Nullable String getFrom() {
		return this.from;
	}

	/**
	 * Also include local messages, i.e. messages that don't exist in the software but do exist as
	 * in the {{ns:MediaWiki}} namespace. This lists all {{ns:MediaWiki}}-namespace pages, so it
	 * will also list those that aren't really messages such as [[MediaWiki:Common.js|Common.js]].
	 */
	public QueryAllmessages includelocal(Boolean includelocal) {
		this.includelocal = includelocal;
		return this;
	}

	/**
	 * Also include local messages, i.e. messages that don't exist in the software but do exist as
	 * in the {{ns:MediaWiki}} namespace. This lists all {{ns:MediaWiki}}-namespace pages, so it
	 * will also list those that aren't really messages such as [[MediaWiki:Common.js|Common.js]].
	 */
	public @Nullable Boolean getIncludelocal() {
		return this.includelocal;
	}

	/** Return messages in this language. */
	public QueryAllmessages lang(String lang) {
		this.lang = lang;
		return this;
	}

	/** Return messages in this language. */
	public @Nullable String getLang() {
		return this.lang;
	}

	/** Which messages to output. <kbd>*</kbd> (default) means all messages. */
	public QueryAllmessages messages(String messages) {
		this.messages = List.of(messages);
		return this;
	}

	/** Which messages to output. <kbd>*</kbd> (default) means all messages. */
	public QueryAllmessages messages(String... messages) {
		this.messages = List.of(messages);
		return this;
	}

	/** Which messages to output. <kbd>*</kbd> (default) means all messages. */
	public @Nullable List<String> getMessages() {
		return this.messages;
	}

	/** If set, do not include the content of the messages in the output. */
	public QueryAllmessages nocontent(Boolean nocontent) {
		this.nocontent = nocontent;
		return this;
	}

	/** If set, do not include the content of the messages in the output. */
	public @Nullable Boolean getNocontent() {
		return this.nocontent;
	}

	/** Return messages with this prefix. */
	public QueryAllmessages prefix(String prefix) {
		this.prefix = prefix;
		return this;
	}

	/** Return messages with this prefix. */
	public @Nullable String getPrefix() {
		return this.prefix;
	}

	/** Which properties to get. */
	public QueryAllmessages prop(QueryAllmessagesProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public QueryAllmessages prop(QueryAllmessagesProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which properties to get. */
	public @Nullable List<QueryAllmessagesProp> getProp() {
		return this.prop;
	}

	/** Page name to use as context when parsing message (for amenableparser option). */
	public QueryAllmessages title(String title) {
		this.title = title;
		return this;
	}

	/** Page name to use as context when parsing message (for amenableparser option). */
	public @Nullable String getTitle() {
		return this.title;
	}

	/** Return messages ending at this message. */
	public QueryAllmessages to(String to) {
		this.to = to;
		return this;
	}

	/** Return messages ending at this message. */
	public @Nullable String getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("allmessages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.isArray() ? value.size() : 1L;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryAllmessages(");
		{
			var __value_args = args;
			if (__value_args != null) {
				sb.append("amargs")
						.append("=")
						.append(__value_args.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_customised = customised;
			if (__value_customised != null) {
				sb.append("amcustomised").append("=").append(__value_customised.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_enableparser = enableparser;
			if (__value_enableparser != null) {
				sb.append("amenableparser").append("=").append(__value_enableparser.toString());
				sb.append(", ");
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("amfilter").append("=").append(__value_filter);
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("amfrom").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_includelocal = includelocal;
			if (__value_includelocal != null) {
				sb.append("amincludelocal").append("=").append(__value_includelocal.toString());
				sb.append(", ");
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				sb.append("amlang").append("=").append(__value_lang);
				sb.append(", ");
			}
		}
		{
			var __value_messages = messages;
			if (__value_messages != null) {
				sb.append("ammessages")
						.append("=")
						.append(
								__value_messages.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_nocontent = nocontent;
			if (__value_nocontent != null) {
				sb.append("amnocontent").append("=").append(__value_nocontent.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				sb.append("amprefix").append("=").append(__value_prefix);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("amprop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("amtitle").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("amto").append("=").append(__value_to);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_args = args;
			if (__value_args != null) {
				ctx.addParameter(
						"amargs",
						__value_args.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_customised = customised;
			if (__value_customised != null) {
				ctx.addParameter("amcustomised", __value_customised.getJsonValue());
			}
		}
		{
			var __value_enableparser = enableparser;
			if (__value_enableparser != null) {
				ctx.addParameter("amenableparser", __value_enableparser.toString());
			}
		}
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter("amfilter", __value_filter);
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("amfrom", __value_from);
			}
		}
		{
			var __value_includelocal = includelocal;
			if (__value_includelocal != null) {
				ctx.addParameter("amincludelocal", __value_includelocal.toString());
			}
		}
		{
			var __value_lang = lang;
			if (__value_lang != null) {
				ctx.addParameter("amlang", __value_lang);
			}
		}
		{
			var __value_messages = messages;
			if (__value_messages != null) {
				ctx.addParameter(
						"ammessages",
						__value_messages.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_nocontent = nocontent;
			if (__value_nocontent != null) {
				ctx.addParameter("amnocontent", __value_nocontent.toString());
			}
		}
		{
			var __value_prefix = prefix;
			if (__value_prefix != null) {
				ctx.addParameter("amprefix", __value_prefix);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"amprop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("amtitle", __value_title);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("amto", __value_to);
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
			c.accept(QueryAllmessages.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryAllmessages.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

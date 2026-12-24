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
import online.hegner.mwapigen.wikipedia.action.parameters.WikiloveTags;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Give WikiLove to another user. */
public class Wikilove implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param subject Subject header of the new section.
	 * @param text Raw wikitext to add in the new section.
	 * @param title Full pagename of the user page or user talk page of the user to send WikiLove
	 *	 to.
	 */
	public static Wikilove create(
			@NonNull String subject, @NonNull String text, @NonNull String title) {
		return new Wikilove(subject, text, title);
	}

	private Wikilove(@NonNull String subject, @NonNull String text, @NonNull String title) {
		this.subject = subject;
		this.text = text;
		this.title = title;
	}

	private @Nullable String email;
	private @Nullable String message;
	private String subject;
	private @Nullable List<WikiloveTags> tags;
	private String text;
	private String title;
	private @Nullable String token;
	private @Nullable String type;

	/**
	 * Content of the optional email message to send to the user. A warning will be returned if the
	 * user cannot be emailed. WikiLove will be sent to the user's talk page either way.
	 */
	public Wikilove email(String email) {
		this.email = email;
		return this;
	}

	/**
	 * Content of the optional email message to send to the user. A warning will be returned if the
	 * user cannot be emailed. WikiLove will be sent to the user's talk page either way.
	 */
	public @Nullable String getEmail() {
		return this.email;
	}

	/** Actual message the user has entered, for logging purposes. */
	public Wikilove message(String message) {
		this.message = message;
		return this;
	}

	/** Actual message the user has entered, for logging purposes. */
	public @Nullable String getMessage() {
		return this.message;
	}

	/** Subject header of the new section. */
	public String getSubject() {
		return this.subject;
	}

	/** Change tags to apply to the revision. */
	public Wikilove tags(WikiloveTags tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Wikilove tags(WikiloveTags... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public @Nullable List<WikiloveTags> getTags() {
		return this.tags;
	}

	/** Raw wikitext to add in the new section. */
	public String getText() {
		return this.text;
	}

	/** Full pagename of the user page or user talk page of the user to send WikiLove to. */
	public String getTitle() {
		return this.title;
	}

	public Wikilove token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/**
	 * Type of WikiLove (for statistics); this corresponds with a type selected in the menu, and
	 * optionally a subtype after that (e.g. as in "{{int:wikilove-barnstar-original-title}}" or
	 * "{{int:wikilove-kittens-header}}").
	 */
	public Wikilove type(String type) {
		this.type = type;
		return this;
	}

	/**
	 * Type of WikiLove (for statistics); this corresponds with a type selected in the menu, and
	 * optionally a subtype after that (e.g. as in "{{int:wikilove-barnstar-original-title}}" or
	 * "{{int:wikilove-kittens-header}}").
	 */
	public @Nullable String getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wikilove(");
		{
			var __value_email = email;
			if (__value_email != null) {
				sb.append("email").append("=").append(__value_email);
				sb.append(", ");
			}
		}
		{
			var __value_message = message;
			if (__value_message != null) {
				sb.append("message").append("=").append(__value_message);
				sb.append(", ");
			}
		}
		{
			var __value_subject = subject;
			if (__value_subject != null) {
				sb.append("subject").append("=").append(__value_subject);
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(
								__value_tags.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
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
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type").append("=").append(__value_type);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_email = email;
			if (__value_email != null) {
				ctx.addParameter("email", __value_email);
			}
		}
		{
			var __value_message = message;
			if (__value_message != null) {
				ctx.addParameter("message", __value_message);
			}
		}
		{
			var __value_subject = subject;
			if (__value_subject != null) {
				ctx.addParameter("subject", __value_subject);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				__value_tags.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("tags", __supported);
				});
				ctx.addParameter(
						"tags",
						__value_tags.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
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
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("type", __value_type);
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
			c.accept(Wikilove.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wikilove.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

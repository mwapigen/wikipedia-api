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
import online.hegner.mwapigen.wikipedia.action.parameters.ManagetagsOperation;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Perform management tasks relating to change tags.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Tag_management">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Tag_management</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiManageTags.php">includes/Api/ApiManageTags.php</a>
 */
public class Managetags implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param operation Which operation to perform:
	 * @param tag Tag to create, delete, activate or deactivate. For tag creation, the tag must not
	 *	 exist. For tag deletion, the tag must exist. For tag activation, the tag must exist and
	 *	 not be in use by an extension. For tag deactivation, the tag must be currently active and
	 *	 manually defined.
	 */
	public static Managetags create(@NonNull ManagetagsOperation operation, @NonNull String tag) {
		return new Managetags(operation, tag);
	}

	private Managetags(@NonNull ManagetagsOperation operation, @NonNull String tag) {
		this.operation = operation;
		this.tag = tag;
	}

	private @Nullable Boolean ignorewarnings;
	private ManagetagsOperation operation;
	private @Nullable String reason;
	private String tag;
	private @Nullable List<String> tags;
	private @Nullable String token;

	/** Whether to ignore any warnings that are issued during the operation. */
	public Managetags ignorewarnings(Boolean ignorewarnings) {
		this.ignorewarnings = ignorewarnings;
		return this;
	}

	/** Whether to ignore any warnings that are issued during the operation. */
	public @Nullable Boolean getIgnorewarnings() {
		return this.ignorewarnings;
	}

	/** Which operation to perform: */
	public ManagetagsOperation getOperation() {
		return this.operation;
	}

	/** An optional reason for creating, deleting, activating or deactivating the tag. */
	public Managetags reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** An optional reason for creating, deleting, activating or deactivating the tag. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/**
	 * Tag to create, delete, activate or deactivate. For tag creation, the tag must not exist. For
	 * tag deletion, the tag must exist. For tag activation, the tag must exist and not be in use by
	 * an extension. For tag deactivation, the tag must be currently active and manually defined.
	 */
	public String getTag() {
		return this.tag;
	}

	/** Change tags to apply to the entry in the tag management log. */
	public Managetags tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the tag management log. */
	public Managetags tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the tag management log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Managetags token(String token) {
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
		var sb = new StringBuilder().append("Managetags(");
		{
			var __value_ignorewarnings = ignorewarnings;
			if (__value_ignorewarnings != null) {
				sb.append("ignorewarnings").append("=").append(__value_ignorewarnings.toString());
				sb.append(", ");
			}
		}
		{
			var __value_operation = operation;
			if (__value_operation != null) {
				sb.append("operation").append("=").append(__value_operation.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				sb.append("tag").append("=").append(__value_tag);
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
			var __value_ignorewarnings = ignorewarnings;
			if (__value_ignorewarnings != null) {
				ctx.addParameter("ignorewarnings", __value_ignorewarnings.toString());
			}
		}
		{
			var __value_operation = operation;
			if (__value_operation != null) {
				ctx.addParameter("operation", __value_operation.getJsonValue());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_tag = tag;
			if (__value_tag != null) {
				ctx.addParameter("tag", __value_tag);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Managetags.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Managetags.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

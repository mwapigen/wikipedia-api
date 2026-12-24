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
import online.hegner.mwapigen.wikipedia.action.parameters.JsonFormatversion;
import online.hegner.mwapigen.wikipedia.action.parameters.MainFormat.MainFormatModule;

/**
 * Output data in JSON format.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFormatJson.php">includes/Api/ApiFormatJson.php</a>
 */
public class Json implements Module<ApiResponse>, MainFormatModule<ApiResponse> {
	public static Json create() {
		return new Json();
	}

	private Json() {}

	private @Nullable Boolean ascii;
	private @Nullable String callback;
	private @Nullable JsonFormatversion formatversion;
	private @Nullable Boolean utf8;

	/**
	 * If specified, encodes all non-ASCII using hexadecimal escape sequences. Default when
	 * <var>formatversion</var> is <kbd>1</kbd>.
	 */
	public Json ascii(Boolean ascii) {
		this.ascii = ascii;
		return this;
	}

	/**
	 * If specified, encodes all non-ASCII using hexadecimal escape sequences. Default when
	 * <var>formatversion</var> is <kbd>1</kbd>.
	 */
	public @Nullable Boolean getAscii() {
		return this.ascii;
	}

	/**
	 * If specified, wraps the output into a given function call. For safety, all user-specific data
	 * will be restricted.
	 */
	public Json callback(String callback) {
		this.callback = callback;
		return this;
	}

	/**
	 * If specified, wraps the output into a given function call. For safety, all user-specific data
	 * will be restricted.
	 */
	public @Nullable String getCallback() {
		return this.callback;
	}

	/** Output formatting */
	public Json formatversion(JsonFormatversion formatversion) {
		this.formatversion = formatversion;
		return this;
	}

	/** Output formatting */
	public @Nullable JsonFormatversion getFormatversion() {
		return this.formatversion;
	}

	/**
	 * If specified, encodes most (but not all) non-ASCII characters as UTF-8 instead of replacing
	 * them with hexadecimal escape sequences. Default when <var>formatversion</var> is not
	 * <kbd>1</kbd>.
	 */
	public Json utf8(Boolean utf8) {
		this.utf8 = utf8;
		return this;
	}

	/**
	 * If specified, encodes most (but not all) non-ASCII characters as UTF-8 instead of replacing
	 * them with hexadecimal escape sequences. Default when <var>formatversion</var> is not
	 * <kbd>1</kbd>.
	 */
	public @Nullable Boolean getUtf8() {
		return this.utf8;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Json(");
		{
			var __value_ascii = ascii;
			if (__value_ascii != null) {
				sb.append("ascii").append("=").append(__value_ascii.toString());
				sb.append(", ");
			}
		}
		{
			var __value_callback = callback;
			if (__value_callback != null) {
				sb.append("callback").append("=").append(__value_callback);
				sb.append(", ");
			}
		}
		{
			var __value_formatversion = formatversion;
			if (__value_formatversion != null) {
				sb.append("formatversion").append("=").append(__value_formatversion.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_utf8 = utf8;
			if (__value_utf8 != null) {
				sb.append("utf8").append("=").append(__value_utf8.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_ascii = ascii;
			if (__value_ascii != null) {
				ctx.addParameter("ascii", __value_ascii.toString());
			}
		}
		{
			var __value_callback = callback;
			if (__value_callback != null) {
				ctx.addParameter("callback", __value_callback);
			}
		}
		{
			var __value_formatversion = formatversion;
			if (__value_formatversion != null) {
				ctx.addParameter("formatversion", __value_formatversion.getJsonValue());
			}
		}
		{
			var __value_utf8 = utf8;
			if (__value_utf8 != null) {
				ctx.addParameter("utf8", __value_utf8.toString());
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
			c.accept(Json.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Json.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

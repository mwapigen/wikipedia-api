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
import online.hegner.mwapigen.wikipedia.action.parameters.JsonfmFormatversion;
import online.hegner.mwapigen.wikipedia.action.parameters.MainFormat.MainFormatModule;

/**
 * Output data in JSON format (pretty-print in HTML).
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFormatJson.php">includes/Api/ApiFormatJson.php</a>
 */
public class Jsonfm implements Module<ApiResponse>, MainFormatModule<ApiResponse> {
	public static Jsonfm create() {
		return new Jsonfm();
	}

	private Jsonfm() {}

	private @Nullable Boolean ascii;
	private @Nullable String callback;
	private @Nullable JsonfmFormatversion formatversion;
	private @Nullable Boolean utf8;
	private @Nullable Boolean wrappedhtml;

	public Jsonfm ascii(Boolean ascii) {
		this.ascii = ascii;
		return this;
	}

	public @Nullable Boolean getAscii() {
		return this.ascii;
	}

	public Jsonfm callback(String callback) {
		this.callback = callback;
		return this;
	}

	public @Nullable String getCallback() {
		return this.callback;
	}

	public Jsonfm formatversion(JsonfmFormatversion formatversion) {
		this.formatversion = formatversion;
		return this;
	}

	public @Nullable JsonfmFormatversion getFormatversion() {
		return this.formatversion;
	}

	public Jsonfm utf8(Boolean utf8) {
		this.utf8 = utf8;
		return this;
	}

	public @Nullable Boolean getUtf8() {
		return this.utf8;
	}

	public Jsonfm wrappedhtml(Boolean wrappedhtml) {
		this.wrappedhtml = wrappedhtml;
		return this;
	}

	public @Nullable Boolean getWrappedhtml() {
		return this.wrappedhtml;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Jsonfm(");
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
		{
			var __value_wrappedhtml = wrappedhtml;
			if (__value_wrappedhtml != null) {
				sb.append("wrappedhtml").append("=").append(__value_wrappedhtml.toString());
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
		{
			var __value_wrappedhtml = wrappedhtml;
			if (__value_wrappedhtml != null) {
				ctx.addParameter("wrappedhtml", __value_wrappedhtml.toString());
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
			c.accept(Jsonfm.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Jsonfm.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

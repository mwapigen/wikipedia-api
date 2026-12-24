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
import online.hegner.mwapigen.wikipedia.action.parameters.MainFormat.MainFormatModule;

/**
 * Output data in XML format (pretty-print in HTML).
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFormatXml.php">includes/Api/ApiFormatXml.php</a>
 */
public class Xmlfm implements Module<ApiResponse>, MainFormatModule<ApiResponse> {
	public static Xmlfm create() {
		return new Xmlfm();
	}

	private Xmlfm() {}

	private @Nullable Boolean includexmlnamespace;
	private @Nullable Boolean wrappedhtml;

	public Xmlfm includexmlnamespace(Boolean includexmlnamespace) {
		this.includexmlnamespace = includexmlnamespace;
		return this;
	}

	public @Nullable Boolean getIncludexmlnamespace() {
		return this.includexmlnamespace;
	}

	public Xmlfm wrappedhtml(Boolean wrappedhtml) {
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
		var sb = new StringBuilder().append("Xmlfm(");
		{
			var __value_includexmlnamespace = includexmlnamespace;
			if (__value_includexmlnamespace != null) {
				sb.append("includexmlnamespace")
						.append("=")
						.append(__value_includexmlnamespace.toString());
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
			var __value_includexmlnamespace = includexmlnamespace;
			if (__value_includexmlnamespace != null) {
				ctx.addParameter("includexmlnamespace", __value_includexmlnamespace.toString());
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
			c.accept(Xmlfm.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Xmlfm.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

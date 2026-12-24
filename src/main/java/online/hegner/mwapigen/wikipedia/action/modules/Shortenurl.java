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

/** Shorten a long URL into a shorter one. */
public class Shortenurl implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param url URL to be shortened.
	 */
	public static Shortenurl create(@NonNull String url) {
		return new Shortenurl(url);
	}

	private Shortenurl(@NonNull String url) {
		this.url = url;
	}

	private @Nullable Boolean qrcode;
	private String url;

	/** Get a QR code. The linked URL will only be shortened if it is very long. */
	public Shortenurl qrcode(Boolean qrcode) {
		this.qrcode = qrcode;
		return this;
	}

	/** Get a QR code. The linked URL will only be shortened if it is very long. */
	public @Nullable Boolean getQrcode() {
		return this.qrcode;
	}

	/** URL to be shortened. */
	public String getUrl() {
		return this.url;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Shortenurl(");
		{
			var __value_qrcode = qrcode;
			if (__value_qrcode != null) {
				sb.append("qrcode").append("=").append(__value_qrcode.toString());
				sb.append(", ");
			}
		}
		{
			var __value_url = url;
			if (__value_url != null) {
				sb.append("url").append("=").append(__value_url);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_qrcode = qrcode;
			if (__value_qrcode != null) {
				ctx.addParameter("qrcode", __value_qrcode.toString());
			}
		}
		{
			var __value_url = url;
			if (__value_url != null) {
				ctx.addParameter("url", __value_url);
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
			c.accept(Shortenurl.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Shortenurl.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

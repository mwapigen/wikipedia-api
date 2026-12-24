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

/** Return the likelihood that the stashed image represented by the supplied filekey is a logo */
public class Mediadetection implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Mediadetection create() {
		return new Mediadetection();
	}

	private Mediadetection() {}

	private @Nullable String filekey;
	private @Nullable String filename;

	/** <var>filekey</var> returned from the <kbd>stash</kbd> API request */
	public Mediadetection filekey(String filekey) {
		this.filekey = filekey;
		return this;
	}

	/** <var>filekey</var> returned from the <kbd>stash</kbd> API request */
	public @Nullable String getFilekey() {
		return this.filekey;
	}

	/** Name of the file page */
	public Mediadetection filename(String filename) {
		this.filename = filename;
		return this;
	}

	/** Name of the file page */
	public @Nullable String getFilename() {
		return this.filename;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS);
	}

	public String toString() {
		var sb = new StringBuilder().append("Mediadetection(");
		{
			var __value_filekey = filekey;
			if (__value_filekey != null) {
				sb.append("filekey").append("=").append(__value_filekey);
				sb.append(", ");
			}
		}
		{
			var __value_filename = filename;
			if (__value_filename != null) {
				sb.append("filename").append("=").append(__value_filename);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_filekey = filekey;
			if (__value_filekey != null) {
				ctx.addParameter("filekey", __value_filekey);
			}
		}
		{
			var __value_filename = filename;
			if (__value_filename != null) {
				ctx.addParameter("filename", __value_filename);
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
			c.accept(Mediadetection.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Mediadetection.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

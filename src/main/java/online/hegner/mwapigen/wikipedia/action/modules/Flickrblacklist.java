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

/** Validate a Flickr URL by using the user ID (NSID) for blacklisting. */
public class Flickrblacklist implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Flickrblacklist create() {
		return new Flickrblacklist();
	}

	private Flickrblacklist() {}

	private @Nullable Boolean list;
	private @Nullable String url;

	/** When set, the complete blacklist is returned. Cannot be used together with url. */
	public Flickrblacklist list(Boolean list) {
		this.list = list;
		return this;
	}

	/** When set, the complete blacklist is returned. Cannot be used together with url. */
	public @Nullable Boolean getList() {
		return this.list;
	}

	/** The Flickr URL to be tested. */
	public Flickrblacklist url(String url) {
		this.url = url;
		return this;
	}

	/** The Flickr URL to be tested. */
	public @Nullable String getUrl() {
		return this.url;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS);
	}

	public String toString() {
		var sb = new StringBuilder().append("Flickrblacklist(");
		{
			var __value_list = list;
			if (__value_list != null) {
				sb.append("list").append("=").append(__value_list.toString());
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
			var __value_list = list;
			if (__value_list != null) {
				ctx.addParameter("list", __value_list.toString());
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
			c.accept(Flickrblacklist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Flickrblacklist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

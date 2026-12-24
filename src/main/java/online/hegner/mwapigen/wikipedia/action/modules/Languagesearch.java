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

/**
 * Search for language names in any script.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Languagesearch">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Languagesearch</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiLanguageSearch.php">includes/Api/ApiLanguageSearch.php</a>
 */
public class Languagesearch implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param search Search string.
	 */
	public static Languagesearch create(@NonNull String search) {
		return new Languagesearch(search);
	}

	private Languagesearch(@NonNull String search) {
		this.search = search;
	}

	private String search;
	private @Nullable Long typos;

	/** Search string. */
	public String getSearch() {
		return this.search;
	}

	/** Number of spelling mistakes allowed in the search string. */
	public Languagesearch typos(Long typos) {
		this.typos = typos;
		return this;
	}

	/** Number of spelling mistakes allowed in the search string. */
	public @Nullable Long getTypos() {
		return this.typos;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Languagesearch(");
		{
			var __value_search = search;
			if (__value_search != null) {
				sb.append("search").append("=").append(__value_search);
				sb.append(", ");
			}
		}
		{
			var __value_typos = typos;
			if (__value_typos != null) {
				sb.append("typos").append("=").append(__value_typos.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("search", __value_search);
			}
		}
		{
			var __value_typos = typos;
			if (__value_typos != null) {
				ctx.addParameter("typos", __value_typos.toString());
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
			c.accept(Languagesearch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Languagesearch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

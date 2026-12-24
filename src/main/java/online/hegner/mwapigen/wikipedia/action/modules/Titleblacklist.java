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
import online.hegner.mwapigen.wikipedia.action.parameters.TitleblacklistAction;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Validate a page title, filename, or username against the TitleBlacklist. */
public class Titleblacklist implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param title The string to validate against the blacklist.
	 */
	public static Titleblacklist create(@NonNull String title) {
		return new Titleblacklist(title);
	}

	private Titleblacklist(@NonNull String title) {
		this.title = title;
	}

	private @Nullable TitleblacklistAction action;
	private @Nullable Boolean nooverride;
	private String title;

	/** The action to be checked. */
	public Titleblacklist action(TitleblacklistAction action) {
		this.action = action;
		return this;
	}

	/** The action to be checked. */
	public @Nullable TitleblacklistAction getAction() {
		return this.action;
	}

	/** Don't try to override the titleblacklist. */
	public Titleblacklist nooverride(Boolean nooverride) {
		this.nooverride = nooverride;
		return this;
	}

	/** Don't try to override the titleblacklist. */
	public @Nullable Boolean getNooverride() {
		return this.nooverride;
	}

	/** The string to validate against the blacklist. */
	public String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Titleblacklist(");
		{
			var __value_action = action;
			if (__value_action != null) {
				sb.append("tbaction").append("=").append(__value_action.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_nooverride = nooverride;
			if (__value_nooverride != null) {
				sb.append("tbnooverride").append("=").append(__value_nooverride.toString());
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("tbtitle").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_action = action;
			if (__value_action != null) {
				ctx.addParameter("tbaction", __value_action.getJsonValue());
			}
		}
		{
			var __value_nooverride = nooverride;
			if (__value_nooverride != null) {
				ctx.addParameter("tbnooverride", __value_nooverride.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("tbtitle", __value_title);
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
			c.accept(Titleblacklist.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Titleblacklist.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

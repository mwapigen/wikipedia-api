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

/** Get data needed to choose a banner for a given project and language */
public class Centralnoticechoicedata implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param language The language to get banner choice data for.
	 * @param project The project to get banner choice data for.
	 */
	public static Centralnoticechoicedata create(
			@NonNull String language, @NonNull String project) {
		return new Centralnoticechoicedata(language, project);
	}

	private Centralnoticechoicedata(@NonNull String language, @NonNull String project) {
		this.language = language;
		this.project = project;
	}

	private String language;
	private String project;

	/** The language to get banner choice data for. */
	public String getLanguage() {
		return this.language;
	}

	/** The project to get banner choice data for. */
	public String getProject() {
		return this.project;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Centralnoticechoicedata(");
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language").append("=").append(__value_language);
				sb.append(", ");
			}
		}
		{
			var __value_project = project;
			if (__value_project != null) {
				sb.append("project").append("=").append(__value_project);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter("language", __value_language);
			}
		}
		{
			var __value_project = project;
			if (__value_project != null) {
				ctx.addParameter("project", __value_project);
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
			c.accept(Centralnoticechoicedata.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Centralnoticechoicedata.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

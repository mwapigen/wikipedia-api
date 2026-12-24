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
import online.hegner.mwapigen.wikipedia.action.parameters.JsonconfigCommand;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Allows direct access to JsonConfig subsystem. */
public class Jsonconfig implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Jsonconfig create() {
		return new Jsonconfig();
	}

	private Jsonconfig() {}

	private @Nullable JsonconfigCommand command;
	private @Nullable Long namespace;
	private @Nullable String title;

	/** Which sub-action to perform on JsonConfig: */
	public Jsonconfig command(JsonconfigCommand command) {
		this.command = command;
		return this;
	}

	/** Which sub-action to perform on JsonConfig: */
	public @Nullable JsonconfigCommand getCommand() {
		return this.command;
	}

	/** Namespace number of the title to process. */
	public Jsonconfig namespace(Long namespace) {
		this.namespace = namespace;
		return this;
	}

	/** Namespace number of the title to process. */
	public @Nullable Long getNamespace() {
		return this.namespace;
	}

	/** Title to process without namespace prefix. */
	public Jsonconfig title(String title) {
		this.title = title;
		return this;
	}

	/** Title to process without namespace prefix. */
	public @Nullable String getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Jsonconfig(");
		{
			var __value_command = command;
			if (__value_command != null) {
				sb.append("command").append("=").append(__value_command.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("namespace").append("=").append(__value_namespace.toString());
				sb.append(", ");
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_command = command;
			if (__value_command != null) {
				ctx.addParameter("command", __value_command.getJsonValue());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("namespace", __value_namespace.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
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
			c.accept(Jsonconfig.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Jsonconfig.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

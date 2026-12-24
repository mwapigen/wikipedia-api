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
import online.hegner.mwapigen.wikipedia.action.parameters.EchomuteType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Mute or unmute notifications from certain users or pages. */
public class Echomute implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param type Which mute list to add to or remove from
	 */
	public static Echomute create(@NonNull EchomuteType type) {
		return new Echomute(type);
	}

	private Echomute(@NonNull EchomuteType type) {
		this.type = type;
	}

	private @Nullable List<String> mute;
	private @Nullable String token;
	private EchomuteType type;
	private @Nullable List<String> unmute;

	/** Pages or users to add to the mute list */
	public Echomute mute(String mute) {
		this.mute = List.of(mute);
		return this;
	}

	/** Pages or users to add to the mute list */
	public Echomute mute(String... mute) {
		this.mute = List.of(mute);
		return this;
	}

	/** Pages or users to add to the mute list */
	public @Nullable List<String> getMute() {
		return this.mute;
	}

	public Echomute token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** Which mute list to add to or remove from */
	public EchomuteType getType() {
		return this.type;
	}

	/** Pages or users to remove from the mute list */
	public Echomute unmute(String unmute) {
		this.unmute = List.of(unmute);
		return this;
	}

	/** Pages or users to remove from the mute list */
	public Echomute unmute(String... unmute) {
		this.unmute = List.of(unmute);
		return this;
	}

	/** Pages or users to remove from the mute list */
	public @Nullable List<String> getUnmute() {
		return this.unmute;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Echomute(");
		{
			var __value_mute = mute;
			if (__value_mute != null) {
				sb.append("mute")
						.append("=")
						.append(__value_mute.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				sb.append("type").append("=").append(__value_type.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_unmute = unmute;
			if (__value_unmute != null) {
				sb.append("unmute")
						.append("=")
						.append(
								__value_unmute.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_mute = mute;
			if (__value_mute != null) {
				ctx.addParameter(
						"mute", __value_mute.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("type", __value_type.getJsonValue());
			}
		}
		{
			var __value_unmute = unmute;
			if (__value_unmute != null) {
				ctx.addParameter(
						"unmute",
						__value_unmute.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Echomute.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Echomute.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

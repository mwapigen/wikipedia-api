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
import online.hegner.mwapigen.wikipedia.action.parameters.EchomarkseenTimestampFormat;
import online.hegner.mwapigen.wikipedia.action.parameters.EchomarkseenType;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Mark notifications as seen for the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API">https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API</a>
 */
public class Echomarkseen implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param type Type of notifications to mark as seen: 'alert', 'message' or 'all'.
	 */
	public static Echomarkseen create(@NonNull EchomarkseenType type) {
		return new Echomarkseen(type);
	}

	private Echomarkseen(@NonNull EchomarkseenType type) {
		this.type = type;
	}

	private @Nullable EchomarkseenTimestampFormat timestampFormat;
	private EchomarkseenType type;

	/**
	 * Timestamp format to use for output, 'ISO_8601' or 'MW'. 'MW' is deprecated here, so all
	 * clients should switch to 'ISO_8601'. This parameter will be removed, and 'ISO_8601' will
	 * become the only output format.
	 */
	public Echomarkseen timestampFormat(EchomarkseenTimestampFormat timestampFormat) {
		this.timestampFormat = timestampFormat;
		return this;
	}

	/**
	 * Timestamp format to use for output, 'ISO_8601' or 'MW'. 'MW' is deprecated here, so all
	 * clients should switch to 'ISO_8601'. This parameter will be removed, and 'ISO_8601' will
	 * become the only output format.
	 */
	public @Nullable EchomarkseenTimestampFormat getTimestampFormat() {
		return this.timestampFormat;
	}

	/** Type of notifications to mark as seen: 'alert', 'message' or 'all'. */
	public EchomarkseenType getType() {
		return this.type;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Echomarkseen(");
		{
			var __value_timestampFormat = timestampFormat;
			if (__value_timestampFormat != null) {
				sb.append("timestampFormat")
						.append("=")
						.append(__value_timestampFormat.getJsonValue());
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_timestampFormat = timestampFormat;
			if (__value_timestampFormat != null) {
				ctx.addParameter("timestampFormat", __value_timestampFormat.getJsonValue());
			}
		}
		{
			var __value_type = type;
			if (__value_type != null) {
				ctx.addParameter("type", __value_type.getJsonValue());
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
			c.accept(Echomarkseen.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Echomarkseen.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

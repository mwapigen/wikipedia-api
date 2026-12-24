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

/** Get the subscription statuses of given topics. */
public class Discussiontoolsgetsubscriptions
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param commentname Names of the topics to check
	 */
	public static Discussiontoolsgetsubscriptions create(@NonNull String commentname) {
		return new Discussiontoolsgetsubscriptions(commentname);
	}

	private Discussiontoolsgetsubscriptions(@NonNull String commentname) {
		this.commentname = List.of(commentname);
	}

	private List<String> commentname;

	/** Names of the topics to check */
	public List<String> getCommentname() {
		return this.commentname;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Discussiontoolsgetsubscriptions(");
		{
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				sb.append("commentname")
						.append("=")
						.append(
								__value_commentname.stream()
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
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				ctx.addParameter(
						"commentname",
						__value_commentname.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Discussiontoolsgetsubscriptions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discussiontoolsgetsubscriptions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

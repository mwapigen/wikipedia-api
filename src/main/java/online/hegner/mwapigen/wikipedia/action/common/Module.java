package online.hegner.mwapigen.wikipedia.action.common;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;

import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;

import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.ActionExecutor;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;

public interface Module {

	public void buildRequest(RequestContext ctx);

	public Builder builder();

	public java.util.EnumSet<online.hegner.mwapigen.wikipedia.Site> supportedSites();

	/** the typed response for this action, or null when no response class exists */
	public default @Nullable Class<? extends ApiResponse> responseType() {
		return null;
	}

	/** the continuation key this module emits (e.g. {@code accontinue}), or null */
	public default @Nullable String continuationKey() {
		return null;
	}

	/** the user-requested total result count, or null when the user wants all */
	public default @Nullable Long requestedLimit() {
		return null;
	}

	/** overrides the per-request limit while following continuations */
	public default void applyLimitOverride(@Nullable Integer limit) {}

	/** number of results of this module in one response batch */
	public default long countResults(@Nullable JsonNode response) {
		return 0L;
	}

	public static record RequestContext(ActionExecutor api, ClassicRequestBuilder req, String paramPrefix, boolean forceNewToken) {

		public void addParameter(String key, @Nullable Object val) {
			if(val != null)
				req.addParameter(paramPrefix+key, val.toString());
		}

		/** adds a binary parameter as multipart/form-data */
		public void addFileParameter(String key, byte[] data, String filename) {
			var entity = MultipartEntityBuilder.create()
				.addBinaryBody(paramPrefix+key, data, ContentType.APPLICATION_OCTET_STREAM, filename)
				.build();
			req.setEntity(entity);
		}

		/** rejects a parameter or value that is not available on the target site */
		public void checkSupported(String name, java.util.Collection<online.hegner.mwapigen.wikipedia.Site> supported) {
			if(supported.containsAll(online.hegner.mwapigen.wikipedia.Site.SET_ALL))
				return;
			if(!supported.contains(api.getSite()))
				throw new online.hegner.mwapigen.wikipedia.action.ActionExecutor.UnsupportedParameterException(name, api.getSite());
		}

		public void checkSupported(String name, online.hegner.mwapigen.wikipedia.Site... supported) {
			var set = java.util.EnumSet.noneOf(online.hegner.mwapigen.wikipedia.Site.class);
			java.util.Collections.addAll(set, supported);
			checkSupported(name, set);
		}

		public String requestToken(QueryTokensType type) {
			return api.requestToken(type, forceNewToken);
		}

		public RequestContext appendParamPrefix(String app) {
			return new RequestContext(api, req, paramPrefix+app, forceNewToken);
		}
	}

	public abstract class Builder {

		public abstract void forEachModule(Consumer<Module> c);

		public java.util.List<Module> listModules() {
			var list = new java.util.ArrayList<Module>();
			forEachModule(list::add);
			return list;
		}

		public abstract <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce);

		public boolean requiresPost() {
			return mapReduce(m->m.builder().internalRequiresPost(), (a,b)->a||b);
		}

		protected abstract boolean internalRequiresPost();
	}
}

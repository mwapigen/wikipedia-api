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
import online.hegner.mwapigen.wikipedia.action.parameters.HomepagequestionstoreStorage;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Obtain formatted questions posted via homepage modules */
public class Homepagequestionstore implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param storage The storage location of the questions.
	 */
	public static Homepagequestionstore create(@NonNull HomepagequestionstoreStorage storage) {
		return new Homepagequestionstore(storage);
	}

	private Homepagequestionstore(@NonNull HomepagequestionstoreStorage storage) {
		this.storage = storage;
	}

	private HomepagequestionstoreStorage storage;

	/** The storage location of the questions. */
	public HomepagequestionstoreStorage getStorage() {
		return this.storage;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Homepagequestionstore(");
		{
			var __value_storage = storage;
			if (__value_storage != null) {
				sb.append("storage").append("=").append(__value_storage.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_storage = storage;
			if (__value_storage != null) {
				ctx.addParameter("storage", __value_storage.getJsonValue());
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
			c.accept(Homepagequestionstore.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Homepagequestionstore.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

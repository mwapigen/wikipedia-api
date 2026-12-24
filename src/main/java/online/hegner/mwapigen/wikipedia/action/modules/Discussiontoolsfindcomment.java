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

/** Find a comment by its ID or name. */
public class Discussiontoolsfindcomment
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Discussiontoolsfindcomment create() {
		return new Discussiontoolsfindcomment();
	}

	private Discussiontoolsfindcomment() {}

	private @Nullable String heading;
	private @Nullable String idorname;
	private @Nullable String page;

	/** Heading hash fragment */
	public Discussiontoolsfindcomment heading(String heading) {
		this.heading = heading;
		return this;
	}

	/** Heading hash fragment */
	public @Nullable String getHeading() {
		return this.heading;
	}

	/** Comment ID or name */
	public Discussiontoolsfindcomment idorname(String idorname) {
		this.idorname = idorname;
		return this;
	}

	/** Comment ID or name */
	public @Nullable String getIdorname() {
		return this.idorname;
	}

	/** Page that the heading hash fragment once existed on */
	public Discussiontoolsfindcomment page(String page) {
		this.page = page;
		return this;
	}

	/** Page that the heading hash fragment once existed on */
	public @Nullable String getPage() {
		return this.page;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Discussiontoolsfindcomment(");
		{
			var __value_heading = heading;
			if (__value_heading != null) {
				sb.append("heading").append("=").append(__value_heading);
				sb.append(", ");
			}
		}
		{
			var __value_idorname = idorname;
			if (__value_idorname != null) {
				sb.append("idorname").append("=").append(__value_idorname);
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("page").append("=").append(__value_page);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_heading = heading;
			if (__value_heading != null) {
				ctx.addParameter("heading", __value_heading);
			}
		}
		{
			var __value_idorname = idorname;
			if (__value_idorname != null) {
				ctx.addParameter("idorname", __value_idorname);
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("page", __value_page);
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
			c.accept(Discussiontoolsfindcomment.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discussiontoolsfindcomment.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

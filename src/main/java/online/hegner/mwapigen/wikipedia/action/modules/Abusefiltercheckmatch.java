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
 * Check to see if an AbuseFilter matches a set of variables, an edit, or a logged AbuseFilter
 * event.
 */
public class Abusefiltercheckmatch implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param filter The full filter text to check for a match.
	 */
	public static Abusefiltercheckmatch create(@NonNull String filter) {
		return new Abusefiltercheckmatch(filter);
	}

	private Abusefiltercheckmatch(@NonNull String filter) {
		this.filter = filter;
	}

	private String filter;
	private @Nullable Long logid;
	private @Nullable Long rcid;
	private @Nullable String vars;

	/** The full filter text to check for a match. */
	public String getFilter() {
		return this.filter;
	}

	/** Edit filter log ID to check against. */
	public Abusefiltercheckmatch logid(Long logid) {
		this.logid = logid;
		return this;
	}

	/** Edit filter log ID to check against. */
	public @Nullable Long getLogid() {
		return this.logid;
	}

	/** Recent change ID to check against. */
	public Abusefiltercheckmatch rcid(Long rcid) {
		this.rcid = rcid;
		return this;
	}

	/** Recent change ID to check against. */
	public @Nullable Long getRcid() {
		return this.rcid;
	}

	/** JSON encoded array of variables to test against. */
	public Abusefiltercheckmatch vars(String vars) {
		this.vars = vars;
		return this;
	}

	/** JSON encoded array of variables to test against. */
	public @Nullable String getVars() {
		return this.vars;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Abusefiltercheckmatch(");
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				sb.append("filter").append("=").append(__value_filter);
				sb.append(", ");
			}
		}
		{
			var __value_logid = logid;
			if (__value_logid != null) {
				sb.append("logid").append("=").append(__value_logid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_rcid = rcid;
			if (__value_rcid != null) {
				sb.append("rcid").append("=").append(__value_rcid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_vars = vars;
			if (__value_vars != null) {
				sb.append("vars").append("=").append(__value_vars);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_filter = filter;
			if (__value_filter != null) {
				ctx.addParameter("filter", __value_filter);
			}
		}
		{
			var __value_logid = logid;
			if (__value_logid != null) {
				ctx.addParameter("logid", __value_logid.toString());
			}
		}
		{
			var __value_rcid = rcid;
			if (__value_rcid != null) {
				ctx.addParameter("rcid", __value_rcid.toString());
			}
		}
		{
			var __value_vars = vars;
			if (__value_vars != null) {
				ctx.addParameter("vars", __value_vars);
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
			c.accept(Abusefiltercheckmatch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Abusefiltercheckmatch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

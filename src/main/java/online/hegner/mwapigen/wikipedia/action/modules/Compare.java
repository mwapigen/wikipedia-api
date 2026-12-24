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
import online.hegner.mwapigen.wikipedia.action.parameters.CompareDifftype;
import online.hegner.mwapigen.wikipedia.action.parameters.CompareFromslots;
import online.hegner.mwapigen.wikipedia.action.parameters.CompareProp;
import online.hegner.mwapigen.wikipedia.action.parameters.CompareSlots;
import online.hegner.mwapigen.wikipedia.action.parameters.CompareTorelative;
import online.hegner.mwapigen.wikipedia.action.parameters.CompareToslots;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Get the difference between two pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Compare">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Compare</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiComparePages.php">includes/Api/ApiComparePages.php</a>
 */
public class Compare implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Compare create() {
		return new Compare();
	}

	private Compare() {}

	private @Nullable CompareDifftype difftype;
	private @Nullable Long fromid;
	private @Nullable Boolean frompst;
	private @Nullable Long fromrev;
	private @Nullable List<CompareFromslots> fromslots;
	private @Nullable String fromtitle;
	private @Nullable List<CompareProp> prop;
	private @Nullable List<CompareSlots> slots;
	private @Nullable Long toid;
	private @Nullable Boolean topst;
	private @Nullable CompareTorelative torelative;
	private @Nullable Long torev;
	private @Nullable List<CompareToslots> toslots;
	private @Nullable String totitle;

	/** Return the comparison formatted as inline HTML. */
	public Compare difftype(CompareDifftype difftype) {
		this.difftype = difftype;
		return this;
	}

	/** Return the comparison formatted as inline HTML. */
	public @Nullable CompareDifftype getDifftype() {
		return this.difftype;
	}

	/** First page ID to compare. */
	public Compare fromid(Long fromid) {
		this.fromid = fromid;
		return this;
	}

	/** First page ID to compare. */
	public @Nullable Long getFromid() {
		return this.fromid;
	}

	/** Do a pre-save transform on <var>fromtext-&#x7B;slot}</var>. */
	public Compare frompst(Boolean frompst) {
		this.frompst = frompst;
		return this;
	}

	/** Do a pre-save transform on <var>fromtext-&#x7B;slot}</var>. */
	public @Nullable Boolean getFrompst() {
		return this.frompst;
	}

	/** First revision to compare. */
	public Compare fromrev(Long fromrev) {
		this.fromrev = fromrev;
		return this;
	}

	/** First revision to compare. */
	public @Nullable Long getFromrev() {
		return this.fromrev;
	}

	/**
	 * Override content of the revision specified by <var>fromtitle</var>, <var>fromid</var> or
	 * <var>fromrev</var>. This parameter specifies the slots that are to be modified. Use
	 * <var>fromtext-&#x7B;slot}</var>, <var>fromcontentmodel-&#x7B;slot}</var>, and
	 * <var>fromcontentformat-&#x7B;slot}</var> to specify content for each slot.
	 */
	public Compare fromslots(CompareFromslots fromslots) {
		this.fromslots = List.of(fromslots);
		return this;
	}

	/**
	 * Override content of the revision specified by <var>fromtitle</var>, <var>fromid</var> or
	 * <var>fromrev</var>. This parameter specifies the slots that are to be modified. Use
	 * <var>fromtext-&#x7B;slot}</var>, <var>fromcontentmodel-&#x7B;slot}</var>, and
	 * <var>fromcontentformat-&#x7B;slot}</var> to specify content for each slot.
	 */
	public Compare fromslots(CompareFromslots... fromslots) {
		this.fromslots = List.of(fromslots);
		return this;
	}

	/**
	 * Override content of the revision specified by <var>fromtitle</var>, <var>fromid</var> or
	 * <var>fromrev</var>. This parameter specifies the slots that are to be modified. Use
	 * <var>fromtext-&#x7B;slot}</var>, <var>fromcontentmodel-&#x7B;slot}</var>, and
	 * <var>fromcontentformat-&#x7B;slot}</var> to specify content for each slot.
	 */
	public @Nullable List<CompareFromslots> getFromslots() {
		return this.fromslots;
	}

	/** First title to compare. */
	public Compare fromtitle(String fromtitle) {
		this.fromtitle = fromtitle;
		return this;
	}

	/** First title to compare. */
	public @Nullable String getFromtitle() {
		return this.fromtitle;
	}

	/** Which pieces of information to get. */
	public Compare prop(CompareProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to get. */
	public Compare prop(CompareProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Which pieces of information to get. */
	public @Nullable List<CompareProp> getProp() {
		return this.prop;
	}

	/** Return individual diffs for these slots, rather than one combined diff for all slots. */
	public Compare slots(CompareSlots slots) {
		this.slots = List.of(slots);
		return this;
	}

	/** Return individual diffs for these slots, rather than one combined diff for all slots. */
	public Compare slots(CompareSlots... slots) {
		this.slots = List.of(slots);
		return this;
	}

	/** Return individual diffs for these slots, rather than one combined diff for all slots. */
	public @Nullable List<CompareSlots> getSlots() {
		return this.slots;
	}

	/** Second page ID to compare. */
	public Compare toid(Long toid) {
		this.toid = toid;
		return this;
	}

	/** Second page ID to compare. */
	public @Nullable Long getToid() {
		return this.toid;
	}

	/** Do a pre-save transform on <var>totext</var>. */
	public Compare topst(Boolean topst) {
		this.topst = topst;
		return this;
	}

	/** Do a pre-save transform on <var>totext</var>. */
	public @Nullable Boolean getTopst() {
		return this.topst;
	}

	/**
	 * Use a revision relative to the revision determined from <var>fromtitle</var>,
	 * <var>fromid</var> or <var>fromrev</var>. All of the other 'to' options will be ignored.
	 */
	public Compare torelative(CompareTorelative torelative) {
		this.torelative = torelative;
		return this;
	}

	/**
	 * Use a revision relative to the revision determined from <var>fromtitle</var>,
	 * <var>fromid</var> or <var>fromrev</var>. All of the other 'to' options will be ignored.
	 */
	public @Nullable CompareTorelative getTorelative() {
		return this.torelative;
	}

	/** Second revision to compare. */
	public Compare torev(Long torev) {
		this.torev = torev;
		return this;
	}

	/** Second revision to compare. */
	public @Nullable Long getTorev() {
		return this.torev;
	}

	/**
	 * Override content of the revision specified by <var>totitle</var>, <var>toid</var> or
	 * <var>torev</var>. This parameter specifies the slots that are to be modified. Use
	 * <var>totext-&#x7B;slot}</var>, <var>tocontentmodel-&#x7B;slot}</var>, and
	 * <var>tocontentformat-&#x7B;slot}</var> to specify content for each slot.
	 */
	public Compare toslots(CompareToslots toslots) {
		this.toslots = List.of(toslots);
		return this;
	}

	/**
	 * Override content of the revision specified by <var>totitle</var>, <var>toid</var> or
	 * <var>torev</var>. This parameter specifies the slots that are to be modified. Use
	 * <var>totext-&#x7B;slot}</var>, <var>tocontentmodel-&#x7B;slot}</var>, and
	 * <var>tocontentformat-&#x7B;slot}</var> to specify content for each slot.
	 */
	public Compare toslots(CompareToslots... toslots) {
		this.toslots = List.of(toslots);
		return this;
	}

	/**
	 * Override content of the revision specified by <var>totitle</var>, <var>toid</var> or
	 * <var>torev</var>. This parameter specifies the slots that are to be modified. Use
	 * <var>totext-&#x7B;slot}</var>, <var>tocontentmodel-&#x7B;slot}</var>, and
	 * <var>tocontentformat-&#x7B;slot}</var> to specify content for each slot.
	 */
	public @Nullable List<CompareToslots> getToslots() {
		return this.toslots;
	}

	/** Second title to compare. */
	public Compare totitle(String totitle) {
		this.totitle = totitle;
		return this;
	}

	/** Second title to compare. */
	public @Nullable String getTotitle() {
		return this.totitle;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Compare(");
		{
			var __value_difftype = difftype;
			if (__value_difftype != null) {
				sb.append("difftype").append("=").append(__value_difftype.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				sb.append("fromid").append("=").append(__value_fromid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_frompst = frompst;
			if (__value_frompst != null) {
				sb.append("frompst").append("=").append(__value_frompst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_fromrev = fromrev;
			if (__value_fromrev != null) {
				sb.append("fromrev").append("=").append(__value_fromrev.toString());
				sb.append(", ");
			}
		}
		{
			var __value_fromslots = fromslots;
			if (__value_fromslots != null) {
				sb.append("fromslots")
						.append("=")
						.append(
								__value_fromslots.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_fromtitle = fromtitle;
			if (__value_fromtitle != null) {
				sb.append("fromtitle").append("=").append(__value_fromtitle);
				sb.append(", ");
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("prop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				sb.append("slots")
						.append("=")
						.append(
								__value_slots.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_toid = toid;
			if (__value_toid != null) {
				sb.append("toid").append("=").append(__value_toid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_topst = topst;
			if (__value_topst != null) {
				sb.append("topst").append("=").append(__value_topst.toString());
				sb.append(", ");
			}
		}
		{
			var __value_torelative = torelative;
			if (__value_torelative != null) {
				sb.append("torelative").append("=").append(__value_torelative.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_torev = torev;
			if (__value_torev != null) {
				sb.append("torev").append("=").append(__value_torev.toString());
				sb.append(", ");
			}
		}
		{
			var __value_toslots = toslots;
			if (__value_toslots != null) {
				sb.append("toslots")
						.append("=")
						.append(
								__value_toslots.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_totitle = totitle;
			if (__value_totitle != null) {
				sb.append("totitle").append("=").append(__value_totitle);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_difftype = difftype;
			if (__value_difftype != null) {
				ctx.addParameter("difftype", __value_difftype.getJsonValue());
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				ctx.addParameter("fromid", __value_fromid.toString());
			}
		}
		{
			var __value_frompst = frompst;
			if (__value_frompst != null) {
				ctx.addParameter("frompst", __value_frompst.toString());
			}
		}
		{
			var __value_fromrev = fromrev;
			if (__value_fromrev != null) {
				ctx.addParameter("fromrev", __value_fromrev.toString());
			}
		}
		{
			var __value_fromslots = fromslots;
			if (__value_fromslots != null) {
				__value_fromslots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("fromslots", __supported);
				});
				ctx.addParameter(
						"fromslots",
						__value_fromslots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_fromtitle = fromtitle;
			if (__value_fromtitle != null) {
				ctx.addParameter("fromtitle", __value_fromtitle);
			}
		}
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"prop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_slots = slots;
			if (__value_slots != null) {
				__value_slots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("slots", __supported);
				});
				ctx.addParameter(
						"slots",
						__value_slots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_toid = toid;
			if (__value_toid != null) {
				ctx.addParameter("toid", __value_toid.toString());
			}
		}
		{
			var __value_topst = topst;
			if (__value_topst != null) {
				ctx.addParameter("topst", __value_topst.toString());
			}
		}
		{
			var __value_torelative = torelative;
			if (__value_torelative != null) {
				ctx.addParameter("torelative", __value_torelative.getJsonValue());
			}
		}
		{
			var __value_torev = torev;
			if (__value_torev != null) {
				ctx.addParameter("torev", __value_torev.toString());
			}
		}
		{
			var __value_toslots = toslots;
			if (__value_toslots != null) {
				__value_toslots.forEach(v -> {
					var __supported = v.getSupportedSites();
					if (__supported != Site.SET_ALL) ctx.checkSupported("toslots", __supported);
				});
				ctx.addParameter(
						"toslots",
						__value_toslots.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_totitle = totitle;
			if (__value_totitle != null) {
				ctx.addParameter("totitle", __value_totitle);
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
			c.accept(Compare.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Compare.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

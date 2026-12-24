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

/** Delete the draft section translation and its parallel corpora from database. */
public class Sxdelete implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param sectionid The id of the section of the draft section translation.
	 * @param sectiontranslationid The section translation id associated with the draft section
	 *	 translation.
	 * @param translationid The translation id associated with the draft section translation.
	 */
	public static Sxdelete create(
			@NonNull String sectionid,
			@NonNull Long sectiontranslationid,
			@NonNull Long translationid) {
		return new Sxdelete(sectionid, sectiontranslationid, translationid);
	}

	private Sxdelete(
			@NonNull String sectionid,
			@NonNull Long sectiontranslationid,
			@NonNull Long translationid) {
		this.sectionid = sectionid;
		this.sectiontranslationid = sectiontranslationid;
		this.translationid = translationid;
	}

	private String sectionid;
	private Long sectiontranslationid;
	private @Nullable String token;
	private Long translationid;

	/** The id of the section of the draft section translation. */
	public String getSectionid() {
		return this.sectionid;
	}

	/** The section translation id associated with the draft section translation. */
	public Long getSectiontranslationid() {
		return this.sectiontranslationid;
	}

	public Sxdelete token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** The translation id associated with the draft section translation. */
	public Long getTranslationid() {
		return this.translationid;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.EN, Site.DE, Site.FR);
	}

	public String toString() {
		var sb = new StringBuilder().append("Sxdelete(");
		{
			var __value_sectionid = sectionid;
			if (__value_sectionid != null) {
				sb.append("sectionid").append("=").append(__value_sectionid);
				sb.append(", ");
			}
		}
		{
			var __value_sectiontranslationid = sectiontranslationid;
			if (__value_sectiontranslationid != null) {
				sb.append("sectiontranslationid")
						.append("=")
						.append(__value_sectiontranslationid.toString());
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
			var __value_translationid = translationid;
			if (__value_translationid != null) {
				sb.append("translationid").append("=").append(__value_translationid.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_sectionid = sectionid;
			if (__value_sectionid != null) {
				ctx.addParameter("sectionid", __value_sectionid);
			}
		}
		{
			var __value_sectiontranslationid = sectiontranslationid;
			if (__value_sectiontranslationid != null) {
				ctx.addParameter("sectiontranslationid", __value_sectiontranslationid.toString());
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
			var __value_translationid = translationid;
			if (__value_translationid != null) {
				ctx.addParameter("translationid", __value_translationid.toString());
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
			c.accept(Sxdelete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Sxdelete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

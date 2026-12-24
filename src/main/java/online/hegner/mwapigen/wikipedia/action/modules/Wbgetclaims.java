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
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetclaimsProps;
import online.hegner.mwapigen.wikipedia.action.parameters.WbgetclaimsRank;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Gets Wikibase claims. */
public class Wbgetclaims implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Wbgetclaims create() {
		return new Wbgetclaims();
	}

	private Wbgetclaims() {}

	private @Nullable String claim;
	private @Nullable String entity;
	private @Nullable String property;
	private @Nullable List<WbgetclaimsProps> props;
	private @Nullable WbgetclaimsRank rank;

	/**
	 * A GUID identifying the claim. Required unless entity is provided. The GUID is the globally
	 * unique identifier for a claim, e.g. "<var>q42$D8404CDA-25E4-4334-AF13-A3290BCD9C0F</var>".
	 */
	public Wbgetclaims claim(String claim) {
		this.claim = claim;
		return this;
	}

	/**
	 * A GUID identifying the claim. Required unless entity is provided. The GUID is the globally
	 * unique identifier for a claim, e.g. "<var>q42$D8404CDA-25E4-4334-AF13-A3290BCD9C0F</var>".
	 */
	public @Nullable String getClaim() {
		return this.claim;
	}

	/** ID of the entity from which to obtain claims. Required unless claim GUID is provided. */
	public Wbgetclaims entity(String entity) {
		this.entity = entity;
		return this;
	}

	/** ID of the entity from which to obtain claims. Required unless claim GUID is provided. */
	public @Nullable String getEntity() {
		return this.entity;
	}

	/** Optional filter to only return claims with a main snak that has the specified property. */
	public Wbgetclaims property(String property) {
		this.property = property;
		return this;
	}

	/** Optional filter to only return claims with a main snak that has the specified property. */
	public @Nullable String getProperty() {
		return this.property;
	}

	/**
	 * Some parts of the claim are returned optionally. This parameter controls which ones are
	 * returned.
	 */
	public Wbgetclaims props(WbgetclaimsProps props) {
		this.props = List.of(props);
		return this;
	}

	/**
	 * Some parts of the claim are returned optionally. This parameter controls which ones are
	 * returned.
	 */
	public Wbgetclaims props(WbgetclaimsProps... props) {
		this.props = List.of(props);
		return this;
	}

	/**
	 * Some parts of the claim are returned optionally. This parameter controls which ones are
	 * returned.
	 */
	public @Nullable List<WbgetclaimsProps> getProps() {
		return this.props;
	}

	/** Optional filter to return only the claims that have the specified rank */
	public Wbgetclaims rank(WbgetclaimsRank rank) {
		this.rank = rank;
		return this;
	}

	/** Optional filter to return only the claims that have the specified rank */
	public @Nullable WbgetclaimsRank getRank() {
		return this.rank;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA);
	}

	public String toString() {
		var sb = new StringBuilder().append("Wbgetclaims(");
		{
			var __value_claim = claim;
			if (__value_claim != null) {
				sb.append("claim").append("=").append(__value_claim);
				sb.append(", ");
			}
		}
		{
			var __value_entity = entity;
			if (__value_entity != null) {
				sb.append("entity").append("=").append(__value_entity);
				sb.append(", ");
			}
		}
		{
			var __value_property = property;
			if (__value_property != null) {
				sb.append("property").append("=").append(__value_property);
				sb.append(", ");
			}
		}
		{
			var __value_props = props;
			if (__value_props != null) {
				sb.append("props")
						.append("=")
						.append(
								__value_props.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_rank = rank;
			if (__value_rank != null) {
				sb.append("rank").append("=").append(__value_rank.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_claim = claim;
			if (__value_claim != null) {
				ctx.addParameter("claim", __value_claim);
			}
		}
		{
			var __value_entity = entity;
			if (__value_entity != null) {
				ctx.addParameter("entity", __value_entity);
			}
		}
		{
			var __value_property = property;
			if (__value_property != null) {
				ctx.addParameter("property", __value_property);
			}
		}
		{
			var __value_props = props;
			if (__value_props != null) {
				ctx.addParameter(
						"props",
						__value_props.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_rank = rank;
			if (__value_rank != null) {
				ctx.addParameter("rank", __value_rank.getJsonValue());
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
			c.accept(Wbgetclaims.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Wbgetclaims.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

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
import online.hegner.mwapigen.wikipedia.action.parameters.TranslationstatsCount;
import online.hegner.mwapigen.wikipedia.action.parameters.TranslationstatsScale;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/** Fetch translation statistics */
public class Translationstats implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param count Type of statistics being requested
	 * @param days Number of days to fetch statistics for
	 */
	public static Translationstats create(
			@NonNull TranslationstatsCount count, @NonNull Long days) {
		return new Translationstats(count, days);
	}

	private Translationstats(@NonNull TranslationstatsCount count, @NonNull Long days) {
		this.count = count;
		this.days = days;
	}

	private TranslationstatsCount count;
	private Long days;
	private @Nullable List<String> group;
	private @Nullable List<String> language;
	private @Nullable TranslationstatsScale scale;
	private @Nullable Instant start;

	/** Type of statistics being requested */
	public TranslationstatsCount getCount() {
		return this.count;
	}

	/** Number of days to fetch statistics for */
	public Long getDays() {
		return this.days;
	}

	/**
	 * List of groups to fetch statistics for. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public Translationstats group(String group) {
		this.group = List.of(group);
		return this;
	}

	/**
	 * List of groups to fetch statistics for. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public Translationstats group(String... group) {
		this.group = List.of(group);
		return this;
	}

	/**
	 * List of groups to fetch statistics for. See
	 * <kbd>[[Special:ApiHelp/query+messagegroups|action=query&meta=messagegroups]]</kbd>.
	 */
	public @Nullable List<String> getGroup() {
		return this.group;
	}

	/** List of languages to fetch statistics for. */
	public Translationstats language(String language) {
		this.language = List.of(language);
		return this;
	}

	/** List of languages to fetch statistics for. */
	public Translationstats language(String... language) {
		this.language = List.of(language);
		return this;
	}

	/** List of languages to fetch statistics for. */
	public @Nullable List<String> getLanguage() {
		return this.language;
	}

	/** Scale of the translation statistics */
	public Translationstats scale(TranslationstatsScale scale) {
		this.scale = scale;
		return this;
	}

	/** Scale of the translation statistics */
	public @Nullable TranslationstatsScale getScale() {
		return this.scale;
	}

	/**
	 * Starting date from which to fetch translation statistics. Defaults to current date minus the
	 * number of <var>days</var>.
	 */
	public Translationstats start(Instant start) {
		this.start = start;
		return this;
	}

	/**
	 * Starting date from which to fetch translation statistics. Defaults to current date minus the
	 * number of <var>days</var>.
	 */
	public @Nullable Instant getStart() {
		return this.start;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return java.util.EnumSet.of(Site.COMMONS, Site.WIKIDATA, Site.META, Site.MWORG);
	}

	public String toString() {
		var sb = new StringBuilder().append("Translationstats(");
		{
			var __value_count = count;
			if (__value_count != null) {
				sb.append("count").append("=").append(__value_count.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_days = days;
			if (__value_days != null) {
				sb.append("days").append("=").append(__value_days.toString());
				sb.append(", ");
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				sb.append("group")
						.append("=")
						.append(
								__value_group.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				sb.append("language")
						.append("=")
						.append(
								__value_language.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_scale = scale;
			if (__value_scale != null) {
				sb.append("scale").append("=").append(__value_scale.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				sb.append("start")
						.append("=")
						.append(
								__value_start
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_count = count;
			if (__value_count != null) {
				ctx.addParameter("count", __value_count.getJsonValue());
			}
		}
		{
			var __value_days = days;
			if (__value_days != null) {
				ctx.addParameter("days", __value_days.toString());
			}
		}
		{
			var __value_group = group;
			if (__value_group != null) {
				ctx.addParameter(
						"group",
						__value_group.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_language = language;
			if (__value_language != null) {
				ctx.addParameter(
						"language",
						__value_language.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_scale = scale;
			if (__value_scale != null) {
				ctx.addParameter("scale", __value_scale.getJsonValue());
			}
		}
		{
			var __value_start = start;
			if (__value_start != null) {
				ctx.addParameter(
						"start",
						__value_start
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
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
			c.accept(Translationstats.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Translationstats.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}

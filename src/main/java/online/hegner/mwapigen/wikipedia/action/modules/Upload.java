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
import online.hegner.mwapigen.wikipedia.common.ContainsPageRef;
import online.hegner.mwapigen.wikipedia.action.parameters.QueryTokensType;
import online.hegner.mwapigen.wikipedia.common.NS;
import online.hegner.mwapigen.wikipedia.common.UserGroup;
import online.hegner.mwapigen.wikipedia.action.responses.UploadResponse;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.ResponseAction;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.wikipedia.action.parameters.UploadWatchlist;
import online.hegner.mwapigen.wikipedia.action.parameters.MainAction.MainActionModule;

/**
 * Upload a file, or get the status of pending uploads.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Upload">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Upload</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiUpload.php">includes/Api/ApiUpload.php</a>
 */
public class Upload
		implements Module, TokenModule, MainActionModule, ResponseAction<UploadResponse> {
	public static Upload create() {
		return new Upload();
	}

	private Upload() {}

	private @Nullable Boolean async;
	private @Nullable Boolean autotext;
	private @Nullable String captchaid;
	private @Nullable String captchaword;
	private @Nullable Boolean checkstatus;
	private byte @Nullable [] chunk;
	private @Nullable String comment;
	private byte @Nullable [] file;
	private @Nullable String filekey;
	private @Nullable String filename;
	private @Nullable Long filesize;
	private @Nullable Boolean ignorewarnings;
	private @Nullable String license;
	private @Nullable Long offset;
	private @Nullable Boolean stash;
	private @Nullable List<String> tags;
	private @Nullable String text;
	private @Nullable String token;
	private @Nullable Boolean uploadwizardpublish;
	private @Nullable String url;
	private @Nullable UploadWatchlist watchlist;
	private @Nullable Instant watchlistexpiry;
	private @Nullable String wgConfirmEditForceShowCaptcha;

	/** Make potentially large file operations asynchronous when possible. */
	public Upload async(Boolean async) {
		this.async = async;
		return this;
	}

	/** Make potentially large file operations asynchronous when possible. */
	public @Nullable Boolean getAsync() {
		return this.async;
	}

	/**
	 * Generate the file description page wikitext server-side from <var>comment</var>,
	 * <var>license</var>, <var>copystatus</var> and <var>source</var>, overriding the
	 * <var>text</var> parameter. Extensions may alter the generated text via the
	 * UploadForm:getInitialPageText hook. <var>autotext</var> exists to allow
	 * <kbd>action=upload</kbd> to match the behavior of [[Special:Upload]] and the importImages
	 * maintenance script.
	 */
	public Upload autotext(Boolean autotext) {
		this.autotext = autotext;
		return this;
	}

	/**
	 * Generate the file description page wikitext server-side from <var>comment</var>,
	 * <var>license</var>, <var>copystatus</var> and <var>source</var>, overriding the
	 * <var>text</var> parameter. Extensions may alter the generated text via the
	 * UploadForm:getInitialPageText hook. <var>autotext</var> exists to allow
	 * <kbd>action=upload</kbd> to match the behavior of [[Special:Upload]] and the importImages
	 * maintenance script.
	 */
	public @Nullable Boolean getAutotext() {
		return this.autotext;
	}

	public Upload captchaid(String captchaid) {
		this.captchaid = captchaid;
		return this;
	}

	public @Nullable String getCaptchaid() {
		return this.captchaid;
	}

	public Upload captchaword(String captchaword) {
		this.captchaword = captchaword;
		return this;
	}

	public @Nullable String getCaptchaword() {
		return this.captchaword;
	}

	/** Only fetch the upload status for the given file key. */
	public Upload checkstatus(Boolean checkstatus) {
		this.checkstatus = checkstatus;
		return this;
	}

	/** Only fetch the upload status for the given file key. */
	public @Nullable Boolean getCheckstatus() {
		return this.checkstatus;
	}

	/** Chunk contents. */
	public Upload chunk(byte[] chunk) {
		this.chunk = chunk;
		return this;
	}

	/** Chunk contents. */
	public byte @Nullable [] getChunk() {
		return this.chunk;
	}

	/**
	 * Upload comment. Also used as the initial page text for new files if <var>text</var> is not
	 * set.
	 */
	public Upload comment(String comment) {
		this.comment = comment;
		return this;
	}

	/**
	 * Upload comment. Also used as the initial page text for new files if <var>text</var> is not
	 * set.
	 */
	public @Nullable String getComment() {
		return this.comment;
	}

	/**
	 * File contents and other details. You must supply either this or <var>filekey</var> or
	 * <var>url</var>.
	 */
	public Upload file(byte[] file) {
		this.file = file;
		return this;
	}

	/**
	 * File contents and other details. You must supply either this or <var>filekey</var> or
	 * <var>url</var>.
	 */
	public byte @Nullable [] getFile() {
		return this.file;
	}

	/**
	 * Key that identifies a previous upload that was stashed temporarily. You must supply either
	 * this or <var>file</var> or <var>url</var>.
	 */
	public Upload filekey(String filekey) {
		this.filekey = filekey;
		return this;
	}

	/**
	 * Key that identifies a previous upload that was stashed temporarily. You must supply either
	 * this or <var>file</var> or <var>url</var>.
	 */
	public @Nullable String getFilekey() {
		return this.filekey;
	}

	/**
	 * Target filename. If not set, and <var>file</var> is used, then the filename from that will be
	 * used.
	 */
	public Upload filename(String filename) {
		this.filename = filename;
		return this;
	}

	/**
	 * Target filename. If not set, and <var>file</var> is used, then the filename from that will be
	 * used.
	 */
	public @Nullable String getFilename() {
		return this.filename;
	}

	/** Filesize of entire upload. */
	public Upload filesize(Long filesize) {
		this.filesize = filesize;
		return this;
	}

	/** Filesize of entire upload. */
	public @Nullable Long getFilesize() {
		return this.filesize;
	}

	/** Ignore any warnings. */
	public Upload ignorewarnings(Boolean ignorewarnings) {
		this.ignorewarnings = ignorewarnings;
		return this;
	}

	/** Ignore any warnings. */
	public @Nullable Boolean getIgnorewarnings() {
		return this.ignorewarnings;
	}

	/**
	 * License selected for the upload. This is a template name. Only used together with
	 * <var>autotext</var> to generate the file description page wikitext.
	 */
	public Upload license(String license) {
		this.license = license;
		return this;
	}

	/**
	 * License selected for the upload. This is a template name. Only used together with
	 * <var>autotext</var> to generate the file description page wikitext.
	 */
	public @Nullable String getLicense() {
		return this.license;
	}

	/** Offset of chunk in bytes. */
	public Upload offset(Long offset) {
		this.offset = offset;
		return this;
	}

	/** Offset of chunk in bytes. */
	public @Nullable Long getOffset() {
		return this.offset;
	}

	/**
	 * If set, the server will stash the file temporarily instead of adding it to the repository.
	 */
	public Upload stash(Boolean stash) {
		this.stash = stash;
		return this;
	}

	/**
	 * If set, the server will stash the file temporarily instead of adding it to the repository.
	 */
	public @Nullable Boolean getStash() {
		return this.stash;
	}

	/** Change tags to apply to the upload log entry and file page revision. */
	public Upload tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the upload log entry and file page revision. */
	public Upload tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the upload log entry and file page revision. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	/** Initial page text for new files. */
	public Upload text(String text) {
		this.text = text;
		return this;
	}

	/** Initial page text for new files. */
	public @Nullable String getText() {
		return this.text;
	}

	public Upload token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/**
	 * Internal parameter set by the [[Special:UploadWizard|UploadWizard]] to mark a publish as
	 * originating from it.
	 */
	public Upload uploadwizardpublish(Boolean uploadwizardpublish) {
		this.uploadwizardpublish = uploadwizardpublish;
		return this;
	}

	/**
	 * Internal parameter set by the [[Special:UploadWizard|UploadWizard]] to mark a publish as
	 * originating from it.
	 */
	public @Nullable Boolean getUploadwizardpublish() {
		return this.uploadwizardpublish;
	}

	/**
	 * URL to fetch the file from. You must supply either this or <var>file</var> or
	 * <var>filekey</var>.
	 */
	public Upload url(String url) {
		this.url = url;
		return this;
	}

	/**
	 * URL to fetch the file from. You must supply either this or <var>file</var> or
	 * <var>filekey</var>.
	 */
	public @Nullable String getUrl() {
		return this.url;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Upload watchlist(UploadWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public @Nullable UploadWatchlist getWatchlist() {
		return this.watchlist;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public Upload watchlistexpiry(Instant watchlistexpiry) {
		this.watchlistexpiry = watchlistexpiry;
		return this;
	}

	/**
	 * Watchlist expiry timestamp. Omit this parameter entirely to leave the current expiry
	 * unchanged.
	 */
	public @Nullable Instant getWatchlistexpiry() {
		return this.watchlistexpiry;
	}

	public Upload wgConfirmEditForceShowCaptcha(String wgConfirmEditForceShowCaptcha) {
		this.wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
		return this;
	}

	public @Nullable String getWgConfirmEditForceShowCaptcha() {
		return this.wgConfirmEditForceShowCaptcha;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<UploadResponse> responseType() {
		return UploadResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Upload(");
		{
			var __value_async = async;
			if (__value_async != null) {
				sb.append("async").append("=").append(__value_async.toString());
				sb.append(", ");
			}
		}
		{
			var __value_autotext = autotext;
			if (__value_autotext != null) {
				sb.append("autotext").append("=").append(__value_autotext.toString());
				sb.append(", ");
			}
		}
		{
			var __value_captchaid = captchaid;
			if (__value_captchaid != null) {
				sb.append("captchaid").append("=").append(__value_captchaid);
				sb.append(", ");
			}
		}
		{
			var __value_captchaword = captchaword;
			if (__value_captchaword != null) {
				sb.append("captchaword").append("=").append(__value_captchaword);
				sb.append(", ");
			}
		}
		{
			var __value_checkstatus = checkstatus;
			if (__value_checkstatus != null) {
				sb.append("checkstatus").append("=").append(__value_checkstatus.toString());
				sb.append(", ");
			}
		}
		{
			var __value_chunk = chunk;
			if (__value_chunk != null) {
				sb.append("chunk").append("=<").append(__value_chunk.length).append(" bytes>");
				sb.append(", ");
			}
		}
		{
			var __value_comment = comment;
			if (__value_comment != null) {
				sb.append("comment").append("=").append(__value_comment);
				sb.append(", ");
			}
		}
		{
			var __value_file = file;
			if (__value_file != null) {
				sb.append("file").append("=<").append(__value_file.length).append(" bytes>");
				sb.append(", ");
			}
		}
		{
			var __value_filekey = filekey;
			if (__value_filekey != null) {
				sb.append("filekey").append("=").append(__value_filekey);
				sb.append(", ");
			}
		}
		{
			var __value_filename = filename;
			if (__value_filename != null) {
				sb.append("filename").append("=").append(__value_filename);
				sb.append(", ");
			}
		}
		{
			var __value_filesize = filesize;
			if (__value_filesize != null) {
				sb.append("filesize").append("=").append(__value_filesize.toString());
				sb.append(", ");
			}
		}
		{
			var __value_ignorewarnings = ignorewarnings;
			if (__value_ignorewarnings != null) {
				sb.append("ignorewarnings").append("=").append(__value_ignorewarnings.toString());
				sb.append(", ");
			}
		}
		{
			var __value_license = license;
			if (__value_license != null) {
				sb.append("license").append("=").append(__value_license);
				sb.append(", ");
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				sb.append("offset").append("=").append(__value_offset.toString());
				sb.append(", ");
			}
		}
		{
			var __value_stash = stash;
			if (__value_stash != null) {
				sb.append("stash").append("=").append(__value_stash.toString());
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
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
			var __value_uploadwizardpublish = uploadwizardpublish;
			if (__value_uploadwizardpublish != null) {
				sb.append("uploadwizardpublish")
						.append("=")
						.append(__value_uploadwizardpublish.toString());
				sb.append(", ");
			}
		}
		{
			var __value_url = url;
			if (__value_url != null) {
				sb.append("url").append("=").append(__value_url);
				sb.append(", ");
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				sb.append("watchlist").append("=").append(__value_watchlist.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_watchlistexpiry = watchlistexpiry;
			if (__value_watchlistexpiry != null) {
				sb.append("watchlistexpiry")
						.append("=")
						.append(
								__value_watchlistexpiry
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
			if (__value_wgConfirmEditForceShowCaptcha != null) {
				sb.append("wgConfirmEditForceShowCaptcha")
						.append("=")
						.append(__value_wgConfirmEditForceShowCaptcha);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_async = async;
			if (__value_async != null) {
				ctx.addParameter("async", __value_async.toString());
			}
		}
		{
			var __value_autotext = autotext;
			if (__value_autotext != null) {
				ctx.addParameter("autotext", __value_autotext.toString());
			}
		}
		{
			var __value_captchaid = captchaid;
			if (__value_captchaid != null) {
				ctx.checkSupported("captchaid", Site.COMMONS);
				ctx.addParameter("captchaid", __value_captchaid);
			}
		}
		{
			var __value_captchaword = captchaword;
			if (__value_captchaword != null) {
				ctx.checkSupported("captchaword", Site.COMMONS);
				ctx.addParameter("captchaword", __value_captchaword);
			}
		}
		{
			var __value_checkstatus = checkstatus;
			if (__value_checkstatus != null) {
				ctx.addParameter("checkstatus", __value_checkstatus.toString());
			}
		}
		{
			var __value_chunk = chunk;
			if (__value_chunk != null) {
				ctx.addFileParameter("chunk", __value_chunk, "chunk");
			}
		}
		{
			var __value_comment = comment;
			if (__value_comment != null) {
				ctx.addParameter("comment", __value_comment);
			}
		}
		{
			var __value_file = file;
			if (__value_file != null) {
				ctx.addFileParameter("file", __value_file, "file");
			}
		}
		{
			var __value_filekey = filekey;
			if (__value_filekey != null) {
				ctx.addParameter("filekey", __value_filekey);
			}
		}
		{
			var __value_filename = filename;
			if (__value_filename != null) {
				ctx.addParameter("filename", __value_filename);
			}
		}
		{
			var __value_filesize = filesize;
			if (__value_filesize != null) {
				ctx.addParameter("filesize", __value_filesize.toString());
			}
		}
		{
			var __value_ignorewarnings = ignorewarnings;
			if (__value_ignorewarnings != null) {
				ctx.addParameter("ignorewarnings", __value_ignorewarnings.toString());
			}
		}
		{
			var __value_license = license;
			if (__value_license != null) {
				ctx.addParameter("license", __value_license);
			}
		}
		{
			var __value_offset = offset;
			if (__value_offset != null) {
				ctx.addParameter("offset", __value_offset.toString());
			}
		}
		{
			var __value_stash = stash;
			if (__value_stash != null) {
				ctx.addParameter("stash", __value_stash.toString());
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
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
			var __value_uploadwizardpublish = uploadwizardpublish;
			if (__value_uploadwizardpublish != null) {
				ctx.checkSupported("uploadwizardpublish", Site.COMMONS);
				ctx.addParameter("uploadwizardpublish", __value_uploadwizardpublish.toString());
			}
		}
		{
			var __value_url = url;
			if (__value_url != null) {
				ctx.addParameter("url", __value_url);
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				ctx.addParameter("watchlist", __value_watchlist.getJsonValue());
			}
		}
		{
			var __value_watchlistexpiry = watchlistexpiry;
			if (__value_watchlistexpiry != null) {
				ctx.addParameter(
						"watchlistexpiry",
						__value_watchlistexpiry
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_wgConfirmEditForceShowCaptcha = wgConfirmEditForceShowCaptcha;
			if (__value_wgConfirmEditForceShowCaptcha != null) {
				ctx.checkSupported("wgConfirmEditForceShowCaptcha", Site.COMMONS);
				ctx.addParameter(
						"wgConfirmEditForceShowCaptcha", __value_wgConfirmEditForceShowCaptcha);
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
		public void forEachModule(Consumer<Module> c) {
			c.accept(Upload.this);
		}

		@Override
		public <T> T mapReduce(Function<Module, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Upload.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}

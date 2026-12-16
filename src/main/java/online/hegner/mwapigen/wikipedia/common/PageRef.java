package online.hegner.mwapigen.wikipedia.common;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import online.hegner.mwapigen.wikipedia.Site;
import lombok.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * A reference to a wiki page. MediaWiki sometimes returns only a page id,
 * sometimes only a title, and sometimes both, so both fields are optional.
 * The reference holds only a site-bound {@link PageIdResolver}; the
 * resolver provides the site for identity and the caches used to look a
 * missing title or id up on demand.
 *
 * <p>Identity ({@link #equals}, {@link #hashCode}, {@link #compareTo}) is based
 * only on the site and the page id. Lazy id/title resolution is thread-safe.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PageRef implements ContainsPageRef, Comparable<PageRef> {

	private final @NonNull PageIdResolver client;
	private final Object resolveLock = new Object();
	private volatile @Nullable PageTitle title;
	private volatile @Nullable Integer id;
	private volatile boolean titleLookupDone;

	private PageRef(@NonNull PageIdResolver client,
			@Nullable Integer id, @Nullable PageTitle title) {
		this.client = client;
		this.id = id;
		this.title = title;
		this.titleLookupDone = title != null;
	}

	/**
	 * Deserializes a page reference. Returns null when neither a positive id nor
	 * a proper title is present in the JSON.
	 */
	@JsonCreator
	private static @Nullable PageRef fromJson(
			@JacksonInject @NonNull PageIdResolver client,
			@JsonProperty("pageid") @Nullable Integer pageid,
			@JsonProperty("title") @Nullable String title) {
		return create(client, pageid, title == null ? null : PageTitle.of(title));
	}

	public static PageRef of(@NonNull PageIdResolver client,
			int pageid, @NonNull String title) {
		return requireRef(create(client, pageid, PageTitle.of(title)), "Invalid page id or title");
	}

	public static PageRef of(@NonNull PageIdResolver client,
			int pageid, @NonNull PageTitle title) {
		return requireRef(create(client, pageid, title), "Invalid page id or title");
	}

	public static PageRef of(@NonNull PageIdResolver client,
			@NonNull String title) {
		return requireRef(create(client, null, PageTitle.of(title)), "Invalid page title: "+title);
	}

	public static PageRef of(@NonNull PageIdResolver client, int pageid) {
		return requireRef(create(client, pageid, null), "Invalid page id: "+pageid);
	}

	public static PageRef of(@NonNull PageIdResolver client,
			@NonNull PageTitle title) {
		return requireRef(create(client, null, title), "Invalid page title: "+title);
	}

	public static PageRef of(@NonNull PageIdResolver client,
			@NonNull NS ns, @NonNull String name) {
		return requireRef(create(client, null, PageTitle.of(ns, name)), "Invalid page title: "+name);
	}

	private static PageRef requireRef(@Nullable PageRef ref, String message) {
		if(ref == null)
			throw new IllegalArgumentException(message);
		return ref;
	}

	static @Nullable PageRef create(@NonNull PageIdResolver client,
			@Nullable Integer pageid, @Nullable PageTitle title) {
		var cleanTitle = title;
		if(cleanTitle != null && (cleanTitle.getName() == null || cleanTitle.getName().isBlank()))
			cleanTitle = null;
		Integer cleanId = pageid != null && pageid > 0 ? pageid : null;
		if(cleanId == null && cleanTitle == null)
			return null;
		if(cleanId != null && cleanTitle != null)
			client.cache(cleanTitle, cleanId);
		return new PageRef(client, cleanId, cleanTitle);
	}

	/** true when this reference already carries a page id (no fetch is done) */
	public boolean hasId() {
		return id != null;
	}

	public boolean hasTitle() {
		return title != null;
	}

	/**
	 * The page id, resolving it from the title when necessary. The lookup is
	 * performed through the site-bound resolver, which caches both directions.
	 */
	@JsonIgnore
	public int getId() {
		var known = id;
		if(known != null)
			return known;
		synchronized(resolveLock) {
			known = id;
			if(known != null)
				return known;
			var resolved = client.resolvePageId(title);
			if(resolved == null || resolved <= 0)
				throw new IllegalStateException("Could not resolve page id for "+title+" on "+getSite());
			id = resolved;
			return resolved;
		}
	}

	/** the known id, or null when only a title is present (does not fetch) */
	@JsonProperty("pageid")
	public @Nullable Integer getPageid() {
		return id;
	}

	/**
	 * The title, resolving it from the id when necessary. The lookup is
	 * performed through the site-bound resolver, which caches both directions.
	 * Returns null when the page does not exist (or its title cannot be
	 * resolved).
	 */
	@JsonIgnore
	public @Nullable PageTitle getTitle() {
		var known = title;
		if(known != null)
			return known;
		if(titleLookupDone)
			return null;
		synchronized(resolveLock) {
			known = title;
			if(known != null)
				return known;
			if(titleLookupDone)
				return null;
			if(id == null) {
				titleLookupDone = true;
				return null;
			}
			known = client.resolveTitle(id);
			title = known;
			titleLookupDone = true;
			return known;
		}
	}

	/** the title known from the response, without triggering a lookup */
	@JsonProperty("title")
	public @Nullable PageTitle getKnownTitle() {
		return title;
	}

	@JsonIgnore
	public Site getSite() {
		return client.getSite();
	}

	@Override
	public PageRef toPageRef() {
		return this;
	}

	@Override
	public @Nullable PageTitle toPageTitle() {
		return getTitle();
	}

	@Override
	public boolean equals(@Nullable Object obj) {
		if(this == obj)
			return true;
		if(!(obj instanceof PageRef p))
			return false;
		return getSite() == p.getSite() && getId() == p.getId();
	}

	@Override
	public int hashCode() {
		return Objects.hash(getSite(), getId());
	}

	@Override
	public int compareTo(PageRef o) {
		int res = getSite().compareTo(o.getSite());
		if(res != 0)
			return res;
		return Integer.compare(getId(), o.getId());
	}

	@Override
	public String toString() {
		return title != null ? title.toString() : "#"+id;
	}

	public PageRef withNS(NS ns) {
		var knownTitle = getTitle();
		if(knownTitle == null)
			return this;
		var ref = create(client, id, PageTitle.of(ns, knownTitle.getName()));
		return ref == null ? this : ref;
	}
}

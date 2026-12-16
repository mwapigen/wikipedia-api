package online.hegner.mwapigen.wikipedia.common;

import online.hegner.mwapigen.wikipedia.Site;
import org.jspecify.annotations.Nullable;

/**
 * A site-bound resolver for page ids and titles. Implemented by the generated
 * executor, which is created for one {@link Site}; a
 * {@link PageRef} therefore only needs to hold the resolver.
 * Implementations must be thread-safe; resolution may be requested from
 * multiple threads at once.
 */
public interface PageIdResolver {

	/** the site this resolver belongs to */
	public Site getSite();

	/** the id, or null when the page does not exist */
	public @Nullable Integer resolvePageId(@Nullable PageTitle title);

	/** the title, or null when the page does not exist */
	public @Nullable PageTitle resolveTitle(int pageid);

	/** seeds both directions of the site cache */
	public void cache(PageTitle title, int id);

	public default @Nullable PageRef createPageRef(@Nullable Integer pageid, @Nullable String title) {
		return PageRef.create(this, pageid, title == null ? null : PageTitle.of(title));
	}

	public default @Nullable PageRef createPageRef(@Nullable Integer pageid, @Nullable PageTitle title) {
		return PageRef.create(this, pageid, title);
	}

	public default @Nullable PageRef createPageRef(@Nullable String title) {
		return PageRef.create(this, null, title == null ? null : PageTitle.of(title));
	}

	public default @Nullable PageRef createPageRef(int pageid) {
		return PageRef.create(this, pageid, null);
	}

	public default @Nullable PageRef createPageRef(@Nullable PageTitle title) {
		return PageRef.create(this, null, title);
	}

	public default @Nullable PageRef createPageRef(NS ns, @Nullable String name) {
		if(name == null)
			return null;
		return PageRef.create(this, null, PageTitle.of(ns, name));
	}
}

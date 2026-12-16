package online.hegner.mwapigen.wikipedia.common;

import org.jspecify.annotations.Nullable;

public interface ContainsPageRef {
	public @Nullable PageRef toPageRef();

	public default @Nullable PageTitle toPageTitle() {
		var ref = toPageRef();
		return ref == null ? null : ref.getTitle();
	}

	/** the page reference, failing clearly when this value has none */
	public default PageRef requirePageRef() {
		var ref = toPageRef();
		if(ref == null)
			throw new IllegalArgumentException(getClass().getSimpleName()+" has no page reference");
		return ref;
	}

	/** the page title, failing clearly when it cannot be determined */
	public default PageTitle requirePageTitle() {
		var title = toPageTitle();
		if(title == null)
			throw new IllegalArgumentException(getClass().getSimpleName()+" has no page title");
		return title;
	}
}

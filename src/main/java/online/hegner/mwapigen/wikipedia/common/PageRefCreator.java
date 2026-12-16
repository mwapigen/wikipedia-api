package online.hegner.mwapigen.wikipedia.common;

import online.hegner.mwapigen.wikipedia.common.NS;
import lombok.NonNull;

public interface PageRefCreator {

	public PageRef createPageRef(int pageid, @NonNull String title);

	public PageRef createPageRef(int pageid, @NonNull PageTitle title);

	public PageRef createPageRef(@NonNull String title);

	public PageRef createPageRef(int pageid);

	public PageRef createPageRef(@NonNull PageTitle title);

	public PageRef createPageRef(@NonNull NS ns, @NonNull String name);
}

package online.hegner.mwapigen.wikipedia.rest;

import org.jspecify.annotations.Nullable;
import lombok.SneakyThrows;

/** Shared REST facade used by generated REST actions. */
public class RestClient {

	private final RestExecutor executor;

	public RestClient(RestExecutor executor) {
		this.executor = executor;
	}

	@SneakyThrows
	public <T> @Nullable T execute(RestAction<T> action) {
		return executor.execute(action);
	}
}

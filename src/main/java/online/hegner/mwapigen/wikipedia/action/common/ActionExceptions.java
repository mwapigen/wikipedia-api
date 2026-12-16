package online.hegner.mwapigen.wikipedia.action.common;

import java.util.List;

import online.hegner.mwapigen.wikipedia.common.Exceptions;
import online.hegner.mwapigen.wikipedia.common.Exceptions.ApiException;

public class ActionExceptions {

	public static class MultipleExceptions extends ApiException {
		@SuppressWarnings("methodref.receiver.bound")
		public MultipleExceptions(List<ApiException> list) {
			super(list.size()+" errors occurred");
			list.forEach(this::addSuppressed);
		}
	}
}

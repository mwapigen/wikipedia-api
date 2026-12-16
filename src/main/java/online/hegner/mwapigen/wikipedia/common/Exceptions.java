package online.hegner.mwapigen.wikipedia.common;

import java.util.List;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.StandardException;
import org.jspecify.annotations.Nullable;

public class Exceptions {

	@Getter
	@RequiredArgsConstructor
	public static class ValidationException extends ApiRuntimeException {
		private final ApiResponse failed;

		public ValidationException(String message, ApiResponse failed) {
			super("Failed validation: "+message+" on:\n"+failed);
			this.failed = failed;
		}
	}

	@Getter
	@StandardException
	public static class ApiException extends java.io.IOException {
		private @Nullable ApiMessage apiError;
	}

	@Getter
	@StandardException
	public static class MissingPageException extends ApiException {
	}


	@StandardException
	public static class ApiRuntimeException extends RuntimeException {}

	public static ApiException from(ApiMessage error) {
		var rawCode = error.getCode();
		var rawText = error.getText();
		var code = rawCode == null ? "" : rawCode;
		var text = rawText == null ? "" : rawText;
		ApiException e = switch(code) {
			case "missingtitle" -> new MissingPageException(text);
			default -> new ApiException(code+": "+text);
		};
		e.apiError = error;
		return e;
	}

}

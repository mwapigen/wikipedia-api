package online.hegner.mwapigen.wikipedia.action.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@RequiredArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
public class Submodule<KEY extends Enum<?>, MODULE extends Module> {

	private final KEY key;
	private final MODULE value;
}

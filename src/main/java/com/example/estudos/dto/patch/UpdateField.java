package com.example.estudos.dto.patch;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.Objects;

@JsonDeserialize(using = UpdateFieldDeserializer.class)
public final class UpdateField<T> {
	public enum State {
		ABSENT,
		PRESENT
	}

	private final State state;
	private final T value;

	private UpdateField(State state, T value) {
		this.state = state;
		this.value = value;
	}

	public static <T> UpdateField<T> absent() {
		return new UpdateField<>(State.ABSENT, null);
	}

	public static <T> UpdateField<T> of(T value) {
		return new UpdateField<>(State.PRESENT, value);
	}

	public boolean isPresent() {
		return state == State.PRESENT;
	}

	public T getValue() {
		return value;
	}

	public State getState() {
		return state;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof UpdateField<?> that)) return false;
		return state == that.state && Objects.equals(value, that.value);
	}

	@Override
	public int hashCode() {
		return Objects.hash(state, value);
	}

	@Override
	public String toString() {
		return "UpdateField{" + "state=" + state + ", value=" + value + '}';
	}
}

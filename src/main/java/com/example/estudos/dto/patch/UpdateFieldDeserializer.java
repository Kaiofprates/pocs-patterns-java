package com.example.estudos.dto.patch;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;

import java.io.IOException;

public class UpdateFieldDeserializer extends JsonDeserializer<UpdateField<?>> implements ContextualDeserializer {

	private final JavaType valueType;

	public UpdateFieldDeserializer() {
		this.valueType = null;
	}

	private UpdateFieldDeserializer(JavaType valueType) {
		this.valueType = valueType;
	}

	@Override
	public JsonDeserializer<?> createContextual(DeserializationContext ctxt, com.fasterxml.jackson.databind.BeanProperty property)
			throws JsonMappingException {
		JavaType wrappedType = property.getType().containedType(0);
		return new UpdateFieldDeserializer(wrappedType);
	}

	@Override
	public UpdateField<?> deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
		if (p.currentToken() == JsonToken.VALUE_NULL) {
			return UpdateField.of(null);
		}

		if (valueType != null) {
			Object value = ctxt.findContextualValueDeserializer(valueType, null).deserialize(p, ctxt);
			return UpdateField.of(value);
		}

		return UpdateField.of(null);
	}
}

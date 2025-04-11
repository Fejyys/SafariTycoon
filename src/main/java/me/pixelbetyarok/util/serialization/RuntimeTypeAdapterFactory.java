package me.pixelbetyarok.util.serialization;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public class RuntimeTypeAdapterFactory<T> implements TypeAdapterFactory {

    private final Class<T> baseType;
    private final String typeFieldName;
    private final boolean removeTypeField;

    public RuntimeTypeAdapterFactory(Class<T> baseType, String typeFieldName) {
        this(baseType, typeFieldName, true);
    }

    public RuntimeTypeAdapterFactory(Class<T> baseType, String typeFieldName, boolean removeTypeField) {
        if (baseType == null) {
            throw new IllegalArgumentException("Base type cannot be null");
        }
        if (typeFieldName == null || typeFieldName.isEmpty()) {
            throw new IllegalArgumentException("Type field name cannot be null or empty");
        }
        this.baseType = baseType;
        this.typeFieldName = typeFieldName;
        this.removeTypeField = removeTypeField;
    }

    @Override
    public <R> TypeAdapter<R> create(Gson gson, TypeToken<R> type) {
        if (!baseType.isAssignableFrom(type.getRawType())) {
            return null;
        }

        final TypeAdapter<JsonElement> jsonElementAdapter = gson.getAdapter(JsonElement.class);
        final TypeAdapter<R> delegate = gson.getDelegateAdapter(this, type);

        return new TypeAdapter<>() {
            @Override
            public void write(JsonWriter out, R value) throws IOException {
                JsonObject jsonObject = delegate.toJsonTree(value).getAsJsonObject();
                jsonObject.addProperty(typeFieldName, value.getClass().getName());
                jsonElementAdapter.write(out, jsonObject);
            }

            @SuppressWarnings("unchecked")
            @Override
            public R read(JsonReader in) throws IOException {
                JsonElement element = jsonElementAdapter.read(in);

                if (!element.isJsonObject()) {
                    return (R) gson.fromJson(element, type.getRawType());
                }

                JsonObject jsonObject = element.getAsJsonObject();

                // Check if type field exists
                if (!jsonObject.has(typeFieldName)) {
                    System.err.println("Warning: Type field '" + typeFieldName + "' missing in JSON. " +
                            "Using default type: " + type.getRawType().getName());
                    return delegate.fromJsonTree(jsonObject);
                }

                JsonElement typeElement = removeTypeField ? jsonObject.remove(typeFieldName) : jsonObject.get(typeFieldName);

                if (typeElement == null || !typeElement.isJsonPrimitive()) {
                    System.err.println("JSON object: " + jsonObject);
                    throw new JsonParseException("Invalid type field: " + typeFieldName);
                }

                String className = typeElement.getAsString();
                try {
                    Class<?> clazz = Class.forName(className);

                    if (!baseType.isAssignableFrom(clazz)) {
                        throw new JsonParseException("Type mismatch: expected " + baseType + " but found " + clazz);
                    }

                    return (R) gson.fromJson(jsonObject, clazz);
                } catch (ClassNotFoundException e) {
                    throw new JsonParseException("Unknown element type: " + className, e);
                }
            }
        };
    }
}
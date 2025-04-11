package me.pixelbetyarok.util.serialization;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.*;

public class PolymorphicListTypeAdapterFactory<T> implements TypeAdapterFactory {
    private final Class<T> baseClass;
    private final String typeFieldName;

    public PolymorphicListTypeAdapterFactory(Class<T> baseClass, String typeFieldName) {
        this.baseClass = baseClass;
        this.typeFieldName = typeFieldName;
    }

    @Override
    public <R> TypeAdapter<R> create(Gson gson, TypeToken<R> type) {
        if (!List.class.isAssignableFrom(type.getRawType())) return null;

        Type itemType = ((ParameterizedType) type.getType()).getActualTypeArguments()[0];
        TypeAdapter<Object> elementAdapter = (TypeAdapter<Object>) gson.getAdapter(TypeToken.get(itemType));
        TypeAdapter<JsonElement> jsonElementAdapter = gson.getAdapter(JsonElement.class);

        return new TypeAdapter<R>() {
            @Override
            public void write(JsonWriter out, R value) throws IOException {
                List<?> list = (List<?>) value;
                JsonArray array = new JsonArray();
                for (Object item : list) {
                    // Serialize the item into a JsonElement
                    JsonElement jsonElement = elementAdapter.toJsonTree(item);

                    // If the item is a JsonObject, add the type field
                    if (jsonElement.isJsonObject()) {
                        JsonObject jsonObj = jsonElement.getAsJsonObject();
                        jsonObj.addProperty(typeFieldName, item.getClass().getName());
                        array.add(jsonObj);
                    } else {
                        // For primitive values, directly add them to the array without type info
                        array.add(jsonElement);
                    }
                }
                jsonElementAdapter.write(out, array);
            }

            @Override
            public R read(JsonReader in) throws IOException {
                JsonArray array = jsonElementAdapter.read(in).getAsJsonArray();
                List<Object> result;

                // Create a new instance of the target list type.
                if (type.getRawType().equals(Stack.class)) {
                    result = new Stack<>();
                } else {
                    result = new ArrayList<>();
                }

                for (JsonElement elem : array) {
                    if (!elem.isJsonObject()) {
                        // Handle primitive types or array elements
                        result.add(gson.fromJson(elem, itemType));
                    } else {
                        // Deserialize object types
                        JsonObject obj = elem.getAsJsonObject();
                        JsonElement typeElem = obj.remove(typeFieldName);

                        if (typeElem == null || !typeElem.isJsonPrimitive()) {
                            throw new JsonParseException("Missing or invalid '" + typeFieldName + "' field in element: " + obj);
                        }

                        try {
                            Class<?> clazz = Class.forName(typeElem.getAsString());
                            Object item = gson.fromJson(obj, clazz);
                            result.add(item);
                        } catch (ClassNotFoundException e) {
                            throw new JsonParseException(e);
                        }
                    }
                }
                return (R) result;
            }
        };
    }
}
package me.pixelbetyarok.util.serialization;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {

    private final Class<T> enumClass;

    public EnumTypeAdapter(Class<T> enumClass) {
        this.enumClass = enumClass;
    }

    @Override
    public void write(JsonWriter out, T value) throws IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        out.value(value.name());  // Uses the enum constant name (or value.toString() if preferred)
    }

    @Override
    public T read(JsonReader in) throws IOException {
        String value = in.nextString();
        try {
            return Enum.valueOf(enumClass, value);
        } catch (IllegalArgumentException e) {
            throw new IOException("Unknown enum value for " + enumClass.getSimpleName() + ": " + value, e);
        }
    }
}
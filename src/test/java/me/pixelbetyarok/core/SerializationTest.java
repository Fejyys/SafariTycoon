package me.pixelbetyarok.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class SerializationTest {

  @BeforeEach
  void setUp() {
    Engine.createInstance("testGame", Difficulty.EASY, 12345L);
  }

  @Test
  void testEngineSerialization() {
    Engine originalEngine = Engine.getInstance();

    byte[] serializedEngine = null;
    try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos)) {
      oos.writeObject(originalEngine);
      serializedEngine = baos.toByteArray();
    } catch (IOException e) {
      fail("IOException during serialization: " + e.getMessage());
    }

    assertNotNull(serializedEngine, "Serialized engine should not be null");
    assertTrue(serializedEngine.length > 0, "Serialized engine should not be empty");

    Engine deserializedEngine = null;
    try (ByteArrayInputStream bais = new ByteArrayInputStream(serializedEngine);
        ObjectInputStream ois = new ObjectInputStream(bais)) {
      deserializedEngine = (Engine) ois.readObject();
    } catch (IOException | ClassNotFoundException e) {
      fail("Exception during deserialization: " + e.getMessage());
    }

    assertNotNull(deserializedEngine, "Deserialized engine should not be null");

    // Assertions: Compare fields of original and deserialized Engine instances
    assertEquals(originalEngine.getGameName(), deserializedEngine.getGameName(), "Game name should match");
    assertEquals(originalEngine.getSeed(), deserializedEngine.getSeed(), "Seed should match");
    assertEquals(originalEngine.getDifficulty(), deserializedEngine.getDifficulty(), "Difficulty should match");
    assertEquals(originalEngine.getTime(), deserializedEngine.getTime(), "Time should match");
    assertEquals(originalEngine.getMoney().getMoney(), deserializedEngine.getMoney().getMoney(), "Money should match");
    assertEquals(originalEngine.getVisitors(), deserializedEngine.getVisitors(), "Visitors should match");
    assertEquals(originalEngine.getGameSpeed(), deserializedEngine.getGameSpeed(), "GameSpeed should match");
  }
}

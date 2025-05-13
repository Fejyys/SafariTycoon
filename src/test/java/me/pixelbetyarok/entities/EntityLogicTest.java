package me.pixelbetyarok.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntityLogicTest {

    // Concrete implementation of EntityLogic for testing purposes
    static class TestEntity extends EntityLogic {
        public TestEntity() {
            super();
        }

        @Override
        protected javafx.scene.image.Image getImage() {
            return null; // Not needed for these tests
        }

        @Override
        protected int getSize() {
            return 0; // Not needed for these tests
        }
    }

    @Test
    void getGroup_shouldThrowUnsupportedOperationException() {
        EntityLogic entity = new TestEntity();
        assertThrows(UnsupportedOperationException.class, entity::getGroup);
    }

    @Test
    void handleNeeds_shouldThrowUnsupportedOperationException() {
        EntityLogic entity = new TestEntity();
        assertThrows(UnsupportedOperationException.class, entity::handleNeeds);
    }

    @Test
    void increaseAge_shouldThrowUnsupportedOperationException() {
        EntityLogic entity = new TestEntity();
        assertThrows(UnsupportedOperationException.class, entity::increaseAge);
    }
}

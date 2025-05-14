package me.pixelbetyarok.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @Test
    void distanceTo_shouldReturnCorrectDistance() {
        TestEntity entity1 = new TestEntity();
        TestEntity entity2 = new TestEntity();
        // Set positions
        entity1.posX = 3.0;
        entity1.posY = 4.0;
        entity2.posX = 0.0;
        entity2.posY = 0.0;
        // Should be 5.0 (3-0)^2 + (4-0)^2 = 9+16=25, sqrt(25)=5
        assertEquals(5.0, entity1.distanceTo(entity2), 0.0001);
    }
}

package me.pixelbetyarok.entities.factory;

import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.EntityFactory;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.Spawns;
import me.pixelbetyarok.entities.animal.*;
import me.pixelbetyarok.entities.*;
import me.pixelbetyarok.world.Point;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import static com.almasb.fxgl.dsl.FXGLForKtKt.entityBuilder;

public class GameEntityFactory implements EntityFactory {

    @Spawns("elephant")
    public Entity newElephant(SpawnData data) {
        Elephant logic = new Elephant(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.HERBIVORE)
                .viewWithBBox(new Rectangle(40, 40, Color.GRAY)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("lion")
    public Entity newLion(SpawnData data) {
        Lion logic = new Lion(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.CARNIVORE)
                .viewWithBBox(new Rectangle(40, 40, Color.YELLOW)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("gepard")
    public Entity newGepard(SpawnData data) {
        Gepard logic = new Gepard(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.CARNIVORE)
                .viewWithBBox(new Rectangle(40, 40, Color.ORANGE)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("zebra")
    public Entity newZebra(SpawnData data) {
        Zebra logic = new Zebra(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.HERBIVORE)
                .viewWithBBox(new Rectangle(40, 40, Color.WHITE)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("giraffe")
    public Entity newGiraffe(SpawnData data) {
        Giraffe logic = new Giraffe(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.HERBIVORE)
                .viewWithBBox(new Rectangle(40, 40, Color.YELLOW)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("hyena")
    public Entity newHyena(SpawnData data) {
        Hyena logic = new Hyena(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.CARNIVORE)
                .viewWithBBox(new Rectangle(40, 40, Color.BROWN)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("jeep")
    public Entity newJeep(SpawnData data) {
        Jeep logic = new Jeep(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.JEEP)
                .viewWithBBox(new Rectangle(40, 40, Color.BLUE)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("tourist")
    public Entity newTourist(SpawnData data) {
        Tourist logic = new Tourist(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.TOURIST)
                .viewWithBBox(new Rectangle(40, 40, Color.RED)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("ranger")
    public Entity newRanger(SpawnData data) {
        Ranger logic = new Ranger(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.RANGER)
                .viewWithBBox(new Rectangle(40, 40, Color.GREEN)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }

    @Spawns("poacher")
    public Entity newPoacher(SpawnData data) {
        Poacher logic = new Poacher(new Point((int) data.getX(), (int) data.getY()));

        return entityBuilder(data)
                .type(EntityType.POACHER)
                .viewWithBBox(new Rectangle(40, 40, Color.PURPLE)) // TODO: Add image
                .with(new GameEntityComponent(logic))
                .build();
    }
}



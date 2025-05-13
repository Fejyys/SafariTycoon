package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Hyena;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.entities.animal.Lion;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.world.Point;

import java.util.HashSet;
import java.util.Objects;

/**
 * Represents a ranger in the simulation.
 * Rangers protect animals by capturing poachers and maintaining park security.
 */
public class Ranger extends EntityLogic {
    // region fields
    private static final int SALARY = 50; // Restored SALARY constant
    private Class<? extends EntityLogic> targetType;
    private EntityLogic target;
    private double aimTime;
    // endregion

    /**
     * Constructs a Ranger at the specified position.
     *
     * @param position the initial position of the ranger
     */
    public Ranger(Point position) {
        super(position);
        baseSpeed = 1.0;
    }
    // endregion

    // region Setters for testing and internal state modification
    public void setTarget(EntityLogic target) {
        this.target = target;
    }

    public void setAimTime(double aimTime) {
        this.aimTime = aimTime;
    }
    // endregion

    // region functions
    public void patrol() {
        // TODO: Implement patrol
    }

    private void leaveIfNoSalary() {
        // TODO: Implement leaveIfNoSalary
    }
    // endregion

    public void createView() {
        super.createView();
        getView().addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            CursorOption huntedType = GameMenuController.getInstance().getCursorBehaviour();
            switch (huntedType) {
                case HYENA -> {
                    targetType = Hyena.class;
                }
                case LION -> {
                    targetType = Lion.class;
                }
                case GEPARD -> {
                    targetType = Gepard.class;
                }
                case REMOVE -> {
                    Engine.getInstance().removeRanger(this);
                    Engine.getInstance().despawn(this);
                }
                default -> {
                    targetType = null;
                }
            }
            if (!(this.target instanceof Poacher)) {
                this.target = null;
            }
        });
    }

    @Override
    public boolean onUpdate(double tpf) {

        if (super.onUpdate(tpf)) {
            setTarget(Point.randPoint());
        }
        aimTime -= tpf;
        return false;
    }

    @Override
    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {
        // Step 1: Attempt to shoot the current target if conditions are met.
        boolean shotFired = false;
        if (this.target != null && seenEntities.contains(this.target) && this.aimTime < 0 && this.target.isAlive()) {
            this.target.die();
            Engine.getInstance().getMoney().changeMoney(100);
            this.target = null; // Target has been dealt with.
            shotFired = true;
        }

        // Step 2: Call superclass's handler.
        super.handleSeenEntities(seenEntities);

        // Step 3: Re-evaluate target acquisition.
        EntityLogic poacherInSight = null;
        for (EntityLogic entity : seenEntities) {
            if (entity instanceof Poacher) {
                ((Poacher) entity).seen(); // Call Poacher's seen logic.
                if (entity.isAlive()) {
                    poacherInSight = entity; // Prioritize the first live poacher found.
                    break;
                }
            }
        }

        if (poacherInSight != null) {
            // If a live poacher is in sight, it becomes the target if not already.
            if (this.target != poacherInSight) {
                this.target = poacherInSight;
                this.aimTime = 1.5; // Reset aim time for the poacher.
            }
        } else {
            // No live poacher in sight. Check for designated targetType if not currently
            // targeting a (possibly now dead/unseen) poacher.
            // Or if a shot was fired (target is null) or current target is not a poacher.
            if (shotFired || this.target == null || !(this.target instanceof Poacher)) {
                EntityLogic typedTargetInSight = null;
                if (targetType != null) {
                    for (EntityLogic entity : seenEntities) {
                        if (targetType.isInstance(entity) && entity.isAlive()) {
                            typedTargetInSight = entity;
                            break; // Found a live typed target.
                        }
                    }
                }

                if (typedTargetInSight != null) {
                    // If a typed target is found, it becomes the target if not already.
                    if (this.target != typedTargetInSight) {
                        this.target = typedTargetInSight;
                        this.aimTime = 1.5; // Reset aim time for the typed target.
                    }
                } else {
                    // No poacher, no typed target. If there was a target and it's no longer seen
                    // (and wasn't just shot).
                    if (!shotFired && this.target != null && !seenEntities.contains(this.target)) {
                        this.target = null;
                    }
                    // If a shot was fired and no new target found, target remains null.
                }
            } else if (this.target != null && !seenEntities.contains(this.target)) {
                // If current target (which must be a Poacher at this point if poacherInSight is
                // null) is no longer seen.
                this.target = null;
            }
        }
    }

    // endregion

    // region Getters and Setters
    public static int getSalary() // Restored getSalary method
    {
        return SALARY * Engine.getInstance().getDifficulty().getModifier();
    }

    public static Image IMAGE;
    static {
        try {
            // Corrected to use Ranger.class for resource loading
            IMAGE = new Image(
                    Objects.requireNonNull(Ranger.class.getResource("/assets/graphics/humans/Ranger.png")).toString());
        } catch (RuntimeException e) {
            if (e.getMessage() != null && (e.getMessage().contains("Internal graphics not initialized yet")
                    || e.getMessage().contains("Toolkit not initialized"))) {
                IMAGE = null;
            } else {
                throw e;
            }
        } catch (NoClassDefFoundError e) {
            IMAGE = null;
        } catch (ExceptionInInitializerError e) {
            IMAGE = null;
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }

    @Override
    protected int getSize() {
        return 32;
    }
    // endregion
}

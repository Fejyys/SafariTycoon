package me.pixelbetyarok.entities.factory;

import com.almasb.fxgl.entity.component.Component;
import me.pixelbetyarok.entities.EntityLogic;

public class GameEntityComponent extends Component {
    private final EntityLogic logic;

    public GameEntityComponent(EntityLogic logic) {
        this.logic = logic;
    }

    @Override
    public void onAdded() {
        logic.bindEntity(getEntity());
    }

    @Override
    public void onUpdate(double tpf) {
        logic.onUpdate(tpf);
    }

    public EntityLogic getLogic() { return logic; }
}

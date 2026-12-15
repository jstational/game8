package game8.world.blocks.defense.turrets;

import mindustry.world.blocks.defense.turrets.*;

public class ItemPressureTurret extends ItemTurret {
    public ItemPressureTurret(String name) {
        super(name);
    }

    public class ItemPressureTurretBuild extends ItemTurretBuild {
        public ItemPressureTurret block;
    }
}
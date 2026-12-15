package game8.world.blocks.defense.turrets;

import mindustry.world.blocks.defense.turrets.*;

public class LiquidPressureTurret extends LiquidTurret {
    public LiquidPressureTurret(String name) {
        super(name);
    }

    public class LiquidPressureTurretBuild extends LiquidTurretBuild {
        public LiquidPressureTurret block;
    }
}
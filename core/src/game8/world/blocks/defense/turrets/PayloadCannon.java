package game8.world.blocks.defense.turrets;

import mindustry.world.blocks.defense.turrets.BaseTurret;

public class PayloadCannon extends BaseTurret {
    public PayloadCannon(String name) {
        super(name);
    }

    public class PayloadCannonBuild extends BaseTurretBuild {
        public PayloadCannon block;
    }
}
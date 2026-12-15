package game8.world.blocks.dist.pressure;

import mindustry.world.*;
import mindustry.gen.Building;

/** on obtain system, PressureJunction check in direction */
public class PressureJunction extends Block {
    public PressureJunction(String name) {
        super(name);
    }

    public class PressureJunctionBuild extends Building {
        public PressureJunction block;
    }
}
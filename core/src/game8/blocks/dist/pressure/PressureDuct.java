package game8.world.blocks.dist.pressure;

import arc.struct.Seq;

import mindustry.world.*;
import mindustry.gen.Building;

public class PressureDuct extends Block {
    public PressureDuct(String name) {
        super(name);
    }

    public class PressureDuctBuild extends Building {
        public PressureDuct build;
    }
}
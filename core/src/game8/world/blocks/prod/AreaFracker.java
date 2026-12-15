package game8.world.blocks.prod;

import mindustry.world.*;
import mindustry.gen.Building;

public class AreaFracker extends Block {
    public float frackRate = 0f;

    public AreaFracker(String name) {
        super(name);
    }

    public class AreaFrackerBuild extends Building {
        public AreaFracker block;
    }
}
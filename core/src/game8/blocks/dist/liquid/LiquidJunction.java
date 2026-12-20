package game8.world.blocks.dist.liquids;

import mindustry.world.Block;
import mindustry.gen.Building;

public class LiquidJunction extends Block {
    public LiquidJunction(String name) {
        super(name);
    }

    public class LiquidJunctionBuild extends Building {
        public LiquidJunction block;
    }
}
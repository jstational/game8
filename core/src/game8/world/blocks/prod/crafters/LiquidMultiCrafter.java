package game8.world.blocks.prod.crafters;

import mindustry.world.*;
import mindustry.gen.Building;
import game8.struct.*;
import arc.struct.*;

public class LiquidMultiCrafter extends Block {
    public Seq<LiquidRecipe> recipes;

    public LiquidMultiCrafter(String name) {
        super(name);
    }

    public class LiquidMultiCrafterBuild extends Building {
        public LiquidMultiCrafter block;
    }
}
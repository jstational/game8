package game8.world.blocks.dist.payloads;

import mindustry.world.*;
import mindustry.gen.Building;

public class PayloadWelder extends Block {
    public PayloadWelder(String name) {
        super(name);
    }
    
    public class PayloadWelderBuild extends Building {
        public PayloadWelder block;
    }
}
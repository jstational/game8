package game8.world.blocks.dist.pressure;

import mindustry.gen.Building;
import mindustry.world.Block;

public class AcousticEmitter extends Block {
    public AcousticEmitter(String name) {
        super(name);
    }

    public class AcousticEmitterBuild extends Building {
        public AcousticEmitter block;
    }
}

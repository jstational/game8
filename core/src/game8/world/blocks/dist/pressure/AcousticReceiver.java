package game8.world.blocks.dist.pressure;

import mindustry.gen.Building;
import mindustry.world.Block;

public class AcousticReceiver extends Block {
    public AcousticReceiver(String name) {
        super(name);
    }

    public class AcousticReceiverBuild extends Building {
        public AcousticReceiver block;
    }
}

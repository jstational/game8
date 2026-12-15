package game8.world.blocks.dist.heat;

import mindustry.world.Block;
import mindustry.world.blocks.heat.HeatBlock;

public class HeatBridge extends Block implements HeatBlock {
    public HeatBridge(String name) {
        super(name);
    }

    @Override public float heat() {
        return 0f;
    }

    @Override public float heatFrac() {
        return 0f;
    }
}
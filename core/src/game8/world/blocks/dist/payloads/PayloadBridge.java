package game8.world.blocks.dist.payloads;

import mindustry.world.*;
import mindustry.gen.*;
import arc.graphics.g2d.TextureRegion;

public class PayloadBridge extends Block {
    public TextureRegion bridgePoint, bridge;

    public PayloadBridge(String name) {
        super(name);
    }

    public class PayloadBridgeBuild extends Building {
        public PayloadBridge block;
    }
}
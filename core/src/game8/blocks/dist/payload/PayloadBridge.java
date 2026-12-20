package game8.blocks.dist.payload;

import mindustry.world.*;
import mindustry.gen.*;
import arc.graphics.g2d.TextureRegion;

public class PayloadBridge extends Block {
    public TextureRegion endRegion;
    public TextureRegion bridgeRegion;
    public TextureRegion arrowRegion;

    public PayloadBridgeBuild lastBuild;

    public PayloadBridge(String name) {
        super(name);
    }

    public class PayloadBridgeBuild extends Building {}
}
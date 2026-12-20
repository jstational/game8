package game8.world.blocks.dist.pressure;

import mindustry.world.*;
import mindustry.gen.Building;

/** on obtain system, PressureBridge check link */
public class PressureBridge extends Block {
    public TextureRegion endRegion;
    public TextureRegion bridgeRegion;
    public TextureRegion arrowRegion;

    public PressureBridgeBuild lastBuild;

    public PressureBridge(String name) {
        super(name);
    }

    public class PressureBridgeBuild extends Building {}
}

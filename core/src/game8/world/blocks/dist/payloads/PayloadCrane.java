package game8.world.blocks.dist.payloads;

import mindustry.gen.Building;
import arc.graphics.g2d.TextureRegion;
import mindustry.world.*;

/** brings blocks, units, or payloads on PayloadPad into another location */
public class PayloadCrane extends Block {
    public TextureRegion extensionMidRegion;
    public TextureRegion extensionRegion;
    public TextureRegion clawRegion;
    public TextureRegion extensionClawRegion;

    public PayloadCrane(String name) {
        super(name);
    }

    public class PayloadCraneBuild extends Building {
        public PayloadCrane block;
    }
}
package game8.world.blocks.sandbox;

import mindustry.world.*;
import mindustry.gen.Building;

public class PressureSource extends Block {
    public PressureSource(String name) {
        super(name);
    }
    
    public class PressureSourceBuild extends Building {
        public PressureSourceBuild block;

        public float minOutputPressure;
        public float maxOutputPressure;

        public float interval;

        private boolean outMax;

        public float getGenPressure() {
            return outMax ? this.maxOutputPressure : this.minOutputPressure;
        }
    }
}

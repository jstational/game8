package game8.world.blocks.defense.turrets;

public class PressurePayloadCannon extends PayloadCannon {
    public float shootAt = 0f;
    public float reloadAt = 0f;
    public boolean shootMin = false;

    public PressurePayloadCannon(String name) {
        super(name);
    }

    public class PressurePayloadCannonBuild extends PayloadCannonBuild {
        public PressurePayloadCannon block;
    }
}
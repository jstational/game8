package game8.blocks.dist;

public class PressureGraph {
    public final Seq<Building> producers = new Seq<>(false, 16, Building.class);
    public final Seq<Building> consumers = new Seq<>(false, 16, Building.class);
    public final Seq<Building> all = new Seq<>(false, 16, Building.class);

    private final int graphId;
    private static int lastGraphId;

    public PressureGraph() {
        graphId = lastGraphId++;
    }

    public PressureGraph(boolean noEntity) {
        graphId = lastGraphId++;
    }
}
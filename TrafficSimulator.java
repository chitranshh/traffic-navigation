import java.util.*;

public class TrafficSimulator {

    private static final Random rand = new Random();

    // Simulate traffic updates
    public static void updateTraffic(Graph graph) {
        for (Node node : graph.getNodes()) {
            for (Edge edge : graph.getNeighbors(node)) {

                // Traffic multiplier between 0.5x (fast) and 2.0x (heavy traffic)
                double trafficFactor = 0.5 + (1.5 * rand.nextDouble());

                edge.updateTraffic(trafficFactor);
            }
        }
        System.out.println("🚦 Traffic conditions updated!");
    }
}

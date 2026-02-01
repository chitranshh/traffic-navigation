import java.util.*;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Graph city = new Graph();

        Node a = new Node("A", 0, 0);
        Node b = new Node("B", 2, 3);
        Node c = new Node("C", 5, 2);
        Node d = new Node("D", 6, 6);
        Node e = new Node("E", 8, 3);

        city.addNode(a);
        city.addNode(b);
        city.addNode(c);
        city.addNode(d);
        city.addNode(e);

        city.addEdge(a, b, 4);
        city.addEdge(a, c, 8);
        city.addEdge(b, c, 2);
        city.addEdge(b, d, 5);
        city.addEdge(c, d, 5);
        city.addEdge(d, e, 3);

        Scanner scanner = new Scanner(System.in);
        Map<String, Node> nodeMap = new HashMap<>();
        for (Node node : city.getNodes()) {
            nodeMap.put(node.name, node);
        }

        // Show map visualization window
        MapVisualizer visualizer = new MapVisualizer(city);
        javax.swing.SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Traffic Map");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(visualizer);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });

        // For entering start and end nodes
        System.out.println("Traffic lights are represented by nodes: " + nodeMap.keySet());
        System.out.println(
                "Please enter the start and end node names corresponding to the traffic lights (e.g., A, B, C, D, E):");
        Node start = null, end = null;
        while (start == null || end == null) {
            System.out.print("Enter start node name: ");
            String startName = scanner.nextLine().trim();
            System.out.print("Enter end node name: ");
            String endName = scanner.nextLine().trim();
            start = nodeMap.get(startName);
            end = nodeMap.get(endName);
            if (start == null || end == null) {
                System.out.println("Invalid node name(s). Available nodes: " + nodeMap.keySet());
            }
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n=== TRAFFIC UPDATE " + i + " ===");
            TrafficSimulator.updateTraffic(city);
            visualizer.refresh();

            System.out.println("Dijkstra Route:");
            Dijkstra.findShortestPath(city, start, end);

            System.out.println("A* Route:");
            AStar.findShortestPath(city, start, end);

            Thread.sleep(2000); // Pause
        }
    }
}

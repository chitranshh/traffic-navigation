import java.util.*;

public class AStar {

    private static double heuristic(Node a, Node b) {
        return Math.sqrt(Math.pow(a.x - b.x, 2) + Math.pow(a.y - b.y, 2));
    }

    public static void findShortestPath(Graph graph, Node start, Node goal) {
        Map<Node, Double> gScore = new HashMap<>();
        Map<Node, Double> fScore = new HashMap<>();
        Map<Node, Node> cameFrom = new HashMap<>();

        for (Node node : graph.getNodes()) {
            gScore.put(node, Double.MAX_VALUE);
            fScore.put(node, Double.MAX_VALUE);
        }

        gScore.put(start, 0.0);
        fScore.put(start, heuristic(start, goal));

        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingDouble(fScore::get));
        openSet.add(start);

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.equals(goal)) {
                printPath(cameFrom, start, goal);
                System.out.println("Total Travel Time (A*): " + gScore.get(goal));
                return;
            }

            for (Edge edge : graph.getNeighbors(current)) {
                double tentativeG = gScore.get(current) + edge.currentWeight;

                if (tentativeG < gScore.get(edge.destination)) {
                    cameFrom.put(edge.destination, current);
                    gScore.put(edge.destination, tentativeG);
                    fScore.put(edge.destination, tentativeG + heuristic(edge.destination, goal));
                    openSet.add(edge.destination);
                }
            }
        }
    }

    private static void printPath(Map<Node, Node> cameFrom, Node start, Node goal) {
        List<Node> path = new ArrayList<>();
        for (Node at = goal; at != null; at = cameFrom.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        System.out.println("Path: " + path);
    }
}

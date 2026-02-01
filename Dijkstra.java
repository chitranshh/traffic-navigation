
import java.util.*;

public class Dijkstra {

    public static void findShortestPath(Graph graph, Node start, Node end) {
        Map<Node, Integer> dist = new HashMap<>();
        Map<Node, Node> prev = new HashMap<>();

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        for (Node node : graph.getNodes()) {
            dist.put(node, Integer.MAX_VALUE);
        }

        dist.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            if (current.equals(end))
                break;

            for (Edge edge : graph.getNeighbors(current)) {
                int newDist = dist.get(current) + edge.currentWeight;
                if (newDist < dist.get(edge.destination)) {
                    dist.put(edge.destination, newDist);
                    prev.put(edge.destination, current);
                    pq.add(edge.destination);
                }
            }
        }

        printPath(prev, start, end);
        System.out.println("Total Travel Time (Dijkstra): " + dist.get(end));
    }

    private static void printPath(Map<Node, Node> prev, Node start, Node end) {
        List<Node> path = new ArrayList<>();
        for (Node at = end; at != null; at = prev.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        System.out.println("Path: " + path);
    }
}

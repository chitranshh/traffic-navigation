
public class Edge {
    Node destination;
    int baseWeight; // Normal travel time
    int currentWeight; // Traffic-adjusted time

    public Edge(Node destination, int weight) {
        this.destination = destination;
        this.baseWeight = weight;
        this.currentWeight = weight;
    }

    public void updateTraffic(double multiplier) {
        this.currentWeight = (int) (baseWeight * multiplier);
    }
}

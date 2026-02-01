
public class Node {
    String name;
    int x, y; // Coordinates for A* heuristic

    public Node(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return name;
    }
}

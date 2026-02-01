import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MapVisualizer extends JPanel {
    private final Graph graph;
    private final Map<String, Node> nodeMap;

    public MapVisualizer(Graph graph) {
        this.graph = graph;
        this.nodeMap = new HashMap<>();
        for (Node node : graph.getNodes()) {
            nodeMap.put(node.name, node);
        }
        setPreferredSize(new Dimension(500, 500));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw edges
        for (Node node : graph.getNodes()) {
            for (Edge edge : graph.getNeighbors(node)) {
                Node dest = edge.destination;
                // Only draw each edge once
                if (node.name.compareTo(dest.name) < 0) {
                    int x1 = node.x * 50 + 50;
                    int y1 = node.y * 50 + 50;
                    int x2 = dest.x * 50 + 50;
                    int y2 = dest.y * 50 + 50;
                    // Color/thickness based on traffic
                    float thickness = Math.max(2, Math.min(10, edge.currentWeight));
                    g2.setStroke(new BasicStroke(thickness));
                    if (edge.currentWeight > edge.baseWeight) {
                        g2.setColor(Color.RED);
                    } else if (edge.currentWeight < edge.baseWeight) {
                        g2.setColor(Color.GREEN);
                    } else {
                        g2.setColor(Color.GRAY);
                    }
                    g2.drawLine(x1, y1, x2, y2);
                    // Draw weight
                    g2.setColor(Color.BLACK);
                    g2.drawString(String.valueOf(edge.currentWeight), (x1 + x2) / 2, (y1 + y2) / 2);
                }
            }
        }

        // Draw nodes
        for (Node node : graph.getNodes()) {
            int x = node.x * 50 + 50;
            int y = node.y * 50 + 50;
            g2.setColor(Color.YELLOW);
            g2.fillOval(x - 15, y - 15, 30, 30);
            g2.setColor(Color.BLACK);
            g2.drawOval(x - 15, y - 15, 30, 30);
            g2.drawString(node.name, x - 5, y + 5);
        }
    }

    public static void showMap(Graph graph) {
        JFrame frame = new JFrame("Traffic Map");
        MapVisualizer panel = new MapVisualizer(graph);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void refresh() {
        repaint();
    }
}

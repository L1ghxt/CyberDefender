package polymorphia.map;

public class NetworkMapTest {

    public static void main(String[] args) {

        NetworkMap map = new NetworkMap();

        // Add three nodes
        map.addNode(new Node());
        map.addNode(new Node());
        map.addNode(new Node());

        System.out.println("=== Network Map Test ===");

        int count = 1;
        for (Node node : map.getNodes()) {
            System.out.println("Node " + count++);
            System.out.println("  Security: " + node.getSecurityLevel());
            System.out.println("  Infected: " + node.isInfected());
        }

        System.out.println("Total Nodes: " + (count - 1));
    }
}
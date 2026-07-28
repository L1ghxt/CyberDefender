package polymorphia.map;

public class NodeTest {

    public static void main(String[] args) {

        Node node1 = new Node();
        Node node2 = new Node();

        node1.addNeighbor(node2);

        System.out.println("=== Initial State ===");
        System.out.println("Node1 Security: " + node1.getSecurityLevel());
        System.out.println("Node2 Security: " + node2.getSecurityLevel());

        System.out.println("\n=== Damaging Node1 ===");
        node1.infect(40);

        System.out.println("Node1 Security: " + node1.getSecurityLevel());
        System.out.println("Node1 Infected: " + node1.isInfected());

        System.out.println("\n=== Encrypting Node1 ===");
        node1.encryptFiles();

        System.out.println("Node1 Infected: " + node1.isInfected());

        System.out.println("\n=== Spreading to Neighbor ===");
        node1.spreadToNeighbors();

        System.out.println("Node2 Security: " + node2.getSecurityLevel());
        System.out.println("Node2 Infected: " + node2.isInfected());
    }
}
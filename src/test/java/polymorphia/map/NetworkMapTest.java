package polymorphia;
import polymorphia.game.*;
import polymorphia.map.NetworkMap;
import polymorphia.map.Node;

public class CyberDefenderTest {
    public static void main(String[] args) {

        // Setup
        NetworkMap map = new NetworkMap();
        for (int i = 0; i < 5; i++) {
            map.addNode(new Node());
        }

        GameState state = new GameState(map);
        AttackSpawner spawner = new AttackSpawner();
        GameEngine engine = new GameEngine(state, spawner);

        // run game
        for (int turn = 1; turn <= 5; turn++) {
            System.out.println("\n--- TURN " + turn + " ---");
            engine.update();

            int idx = 1;
            for (Node n : map.getNodes()) {
                System.out.println("Node " + idx++ + " | Security: " + n.getSecurityLevel() +
                        " | Infected: " + n.isInfected());
            }
        }
    }
}


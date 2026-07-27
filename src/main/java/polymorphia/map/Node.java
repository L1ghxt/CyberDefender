package polymorphia.map;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private boolean infected = false;
    private int securityLevel = 100;
    private List<Node> neighbors = new ArrayList<>();

    public void infect(int damage) {
        securityLevel -= damage;
        if(securityLevel <= 0) infected = true;
    }

    public void encryptFiles() {
        infected = true;
        System.out.println("Files encrypted!");
    }

    public void spreadToNeighbors() {
        for(Node neighbor : neighbors) {
            neighbor.infect(10);
        }
    }

    public void addNeighbor(Node n) {
        neighbors.add(n);
    }

    public boolean isInfected() {
        return infected;
    }

    String getSecurityLevel() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}


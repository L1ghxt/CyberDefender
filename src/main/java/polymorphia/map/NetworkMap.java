package polymorphia.map;

import java.util.ArrayList;
import java.util.List;

public class NetworkMap {

    private List<Node> nodes = new ArrayList<>();

    public void addNode(Node node) {
        nodes.add(node);
    }

    public Iterable<Node> getNodes() {
        return nodes;
    }
}

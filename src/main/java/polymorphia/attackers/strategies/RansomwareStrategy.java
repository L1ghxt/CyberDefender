package polymorphia.attackers.strategies;

import polymorphia.map.Node;

public class RansomwareStrategy implements AttackStrategy {

    @Override
    public void execute(Node target) {
        target.encryptFiles();
    }
}

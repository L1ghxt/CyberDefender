package polymorphia.attackers.strategies;

import polymorphia.map.Node;

public class PhishingStrategy implements AttackStrategy {

    @Override
    public void execute(Node target) {
        target.infect(5);
    }
}

package polymorphia.attackers.strategies;

import polymorphia.map.Node;

public class WormPropagationStrategy implements AttackStrategy{

    @Override // default strategy for the time being, can be changed to a more complex one later
    public void execute(Node target) {
        target.infect(5);
    }

}

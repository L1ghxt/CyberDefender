package polymorphia.attackers;

import polymorphia.attackers.strategies.AttackStrategy;
import polymorphia.map.Node;

public class Attacker {
    private AttackStrategy behavior;

    public Attacker(AttackStrategy behavior) {
        this.behavior = behavior;
    }

    public void act(Node target) {
        behavior.execute(target);
    }

    public void setBehavior(AttackStrategy newBehavior) {
        this.behavior = newBehavior; // Strategy flexibility
    }
}
package polymorphia.attackers; // package polymorphia.attackers.Attackerfactory;

import polymorphia.attackers.strategies.*;

public class AttackerFactory {

    public static Attacker createPhishingAttack() {
        return new Attacker(new PhishingStrategy());
    }

    public static Attacker createMalwareAttack() {
        return new Attacker(new MalwareStrategy());
    }

    public static Attacker createWorm() {
        return new Attacker(new WormPropagationStrategy());
    }

    public static Attacker createRansomware() {
        return new Attacker(new RansomwareStrategy());
    }
}

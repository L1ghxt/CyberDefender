package polymorphia.characters;
import polymorphia.maze.*;

public class KnightPlayStrategy implements PlayStrategy {
    @Override
    public void doAction(Character self) {
        if (self.getCurrentLocation().hasLivingCreatures()) {
            self.fight(self.getCurrentLocation().getRandomCreature());
            return;
        }
        if (self.getCurrentLocation().hasFood()) {
            self.eat(self.getCurrentLocation().getFood());
        } else {
            self.move(self.getCurrentLocation().getRandomNeighbor());
        }
    }
}
package polymorphia.characters;

public class GluttonPlayStrategy implements PlayStrategy {
    @Override
    public void doAction(Character self) {
        if (self.getCurrentLocation().hasFood()) {
            self.eat(self.getCurrentLocation().getFood());
            return;
        }
        if (self.getCurrentLocation().hasLivingCreatures()) {
            self.fight(self.getCurrentLocation().getRandomCreature());
        } else {
            self.move(self.getCurrentLocation().getRandomNeighbor());
        }
    }
}
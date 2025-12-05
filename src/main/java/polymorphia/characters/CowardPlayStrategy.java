package polymorphia.characters;

public class CowardPlayStrategy implements PlayStrategy {
    @Override
    public void doAction(Character self) {
        if (self.getCurrentLocation().hasLivingCreatures()) {
            self.move(self.getCurrentLocation().getRandomNeighbor());
            return;
        }
        if (self.getCurrentLocation().hasFood()) {
            self.eat(self.getCurrentLocation().getFood());
        } else {
            self.move(self.getCurrentLocation().getRandomNeighbor());
        }
    }
}
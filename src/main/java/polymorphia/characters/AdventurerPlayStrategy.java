package polymorphia.characters;

public class AdventurerPlayStrategy implements PlayStrategy {
    @Override
    public void doAction(Character self) {
        if (self.getCurrentLocation().hasLivingCreatures()) {
            self.fight(self.getCurrentLocation().getRandomCreature());
        } else {
            self.move(self.getCurrentLocation().getRandomNeighbor());
        }
    }
}


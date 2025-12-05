package polymorphia.characters;

public class CreaturePlayStrategy implements PlayStrategy {
    @Override
    public void doAction(Character self) {
        if (self.getCurrentLocation().hasLivingAdventurers()) {
            self.fight(self.getCurrentLocation().getRandomAdventurer());
        }
        else {
            self.move(self.getCurrentLocation().getRandomNeighbor());
        }
    }
}

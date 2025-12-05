package polymorphia.characters;

public class DemonPlayStrategy implements PlayStrategy {
    @Override
    public void doAction(Character self) {
        if (self.getCurrentLocation().hasLivingAdventurers()) {
            self.fight(self.getCurrentLocation().getRandomAdventurer());
            return;
        }
        self.move(self.getCurrentLocation().getRandomNeighbor());
    }
}

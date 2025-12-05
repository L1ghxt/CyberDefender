package polymorphia.maze;

import polymorphia.artifacts.Food;
import polymorphia.characters.Character;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Room {
    static private final Random rand = new Random();

    private final String name;
    private final List<Room> neighbors = new ArrayList<>();
    private final List<Character> characters = new ArrayList<>();
    private final List<Food> foodItems = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Character> getLivingCreatures() {
        return getLivingCharacters().stream()
                .filter(Character::isCreature)
                .toList();
    }

    public List<Character> getLivingAdventurers() {
        return getLivingCharacters().stream()
                .filter(Character::isAdventurer)
                .toList();
    }

    public List<String> getContents() {
        List<String> characterStrings = new ArrayList<>(getLivingCharacters().stream()
                .map(Object::toString)
                .toList());

        for (Food foodItem : foodItems) {
            characterStrings.add(foodItem.toString());
        }

        return characterStrings;
    }

    void addNeighbor(Room neighbor) {
        // Make sure we are never a neighbor of ourselves
        if (this != neighbor) {
            this.neighbors.add(neighbor);
        }
    }

    void addNeighbor(Room neighbor, boolean bidirectional) {
        this.addNeighbor(neighbor);
        if (bidirectional) {
            neighbor.addNeighbor(this);
        }
    }

    public String toString() {
        String representation = "\t" + name + ":\n\t\t";
        representation += String.join("\n\t\t", getContents());
        representation += "\n";
        return representation;
    }

    void add(Character character) {
        characters.add(character);
        character.enterRoom(this);
    }

    public Boolean hasLivingCreatures() {
        return getLivingCharacters().stream().anyMatch(Character::isCreature);
    }

    public Boolean hasLivingAdventurers() {
        return getLivingCharacters().stream().anyMatch(Character::isAdventurer);
    }

    public void remove(Character character) {
        characters.remove(character);
    }

    public Character getRandomCreature() {
        List<Character> creatures = getLivingCreatures();
        return creatures.get(rand.nextInt(creatures.size()));
    }

    public Character getRandomAdventurer() {
        List<Character> adventurers = getLivingAdventurers();
        return adventurers.get(rand.nextInt(adventurers.size()));
    }

    public Room getRandomNeighbor() {
        if (neighbors.isEmpty()) {
            return null;
        }
        return neighbors.stream().toList().get(rand.nextInt(neighbors.size()));
    }

    public void enter(Character character) {
        add(character);
    }

    public List<Character> getLivingCharacters() {
        return characters.stream()
                .filter(Character::isAlive)
                .toList();
    }

    public boolean hasNeighbor(Room neighbor) {
        return neighbors.contains(neighbor);
    }

    public int numberOfNeighbors() {
        return neighbors.size();
    }

    public boolean contains(Character character) {
        return characters.contains(character);
    }

    public boolean contains(Food foodItem) {
        return foodItems.contains(foodItem);
    }

    public void add(Food food) {
        foodItems.add(food);
    }

    public boolean hasFood() {
        return !foodItems.isEmpty();
    }

    public Food getFood() {
        return foodItems.removeFirst();
    }
}
